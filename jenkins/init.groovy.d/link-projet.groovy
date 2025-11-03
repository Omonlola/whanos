/*
** EPITECH PROJECT, 2025
** G-DOP-500-COT-5-1-whanos-20
** File description:
** link-projet.groovy
*/
import hudson.model.*

def createProjectJob(String repoUrl, String projectName, String credentialsId = "git-whanos-credentials") {
    
    def jobDslScript = """
pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps {
                git(
                    url: '${repoUrl}',
                    credentialsId: '${credentialsId}',
                    branch: 'main'
                )
            }
        }
        stage('Detect Language') {
            steps {
                script {
                    if (fileExists('app/Makefile')) {
                        env.DETECTED_LANG = 'c'
                    } else if (fileExists('app/pom.xml')) {
                        env.DETECTED_LANG = 'java'
                    } else if (fileExists('package.json')) {
                        env.DETECTED_LANG = 'javascript'
                    } else if (fileExists('requirements.txt')) {
                        env.DETECTED_LANG = 'python'
                    } else if (fileExists('app/main.bf')) {
                        env.DETECTED_LANG = 'befunge'
                    } else {
                        error("Unsupported project type")
                    }
                    echo "Detected language: \${env.DETECTED_LANG}"
                }
            }
        }
        stage('Build Image') {
            steps {
                script {
                    def imageName = "whanos-registry:5000/${projectName}:\${BUILD_NUMBER}"
                    
                    if (fileExists('Dockerfile')) {
                        sh "docker build -t \${imageName} ."
                    } else {
                        sh "docker build -t \${imageName} -f /var/jenkins_home/images/\${env.DETECTED_LANG}/Dockerfile.standalone ."
                    }
                }
            }
        }
        stage('Push to Registry') {
            steps {
                script {
                    sh "docker push whanos-registry:5000/${projectName}:\${BUILD_NUMBER}"
                }
            }
        }
        stage('Deploy') {
            when {
                expression { fileExists('whanos.yml') }
            }
            steps {
                script {
                    sh """
                    kubectl apply -f - <<EOF
apiVersion: apps/v1
kind: Deployment
metadata:
  name: ${projectName}
spec:
  replicas: 1
  selector:
    matchLabels:
      app: ${projectName}
  template:
    metadata:
      labels:
        app: ${projectName}
    spec:
      containers:
      - name: ${projectName}
        image: whanos-registry:5000/${projectName}:\${BUILD_NUMBER}
        ports:
        - containerPort: 8080
EOF
                    """
                }
            }
        }
    }
    triggers {
        pollSCM('H/1 * * * *')
    }
}
"""

    // Créer le job via Job DSL
    def jobDsl = Jenkins.instance.getExtensionList(JobDslExtension.class)[0]
    def workspace = new File(Jenkins.instance.rootDir, "job-dsl-workspace")
    workspace.mkdirs()
    
    def result = jobDsl.executeDsl(jobDslScript, workspace, "Projects")
    
    if (result.success) {
        println "✅ Job créé avec succès: Projects/${projectName}"
    } else {
        println "❌ Erreur création job: ${result.errorMessage}"
        throw new Exception(result.errorMessage)
    }
}

// Script principal
try {
    def repoUrl = build.buildVariableResolver.resolve("REPO_URL")
    def credentialsId = build.buildVariableResolver.resolve("CREDENTIALS_ID") ?: "git-whanos-credentials"
    
    // Générer nom de projet sécurisé
    def projectName = "project-" + Math.abs(repoUrl.hashCode())
    
    println "🔗 Liaison projet: ${repoUrl}"
    println "📁 Nom projet: ${projectName}"
    println "🔑 Credentials: ${credentialsId}"
    
    createProjectJob(repoUrl, projectName, credentialsId)
    
} catch (Exception e) {
    println "❌ Erreur création job projet: ${e.message}"
    currentBuild.result = 'FAILURE'
    throw e
}

/*
** EPITECH PROJECT, 2025
** G-DOP-500-COT-5-1-whanos-20
** File description:
** whanos-java.groovy
*/

pipeline {
    agent any
    stages {
        stage('Build Whanos Java Base Image') {
            steps {
                echo " Construction de l'image Whanos Java..."
                sh '''
                    cd ${WORKSPACE}/images/java
                    docker build -t whanos-java -f Dockerfile.standalone .
                '''
            }
        }
    }
    post {
        success { echo " Image whanos-java construite !" }
        failure { echo " Erreur lors du build Java." }
    }
}

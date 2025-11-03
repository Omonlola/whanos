/*
** EPITECH PROJECT, 2025
** G-DOP-500-COT-5-1-whanos-20
** File description:
** whanos-javascript.groovy
*/

pipeline {
    agent any
    stages {
        stage('Build Whanos JavaScript Base Image') {
            steps {
                echo " Construction de l'image Whanos JavaScript..."
                sh '''
                    cd ${WORKSPACE}/images/javascript
                    docker build -t whanos-javascript -f Dockerfile.standalone .
                '''
            }
        }
    }
    post {
        success { echo " Image whanos-javascript construite !" }
        failure { echo " Erreur lors du build JavaScript." }
    }
}

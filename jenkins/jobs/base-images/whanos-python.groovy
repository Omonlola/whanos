/*
** EPITECH PROJECT, 2025
** G-DOP-500-COT-5-1-whanos-20
** File description:
** whanos-python.groovy
*/

pipeline {
    agent any
    stages {
        stage('Build Whanos Python Base Image') {
            steps {
                echo " Construction de l'image Whanos Python..."
                sh '''
                    cd ${WORKSPACE}/images/python
                    docker build -t whanos-python -f Dockerfile.standalone .
                '''
            }
        }
    }
    post {
        success { echo " Image whanos-python construite !" }
        failure { echo " Erreur lors du build Python." }
    }
}

/*
** EPITECH PROJECT, 2025
** G-DOP-500-COT-5-1-whanos-20
** File description:
** whanos-befunge.groovy
*/

pipeline {
    agent any
    stages {
        stage('Build Whanos Befunge Base Image') {
            steps {
                echo " Construction de l'image Whanos Befunge..."
                sh '''
                    cd ${WORKSPACE}/images/befunge
                    docker build -t whanos-befunge -f Dockerfile.standalone .
                '''
            }
        }
    }
    post {
        success { echo " Image whanos-befunge construite !" }
        failure { echo " Erreur lors du build Befunge." }
    }
}

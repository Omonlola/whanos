/*
** EPITECH PROJECT, 2025
** G-DOP-500-COT-5-1-whanos-20
** File description:
** whanos-c.groovy
*/

pipeline {
    agent any
    stages {
        stage('Build Whanos C Base Image') {
            steps {
                echo " Construction de l'image Whanos pour le langage C..."
                sh '''
                    cd ${WORKSPACE}/images/c
                    docker build -t whanos-c -f Dockerfile.standalone .
                '''
            }
        }
    }
    post {
        success { echo " Image whanos-c construite avec succès !" }
        failure { echo " Échec de la construction de whanos-c." }
    }
}

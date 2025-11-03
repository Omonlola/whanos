/*
** EPITECH PROJECT, 2025
** G-DOP-500-COT-5-1-whanos-20
** File description:
** build-all.groovy
*/

pipeline {
    agent any
    stages {
        stage('Build All Whanos Base Images') {
            steps {
                echo " Lancement du build global..."
                build job: 'base-images/whanos-c'
                build job: 'base-images/whanos-java'
                build job: 'base-images/whanos-javascript'
                build job: 'base-images/whanos-python'
                build job: 'base-images/whanos-befunge'
            }
        }
    }
    post {
        success { echo " Toutes les images ont été construites !" }
        failure { echo " Une image a échoué à se construire." }
    }
}

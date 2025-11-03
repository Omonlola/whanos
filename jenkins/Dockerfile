##
## EPITECH PROJECT, 2025
## G-DOP-500-COT-5-1-whanos-20
## File description:
## Dockerfile
##

FROM jenkins/jenkins:lts-jdk17

USER root

# Installer Docker CLI
RUN apt-get update && apt-get install -y \
    docker.io \
    && apt-get clean \
    && rm -rf /var/lib/apt/lists/*

# Créer la structure de dossiers
RUN mkdir -p /var/jenkins_home/configs \
    /var/jenkins_home/jobs \
    /var/jenkins_home/jobs/base-images \
    /var/jenkins_home/init.groovy.d \
    /var/jenkins_home/images

# Copier les fichiers de configuration
COPY configs/ /var/jenkins_home/configs/
COPY init.groovy.d/ /var/jenkins_home/init.groovy.d/

# Installer les plugins
RUN jenkins-plugin-cli --plugins \
    configuration-as-code \
    job-dsl \
    docker-workflow \
    git \
    workflow-aggregator \
    pipeline-model-definition \
    cloudbees-folder

# Donner l'accès Docker
RUN usermod -aG docker jenkins

USER jenkins

# Configuration JCasC
ENV CASC_JENKINS_CONFIG /var/jenkins_home/configs/jenkins.yaml
ENV JAVA_OPTS -Djenkins.install.runSetupWizard=false

EXPOSE 8080 50000
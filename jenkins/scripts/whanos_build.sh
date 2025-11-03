##
## EPITECH PROJECT, 2025
## G-DOP-500-COT-5-1-whanos-20
## File description:
## build_image.sh
##

#!/bin/bash
# scripts/whanos-build.sh
# Script principal de construction Whanos

set -e

echo "===  Whanos Build Process ==="

# Fonction de détection du langage
detect_language() {
    if [ -f "app/Makefile" ]; then
        ech# Configuration des jobs via Job DSL - CORRECTE
jenkins:
  jobs:
    - file: /var/jenkins_home/jobs/base-images/whanos-c.groovy
    - file: /var/jenkins_home/jobs/base-images/whanos-java.groovy
    - file: /var/jenkins_home/jobs/base-images/whanos-javascript.groovy
    - file: /var/jenkins_home/jobs/base-images/whanos-python.groovy
    - file: /var/jenkins_home/jobs/base-images/whanos-befunge.groovy
    - file: /var/jenkins_home/jobs/base-images/build-all.groovy
    - file: /var/jenkins_home/jobs/link-project.groovyo "c"
    elif [ -f "app/pom.xml" ]; then
        echo "java" 
    elif [ -f "package.json" ]; then
        echo "javascript"
    elif [ -f "requirements.txt" ]; then
        echo "python"
    elif [ -f "app/main.bf" ]; then
        echo "befunge"
    else
        echo "unsupported"
        return 1
    fi
}

echo " Analyzing project structure..."
LANGUAGE=$(detect_language) || exit 1

echo " Detected language: $LANGUAGE"

# Construction de l'image
IMAGE_NAME="whanos-r# Configuration des jobs via Job DSL - CORRECTE
jenkins:
  jobs:
    - file: /var/jenkins_home/jobs/base-images/whanos-c.groovy
    - file: /var/jenkins_home/jobs/base-images/whanos-java.groovy
    - file: /var/jenkins_home/jobs/base-images/whanos-javascript.groovy
    - file: /var/jenkins_home/jobs/base-images/whanos-python.groovy
    - file: /var/jenkins_home/jobs/base-images/whanos-befunge.groovy
    - file: /var/jenkins_home/jobs/base-images/build-all.groovy
    - file: /var/jenkins_home/jobs/link-project.groovyegistry:5000/${JOB_NAME}:${BUILD_NUMBER}"

if [ -f "Dockerfile" ]; then
    echo " Using custom Dockerfile"
    docker build -t $IMAGE_NAME .
else
    echo " Using Whanos standalone image"
    docker build -t $IMAGE_NAME -f /var/jenkins_home/images/$LANGUAGE/Dockerfile.standalone .
fi

# Push vers le registry
echo " Pushing image to registry..."
docker push $IMAGE_NAME

# Déploiement Kubernetes
if [ -f "whanos.yml" ]; then
    echo " Deploying to Kubernetes cluster..."
    # Logique de déploiement Kubernetes ici
    kubectl apply -f whanos.yml
    kubectl rollout status deployment/${JOB_NAME}
else
    echo "ℹ️ No whanos.yml found - skipping deployment"
fi

echo " Whanos build completed successfully!"
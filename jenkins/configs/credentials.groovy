/*
** EPITECH PROJECT, 2025
** G-DOP-500-COT-5-1-whanos-20
** File description:
** credentials.groovy - Compatible JCasC
*/

import jenkins.model.*
import com.cloudbees.plugins.credentials.*
import com.cloudbees.plugins.credentials.domains.*
import com.cloudbees.plugins.credentials.impl.*

println " Configuring Whanos credentials..."

def instance = Jenkins.getInstance()
def store = instance.getExtensionList('com.cloudbees.plugins.credentials.SystemCredentialsProvider')[0].getStore()
def domain = Domain.global()

// Credentials Docker Registry
def dockerCreds = new UsernamePasswordCredentialsImpl(
    CredentialsScope.GLOBAL,
    "docker-registry-credentials",
    "Docker Registry for Whanos",
    "whanos-registry",
    "whanos-registry-password"
)

// Credentials Git
def gitCreds = new UsernamePasswordCredentialsImpl(
    CredentialsScope.GLOBAL,
    "git-whanos-credentials",
    "Git Credentials for Whanos",
    "git",
    "password"
)

// Ajouter seulement s'ils n'existent pas
if (!store.getCredentials(domain).any { it.id == "docker-registry-credentials" }) {
    store.addCredentials(domain, dockerCreds)
    println " Added Docker registry credentials"
}

if (!store.getCredentials(domain).any { it.id == "git-whanos-credentials" }) {
    store.addCredentials(domain, gitCreds)
    println " Added Git credentials"
}

instance.save()
println " Credentials configuration completed"
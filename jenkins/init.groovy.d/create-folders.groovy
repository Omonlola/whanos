/*
** EPITECH PROJECT, 2025
** G-DOP-500-COT-5-1-whanos-20
** File description:
** create-folders.groovy - Crée la structure de dossiers
*/

import jenkins.model.*
import com.cloudbees.hudson.plugins.folder.*

println " Creating Whanos folder structure..."

// Créer le dossier "Whanos base images"
try {
    if (Jenkins.instance.getItem("Whanos base images") == null) {
        Jenkins.instance.add(new Folder(Jenkins.instance, "Whanos base images"), "Whanos base images")
        println " Created folder: Whanos base images"
    } else {
        println "ℹ️ Folder already exists: Whanos base images"
    }
} catch (Exception e) {
    println " Error creating Whanos base images folder: ${e.message}"
}

// Créer le dossier "Projects"
try {
    if (Jenkins.instance.getItem("Projects") == null) {
        Jenkins.instance.add(new Folder(Jenkins.instance, "Projects"), "Projects")
        println " Created folder: Projects"
    } else {
        println "ℹ️ Folder already exists: Projects"
    }
} catch (Exception e) {
    println " Error creating Projects folder: ${e.message}"
}

println " Folder structure created successfully!"
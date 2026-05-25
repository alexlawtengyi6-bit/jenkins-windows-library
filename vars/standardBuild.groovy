// vars/standardBuild.groovy
def call(Map config = [:]) {
    pipeline {
        agent any
        
        environment {
            TARGET_ENV = config.get('environment', 'Development-Sandbox')
            BUILD_LEAD  = config.get('lead', 'alexlawtengyi6@gmail.com')
        }
        
        stages {
            stage('Enterprise Security Scan') {
                steps {
                    // Utilizing 'bat' execution wrappers natively for Windows OS hosts
                    bat "echo Executing mandatory organization security analysis for environment: %TARGET_ENV%"
                    bat "echo Verification timestamp initialized..."
                }
            }
            
            stage('Standardized Compilation') {
                steps {
                    bat "echo Compiling application artifacts..."
                    // Simulating writing build details to a file on Windows filesystem
                    bat "echo Build verified by %BUILD_LEAD% > windows_build_manifest.txt"
                }
            }
        }
        
        post {
            always {
                bat "echo Pipeline operation complete. Clean workspace footprints generated."
                archiveArtifacts artifacts: 'windows_build_manifest.txt', allowEmptyArchive: true
            }
        }
    }
}
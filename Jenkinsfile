pipeline {
    agent any

    parameters {
        choice(name: 'ENVIRONMENT', choices: ['qa', 'dev'], description: 'Select Environment to Run Tests')
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Select Browser')
    }

    stages {
        stage('Checkout Code from Git') {
            steps {
                git branch: 'main', url: 'https://github.com/akshay8796/Banking.git'
            }
        }

        stage('Run Selenium Tests') {
            steps {
                // Windows ke liye 'sh' ki jagah 'bat' use karein
                bat "mvn clean test -Denv=${params.ENVIRONMENT} -Dbrowser=${params.BROWSER}"
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'target/surefire-reports/**/*', allowEmptyArchive: true, fingerprint: true
            echo "Pipeline execution finished for environment: ${params.ENVIRONMENT} on browser: ${params.BROWSER}"
        }
    }
}
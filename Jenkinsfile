pipeline {
    agent any

    tools {
        maven 'Maven-3.9' // Agar Jenkins global tools mein naam alag hai toh yahan change kar lein
        jdk 'JDK-17'     // Apne Jenkins ka JDK installation name yahan daalein
    }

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
                // Yeh command aapke selected environment aur browser ko Maven tak pahunchayegi
                sh "mvn clean test -Denv=${params.ENVIRONMENT} -Dbrowser=${params.BROWSER}"
            }
        }
    }

    post {
        always {
            // Test execution ke baad Surefire reports ko Jenkins par save karne ke liye
            archiveArtifacts artifacts: 'target/surefire-reports/**/*', allowEmptyArchive: true, fingerprint: true
            echo "Pipeline execution finished for environment: ${params.ENVIRONMENT} on browser: ${params.BROWSER}"
        }
    }
}
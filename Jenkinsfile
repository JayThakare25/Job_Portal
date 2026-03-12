pipeline {
    agent any

    tools {
        nodejs 'node' // Ensure NodeJS is configured in Jenkins Global Tool Configuration
        maven 'maven'   // Ensure Maven is configured in Jenkins Global Tool Configuration
    }

    environment {
        // Define any environment variables if needed
        MONGO_URI = 'mongodb://localhost:27017/jobportal'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'project4', url: 'https://github.com/JayThakare25/Job_Portal.git'
            }
        }

        stage('Install Dependencies') {
            parallel {
                stage('Backend') {
                    steps {
                        dir('backend') {
                            sh 'npm install'
                        }
                    }
                }
                stage('Frontend') {
                    steps {
                        dir('frontend') {
                            sh 'npm install'
                        }
                    }
                }
                stage('Selenium Tests') {
                    steps {
                        dir('selenium-tests') {
                            sh 'npm install'
                        }
                    }
                }
            }
        }

        stage('Run Automated Tests') {
            steps {
                dir('selenium-tests') {
                    // This assumes the app is already running or started as part of the pipeline
                    // For a real CI, you'd start the app in the background first
                    sh 'mvn test'
                }
            }
        }
    }

    post {
        always {
            junit 'selenium-tests/target/surefire-reports/*.xml'
        }
        success {
            echo 'Pipeline completed successfully!'
        }
        failure {
            echo 'Pipeline failed. Check the logs.'
        }
    }
}

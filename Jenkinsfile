pipeline {
    agent any
    
    tools {
        maven 'maven'
    }

    stages {
        stage('Checkout') {
            steps {
                git 'https://github.com/vijeshcloudops/spring-petclinic.git'
            }
        }

        stage('Secret Scanning - Gitleaks') {
            steps {
                sh '''
                    gitleaks git . \
                        --redact \
                        --report-format json \
                        --report-path gitleaks-report.json
                '''
            }
            post {
                always {
                    archiveArtifacts artifacts: 'gitleaks-report.json',
                                    allowEmptyArchive: true
                }
            }
        }
        
        stage('Build & Test') {
            steps {
                sh 'mvn clean test'
            }
        }
        
        stage('SonarQube Code Scanner') {
            steps {
                withSonarQubeEnv('sonar-server') {
                    sh '''
                            mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.0.0.4389:sonar \
                            -Dsonar.projectKey=Petclinic \
                            -Dsonar.projectName=Petclinic
                        '''
                }
            }
        }

        stage("Quality Gate") {
            steps {
              timeout(time: 1, unit: 'HOURS') {
                waitForQualityGate abortPipeline: true
              }
            }
        }
    }
}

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
        
        stage('Compile & test') {
            steps {
                sh '''
                mvn --version
                mvn clean test
                '''
            }
        }

        stage('Generate jacoco report') {
            steps {
                sh 'mvn jacoco:report'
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

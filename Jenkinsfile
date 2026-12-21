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
                sh '''
                echo "Checking JaCoCo reports..."
                
                ls -lh /var/jenkins_home/workspace/petclinic/target/site/jacoco/
                test -f /var/jenkins_home/workspace/petclinic/target/site/jacoco/jacoco.xml
                
                mvn jacoco:report
                '''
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
    }
}

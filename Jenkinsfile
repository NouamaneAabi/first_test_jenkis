pipeline {
    agent any
    tools {
        maven 'maven'
    }

    stages {
        stage('Git Clone') {
            steps {
                script {
                    checkout([$class: 'GitSCM',
                        branches: [[name: 'main']],
                        userRemoteConfigs: [[url: 'https://github.com/NouamaneAabi/first_test_jenkis.git']]
                    ])
                }
            }
        }

        stage('Build') {
            steps {
                script {
                    // Le projet Maven est dans le sous-dossier POV-JAVA
                    dir('POV-JAVA') {
                        bat 'mvn clean install'
                    }
                }
            }
        }

        stage('Create Docker Image') {
            steps {
                dir('POV-JAVA') {
                    bat 'docker build -t nouamaneaabi/pos .'
                }
            }
        }

        stage('Run') {
            steps {
                script {
                    // Supprime l ancien conteneur s il existe, sinon docker run echoue
                    bat 'docker rm -f test-pos || exit 0'
                    bat 'docker run --name test-pos -d -p 8585:8282 nouamaneaabi/pos'
                }
            }
        }
    }
}

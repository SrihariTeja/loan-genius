pipeline {
  agent any
  environment {
    MVN_CMD = 'mvn'
    DOCKER_REGISTRY = 'loan-genius'
  }
  stages {
    stage('Checkout') {
      steps {
        checkout scm
      }
    }
    stage('Build Maven') {
      steps {
        sh "${MVN_CMD} -B clean package -DskipTests"
      }
    }
    stage('Run Unit Tests') {
      steps {
        sh "${MVN_CMD} -B test"
      }
    }
    stage('Build Docker Images') {
      steps {
        dir('auth-service') {
          sh 'docker build -t ${DOCKER_REGISTRY}-auth-service:latest -f Dockerfile ..'
        }
        dir('api-gateway') {
          sh 'docker build -t ${DOCKER_REGISTRY}-api-gateway:latest -f Dockerfile ..'
        }
        dir('loan-service') {
          sh 'docker build -t ${DOCKER_REGISTRY}-loan-service:latest -f Dockerfile ..'
        }
        dir('document-service') {
          sh 'docker build -t ${DOCKER_REGISTRY}-document-service:latest -f Dockerfile ..'
        }
        dir('ai-service') {
          sh 'docker build -t ${DOCKER_REGISTRY}-ai-service:latest -f Dockerfile ..'
        }
        dir('notification-service') {
          sh 'docker build -t ${DOCKER_REGISTRY}-notification-service:latest -f Dockerfile ..'
        }
        dir('search-service') {
          sh 'docker build -t ${DOCKER_REGISTRY}-search-service:latest -f Dockerfile ..'
        }
      }
    }
  }
  post {
    always {
      junit '**/target/surefire-reports/*.xml'
      archiveArtifacts artifacts: '**/target/*.jar', fingerprint: true
    }
    failure {
      mail to: 'devops@loangenius.com', subject: 'LoanGenius Build Failed', body: 'Please investigate the Jenkins build failure.'
    }
  }
}

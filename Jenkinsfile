pipeline {
 agent any
 tools { jdk 'JDK17'; maven 'Maven3' }
 environment { TOMCAT_USER='ubuntu'; TOMCAT_WEBAPPS='/opt/tomcat/webapps'; WAR_NAME='employee-management-system.war' }
 stages {
  stage('Checkout') { steps { checkout scm } }
  stage('Build') { steps { sh 'mvn -B clean package' } }
  stage('Deploy to Tomcat') {
   steps {
    sshagent(credentials: ['tomcat-ssh-key']) {
     withCredentials([string(credentialsId: 'tomcat-host', variable: 'TOMCAT_HOST')]) {
      sh '''scp -o StrictHostKeyChecking=no target/$WAR_NAME $TOMCAT_USER@$TOMCAT_HOST:/tmp/$WAR_NAME
ssh -o StrictHostKeyChecking=no $TOMCAT_USER@$TOMCAT_HOST "sudo systemctl stop tomcat || true; sudo cp /tmp/$WAR_NAME $TOMCAT_WEBAPPS/$WAR_NAME; sudo chown tomcat:tomcat $TOMCAT_WEBAPPS/$WAR_NAME || true; sudo systemctl start tomcat"'''
     }
    }
   }
  }
 }
 post { success { echo 'Deployment completed.' } }
}

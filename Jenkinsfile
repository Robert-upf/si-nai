pipeline {
  agent any
  options {
        //Si en 1 hora no ha acabat, que falli.
        timeout(time: 1, unit: 'HOURS')
    }
  tools {
        //  JDK_CORRETTO_11 (Amazon Corretto 11)
        jdk 'JDK_CORRETTO_11'   
    }
  environment {
        //Variable amb el nom del projecte al WebLogic
        APP_NAME = 'nai'
		
        //Nom del war
        WAR_NAME = 'nai.war'
        
		//Id de versió d'imatge Docker
        //VERSIO = "${env.BUILD_ID}"
		VERSIO = "${env.GIT_COMMIT[0..6]}"
         
        //ECR: var definida a Jenkins, repositori d'imatges AWS
        //ID_IMATGE = "${ECR}/${APP_NAME}:v${VERSIO}"
		ID_IMATGE = "${ECR}/${APP_NAME}:${VERSIO}"
         
        //Directori a on Jenkins baixa el codi per poder-lo compilar, allà troba el Dockerfile
        DIR_WORKSPACE = "${env.WORKSPACE}"
    }  
  stages {
    stage('Build') {
	      steps {
		      sh 'mvn -f pom.xml clean install -Dmaven.test.skip=true'
					sh 'mv target/si-nai-0.0.1.war target/nai.war.gran' 
					sh 'mv target/si-nai-0.0.1.war.original target/nai.war'
					archiveArtifacts artifacts: '**/target/*.war', fingerprint: true
	      }
	    }  
   // stage('Test') {
   //	      steps {
   //	        sh 'mvn -f pom.xml test'
   //	      }
   //	    }  
    stage('SonarQube analysis') {
      when {
				branch 'feature/arreglar-depploy'
			}
	      steps {
	        withSonarQubeEnv('SonarQube') {
	          sh 'mvn -f pom.xml org.sonarsource.scanner.maven:sonar-maven-plugin:$SONAR_MAVEN_PLUGIN_VERSION:sonar'
	        }
	      }
	    }  
	//stage('Dependency Check') {
  //    when {
	//			branch 'feature/arreglar-depploy'
	//		}
  //    steps {
  //      sh '/opt/dependency-check/bin/dependency-check.sh --data ${CVE_DATA_DIR} \
  //                                                     --project ${JOB_NAME} \
  //                                                     --format ALL \
  //                                                     --scan \'.\' \
  //                                                     --cveValidForHours ${CVE_VALID_FOR_HOURS} \
  //                                                     --cveUrlBase ${CVE_URL_BASE} \
  //                                                     --cveUrlModified ${CVE_URL_MODIFIED} \
  //                                                     --disableYarnAudit'
  //                                                      
  //    dependencyCheckPublisher()
  //      archiveArtifacts(artifacts: '**/dependency-check-report.xml', onlyIfSuccessful: true, allowEmptyArchive: true)
  //    }
  //  }
	stage('Docker') {
	  when {
				branch 'feature/arreglar-depploy'
			}
		steps {
			echo 'Starting to build docker image'
		
			script {
				sh 'aws ecr get-login-password --region eu-west-1 --profile PRE-EKS-deploy | docker login --username AWS --password-stdin https://462481490347.dkr.ecr.eu-west-1.amazonaws.com'
				sh 'docker build --no-cache --pull ${DIR_WORKSPACE}/target -f ${DIR_WORKSPACE}/Dockerfile  -t ${ID_IMATGE}'
				sh 'docker push ${ID_IMATGE}'
			}
		}
    }
  
	stage('Kubernetes') {
					when {
						branch 'feature/arreglar-depploy'
					}
          steps {
              echo 'Stage Kubernetes: creant el pod'
              script {
                  //sh "sed 's/XXXXXXXXX/v${VERSIO}/g' ${DIR_WORKSPACE}/pod.yaml > ${DIR_WORKSPACE}/pod2.yaml"
				  sh "sed 's/XXXXXXXXX/${VERSIO}/g' ${DIR_WORKSPACE}/pod.yaml > ${DIR_WORKSPACE}/pod2.yaml"
                  sh 'kubectl apply -f ${DIR_WORKSPACE}/pod2.yaml --context=PRE-EKS'
              }
          }
      }
	stage('Post-deploy') {
         when {
			branch 'feature/arreglar-depploy'
		}		  
		  steps {
              echo 'Stage Post-deploy: comprovem si deploy OK'
 
              script {
                  sh 'kubectl --context PRE-EKS get pods --selector=app=${APP_NAME}'
                  sleep 300
                  sh 'kubectl --context PRE-EKS get pods --selector=app=${APP_NAME}'              
              }
          }
      }
	}
	
  post {
    always {
      junit   allowEmptyResults:true , testResults:'target/surefire-reports/**/*.xml' 
    }
  }

}
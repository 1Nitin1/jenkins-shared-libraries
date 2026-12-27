def call(String imageName){
  echo 'Pushing to DockerHub'
  withCredentials([usernamePassword('credentialsId':"dockerHubCred",passwordVariable:"dockerHubPass",usernameVariable:"dockerHubUser")]){
    sh 'echo "$dockerHubPass" | docker login -u "$dockerHubUser" --password-stdin'
    sh "docker image tag ${imageName} codezgod/${imageName}"
    sh "docker push codezgod/${imageName}"
  }
}

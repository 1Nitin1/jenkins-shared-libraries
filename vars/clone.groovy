def call(String repoURL, String branchName){
  echo "Cloning the code"
  git url: repoURL, branch: branchName 
}

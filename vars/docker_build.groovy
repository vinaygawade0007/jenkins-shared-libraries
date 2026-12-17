def call(string PrjectName, String ImageTag, String DockerHubUser){
  sh "docker build -t ${DockerHubUser}/${projectName}:${ImageTag} ."
}

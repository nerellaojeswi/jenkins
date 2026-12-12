# console-docker-demo

Console app built with Maven, packaged into a Docker image and run by Jenkins.

## Local
    mvn clean package
    docker build -t console-docker-demo .
    docker run --rm console-docker-demo

## Jenkins prerequisites
- Tools: Maven named `Maven3`, JDK named `JDK17` (Manage Jenkins > Tools)
- Docker CLI installed on the Jenkins agent, and the `jenkins` user can run `docker` commands
  (e.g. `sudo usermod -aG docker jenkins` then restart Jenkins)

## Jenkins job
New Item > Pipeline > Pipeline script from SCM > Git > repo URL > Script Path `Jenkinsfile`.

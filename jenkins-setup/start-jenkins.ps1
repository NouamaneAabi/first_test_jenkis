# Demarre Jenkins local (port 8080) avec JENKINS_HOME dans ce dossier
$env:JENKINS_HOME = Join-Path $PSScriptRoot "home"
java "-Djenkins.install.runSetupWizard=false" -jar (Join-Path $PSScriptRoot "jenkins.war") --httpPort=8080

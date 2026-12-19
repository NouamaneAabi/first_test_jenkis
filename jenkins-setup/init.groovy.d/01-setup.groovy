import jenkins.model.*
import hudson.security.*
import hudson.tasks.Maven
import hudson.tools.InstallSourceProperty
import jenkins.install.InstallState

def j = Jenkins.get()
def pwFile = new File(j.rootDir.parentFile, "admin-password.txt")
def realm = j.securityRealm instanceof HudsonPrivateSecurityRealm ? j.securityRealm : new HudsonPrivateSecurityRealm(false)
if (realm.getUser("admin") == null) { realm.createAccount("admin", pwFile.text.trim()) }
j.securityRealm = realm
def strat = new FullControlOnceLoggedInAuthorizationStrategy(); strat.allowAnonymousRead = false
j.authorizationStrategy = strat

def desc = j.getDescriptorByType(Maven.DescriptorImpl)
if (!desc.installations.any { it.name == "maven" }) {
  def inst = new Maven.MavenInstallation("maven", "", [new InstallSourceProperty([new Maven.MavenInstaller("3.9.6")])])
  desc.setInstallations(inst); desc.save()
}
def loc = JenkinsLocationConfiguration.get(); if (!loc.url) { loc.url = "http://localhost:8080/"; loc.save() }
j.setInstallState(InstallState.INITIAL_SETUP_COMPLETED)
j.save()
j.updateCenter.updateAllSites()
println "TP30 setup done"

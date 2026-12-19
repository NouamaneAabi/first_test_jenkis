# TP Jenkins – Pipeline CI/CD Spring Boot + Docker

Pipeline Jenkins qui, à chaque push sur GitHub (webhook via ngrok) :

1. **Git Clone** : récupère ce dépôt (branche `main`)
2. **Build** : `mvn clean install` dans `POV-JAVA` (compilation + tests)
3. **Create Docker Image** : `docker build -t nouamaneaabi/pos .`
4. **Run** : relance le conteneur `test-pos` sur le port hôte `8585` (port `8282` dans le conteneur)

Application : http://localhost:8585 → `Hello from New Test :)`

## Contenu

| Chemin | Rôle |
|---|---|
| `POV-JAVA/` | Projet Spring Boot 3.2 (Java 17) + `Dockerfile` |
| `Jenkinsfile` | Script du pipeline (collé en « Pipeline script » dans le job `my project`) |
| `jenkins-setup/start-jenkins.ps1` | Lance Jenkins (`jenkins.war`) sur le port 8080 avec `JENKINS_HOME=./home` |
| `jenkins-setup/init.groovy.d/01-setup.groovy` | Configuration initiale : compte `admin`, sécurité, outil Maven `maven` 3.9.6 (install. automatique) |
| `jenkins-setup/my-project-config.xml` | Configuration du job `my project` (GitHub project + « GitHub hook trigger for GITScm polling ») |

## Reproduire

Prérequis : JDK 17/21, Git, Docker Desktop démarré, Maven.

```powershell
# 1. Tester le projet
cd POV-JAVA
mvn clean install

# 2. Jenkins : placer jenkins.war (https://www.jenkins.io/download/) dans jenkins-setup/,
#    copier init.groovy.d/ dans jenkins-setup/home/, créer jenkins-setup/admin-password.txt
#    (mot de passe admin, à ne pas committer), puis :
.\jenkins-setup\start-jenkins.ps1

# 3. Exposer Jenkins
ngrok config add-authtoken <NGROK_AUTHTOKEN>
ngrok http 8080
```

Plugins utilisés : Pipeline (`workflow-aggregator`), Git, GitHub, GitHub Integration (`github-pullrequest`), Pipeline Stage View.

Webhook GitHub : *Settings → Webhooks* → Payload URL `https://<url-ngrok>/github-webhook/`, Content type `application/json`, *Just the push event*.

> L'URL ngrok (plan gratuit) change à chaque redémarrage : mettre à jour le webhook et la *Published Jenkins URL* (Manage Jenkins → System → GitHub Pull Requests).

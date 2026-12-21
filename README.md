# hello-java

A tiny Java 21 web app (JDK only, no framework) with a GitHub Actions pipeline
that builds, tests and deploys it to minikube.

| Endpoint | Returns |
|---|---|
| `/` | `Hello, World! Running on <pod name>` |
| `/?name=Naren` | `Hello, Naren! ...` |
| `/health` | `OK` |

## Run on your local minikube (no Java needed)

```powershell
docker build -t hello-java:latest .
minikube image load hello-java:latest --overwrite
kubectl apply -f k8s/app.yaml
kubectl rollout status deployment/hello-java
minikube service hello-java
```

After a code change: rebuild, `minikube image load ... --overwrite`, then
`kubectl rollout restart deployment/hello-java`.

## GitHub Actions

`.github/workflows/ci.yml` has two jobs:

1. **build-test-deploy** (GitHub-hosted `ubuntu-latest`): `mvn test`, starts a
   temporary minikube, builds the image, deploys and curls the app.
2. **deploy-local** (optional, your self-hosted Windows x64 runner): deploys to
   the minikube on your own PC. Enable it by adding the repository variable
   `LOCAL_RUNNER` = `true`. The runner must run as the same Windows user that
   owns minikube, with Docker Desktop and minikube running.

## Clean up

```powershell
kubectl delete -f k8s/app.yaml
```

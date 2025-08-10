# stations-backend (Spring Boot + Gradle + PostgreSQL)
1) Démarrer PostgreSQL: `docker compose up -d`
2) psql -U postgres -c "CREATE DATABASE stations;"
3) Lancer l'app: `./gradlew bootRun` (ou `gradle bootRun` si gradle installé)
API: http://localhost:8080/api/stations


## Final Checklist
- Backend Dockerized, image pushed to ECR
- ECS service with Fargate behind ALB (HTTPS), autoscaling, health checks
- RDS ready, Security Groups OK, secrets in place
- Frontend build → S3, CloudFront distribution + domain + TLS
- Angular production environments point to api.<domain>
- CI with GitHub Actions set up (OIDC, no local secrets)
- Observability & WAF activated in production


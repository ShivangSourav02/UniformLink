# Production Deployment Guide

## Pre-Deployment Checklist

- [ ] All tests passing
- [ ] Code reviewed and merged
- [ ] Environment variables configured
- [ ] Database backups setup
- [ ] SSL/TLS certificates obtained
- [ ] Domain configured
- [ ] CDN setup (optional)
- [ ] Monitoring and alerting configured
- [ ] Logging aggregation setup

## Environment Configuration

### Backend Properties

Create `application-prod.properties`:

```properties
# Server
server.port=8080
server.servlet.context-path=/api

# Database
spring.datasource.url=jdbc:mysql://mysql-prod:3306/uniformlink
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.hikari.maximum-pool-size=20
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false

# JWT
app.jwt.secret=${JWT_SECRET}
app.jwt.expiration=86400000

# Logging
logging.level.root=WARN
logging.level.com.uniformlink=INFO
logging.file.name=/var/log/uniformlink/application.log
logging.file.max-size=10MB
logging.file.max-history=30

# CORS
app.cors.allowed-origins=${CORS_ORIGINS}

# Security
server.ssl.key-store=${SSL_KEYSTORE_PATH}
server.ssl.key-store-password=${SSL_KEYSTORE_PASSWORD}
server.ssl.key-store-type=PKCS12
```

### Environment Variables

```bash
# Database
export DB_USERNAME=uniformlink_user_prod
export DB_PASSWORD=<strong_password>

# JWT
export JWT_SECRET=<very_long_random_string_min_256_chars>

# CORS
export CORS_ORIGINS=https://yourdomain.com

# SSL
export SSL_KEYSTORE_PATH=/path/to/keystore.p12
export SSL_KEYSTORE_PASSWORD=<keystore_password>
```

## AWS Deployment

### 1. RDS MySQL Setup

```bash
# Create RDS instance
aws rds create-db-instance \
  --db-instance-identifier uniformlink-prod \
  --db-instance-class db.t3.medium \
  --engine mysql \
  --engine-version 8.0.35 \
  --allocated-storage 100 \
  --storage-type gp3 \
  --master-username admin \
  --master-user-password <password> \
  --publicly-accessible false \
  --multi-az
```

### 2. ECS Deployment

```bash
# Create ECS cluster
aws ecs create-cluster --cluster-name uniformlink-prod

# Create task definition (see ecs-task-definition.json)
aws ecs register-task-definition \
  --cli-input-json file://ecs-task-definition.json

# Create service
aws ecs create-service \
  --cluster uniformlink-prod \
  --service-name uniformlink-service \
  --task-definition uniformlink-prod:1 \
  --desired-count 2 \
  --launch-type FARGATE
```

### 3. ALB Configuration

```bash
# Create Application Load Balancer
aws elbv2 create-load-balancer \
  --name uniformlink-alb \
  --subnets <subnet-ids> \
  --security-groups <security-group-id> \
  --scheme internet-facing

# Create target group
aws elbv2 create-target-group \
  --name uniformlink-targets \
  --protocol HTTP \
  --port 8080
```

## Google Cloud Deployment

### 1. Cloud SQL Setup

```bash
gcloud sql instances create uniformlink-prod \
  --database-version=MYSQL_8_0 \
  --tier=db-n1-standard-2 \
  --region=us-central1
```

### 2. Cloud Run Deployment

```bash
# Build image
gcloud builds submit --tag gcr.io/$PROJECT_ID/uniformlink

# Deploy
gcloud run deploy uniformlink \
  --image gcr.io/$PROJECT_ID/uniformlink \
  --platform managed \
  --region us-central1 \
  --memory 2Gi \
  --cpu 2 \
  --set-env-vars DB_HOST=<cloud-sql-ip>,DB_USER=root
```

## Docker Swarm Deployment

### 1. Initialize Swarm

```bash
docker swarm init
```

### 2. Create Services

```bash
docker service create \
  --name uniformlink-backend \
  --publish 8080:8080 \
  --env-file .env.prod \
  uniformlink:latest

docker service create \
  --name uniformlink-frontend \
  --publish 80:80 \
  uniformlink-frontend:latest
```

### 3. Stack Deployment

```bash
docker stack deploy -c docker-compose.prod.yml uniformlink
```

## Kubernetes Deployment

### 1. Create ConfigMap and Secrets

```bash
kubectl create configmap uniformlink-config \
  --from-literal=DB_HOST=mysql.default.svc.cluster.local \
  --from-literal=DB_NAME=uniformlink

kubectl create secret generic uniformlink-secret \
  --from-literal=DB_PASSWORD=<password> \
  --from-literal=JWT_SECRET=<secret>
```

### 2. Deploy to Kubernetes

```bash
kubectl apply -f k8s/namespace.yaml
kubectl apply -f k8s/configmap.yaml
kubectl apply -f k8s/secret.yaml
kubectl apply -f k8s/backend-deployment.yaml
kubectl apply -f k8s/frontend-deployment.yaml
kubectl apply -f k8s/service.yaml
kubectl apply -f k8s/ingress.yaml
```

## SSL/TLS Configuration

### Using Let's Encrypt with Certbot

```bash
# Install Certbot
sudo apt-get install certbot python3-certbot-nginx

# Get certificate
sudo certbot certonly --standalone -d yourdomain.com

# Create PKCS12 keystore
openssl pkcs12 -export \
  -in /etc/letsencrypt/live/yourdomain.com/fullchain.pem \
  -inkey /etc/letsencrypt/live/yourdomain.com/privkey.pem \
  -out keystore.p12 \
  -name uniformlink
```

## Monitoring and Logging

### CloudWatch Setup

```bash
# Configure CloudWatch agent
aws ssm send-command \
  --document-name "AWS-ConfigureAWSPackage" \
  --instance-ids "<instance-id>" \
  --parameters '{"action":["Install"],"name":["AmazonCloudWatchAgent"]}'
```

### ELK Stack Setup

```bash
# Start ELK with Docker
docker-compose -f elk-docker-compose.yml up -d

# Configure logstash for UniformLink
# Create logstash.conf for log parsing
```

## Backup and Recovery

### Database Backups

```bash
# Automated daily backups
0 2 * * * mysqldump -u admin -p$DB_PASSWORD uniformlink | \
  gzip > /backups/uniformlink_$(date +\%Y\%m\%d).sql.gz

# Store in S3
aws s3 cp /backups/ s3://uniformlink-backups/ --recursive
```

### Point-in-time Recovery

```bash
# Enable binary logs in MySQL
server-id=1
log_bin=mysql-bin
binlog_format=row

# Recover from backup
gunzip < /backups/uniformlink_20240101.sql.gz | mysql -u admin -p
```

## Performance Optimization

### Database Optimization

```sql
-- Add indexes for frequently queried columns
CREATE INDEX idx_vendor_city ON vendors(city);
CREATE INDEX idx_school_status ON schools(status);
CREATE INDEX idx_rfq_created ON rfq(created_at DESC);
```

### Application Optimization

```properties
# Enable caching
spring.cache.type=redis
spring.redis.host=redis-prod
spring.redis.port=6379

# Connection pooling
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.minimum-idle=5
```

### Frontend Optimization

```bash
# Build optimized bundle
npm run build

# Enable gzip compression in nginx
gzip on;
gzip_types text/plain text/css application/json;
```

## Scaling Strategy

### Horizontal Scaling

```bash
# Scale backend service
aws ecs update-service \
  --cluster uniformlink-prod \
  --service uniformlink-service \
  --desired-count 4
```

### Load Testing

```bash
# Using Apache Bench
ab -n 10000 -c 100 https://yourdomain.com/api/health

# Using wrk
wrk -t12 -c400 -d30s https://yourdomain.com/api/health
```

## Monitoring & Alerting

### Health Check Endpoint

```java
@GetMapping("/health")
public ResponseEntity<String> health() {
    return ResponseEntity.ok("OK");
}
```

### Prometheus Metrics

```properties
management.endpoints.web.exposure.include=health,metrics
management.metrics.export.prometheus.enabled=true
```

## Disaster Recovery Plan

1. **Daily Backups**: Automated to S3
2. **Multi-region Setup**: Primary and standby regions
3. **RTO**: 1 hour
4. **RPO**: 1 hour
5. **Testing**: Monthly disaster recovery drills

## Post-Deployment

1. Verify all services running
2. Run smoke tests
3. Monitor error rates
4. Check performance metrics
5. Validate user logins
6. Test critical workflows
7. Document any issues
8. Create runbooks

## Rollback Plan

```bash
# Rollback to previous version
aws ecs update-service \
  --cluster uniformlink-prod \
  --service uniformlink-service \
  --force-new-deployment \
  --task-definition uniformlink-prod:2
```

## Useful Commands

```bash
# View logs
docker logs -f uniformlink-backend

# SSH into container
docker exec -it uniformlink-backend /bin/bash

# Check service health
curl -X GET https://yourdomain.com/api/health

# View Kubernetes pods
kubectl get pods -n uniformlink

# Scale pods
kubectl scale deployment backend --replicas=3 -n uniformlink
```

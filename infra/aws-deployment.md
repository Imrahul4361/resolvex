# ResolveX - Cloud Deployment (AWS)

## Architecture Overview
This guide describes how to deploy the ResolveX modular-monolith to AWS using managed services.

1. **VPC**: Deploy components across multiple Availability Zones in private subnets, fronted by an Application Load Balancer (ALB).
2. **Frontend**: Build the React application as static files and host on **Amazon S3**, distributed via **Amazon CloudFront**.
3. **Backend API**: Deploy the Spring Boot application using **Amazon ECS** (Elastic Container Service) on AWS Fargate.
4. **AI Service**: Deploy the Python FastAPI application via ECS Fargate, scaling independently based on CPU utilization.
5. **Database**: Use **Amazon RDS for PostgreSQL** in a Multi-AZ deployment for high availability.
6. **Object Storage**: Replace local MinIO with **Amazon S3** for evidence document storage.
7. **Cache**: Use **Amazon ElastiCache (Redis)** for workflow locking and session caching.

## Deployment Steps

1. Configure AWS Secrets Manager for `DATABASE_PASSWORD`, `JWT_SECRET`, and `AI_API_KEY`.
2. Push Docker images (backend and ai-service) to Amazon ECR.
3. Apply Flyway migrations via a one-off ECS task.
4. Update Terraform scripts (to be created in `infra/terraform`) to provision the ECS clusters and services.
5. Point the CloudFront distribution to the ALB domain for backend routing `/api/*`.

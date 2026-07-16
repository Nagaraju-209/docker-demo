# Dockerise a Spring Boot Application

## SkillAudit.ai DevOps Internship – Week 2

This project demonstrates how to containerize a Spring Boot application using Docker. The application is packaged as a lightweight Docker image and can run consistently across different environments.

---

# 📌 Internship Details

- **Organization:** SkillAudit.ai
- **Internship:** DevOps Internship
- **Week:** 2
- **Task:** Dockerise an Application

---

# 🎯 Objective

The objective of this task is to:

- Build a Spring Boot REST API
- Package the application as a JAR file
- Create a Docker image using a Dockerfile
- Optimize the build using a `.dockerignore`
- Run the application inside a Docker container
- Verify that the application works correctly inside the container

---

# 🛠 Tech Stack

- Java 17
- Spring Boot 3.x
- Maven
- Docker
- Visual Studio Code
- Ubuntu (WSL)

---

# 📂 Project Structure

```
dockerised-springboot-app/
│
├── src/
│   ├── main/
│   └── test/
│
├── Dockerfile
├── .dockerignore
├── pom.xml
├── README.md
└── screenshots/
```

---

# 🚀 Application Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | `/` | Returns welcome message |
| GET | `/health` | Returns application health status |

Example:

```
GET /
```

Response

```
Docker is Working!
```

Health Endpoint

```
GET /health
```

Response

```
Application Healthy
```

---

# 🐳 Dockerfile

```dockerfile
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY target/docker-demo-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]
```

---

# 📄 .dockerignore

```
.git
.gitignore
.idea
.vscode
*.iml
target/*.original
```

The `.dockerignore` file prevents unnecessary files from being copied into the Docker build context, resulting in faster builds and smaller images.

---

# ⚙️ Build the Application

Package the application using Maven.

```bash
mvn clean package
```

Expected output:

```
BUILD SUCCESS
```

---

# 🐳 Build Docker Image

```bash
docker build -t docker-demo:v1 .
```

Verify the image:

```bash
docker images
```

Expected output:

```
docker-demo    v1
```

---

# ▶️ Run Docker Container

```bash
docker run -d \
--name docker-demo-container \
-p 8085:8085 \
docker-demo:v1
```

Verify the container:

```bash
docker ps
```

---

# 🌐 Test the Application

Open the browser:

```
http://localhost:8085
```

Expected response:

```
Docker is Working!
```

Health endpoint:

```
http://localhost:8085/health
```

Expected response:

```
Application Healthy
```

---

# 📋 Docker Commands Used

### Build Image

```bash
docker build -t docker-demo:v1 .
```

### List Images

```bash
docker images
```

### Run Container

```bash
docker run -d --name docker-demo-container -p 8085:8085 docker-demo:v1
```

### List Running Containers

```bash
docker ps
```

### View Logs

```bash
docker logs docker-demo-container
```

### Access Container

```bash
docker exec -it docker-demo-container bash
```

### Stop Container

```bash
docker stop docker-demo-container
```

### Start Container

```bash
docker start docker-demo-container
```

### Remove Container

```bash
docker rm docker-demo-container
```

### Remove Image

```bash
docker rmi docker-demo:v1
```

---

# 📚 What I Learned

During this task, I gained practical experience with Docker and containerization.

### Dockerfile

A Dockerfile contains instructions to build a Docker image for an application.

### Docker Image

A Docker image is a lightweight, portable package that includes the application and all its dependencies.

### Docker Container

A container is a running instance of a Docker image that provides an isolated environment for the application.

### .dockerignore

The `.dockerignore` file excludes unnecessary files from the Docker build context, improving build speed and reducing image size.

### Benefits of Containerization

- Consistent application behavior across environments
- Easy deployment
- Environment isolation
- Faster onboarding for developers
- Simplified CI/CD pipelines

---

# 📸 Screenshots

The `screenshots` folder contains:

- Spring Boot application running locally
- Maven build success
- Dockerfile
- .dockerignore
- Docker image build
- Docker images
- Running container
- Application running inside Docker
- Health endpoint
- Docker logs
- Docker exec inside container
- Final GitHub repository

---

# ✅ Outcome

Successfully completed the following:

- Developed a Spring Boot REST API
- Packaged the application using Maven
- Created a Docker image
- Used a `.dockerignore` file
- Ran the application inside a Docker container
- Verified the application using browser endpoints
- Documented the complete Docker workflow

---



## ⭐ Acknowledgement

This project was completed as part of the **SkillAudit.ai DevOps Internship – Week 2** to gain hands-on experience with Docker, containerization, and application deployment using industry-standard DevOps practices.

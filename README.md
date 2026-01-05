# TP33 - Saga Pattern for Distributed Transactions

## 📋 Description

Saga pattern implementation for managing distributed transactions across microservices. Demonstrates choreography-based saga with compensating transactions.

## 🛠️ Technologies

| Technology | Purpose |
|------------|--------|
| Java 17+ | Programming Language |
| Spring Boot | Application Framework |
| Kubernetes | Orchestration |
| Saga Orchestrator | Transaction Coordination |
| Docker | Containerization |

## 📁 Project Structure

```
TP33-Microservices/
├── demo-k8s/
│   ├── src/main/java/
│   │   └── api/
│   │       └── HelloController.java
│   ├── Dockerfile
│   └── k8s/
│       ├── deployment.yaml
│       └── service.yaml
└── README.md
```

## 📊 Saga Flow

1. **Start Transaction** → Begin saga
2. **Local Transaction** → Execute step
3. **Success** → Next step
4. **Failure** → Compensate previous steps

## 🚀 Getting Started

```bash
git clone https://github.com/CHAKRAhossam/TP33_ArchitectureMS.git
cd TP33_ArchitectureMS

# Deploy to Kubernetes
kubectl apply -f k8s/
```

## 👤 Author

**CHAKRA Hossam**

## 📸 Screenshots

![Screenshot 1](image-1.png)
![Screenshot 2](image-2.png)

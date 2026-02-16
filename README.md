# Price Sentinel - Real-time Price Monitoring System

Price Sentinel is a real-time price monitoring application built with **Spring Boot**, **Apache Camel**, **Kafka**, and **Hexagonal Architecture** principles. It continuously monitors product prices and triggers alerts when significant price changes are detected.

## 📋 Overview

The application collects product prices at regular intervals from an external API, analyzes them against historical data, and publishes alerts to Kafka when abnormal price variations are detected.

### Key Features

- ✅ **Real-time Price Collection**: Fetches product data from FakeStore API every 10 minutes
- ✅ **Price Analysis**: Compares current prices with historical data to detect anomalies
- ✅ **Alert Detection**: Identifies price spikes and drops based on configurable thresholds
- ✅ **Message Streaming**: Publishes alerts to Kafka for downstream consumption
- ✅ **Data Persistence**: Stores all price history in H2 embedded database
- ✅ **Health Monitoring**: Spring Boot Actuator endpoints for application monitoring

## 🏗️ Architecture

Price Sentinel is built following **Hexagonal Architecture** principles, which means we separate the business logic from the infrastructure. This makes the code more maintainable and testable.

The application is organized into three main layers:

- **Domain Layer**: Contains the core business logic, models, and port definitions
- **Application Layer**: Orchestrates the use cases
- **Infrastructure Layer**: Handles external integrations like databases and message queues

## 🚀 Getting Started with Docker

### Prerequisites

- **Docker**: Version 20.10 or higher
- **Docker Compose**: Version 1.29 or higher

ThatHow to Run

**Step 1**: Navigate to the project directory

```bash
cd /path/to/price-sentinel
```

**Step 2**: Start all services with Docker Compose

```bash
docker-compose up -d --build
```

This will automatically:
- Build the Java application
- Start Zookeeper (required by Kafka)
- Start Kafka broker
- Start the Price Sentinel application

**Step 3**: Verify everything is running

```bash
docker-compose ps
```

You should see three containers running. If you see any that aren't "Up", wait a few seconds and try again.ce-sentinel-kafka-1            Up
price-sentinel-price-sentinel-1   Up
```

## 📊 Monitoring & Verification

### Check Application Health

```bash
curl http://localhost:8080/actuator/health
```� Using the Application

### Check if it's healthy

Let's make sure the application is running correctly:

```bash
curl http://localhost:8080/actuator/health
```

You should get a response like `{"status":"UP"}`. If that works, you're good to go!

### Watch the action in real-time

Want to see what's happening? Check the logs:

```bash
docker-compose logs -f price-sentinel
```

Or if you just want to see the price processing logs:

```bash
docker-compose logs -f price-sentinel | grep -E "Produto|Análise|ALERTA"
```

### Access the database

Open your browser and go to:

```
http://localhost:8080/h2-console
```

You'll see a login screen. Use:
- **JDBC URL**: `jdbc:h2:file:./data/price-sentinel`
- **User Name**: `sa`
- **Password**: (leave empty)

Once you're in, you can run this query to see all the collected prices:

```sql
SELECT * FROM PRODUCT_PRICES ORDER BY DATA_HORA DESC;
```

### Monitor Kafka messages (optional)

If you want to see the price alerts being sent to Kafka
```

## 🔄 Data Flow

### Price Collection Cycle (Every 10 minutes)

1. **PrecoCollectorRoute** (Timer trigger)
   - Every 10 minutes, fetches product list from: `https://fakestoreapi.com/products`
   - Converts JSON response to `ProductPrice` objects

2. **ProductPriceEnricherProcessor**
   - Enriches raw API data into domain model
   - Adds timestamp

3. **ProcessarPrecoUseCase**
   - Retrieves previous price from database
   - Calls `AnalisaPrecoService` to detect anomalies
   - Saves current price to database
   - PHow It Works

The application runs on a schedule and does the following every 10 minutes:

1. **Fetches new prices** from the FakeStore API
2. **Compares them** with the last recorded price for each product
3. **Detects anomalies** using these thresholds:
   - **Big spike**: Price increases by more than 15%
   - **Big drop**: Price decreases by more than 20%
   - **Normal**: Everything else
4. **Saves the price** to the database
5. **Publishes an alert** to Kafka if something unusual is detected

Here's what you'll see in the logs: (preserves data)
docker-compose down

# Stop and remove all data
docker-compose down -v
```

## 📁 Project Structure

```
price-sentinel/
├── src/
│   ├── main/
│   │   ├── java/com/trx/price_sentinel/
│   │   │   ├── application/
│   │   │   │   └── usercase/
│   │   │   │       └── ProcessarPrecoUseCase.java
│   │   │   ├── domain/
│   │   │   │   ├── model/
│   │   │   │   │   ├── ProductPrice.java
│   │ When You're Done

Stop the application (but keep your data):

```bash
docker-compose down
```

Or if you want to clean everything and start fresh:

```bashture/
│   │   │       ├── camel/
│   │   │       │   ├── processor/
│   │   │       │   │   └── ProductPriceEnricherProcessor.java
│   │   │       │   └── route/
│   │   │       │       ├── PrecoCollectorRoute.java
│   │   │       │       └── ProcessadorRoute.java
│   │   │       ├── messaging/
│   │   │       │   └── KafkaAlertaAdapter.java
│   │   │       └── repository/
│   │   │           ├── ProductPriceEntity.java
│   │   │           ├── ProductPriceRepository.java
│   │   │           └── HistoricoMemoriaAdapter.java
│   │   └── resources/
│   │       └── application.yaml
│   └── test/
├── docker-compose.yaml
├── Dockerfile
├── .dockerignore
├── pom.xml
└── README_EN.md
```

## ⚙️ Configuration

### Adjusting the Collection Interval

Edit [PrecoCollectorRoute.java](src/main/java/com/trx/price_sentinel/infrastructure/camel/route/PrecoCollectorRoute.java):

```java
from("timer:buscarPreco?period=600000")  // period in milliseconds
```

**Examples:**
- `10000` = 10 seconds (testing)
- `60000` = 1 minute
- `600000` = 10 minutes (default)

### Adjusting Price Alert Thresholds

Edit [AnalisaPrecoService.java](src/main/java/com/trx/price_sentinel/domain/service/AnalisaPrecoService.java):

```javWant to Customize?

The application is easy to tweak. Here are the main things you might want to change:

### Change how often prices are collected

Open `PrecoCollectorRoute.java` and look for the `period` parameter:

```java
from("timer:buscarPreco?period=600000")  // 600000 milliseconds = 10 minutes
```

Want it faster? Try:
- `10000` = every 10 seconds (good for testing)
- `🧰 What's Inside

The tech stack is pretty solid:

- **Spring Boot 3.3.5**: The foundation
- **Apache Camel 4.17.0**: Handles the message routing and integration
- **Apache Kafka 7.5.0**: Message broker for alerts
- **Apache Zookeeper 3.6.4**: Keeps Kafka in check
- **H2 Database**: Lightweight in-memory database (perfect for dev/testing)
- **Hibernate & Spring Data JPA**: Database operations
- **Java 17**: The language
- **Maven**: Build tool) return TipoAlerta.QUEDA_SUSPEITA;  // Change -20 to something else
```

After any changes, rebuild and restart:

```basSomething's not working?

### The app won't connect to Kafka

Check if Kafka is actually running:

```bash
docker-compose logs kafka
```

If it's stuck, restart it:

```bash
docker-compose restart kafka
```

### H2 Console gives a weird error

This is usually already fixed in the config, but if it happens, make sure your `application.yaml` has:

```yaml
h2:
  console:
    enabled: true
    settings:
      web-allow-others: true
```

### I don't see any data in the database

Remember, the app collects prices every 10 minutes by default. If you just started it, go grab a coffee and come back in a few minutes. If it's been longer, check the logs:

```bash
docker-compose logs price-sentinel
```

### I made changes to the code but they're not showing up

Always use the `--build` flag when restarting:

```bash
docker-compose down
docker-compose up -d --build
```

Otherwise, Docker will use the old image. No data appearing in H2 database
The application exposes a few useful endpoints:

```
GET http://localhost:8080/actuator/health    - Check if it's alive
GET http://localhost:8080/actuator/info      - Get app info
GET http://localhost:8080/h2-console         - Database console
```

That's pretty much it. The app works mainly in the background via scheduled tasks and message queues.📚 API Endpoints

### Health Check

```
GET http://localhost:8080/actuator/health
```

### Application Info

```
GET http://localhost:8080/actuator/info
```

### H2 Console

```
GET http://localhost:8080/h2-console
```

## 📈 Performance Notes
Moving to Production

Right now, the app uses H2 (which is an embedded database), so it's really just for development and testing. If you want to use this in production, here's what you should do:

- Switch to **PostgreSQL** or **MySQL** instead of H2
- Use a managed **Kafka service** instead of running it yourself (like AWS MSK or Confluent Cloud)
- Add **monitoring tools** like Prometheus and Grafana
- Add **distributed tracing** with something like Jaeger
- Configure **backups** for your database
- Set up **secrets management** properly (AWS Secrets Manager, HashiCorp Vault, etc.)
- Design for **horizontal scaling** across multiple instances
1. Replace H2 with **PostgreSQL** or **MySQL**
2. Replace in-memory Kafka with **managed Kafka service** (AWS MSK, Confluent Cloud)
3. Add **monitoring** (Prometheus, Grafana)
4. Add **distributed tracing** (Jaeger)
5. Increase **replication factor** for Kafka topics
6. Use **secrets management** (AWS Secrets Manager, HashiCorp Vault)

## 📄 License

This project is provided as-is for educational and development purposes.

## 👨‍💻 Author

Developed as a demonstration of Hexagonal Architecture with Spring Boot, Camel, and Kafka.

---

**Last Updated**: February 2026

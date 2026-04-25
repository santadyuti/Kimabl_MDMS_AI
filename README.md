# MDMS Production Repo

Run steps:
1. docker-compose up
2. Run backend (Spring Boot)
3. Run producer (Python)
4. Open frontend

Pipeline:
Simulator → Kafka → VEE → Postgres → API → UI

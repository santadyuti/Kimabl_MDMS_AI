
from kafka import KafkaProducer
import json, time, random

producer = KafkaProducer(
    bootstrap_servers='localhost:9092',
    value_serializer=lambda v: json.dumps(v).encode('utf-8')
)

while True:
    data = {
        "meterId": f"MTR{random.randint(1,10)}",
        "value": random.uniform(0,10),
        "timestamp": int(time.time())
    }
    producer.send("mdms.interval.raw", data)
    print("Sent:", data)
    time.sleep(1)

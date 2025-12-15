# Smart Travel Platform - Microservices Demo

Services:
- user-service (8081)
- flight-service (8082)
- hotel-service (8084)
- booking-service (8083)  <-- orchestrator
- payment-service (8085)
- notification-service (8086)

How it works:
1. POST /bookings on Booking Service with JSON:
   {
   "userId":1,
   "flightId":200,
   "hotelId":55,
   "travelDate":"2025-01-10"
   }

   POST /bookings on User Service Service with JSON:
   {
   "name": "John Test",
   "email": "john@test.com"
   }

   POST /bookings on Flight Service with JSON:
   {
   "flightName": "AirAsia 200",
   "price": 45000,
   "available": true
   }

   POST /bookings on Hotel Service with JSON:
   {
   "userId": 1,
   "flightId": 200,
   "hotelId": 55,
   "travelDate": "2025-01-10"
   }

   POST /bookings on Hotel Service with JSON:
   {
   "name": "Ocean Palace",
   "available": true,
   "price": 18000
   }

2. Booking Service:
    - validates user via WebClient (User Service)
    - checks flight via Feign Client (Flight Service)
    - checks hotel via Feign Client (Hotel Service)
    - saves booking as PENDING
    - posts to Payment Service via WebClient
    - Payment Service posts back to booking (or returns success)
    - Booking Service calls Notification Service via WebClient
    - updates booking to CONFIRMED

Architecture diagram (ASCII)
[Client] --> [Booking Service (8084)]
Booking Service --> WebClient --> User Service (8081)
Booking Service --> Feign Client --> Flight Service (8082)
Booking Service --> Feign Client --> Hotel Service (8083)
Booking Service --> WebClient --> Payment Service (8085)
Payment Service --> WebClient --> Booking Service (confirmation)
Booking Service --> WebClient --> Notification Service (8086)

Run steps:
1. Build each service (mvn clean package).
2. Run each: e.g. java -jar user-service/target/user-service.jar
3. Use Postman import `SmartTravel.postman_collection.json`
4. Create sample user/flight/hotel entries then call POST /bookings

Notes:
- All services are intentionally simple for learning.
- Replace blocking `.block()` flows with reactive pipelines for production.
- Add security, real DB, idempotency, retries, circuit breakers, and logging as needed.


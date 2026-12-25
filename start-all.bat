@echo off
echo Starting all nucleusBackend microservices...

start "Auth Service" cmd /c "cd /d authenticationService && mvnw spring-boot:run"
start "Billing Service" cmd /c "cd /d billingservice && mvnw spring-boot:run"
start "Gateway Service" cmd /c "cd /d gateway && mvnw spring-boot:run"
start "Playground Service" cmd /c "cd /d playgroundservice && mvnw spring-boot:run"
start "Problem Service" cmd /c "cd /d problemservice && mvnw spring-boot:run"
start "Project Service" cmd /c "cd /d projectservice && mvnw spring-boot:run"
start "Template Service" cmd /c "cd /d templateservice && mvnw spring-boot:run"

echo All services are starting in separate windows.
pause
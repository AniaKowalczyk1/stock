# Stock Market Service

mvn clean package
docker build -t stock-app .
docker run -p 8080:8080 stock-app
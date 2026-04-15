**Descripción**

La solución implementa los recursos de sign-up, sign-in y find-transactions.
Los dos primeros estan abiertos pero el tercero requiere enviar el header de
Authorization con el Bearer token obtenido en sign-in

**Tecnología**

Java 21, Maven 3.9.11, Spring Boot 3.5.13 y SQLite

**Uso**

1. Se debe tener maven configurado y ejecutar el comando mvn package
2. Configurar la variable de ambiente JWT_SECRET con el la cadena secreta
que firma los tokens
3. Ejecutar el jar generado en restaurant-finder-bootstrap/target/restaurant-finder-bootstrap-1.0-SNAPSHOT.jar
4. Los siguientes son los curl de las peticiones que soporta el servicio

a) Sign-up

curl --request POST \
--url http://localhost:3000/api/auth/signup \
--header 'content-type: application/json' \
--data '{
"username": "user12345",
"password": "1234567890"
}'

b) Sign-in

curl --request POST \
--url http://localhost:3000/api/auth/signin \
--header 'content-type: application/json' \
--data '{
"username": "user12345",
"password": "1234567890"
}'

c) Find transactions

curl --request GET \
--url http://localhost:3000/api/transaction/user12345 \
--header 'authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiIxIiwidXNlcm5hbWUiOiJ1c2VyMTIzNCIsImlhdCI6MTc3NjIxMzc3MSwiZXhwIjoxNzc2MjE0MDcxfQ.5smKeGLzPqxTV6rStwfKYZlL5HgotYxiYWM1TiUVzuw'


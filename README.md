# SMS JSON Eservice - Spring Boot (Java 17)

This is a Spring Boot mock implementation for the SMS JSON API:
POST /psms/servlet/psms.JsonEservice

Key points:
- Uses Java 17 and Spring Boot
- Keeps the JSON field names as in your spec (including @-prefixes) via Jackson @JsonProperty
- Validates required fields; returns errors in an ERROR object when validation fails
- Parses SEND_ON if provided; supports ISO datetime or "yyyy-MM-dd HH:mm:ss"
- Returns MESSAGEACK -> GUID object with SUBMITDATE (UTC formatted "YYYY-MM-DD HH:MM:SS"), GUID, and ID (numeric if possible)
- Simple credential presence check (not a real auth system)

Build & run
- Build:
  mvn -U -DskipTests=false package

- Run:
  mvn spring-boot:run
  or run the built jar:
  java -jar target/sms-api-0.0.1-SNAPSHOT.jar

Example Request (example_request.json in repo):
{
  "@VER": "1.2",
  "USER": {
    "@USERNAME": "testsms",
    "@PASSWORD": "NotifyHub@11"
  },
  "SMS": [
    {
      "@UDH": "0",
      "@CODING": "1",
      "@TEXT": "mobile number is not registered for this facility. Please visit to your home branch to avail this facility. TJSB Bank",
      "@ID": "1",
      "SEND_ON": "2022-12-30 13:19:42",
      "ADDRESS": [
        {
          "@FROM": "TJSBSB",
          "@TO": "7410540546",
          "@SEQ": "1",
          "@TAG": "123~00987653345",
          "@CUSTOM1": "ABC",
          "@CUSTOM2": "XYZ"
        }
      ]
    }
  ]
}

Sample curl:
curl -X POST "http://localhost:8080/psms/servlet/psms.JsonEservice" \
  -H "Content-Type: application/json" \
  -d @example_request.json

Sample Response:
{
  "MESSAGEACK": {
    "GUID": {
      "SUBMITDATE": "2022-12-30 13:19:42",
      "GUID": "kmcud194252411b400001sfpxpng6TESTSMS",
      "ID": 1
    }
  }
}
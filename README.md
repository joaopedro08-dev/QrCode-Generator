# QR Code Generator API

A REST API built with **Spring Boot** for generating and managing QR Codes.

## 🚀 Tech Stack

- Java 21
- Spring Boot 4.1.0
- Spring Data JPA
- H2 Database (in-memory)
- ZXing 3.5.3
- Lombok
- JUnit 5 + Mockito
- Docker

## 📋 Endpoints

### Generate QR Code
`POST /qrcode/generate`

**Request:**
```json
{
  "content": "https://mywebsite.com",
  "width": 300,
  "height": 300,
  "margin": 1,
  "errorCorrection": "M"
}
```

**Response:**
```json
{
  "base64Image": "iVBORw0KGgo...",
  "width": 300,
  "height": 300,
  "margin": 1,
  "errorCorrection": "M",
  "generatedAt": "2026-06-26T16:48:46"
}
```

### History
`GET /qrcode/history`

`GET /qrcode/history?content=portfolio`

**Response:**
```json
[
  {
    "id": 1,
    "content": "https://mywebsite.com",
    "width": 300,
    "height": 300,
    "margin": 1,
    "errorCorrection": "M",
    "createdAt": "2026-06-26T16:48:46"
  }
]
```

## ⚙️ Parameters

| Parameter | Default | Description |
|---|---|---|
| `width` | 300 | Width in pixels |
| `height` | 300 | Height in pixels |
| `margin` | 1 | White border around the QR Code |
| `errorCorrection` | M | Error correction level: `L`, `M`, `Q`, `H` |

## ▶️ Running locally

```bash
git clone https://github.com/joaopedro08-dev/qrcode-generator
cd qrcode-generator
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`

The H2 console will be available at `http://localhost:8080/h2-console`

## 🐳 Running with Docker

```bash
docker build -t qrcode-generator .
docker run -p 8080:8080 qrcode-generator
```

## 🧪 Tests

```bash
./mvnw test
```

## 📁 Project Structure
```
src/
├── config/
│   └── GlobalHandlerException.java
├── controller/
│   └── QrCodeController.java
├── dto/
│   ├── ErrorResponse.java
│   ├── QrCodeHistoryResponse.java
│   ├── QrCodeRequest.java
│   └── QrCodeResponse.java
├── entity/
│   └── QrCode.java
├── exception/
│   └── BadRequestException.java
├── repository/
│   └── QrCodeRepository.java
└── service/
    └── QrCodeService.java
```
## 📄 License

This project is licensed under the MIT License.
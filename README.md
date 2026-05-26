# BFHL Spring Boot REST API & Frontend Visualizer

A professional, high-performance REST API built in **Java (Spring Boot)** to parse, classify, and analyze array datasets. Includes a sleek, dark-themed responsive frontend visualizer optimized for **Netlify** deployment.

---

## 🌟 Features Implemented
1. **Dynamic Classification:**
   - **Even Numbers:** Extracted from the input array.
   - **Odd Numbers:** Extracted from the input array.
   - **Alphabets:** Extracted and converted to **UPPERCASE**.
   - **Special Characters:** Extracted dynamically (anything that isn't a number or letter).
2. **Calculations & String Transforms:**
   - **Sum of Numbers:** Arithmetic sum of all integers present in the input.
   - **Reversed Alternating Caps:** Concatenates all alphabetical characters in the reverse order of their appearance and formats them in alternating caps (e.g. `["A", "p", "Q"]` -> `"QpA"`).
3. **Hardcoded User Metadata:**
   - **User ID:** `abhay_dugaya_01052004` (formatted as `full_name_ddmmyyyy` in lowercase).
   - **Email:** `abhaydugaya230499@acropolis.in`
   - **Roll Number:** `0827CI231003`
4. **DTO Architecture & Service-Layer Interface:**
   - Decoupled Request/Response DTO design using Jackson's `@JsonProperty` mappings.
   - Service layer interface and implementation pattern.
5. **Robust Error Handling:** 
   - Graceful try-catch validation block returning a clean standard fallback object and a `400 Bad Request` status on malformed requests.
6. **CORS Configured:**
   - Exposes access headers (`@CrossOrigin(origins = "*")`) allowing frontends hosted on different domains (like Netlify) to call the API without restriction.

---

## 📂 Project Structure
```text
c:\Users\dugay\Downloads\bajaj\
├── pom.xml                                    # Maven Dependencies
├── Dockerfile                                 # Multi-stage Containerization Build
├── bfhl-postman-collection.json               # Importable Postman Test Suite
├── public/
│   └── index.html                             # Sleek Dark-Glassmorphism Frontend UI
├── src/
│   ├── main/
│   │   ├── java/com/bajaj/bfhl/
│   │   │   ├── BfhlApplication.java           # Spring Boot Launcher
│   │   │   ├── controller/
│   │   │   │   └── BfhlController.java        # REST Controller (POST/GET /bfhl)
│   │   │   ├── dto/
│   │   │   │   ├── BfhlRequestDto.java        # Input DTO mapped from {"data": [...]}
│   │   │   │   └── BfhlResponseDto.java       # Output JSON DTO
│   │   │   └── service/
│   │   │       ├── BfhlService.java           # Business Contract Interface
│   │   │       └── BfhlServiceImpl.java       # Business Logic Implementation
│   │   └── resources/
│   │       └── application.properties         # Dynamic Port Configuration
│   └── test/
│       └── java/com/bajaj/bfhl/
│           └── BfhlControllerTest.java        # MockMvc Integration Test Cases
```

---

## 🚀 Running the Project Locally

### Option A: Standard Maven & Java (Requires Java 17+ and Maven)
1. Open a terminal in the project directory:
   ```bash
   cd c:\Users\dugay\Downloads\bajaj
   ```
2. Build the project and run tests:
   ```bash
   mvn clean test
   ```
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
4. The backend API is active at: `http://localhost:8080/bfhl`

---

### Option B: Docker Containerization (Highly Recommended)
No need to have Maven or Java installed on your machine!
1. Open a terminal:
   ```bash
   cd c:\Users\dugay\Downloads\bajaj
   ```
2. Build the Docker image:
   ```bash
   docker build -t bfhl-api .
   ```
3. Run the container:
   ```bash
   docker run -p 8080:8080 bfhl-api
   ```
4. Test the active server at: `http://localhost:8080/bfhl`

---

## 🧪 Testing with Postman
1. Open Postman.
2. Click **Import** in the upper left corner.
3. Select and upload [bfhl-postman-collection.json](file:///c:/Users/dugay/Downloads/bajaj/bfhl-postman-collection.json).
4. Run the requests!
   - **POST `/bfhl`** takes JSON:
     ```json
     {
       "data": ["A", "1", "334", "4", "p", "Q", "$"]
     }
     ```
   - **GET `/bfhl`** returns:
     ```json
     {
       "operation_code": 1
     }
     ```

---

## 🌐 Deploying to the Cloud

### 1. Backend REST API on Render / Railway
Since Spring Boot requires a persistent runtime, you can host it easily:
- **Render Deployment:**
  1. Push the code to a GitHub repository.
  2. Log into [Render](https://render.com/) and click **New** -> **Web Service**.
  3. Connect your GitHub repository.
  4. Under **Runtime**, select **Docker** (Render will automatically detect our multi-stage `Dockerfile` and compile the app inside their cloud builder).
  5. Click **Deploy Web Service**.
- **Railway Deployment:**
  1. Push your code to GitHub.
  2. Open [Railway](https://railway.app/) and create a new project.
  3. Select **Deploy from GitHub repo** and connect your repository.
  4. Railway will automatically find the `Dockerfile` and deploy the service.

---

### 2. Frontend Visualizer on Netlify
Since the frontend client [public/index.html](file:///c:/Users/dugay/Downloads/bajaj/public/index.html) is a static HTML page, you can host it on **Netlify** completely free in under 10 seconds:
1. Log into [Netlify](https://www.netlify.com/).
2. Navigate to your Netlify dashboard.
3. Go to the **Deploys** or drag-and-drop section.
4. Drag and drop the **`public`** folder (`c:\Users\dugay\Downloads\bajaj\public`) directly into the Netlify drag-and-drop dashboard.
5. Netlify will deploy it instantly and give you a beautiful, live URL!
6. Open your Netlify site, enter your deployed Render/Railway backend URL in the **Target API Endpoint** field, and test it live in production!

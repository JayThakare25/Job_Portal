# DevOps Job Portal Project

This project is a comprehensive Job Portal application consisting of a React frontend, Node.js backend, and automated Selenium tests.

## Project Structure

- `frontend/`: React application.
- `backend/`: Node.js/Express server with MongoDB.
- `selenium-tests/`: Java/JUnit/Maven Selenium tests.
- `Jenkinsfile`: CI pipeline configuration.

## CI/CD Pipeline (Jenkins)

We have integrated a basic CI pipeline using Jenkins to automate the build and testing process.

### Jenkins Setup Instructions

1.  **Plugins**: Ensure you have the following Jenkins plugins installed:
    - **NodeJS Plugin**
    - **Maven Integration Plugin**
    - **GitHub Plugin**
2.  **Tools Configuration**:
    - Go to `Manage Jenkins` > `Global Tool Configuration`.
    - Add a **NodeJS** installation named `node`.
    - Add a **Maven** installation named `maven`.
3.  **Create Pipeline**:
    - Select `New Item` and choose `Pipeline`.
    - In the **Pipeline** section, set **Definition** to `Pipeline script from SCM`.
    - Set **SCM** to `Git` and provide the Repository URL: `https://github.com/JayThakare25/Job_Portal.git`.
    - Ensure the branch is set to `project4`.
    - Click **Save** and then **Build Now**.

### Pipeline Stages
- **Checkout**: Pulls the latest code from the `project4` branch.
- **Install Dependencies**: Installs `node_modules` for both frontend and backend in parallel.
- **Run Automated Tests**: Executes the Selenium tests using Maven.

## Manual Setup

See the individual README files in `frontend/`, `backend/`, and `selenium-tests/` for detailed manual setup instructions.

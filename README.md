# Project Title : Course-Demo

This is a Spring Boot + Elasticsearch application that allows users to search and filter course offerings efficiently.

#### Provides a REST API to perform:

- Full-text search on course title and description
- Filtering by age range, category, type, price range, and session date
- Sorting by upcoming session date or price
- Pagination support.

#### Prerequisites

Before running this project, ensure the following tools are installed on your system:

- Java 17 or higher
- Apache Maven
- Docker Desktop (required to run Elasticsearch locally)

#### Primary work

- First, clone the repository to your local machine:

#### Elasticsearch Setup Instructions

Elasticsearch is configured using docker-compose.yml file in the project root.

-  Step 1 : Open a terminal inside the project root directory (where docker-compose.yml is located).
-  Step 2: Start Elasticsearch by running following command in the terminal<br>

             docker-compose up -d
            
 - If your system uses the newer Docker CLI, you may use: docker compose up -d
-  This will start a single-node Elasticsearch instance in detached mode.

##### Verify Elasticsearch is Running

- Once started, open your browser and navigate to: http://localhost:9200
- If Elasticsearch is running successfully, you will see a JSON response similar to:

       {
           "name": "node-1",
           "cluster_name": "docker-cluster",
           "cluster_uuid": "...",
           "version": {
              "number": "8.x.x"
          },
          "tagline": "You Know, for Search"
      }
- If this JSON appears, Elasticsearch has been launched successfully.


##### Build and Start the Application

- Step 1 : Open a terminal inside the project root directory
- Step 2 : Run the following command 
- 
           mvn clean install

- This command will:
   - Download all required project dependencies
   - Compile the project
   - Package the application
   - Start the Spring Boot application

##### Automatic Data Indexing

On application startup:

  - The file sample-courses.json (located in src/main/resources/) is read by the application
  - All course documents are bulk-indexed into the courses index in Elasticsearch
  - No manual indexing step is required.

   #### Verify Data Indexing
To confirm that the data has been indexed successfully, open your browser navigate to
http://localhost:9200/courses/_count

- You should see a JSON response similar to:
        {
          "count": 50,
          "_shards": { ... }
        }
- If the count value is greater than 0, the sample data has been successfully indexed into Elasticsearch


#### API Testing Instructions
This section demonstrates how to test the /api/search endpoint using a web browser.

- Test Case 1: Filter by Category and Type
- Objective
  - Retrieve courses where:
  - category = Science
  - type = COURSE
    All filters are applied using AND logic, meaning a course must satisfy both conditions.

  - Step 1: Open Your Browser
    - Ensure the Spring Boot application is running on:
    - Enter the Following URL : http://localhost:8080/api/search?category=Science&type=COURSE
    
  - Review the Response
  - You should receive a JSON response similar to:


        {
          "total": 3,
          "courses": [
          {
             "id": "3",
              "title": "Chemical Reactions Lab",
              "category": "Science",
             "price": 45.5,
             "nextSessionDate": "2025-06-15T14:30:00Z"
          },
          {
             "id": "6",
            "title": "Solar System Exploration",
            "category": "Science",
             "price": 85.0,
            "nextSessionDate": "2025-06-25T16:00:00Z"
         }
        ]
       }
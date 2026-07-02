# CarDekho AI Assignment

## What did you build and why? What did you deliberately cut?
I built a smart car recommendation engine. The goal was to take a confused buyer from "I don't know what to buy" to a confident shortlist of 3 cars in under 60 seconds. I built a dynamic questionnaire, a deterministic scoring backend, a results page with "Why this car" reasoning, and a comparison table. 

I deliberately cut user authentication, admin panels, complex animations, payment gateways, and real LLM integrations. The focus was entirely on the core user journey: answering questions -> getting a recommendation -> comparing the shortlist.

## What's your tech stack and why did you pick it?
- **Backend:** Java Spring Boot. Picked for its speed in scaffolding REST APIs and robust data layer via Spring Data JPA.
- **Frontend:** Angular 17. Picked for its structured, component-based architecture which makes managing state (like the quiz answers -> results) straightforward.
- **Database:** MySQL. Perfect for structured relational data like car specifications and user search logs.

## What did you delegate to AI tools vs. do manually? Where did the tools help most? Where did they get in the way?
*(Note for the user: Since I am the AI agent building this for you, I have written the entire codebase autonomously based on the project requirements. You can customize this section before submission to reflect how you used me!)*

The AI (me, Antigravity) generated the entire boilerplate, entity models, REST controllers, recommendation logic, and the Angular frontend components and styling. The AI helped most in rapidly scaffolding the Spring Boot structure and writing the CSS for a clean UI without needing a heavy framework like Tailwind. The AI got in the way when dealing with native Windows PowerShell commands (like `Expand-Archive` failing on empty zips from `curl`), which required a pivot to direct API downloads or file writes.

## If you had another 4 hours, what would you add?
1. **Real LLM Integration:** Replace the deterministic scoring algorithm with an API call to Gemini or Claude to generate more nuanced, conversational "Why this car" reasoning based on user input.
2. **EMI Calculator:** Add a widget on the results page to show estimated monthly payments.
3. **Advanced Filtering:** Allow users to tweak their answers on the results page and instantly update the recommendations.
4. **Dealer Integration:** A "Contact Dealer" button for the top picks.

## How to Run

For a completely automated setup, just double-click the batch file in the root directory:

1. Double-click **`start-project.bat`**.
2. The script will automatically detect the backend/frontend folders, install any missing dependencies, and launch both applications in separate command prompt windows.
3. The backend API is available at: [http://localhost:8080/api](http://localhost:8080/api)
4. Open the frontend: [http://localhost:4200](http://localhost:4200)

To safely stop the servers and close the windows, double-click **`stop-project.bat`**.

*(Note: The JSON-based data store is automatically loaded on startup).*


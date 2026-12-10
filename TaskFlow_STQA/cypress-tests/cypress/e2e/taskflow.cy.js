describe("TaskFlow - Cypress Automation", () => {
  it("should create a new task successfully", () => {
    // STEP 1: Open TaskFlow
    cy.viewport(1280, 900);
    cy.visit("/");

    // STEP 2: Login only if the login page appears
    cy.get("body").then(($body) => {
      if ($body.find('input[type="email"]').length > 0) {
        cy.env(["email", "password"]).then(({ email, password }) => {
          cy.get('input[type="email"]').should("be.visible").type(email);

          cy.get('input[type="password"]')
            .should("be.visible")
            .type(password, { log: false });
        });

        cy.contains("button", "Sign In").click();
      }
    });

    // STEP 3: Verify dashboard
    cy.contains("My Tasks", { timeout: 30000 }).should("be.visible");

    // STEP 4: Navigate to Create Task
    cy.contains("Create Task").click();
3
    // STEP 5: Enter task details
    const taskTitle = "Cypress Test Task " + Date.now();

    cy.get("#task-title").should("be.visible").type(taskTitle);

    cy.get("textarea").first().type("Task created using Cypress automation.");

    cy.get("#task-due-date").type("2026-12-15");

    // STEP 6: Submit task
    cy.contains("button", "Create Task").click();

    // STEP 7: Verify task creation
    cy.contains(taskTitle, { timeout: 20000 }).should("be.visible");

    cy.log("CYPRESS TEST PASSED: New task created successfully!");
  });
});

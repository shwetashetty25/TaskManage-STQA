const { defineConfig } = require("cypress");

module.exports = defineConfig({
  e2e: {
    baseUrl: "https://taskflow-68482.web.app",
    specPattern: "cypress/e2e/**/*.cy.js",
    supportFile: false,
    video: true,
    screenshotOnRunFailure: true,
  },
});

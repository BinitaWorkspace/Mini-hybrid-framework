 # Mini Hybrid Automation Framework
 This repo shows a minimal hybrid test automation framework using Playwright 
(TypeScript) and Java + Selenium (Maven). It demonstrates unified config, POM, 
Allure reporting, and Azure CI pipeline samples.
 ## Quick start
 8
### Playwright
 1. `cd playwright`
 2. `npm install`
 3. `npx playwright install`
 4. create `environments/qa.json` with:
 ```json
 { "baseUrl": "https://opensource-demo.orangehrmlive.com", "username": "user", "password": "pass" }
 ```
 5. Run tests: 
npm test 
 6. Generate Allure report (if allure CLI available): 
npm run test:report

### Selenium(Java)
1. cd selenium-java
2. mvn -q -DskipTests=false test --projects . (or simply mvn test)
3. You can pass system properties: mvn test -DbaseUrl=https://opensource-demo.orangehrmlive.com-Dusername=user -Dpassword=pass
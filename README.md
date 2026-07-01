# DevOps UI Testing Assignment — Selenium WebDriver Automation

Automated UI tests for **https://the-internet.herokuapp.com** covering:
- Page navigation (homepage → sub-pages via links)
- Form input (login form)
- Button clicks (login button, add/remove element buttons)
- Links (Checkboxes, Dropdown navigation)
- Additional interactive elements (checkboxes, dropdown/select)

Test files: `src/test/java/tests/`
- `LoginFormTest.java` — form input + button click + validation (valid & invalid login)
- `NavigationAndLinksTest.java` — page navigation + link clicks
- `InteractiveElementsTest.java` — checkboxes, dropdown, dynamic add/remove buttons
- `BaseTest.java` — shared setup/teardown + screenshot utility

---

## 1. One-time setup (do this first)

You need 3 things installed: **Java (JDK 17+)**, **Maven**, and **Google Chrome**. You do NOT need to manually download ChromeDriver — `WebDriverManager` in the code does that automatically.

### Windows
1. Install Java: https://adoptium.net/temurin/releases/ (pick JDK 17, Windows installer)
2. Install Maven: https://maven.apache.org/download.cgi → download the zip, extract, add its `bin` folder to your PATH ([guide](https://maven.apache.org/install.html))
3. Install/confirm Chrome is installed.
4. Verify in a new terminal:
   ```
   java -version
   mvn -version
   ```

### Mac
```bash
brew install openjdk@17 maven
```

### Linux (Debian/Ubuntu)
```bash
sudo apt update
sudo apt install -y openjdk-17-jdk maven google-chrome-stable
```

---

## 2. Run the tests

From the project root folder (where `pom.xml` is):

```bash
mvn test
```

This will:
- Download all dependencies automatically
- Launch a real Chrome browser (you'll see it open and interact with the site)
- Run all test scenarios
- Save numbered screenshots into a `screenshots/` folder as proof of execution
- Print a pass/fail summary in the terminal

If a browser window popping up is inconvenient, open `BaseTest.java` and uncomment this line to run headless:
```java
// options.addArguments("--headless=new");
```

---

## 3. Generate the single PDF of screenshots (submission requirement #2)

After `mvn test` completes, you'll have 12 screenshots in `screenshots/`. Combine them into one PDF with descriptions using the included script:

```bash
pip install pillow
python scripts/create_screenshot_report.py
```

This creates **`TestExecutionProof.pdf`** in the project root — each page has a caption describing the test scenario, above the screenshot.

*(No Python? Alternative: open each PNG and use "Print to PDF" / combine via Word or any free online "images to PDF" tool — just make sure the final PDF has a short description per screenshot.)*

---

## 4. Push to GitHub (submission requirement #1)

```bash
cd selenium-ui-testing
git init
git add .
git commit -m "Selenium WebDriver UI test automation assignment"
```

Create a **new empty repository** on GitHub (github.com → New repository → don't initialize with README), then:

```bash
git remote add origin https://github.com/<your-username>/<your-repo-name>.git
git branch -M main
git push -u origin main
```

Also add `TestExecutionProof.pdf` to the repo (it's not excluded by `.gitignore`):
```bash
git add TestExecutionProof.pdf
git commit -m "Add test execution proof PDF"
git push
```

---

## 5. Submit

In the Google Form:
- **GitHub repository link** → paste your repo URL
- **Screenshots PDF** → confirm it's uploaded inside the same repo (as required)

Done ✅

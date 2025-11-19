# 27523

This repository contains multiple Java example apps organized under package `_27523`.

Runnable apps (each has a `main`):

- `_27523.q1.StockManagementApp`
- `_27523.q2.FlightBookingApp`
- `_27523.q3.TaxAdministrationApp`
- `_27523.q4.ProcurementApp`
- `_27523.q5.AttendanceApp`
- `_27523.q6.PayrollApp`

Quick build & run (Windows PowerShell):

1. Ensure JDK is installed and `javac` / `java` are on `PATH`.
2. From repository root (`src\_27523`) run the build script:

```powershell
# compile all sources and run the selected main (default: StockManagementApp)
.
\build-and-run.ps1 -Main "_27523.q1.StockManagementApp"
```

Notes:
- The apps are interactive and will prompt for input.
- If you want to push this project to GitHub from this folder, see the next section.

Push to GitHub (recommended: use `gh` CLI):

```powershell
# create and push a public repo named '27523' using gh (you must be authenticated)
gh repo create YOUR_GITHUB_USERNAME/27523 --public --source . --remote origin --push
```

If you don't have `gh`, create the repo on GitHub website and then:

```powershell
git init
git add .
git commit -m "Initial commit: add project sources"
git remote add origin https://github.com/YOUR_GITHUB_USERNAME/27523.git
git branch -M main
git push -u origin main
```

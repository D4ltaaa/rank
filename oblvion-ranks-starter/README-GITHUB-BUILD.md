# Build OBLVION Ranks on GitHub (no local Java or Gradle)

1. Create a GitHub repository (choose **Add file → Upload files** or upload this project folder).
2. Upload all project files and folders, including `.github/workflows/build.yml`, then commit to the `main` branch.
3. Open the repository's **Actions** tab. Select **Build OBLVION Ranks**. If it did not start on push, click **Run workflow**.
4. Wait for the workflow to finish. Open the successful run and download **oblvion-ranks-jars** under **Artifacts**.
5. The downloaded artifact contains the JAR(s) from `build/libs`. Upload the correct mod JAR to the server's `mods` folder and restart.

This workflow compiles remotely on GitHub Actions using Java 25 and Gradle, so Java and Gradle are not required on your PC. The source code still needs testing and may fail compilation; this workflow only automates the build, it does not certify the mod as functional.

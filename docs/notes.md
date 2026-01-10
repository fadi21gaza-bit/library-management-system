# Technical Notes

## Biggest Docker Challenge
The main challenge was ensuring the application runs correctly inside Docker with all dependencies. 
I solved it by creating a proper Dockerfile, using .dockerignore to avoid unnecessary files, 
and correctly setting the working directory and CMD to run the Jar.

## Key Git/GitHub Lesson
I learned the importance of meaningful commit messages and a clean repository structure. 
Using feature commits like "feat", "docker", "docs" helps track progress and maintain professionalism.


```markdown
## Deployment Notes

During deployment, the main challenge was understanding that the project is a console-based application and does not expose a web interface.

Initially, the container showed a BackOff status because no web port was available.
This was resolved by verifying the container logs, which confirmed that the application was running correctly and waiting for user input.

The deployment was successfully completed by running the Docker container on a VPS and validating execution through logs instead of a browser.
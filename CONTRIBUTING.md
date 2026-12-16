# Contributing to Glassora

Thank you for your interest in contributing to Glassora!

## Development Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/eslarioo/glassora.git
   cd glassora
   ```
2. Build the project and run verification tests:
   ```bash
   ./gradlew assembleDebug test
   ```

## Pull Request Guidelines

- Ensure all existing unit tests pass before submitting a PR.
- Add unit tests for any new features or bug fixes.
- Follow Kotlin official code style and Jetpack Compose best practices.
- Avoid memory allocations inside `drawBehind` or `graphicsLayer`.
- Public APIs must include KDoc documentation.

## Code of Conduct

Be welcoming, constructive, and respectful to all contributors.

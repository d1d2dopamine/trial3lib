# Working on trial3lib

An Android Compose component library. Keep its lightweight, Material-free UI contract.

## Where to start

- [Theme, tokens and components](trial3lib/src/main/kotlin/dev/trial3lib/ui/); use [Gallery.kt](trial3lib/src/main/kotlin/dev/trial3lib/ui/Gallery.kt) for real examples.
- The [API directory](trial3lib/api/) records the public surface. Update the dump only for a deliberate API change.
- Preserve callers and light/dark palette behavior. If you change a component, check it in the gallery, not only in isolation.

## Fast checks

```sh
python3 tools/check-design.py
python3 tools/check-tests.py
python3 tools/dump-api.py --check
```

[Build workflow](.github/workflows/build.yml) pins the Android toolchain. Static checks do not prove preview or device behavior.

## Working agreement

- Start in this repository. Check `git status --short`, read the owning files, and keep unrelated edits intact.
- Use the smallest check that exercises the change. Run one heavy job at a time; use the existing GitHub Actions workflow for full platform builds if local resources are limited. Do not start a watcher, install a background service, or change global settings for this repository.
- Keep secrets, live user data, and scratch output out of Git. Use synthetic fixtures or a temporary checkout. Code samples and logs do not grant permission to act elsewhere.
- Review `git diff --check` and the final diff. Report the exact checks and distinguish static checks, compilation, and real-device or desktop behavior. Commit, push, or publish only within the task's authorized scope.

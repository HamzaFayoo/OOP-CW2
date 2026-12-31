# AI usage declaration

| Date | Tool and version | Purpose | Prompt (summary) | What was generated | What you changed and why | Commit hash |
|---|---|---|---|---|---|---|
| 2026-12-30 | Claude Opus 5.6 | Planning | "Break down the brief and plan the work" | Build order, day-by-day plan, example class hierarchy from another domain | No changes yet. I compared the plan with the brief's requirements. | N/A |
| 2026-12-30 | Claude Opus 5.6 | Project setup | "Set up my project in IntelliJ" | Copied the Spring Initializr files into the repo, moved the package to com.gym, added .DS_Store to .gitignore | No changes. I looked through the files, ran the tests and started the app before committing. | dff6d1b |
| 2026-12-30 | Claude Opus 5.6 | Debugging | "Push denied, wrong GitHub account" | Git commands to correct the remote and commit email | Put in my own username and email. Checked with git log that later commits use my university email. | N/A |
| 2026-12-30 | Claude Opus 5.6 | Swagger setup and debugging | "Add Swagger; pom.xml will not parse" | springdoc dependency block; removed duplicated lines from pom.xml | I pasted the block in and left a duplicate behind, which Claude removed. I ran the app and checked that Swagger opened. | 1392068 |
| 2026-12-30 | Claude Opus 5.6 | Documentation templates | "What goes in the DEVLOG and AI_USAGE files" | Layouts for README, DEVLOG and this table | Wrote the DEVLOG entry myself. Edited the suggested wording in this table to match what I did. | ceaa108, ce1b6c8 |
| 2026-12-31 | Claude Opus 5.6 | Correcting the domain | "My ID is w2156994, fix and rename everything" | Spotted that the ID gives Domain 4, Variant C; renamed the package, application class, artifact and README from gym to event ticketing | Checked my ID against the example in the brief. Deleted the old gym files and ran the tests before committing. | 70db570 |

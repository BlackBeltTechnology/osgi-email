## Tasks for osgi-email

Part of feature: **karaf45-jakarta-runtime**

# osgi-email (rank 2)

Change `karaf45-jakarta-runtime`. Build and test on JDK 21.

The script alone is not enough here. Keep the other `javax` packages.

- [x] Run `python openspec/changes/karaf45-jakarta-runtime/convert-jakarta.py <module>` from the superproject, in a commit of its own (design D2, D3) — run; not committed, the orchestrator commits. It changed only `pom.xml` and `AGENTS.md` (Karaf version): the module uses none of the converted APIs
- [x] `spring-legacy` does not exist for Karaf 4.5: take version 4.4.8 without its `<repository>` lines, the same way as `judo-platform` — the build creates the copy with `maven-antrun-plugin`. Also needed: `javax.servlet-api` 3.1.0 in `feature.xml`, because Handlebars imports `javax.servlet`
- [x] Existing Pax Exam test passes on Karaf 4.5.1 (test-plan #TP-6)
- [x] Set `<revision>` in `pom.xml` from 1.0.1 to 2.0.0, keep a `-SNAPSHOT` suffix if there is one (design D5)
- [x] The module build passes, with the command from the agent prompt


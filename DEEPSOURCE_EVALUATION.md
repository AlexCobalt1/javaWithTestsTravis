# DeepSource evaluation fixture

This repository intentionally contains insecure dependencies and defective code
for evaluating DeepSource. It is not a production sample. Do not deploy it or
copy its dependency versions into another project.

## What the fixture exercises

| Area | Fixture | Expected DeepSource signal |
| --- | --- | --- |
| Bug risk | Bad null short-circuit, possible null dereference, string identity, NaN comparison, endless loop | Java bug-risk findings, including `JAVA-E1003`, `JAVA-E1084`, and `JAVA-E1046` |
| Security | MD5 password hash, DES, dynamic SQL, socket-to-`Runtime.exec`, untrusted file path | Java security/audit findings, including `JAVA-S1006`, `JAVA-S1012`, `JAVA-A1042`, and `JAVA-A1057` |
| Performance | Explicit `System.gc`, string concatenation in a loop, prepared statement in a loop | Performance findings, including `JAVA-S0065` and `JAVA-P1003` |
| Anti-pattern | Empty control flow, complexity greater than 15, dead assignment | Anti-pattern findings, including `JAVA-W1047` and `JAVA-R1000` |
| Secrets | Clearly fake high-entropy `testPassword` literal | A Secrets analyzer finding such as `SCT-A000`; it is not a valid credential |
| SCA | Log4j Core 2.14.1 and Commons Text 1.9 in `pom.xml` | Vulnerable direct dependencies and their CVEs after the Maven target is activated |
| Coverage | The fixture class has no tests and is never executed | Low line/branch/condition coverage and uncovered-line issues after JaCoCo upload |
| Documentation | Public fixture methods deliberately have no Javadoc | Lower Java documentation coverage |

Static-analysis heuristics evolve, so the exact count and rule IDs can change.
The patterns above are kept in one class so DeepSource findings can be filtered
to `DeepSourceIssueFixture.java` and removed cleanly after the evaluation.

## Repository settings

1. Under **Settings > Code Review**, keep the Java analyzer enabled and set its
   runtime to Java 8. Keep Secrets Detection enabled.
2. Enable the Test Coverage analyzer under **Settings > Code Review**.
3. Under **Dependencies**, choose **Discover and sync all targets**. If Maven is
   not discovered, add a target manually with package manager **Maven** and
   manifest path `pom.xml`. Activate that target. SCA stays inactive when no
   targets are active, and SCA is not offered on Individual/Open Source plans.
4. On pull requests, GitHub Actions runs `mvn verify`, creates
   `target/site/jacoco-both/jacoco.xml`, and uploads it with the DeepSource CLI.
   It uses GitHub OIDC, so no `DEEPSOURCE_DSN` repository secret is needed.
   The existing Travis job can also upload coverage when `DEEPSOURCE_DSN` is set.
5. Push the change to a branch and open a pull request to exercise PR findings.
   Merge/push it to the default branch as well if you want default-branch
   coverage trends; DeepSource does not build those trends from PR-only uploads
   unless report inference is enabled.

## Local verification

Run:

```sh
mvn --batch-mode clean verify
```

The normal Hello World tests should pass. No test invokes the deliberately
dangerous fixture methods.

## PR batch two

`DeepSourceIssueBatchTwo.java` is intended to land in a separate pull request
after the first fixture PR has been merged. It adds new rule families rather
than repeating the first batch:

| Area | New examples | Expected rules |
| --- | --- | --- |
| Security | XXE-capable XML parser, permissive certificate and hostname verification, predictable `SecureRandom`, RSA without padding | `JAVA-A1052`, `JAVA-S1002`, `JAVA-S1031`, `JAVA-S1013` |
| Bug risk | `wait` without a monitor, sleeping while locked, deprecated `Thread.stop`, array equality/hash misuse, incomplete Unicode case matching | `JAVA-E0288`, `JAVA-E0410`, `JAVA-E1107`, `JAVA-S0347`, `JAVA-S0348`, `JAVA-E1044`, `JAVA-E1010` |
| Anti-pattern | Empty catch, generic checked exception, exception thrown from `finally`, badly named exception type | `JAVA-E0052`, `JAVA-W1042`, `JAVA-W1002`, `JAVA-W1000` |
| Performance | Allocated empty `String`, redundant `toString`, regex used for literal replacement, string used for single-character search | `JAVA-P0063`, `JAVA-P0064`, `JAVA-P1001`, `JAVA-P1004` |
| Secrets | A second clearly fake password literal | Another Secrets analyzer occurrence; it is not a usable credential |
| Coverage and docs | The entire second fixture is untested and its public methods lack Javadoc | Additional uncovered lines/branches and lower documentation coverage |

Exact findings can vary as analyzer heuristics evolve. Merge each batch before
creating the next branch so DeepSource records independent issue deltas rather
than one stacked change.

### Style and Infrastructure-as-Code extension

The second PR also adds two new analysis surfaces:

| Analyzer/category | Fixture | Expected findings |
| --- | --- | --- |
| Java Style | `JavaStyleIssueFixture.java` and its passing JUnit test | `JAVA-C1000`, `JAVA-C1001`, `JAVA-C1002`, `JAVA-C1003` |
| Terraform | `infra/deepsource-fixtures/main.tf` | Public S3 access, unrestricted ingress/egress, public and unencrypted RDS, wildcard IAM, missing Terraform/provider constraints, and incomplete variable metadata |

After pushing the branch, open **Settings > Code Review > Analyzers**, enable
the **Terraform** analyzer, and save the repository settings. The Terraform
fixture is intentionally unsafe and must never be applied to an AWS account.

### Docker analyzer extension

The root `Dockerfile` packages the Maven application using deliberately poor
container practices. It is a static-analysis fixture and must not be published
or deployed.

| Pattern | Expected Docker signal |
| --- | --- |
| Unpinned `maven:latest` base image | Mutable/unversioned image finding |
| Deprecated `MAINTAINER` instruction | Deprecated Dockerfile instruction |
| Container explicitly runs as root | Container security finding |
| `ADD` used for ordinary local files | Prefer `COPY` finding |
| Unpinned `apt-get install` without cache cleanup | Reproducibility and image-size findings |
| Consecutive `RUN` instructions | Inefficient image-layer finding |
| Recursive mode `777` | Overly permissive filesystem access |
| SSH and application ports exposed together | Unnecessary exposed-port review |
| No health check | Missing container health-check finding |

Enable **Docker** under **Settings > Code Review > Analyzers**. DeepSource
automatically discovers a file named `Dockerfile` at the repository root, so no
path configuration is needed. Exact issue names and counts can change as the
analyzer evolves.

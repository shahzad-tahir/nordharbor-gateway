# NordHarbor Edge Gateway (demo)

**Intentionally vulnerable, made-up code.** This repo exists only as the sample for CRA Exploit Response Crew (SSI Agent-A-Thon 2026). It pins old dependency versions with known CVEs so the agents have something real to find.

Never install, build or deploy it. Nothing here is a real product or company.

- `ingest-service/` (Java): receives telemetry from cranes and quay sensors
- `dashboard/` (Node): operator web console
- `analytics-worker/` (Python): nightly reports

The code is illustrative: framework dependencies are left out on purpose, so it does not compile.

## Product scenario (fictional)

Assess this repo as the firmware and software of the product it describes:

- **Product:** NordHarbor Edge Gateway, a connected device installed at container terminals. It collects crane and quay-sensor telemetry and sends it to the operator's dashboard over the network.
- **Market:** sold to port operators in Germany, the Netherlands and Denmark.
- **Shipped:** `ingest-service` and `analytics-worker` run on the gateway; the `dashboard` is served to operators. Its build tooling (Vite) is development-only.

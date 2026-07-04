# Architecture Overview

## Layers
- Controller: REST endpoints
- Application: services and DTOs
- Domain: persistence entities
- Infrastructure: security, repositories, integrations
- Shared: common API response, exception handling and auditing

## Diagram
```mermaid
flowchart LR
  Client --> Controller
  Controller --> Service
  Service --> Repository
  Repository --> Database
  Controller --> Security
  Security --> JWT
```

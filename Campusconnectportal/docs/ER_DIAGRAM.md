# ER Diagram

```mermaid
erDiagram
  USERS ||--o{ USER_ROLES : has
  ROLES ||--o{ USER_ROLES : grants
  USERS ||--o| STUDENTS : profile
  USERS ||--o| FACULTIES : profile
  DEPARTMENTS ||--o{ STUDENTS : belongs_to
  DEPARTMENTS ||--o{ FACULTIES : belongs_to
```

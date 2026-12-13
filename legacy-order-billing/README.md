# Legacy Order & Billing Platform (v1.4.2)

Internal Java 21 order processing, invoicing, and daily settlement platform originally migrated from Oracle 12c.

## Modules
- `controller/` - Entry points for order submission and monthly billing reports
- `service/` - Core pricing, discount, tax, invoicing, and notification logic
- `repository/` - JDBC data access layer (PostgreSQL 16 target)
- `etl/` - Nightly Python settlement loader
- `oracle/` - Legacy Oracle DDL and PL/SQL billing package pending migration
- `sql/` - PostgreSQL schema and monthly reporting queries
- `logs/` - Sample production incident logs for root-cause analysis

## Quick Test
```bash
mvn test
```

*Note: Some business rules in DiscountEngine and OrderService were added directly in code over the years and may not be documented here.*

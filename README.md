# Rule Engine API

Spring Boot API that stores dynamic rules in memory and evaluates transactions using
Spring Expression Language (SpEL).

## Endpoints
- `POST /rules` accepts a JSON array of rule strings.
- `GET /rules` returns active rules.
- `POST /evaluate` accepts a JSON array of transactions and returns matches.

### Sample rule
```
amount > 1000 && type == 'credit'
```

### Sample transaction payload
```
[
  { "id": 1, "amount": 2500, "type": "credit", "category": "electronics" },
  { "id": 2, "amount": 120, "type": "debit", "category": "grocery" }
]
```


# javaassignment

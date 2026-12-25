# Answers

## Subtask 2.3 — the experiment without `@Valid`

I removed `@Valid`, restarted the app and sent the same bad request:

```
curl -i -X POST localhost:8080/api/books -H "Content-Type: application/json" \
     -d '{"title":"","author":"","isbn":"123","pages":0}'
```

| | With `@Valid` | Without `@Valid` |
|---|---|---|
| Status | 400 Bad Request | 200 OK |
| Answer | `"message": "Check your data"` and the field errors | `{"id":1,"title":"","author":"","available":true}` |
| Database | nothing is saved | an empty book is saved |

**Why:** annotations like `@NotBlank` are only rules written on the class. They do nothing alone.
`@Valid` tells Spring to check these rules before it calls the method. Without it nobody checks them,
so bad data goes to the database and no error is shown.

Screenshots: `04-api-validation-400.png` and `05-without-valid-experiment.png`
(the experiment ran in a temporary copy of the project on port 8082).

## Subtask 4.2 — the decoded JWT

- Header: `{"alg":"HS256"}`
- Payload: `{"sub":"anna","role":"USER"}`

So **sub = anna** and **role = USER**. I could read them without any key: the payload is encoded, not encrypted.

## Subtask 4.3 — questions

**1. What is the difference between authentication and authorization?**
Authentication answers "Who are you?". Authorization answers "What are you allowed to do?".
Example: in a hotel I show my passport at the reception — this is authentication.
My key card opens my room but not the other rooms — this is authorization.

**2. When does the server answer 401, and when 403?**
401: the server does not know who I am (no login, or a wrong or expired token).
403: the server knows who I am, but my role is not enough. For example, a USER tries to delete a book and only ADMIN can do it.

**3. What is the filter chain? Why does it run before the controller?**
It is a line of small checks that every request passes, like the checkpoints in an airport.
It runs before the controller so that a forbidden request is stopped early and never reaches our code.
Also, we do not have to repeat the security check in every controller.

**4. Why do we store a hash of a password and not the password itself?**
A hash cannot be turned back into the password. If someone steals the database, they do not get the real passwords.
At login we compare the typed password with the stored hash.

**5. What are the three parts of a JWT? What does the signature protect against?**
Header (which algorithm), payload (data about the user) and signature.
The signature protects against changes: if someone changes USER to ADMIN, the signature does not match and the server rejects the token.
It does not hide the data.

**6. Why should a JWT have a short life? What is a refresh token for?**
A stolen token works until it expires, so a short life means less damage.
A refresh token lives longer and is used only to get a new JWT, so the user does not have to log in again every time.

**7. Why must we never put a password inside a JWT?**
Anyone who has the token can read the payload. The signature protects it from changes, not from reading.

# Answers

## Subtask 2.3 — Testing without `@Valid`

I took out `@Valid`, restarted the app, and sent the exact same invalid request:

```bash
curl -i -X POST localhost:8080/api/books -H "Content-Type: application/json" \
     -d '{"title":"","author":"","isbn":"123","pages":0}'
```

| | With `@Valid` | Without `@Valid` |
|---|---|---|
| **Status** | 400 Bad Request | 200 OK |
| **Response** | `"message": "Check your data"` along with the field errors | `{"id":1,"title":"","author":"","available":true}` |
| **Database** | Nothing saved | Saves an empty book record |

**What happened:** Validation annotations like `@NotBlank` just define the rules on the class—they don't actually enforce anything by themselves. Adding `@Valid` is what tells Spring to run those checks before executing the controller method. Once I removed it, Spring skipped the validation completely, accepted the bad input, and saved an empty book straight into the database without throwing an error.

Screenshots: `04-api-validation-400.png` and `05-without-valid-experiment.png`  
*(Note: I ran this experiment on a temporary copy of the project using port 8082.)*

---

## Subtask 4.2 — Decoding the JWT

- **Header:** `{"alg":"HS256"}`
- **Payload:** `{"sub":"anna","role":"USER"}`

From the payload, we get **`sub = anna`** and **`role = USER`**. Notice that I didn't need any secret key to see this—JWT payloads are just Base64-encoded, not encrypted.

---

## Subtask 4.3 — Short-Answer Questions

**1. What is the difference between authentication and authorization?**  
Authentication is about verifying *who* you are, while authorization is about *what* you're allowed to do. Think of checking into a hotel: showing your passport at the front desk proves your identity (authentication), and the key card they hand you only unlocks your specific room, not anyone else's (authorization).

**2. When does the server return 401 vs. 403?**  
You get a **401 Unauthorized** when the server doesn't know who you are—for instance, if you haven't logged in, or your token is invalid or expired. A **403 Forbidden** means the server *does* know who you are, you just don't have permission for that action (like a regular `USER` trying to delete a book when only an `ADMIN` is allowed to).

**3. What is the filter chain, and why does it run before the controller?**  
The filter chain is a sequence of checks that every incoming request has to pass through, kind of like airport security checkpoints. Running it before the controller lets us block unauthorized requests early so they never even touch our business logic. It also keeps the codebase clean since we don't have to copy-paste security checks into every single controller method.

**4. Why do we store a hash of a password instead of the password itself?**  
Hashing is a one-way process, meaning you can't reverse a hash back into the original password. If our database ever gets leaked, attackers won't walk away with users' actual passwords. When someone logs in, we just hash what they typed and check if it matches the hash we have stored.

**5. What are the three parts of a JWT, and what does the signature protect against?**  
A JWT has a **header** (the signing algorithm), a **payload** (the user data/claims), and a **signature**. The signature protects against tampering—if someone edits the payload to change their role from `USER` to `ADMIN`, the signature won't match anymore and the server will reject it. However, it doesn't hide the data from being read.

**6. Why should a JWT have a short lifespan? What is a refresh token for?**  
If a JWT gets stolen, an attacker can use it until it expires, so keeping the expiration time short limits the potential damage. A refresh token lasts much longer and is only used to request a new JWT once the old one expires—that way, users stay logged in without having to type their credentials over and over.

**7. Why should you never put a password inside a JWT?**  
Because anyone who gets their hands on the token can easily decode and read the payload. The signature only stops people from *modifying* the data, not from *seeing* it.

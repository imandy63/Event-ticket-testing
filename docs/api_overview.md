## Modules

### Auth API

- POST /sign-up
- POST /verify-otp
- POST /update-password-sign-up
- POST /sign-in
- POST /reset-password
- POST /update-password-reset
- POST /update-password
- POST /refresh-token
- POST /logout

- GET /get-role
- GET /validate

### User API

- GET /self

- PUT /self

### Event API

#### Public

- GET /events
- GET /events/:eventID

#### Organizer

- GET /organizer/events
- GET /organizer/events/:eventID

- POST /organizer/events
- POST /organizer/events/:eventID/submit
- POST /organizer/events/:eventID/activate
- POST /organizer/events/:eventID/cancel

- PUT /organizer/events/:eventID
- PUT /organizer/events/:eventID/banner

- DELETE /organizer/events/:eventID

#### Admin

- GET /admin/events/pending

- POST /admin/events/:eventID/publish
- POST /admin/events/:eventID/cancel

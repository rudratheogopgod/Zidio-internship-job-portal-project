# Recruitment and Interview Management System

Author: Rudra <rudrasabsebesthai@gmail.com>

A full‑stack recruitment portal with public job listings and an admin back office for managing vacancies, candidates, interviews, emails, and reports.

## Features
- Public site: browse/filter vacancies, view details, apply with form upload
- Admin: roles (Default Admin/Admin/Senior HR/Junior HR/Department Head/Interviewer)
- Manage departments, positions, vacancies (active/urgent), candidates, interviews, statuses, mail history
- Dashboards and charts, CSV/PDF reports, email templates and sending (SMTP)
- Payment gateway (optional): hosted checkout, test-mode cards, webhooks, invoices (PDF) emailed to payer, refunds/cancellations tracking

## Tech Stack
- Backend: Java 17, Spring Boot 2.7, Spring Data JPA, Thymeleaf, WebSocket, JavaMail
- DB: MySQL
- Build: Maven

## Getting Started
1. Create database
   - Create a MySQL DB (e.g., `recruitment`) and user with privileges.
2. Configure application
   - Edit `src/main/resources/application.properties` and set datasource username/password and URL.
   - Email: set `MAIL_APP_PASSWORD` environment variable (Gmail App Password) used by `spring.mail.password`.
3. Build and run
   - Windows: `mvnw.cmd -U "-Dmaven.test.skip=true" clean package`
   - Run: `mvnw.cmd spring-boot:run`
4. Login
   - http://localhost:8080/signin
   - Default admin: `defaultAdmin@gmail.com` / `default-admin`

## Endpoints
- Public pages: `/`, `/jobs`, `/candidate/**`
- Admin dashboards: `/hr/**`, `/admin/**`, department head `/department/**`
- Payments (optional): `/payments`, `/api/payment/**`, `/invoice/{paymentId}`

## Payment Gateway (optional)
- Purpose: collect application/subscription fees; generate and email PDF invoices.
- Flow:
  1. Create payment intent for a plan or application.
  2. Redirect to hosted checkout; on success/failure the user returns to the app.
  3. Webhook verifies event signature and marks payment `SUCCEEDED`/`FAILED`.
  4. Invoice PDF is generated and emailed; record is visible in admin.
- Configuration (example — use environment variables, not plain secrets):
  ```properties
  payment.enabled=true
  payment.provider=stripe
  payment.currency=USD
  payment.success-url=http://localhost:8080/payments/success
  payment.cancel-url=http://localhost:8080/payments/cancel
  payment.stripe.public-key=${STRIPE_PUBLIC_KEY}
  payment.stripe.secret-key=${STRIPE_SECRET_KEY}
  payment.stripe.webhook-secret=${STRIPE_WEBHOOK_SECRET}
  ```
- Disable by setting `payment.enabled=false` if not needed.

## Screenshots
Place images under `docs/admin` or `docs/client` and keep filenames as below.

Admin views:
- All Candidates: ![All Candidates](/docs/admin/all_candidate_list.jpg)
- Interview Candidate Lists: ![Interview Candidate Lists](/docs/admin/all_interview_candidate_list.jpg)
- Interview List: ![Interview List](/docs/admin/interview_list.jpg)
- Vacancy List: ![Vacancy List](/docs/admin/vacancy_list.jpg)
- Add Vacancy with Notification: ![Add Vacancy](/docs/admin/add_vacancy.jpg)
- Job Offer Mail (Form): ![Job Offer Mail Form](/docs/admin/customize_email_form.jpg)
- Job Offer Mail (Editor): ![Job Offer Mail Editor](/docs/admin/email_template_from.jpg)
- Job Offer Mail (Preview): ![Job Offer Mail Preview](/docs/admin/email_draft_modal.jpg)

Client views (examples):
- Home: ![Home](/docs/client/home_page.jpg)
- Jobs List: ![Jobs](/docs/client/all_jobs_list.jpg)
- Vacancy Detail: ![Vacancy](/docs/client/vacany_detail.jpg)


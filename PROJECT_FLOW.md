# 1. Project Goal

Build a web app that helps confused buyers find suitable cars in less than 60 seconds.

Instead of browsing hundreds of cars, users answer a few questions and receive a personalized shortlist with reasons.

Goal:

"I don't know what to buy"
→
"I am confident about these 3 cars"

---

# 2. Product Decision (Important)

Build:

✅ Smart questionnaire
✅ Recommendation engine
✅ Compare page
✅ Reasoning behind suggestions

Skip:

❌ Login
❌ Admin panel
❌ Real AI chatbot
❌ Payments
❌ Complex animations
❌ Large datasets

Reason:
Focus on helping users decide.

---

# 3. User Journey

HOME

↓

START QUIZ

↓

ANSWER QUESTIONS

↓

SUBMIT

↓

BACKEND CALCULATES SCORE

↓

SHOW TOP 3 CARS

↓

COMPARE

↓

SAVE SEARCH

---

# 4. UI / UX

Theme:
Minimal
White
Dark text
Blue primary

Primary Color:
#2563EB

Secondary:
#60A5FA

Background:
#F8FAFC

Cards:
White
Border radius 16px

Buttons:
Rounded

No gradients.

---

# 5. Screens

## Screen 1 — Home

Title:
Find Your Perfect Car

Subtitle:
Answer 5 questions.

Button:
Start Matching

Sections:

Hero

How it works

Recent searches

---

## Screen 2 — Questionnaire

Card layout

Questions:

Budget

<10L

10–15L

15–25L

25L+

Fuel

Petrol

Diesel

EV

Any

Usage

City

Highway

Family

Office

Priority

Mileage

Safety

Performance

Comfort

Maintenance

Members

1–2

3–5

6+

Submit

---

## Screen 3 — Recommendation

Show:

TOP PICK

Car image

Price

Mileage

Safety

Reason

Buttons:

Compare

Restart

Save

---

## Screen 4 — Compare

Table

Price

Fuel

Mileage

Safety

Seats

Winner

---

# 6. Suggestion Logic

Each car gets a score.

Formula:

FINAL SCORE

=
Budget Match × 40

*

Usage Match × 20

*

Fuel Match × 20

*

Priority Match × 20

Rules:

Budget inside range
+40

Fuel matched
+20

Family usage SUV
+20

Safety selected and rating >4
+20

Return top 3.

Example:

User:

Budget:
15L

Fuel:
Petrol

Priority:
Safety

Output:

Creta
92

Brezza
87

Nexon
84

---

# 7. Database

MYSQL

Database:

car_match

Tables:

cars

id

make

model

variant_name

price

fuel_type

mileage

safety_rating

body_type

seat_count

image_url

created_at

---

user_search

id

budget

fuel

priority

usage_type

members

created_at

---

recommendation_log

id

search_id

car_id

score

reason

created_at

---

# 8. Seed Data

Insert around 15 cars.

Examples:

Hyundai Creta

Kia Seltos

Tata Nexon

Maruti Brezza

Honda City

Mahindra XUV700

Toyota Hyryder

MG Astor

---

# 9. Backend

Spring Boot

Modules

controller

service

repository

entity

dto

mapper

util

config

---

Endpoints

GET

/api/cars

Returns cars

---

POST

/api/recommend

Request:

budget

fuel

priority

usage

members

Response:

top cars

---

GET

/api/compare

compare

---

POST

/api/search

save

---

# 10. Backend Flow

User submits

↓

Controller

↓

Recommendation Service

↓

Load cars

↓

Calculate score

↓

Sort

↓

Top 3

↓

Save search

↓

Return

---

# 11. Recommendation Service

Steps

Load all cars

Loop

Calculate

Store

Sort

Take first 3

Return

Pseudo:

cars

for car

score

if budget

+40

if fuel

+20

if usage

+20

if priority

+20

sort

top3

---

# 12. Angular Structure

src

core

shared

pages

home

quiz

result

compare

services

models

assets

components

navbar

card

loader

---

Routing

/

/quiz

/result

/compare

---

# 13. Frontend Interaction

Start

↓

Questions

↓

POST

recommend

↓

Loader

↓

Results

↓

Compare

---

# 14. State

Service

currentSearch

recommendations

comparison

---

# 15. API Example

POST

api/recommend

Request

budget:1500000

fuel:PETROL

priority:SAFETY

usage:FAMILY

members:5

Response

cars

score

reason

---

# 16. Recording Plan

Start recording.

Explain:

Why this scope

Generate project

Build backend

Seed DB

Build UI

Connect

Fix

Deploy

Demo

Show failures

Explain decisions

End

---

# 17. Run

Backend

localhost:8080

Frontend

localhost:4200

MySQL

3306

---

# 18. Deploy

Frontend

Vercel

Backend

Railway

DB

Railway MySQL

---

# 19. README Questions

What built

Why

What removed

Tech stack

AI usage

Problems

If 4 more hours

---

# 20. Future

Real AI advisor

Voice search

EMI calculator

Dealer recommendation

RAG search

Chat support

END

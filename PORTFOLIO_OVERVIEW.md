# Mobile Banking App - Page by Page Overview

This document explains every page in the Mobile Banking App as a portfolio review guide. It is written for HR reviewers, recruiters, and interviewers who want to understand the project quickly.

## Best Overall Banking Interview Feature Set

This project focuses on the strongest features for banking interviews:

- Login / Register
- JWT Authentication concept with token display
- Account balance
- Transfer money
- Transaction history
- QR Payment
- Beneficiary / Payee management
- Notifications
- Dark mode
- Fingerprint / Face ID

## Navigation Experience

The app uses a real mobile banking navigation structure:

- Bottom navigation for primary pages: Home, Transfer, Cards, Insights, and More.
- The More page opens secondary banking services one by one.
- Each service has its own dedicated screen instead of showing every feature on one page.

## 1. Login / Register Page

**Purpose:** Secure customer entry point.

**Features shown:**
- Login form
- Register form
- Email and password validation
- Simulated JWT session message
- Demo JWT-style session creation
- Masked token display after sign-in
- Fingerprint / Face ID login option
- Dark mode toggle

**What it demonstrates:**
- Authentication workflow understanding
- Token-based session handling
- Secure mobile banking entry design
- Clean form handling and validation

## 2. Home Dashboard Page

**Purpose:** Main customer account overview.

**Features shown:**
- Main checking balance
- Masked account number
- Account status
- Available balance metric
- Unread notification metric
- Recent transactions

**What it demonstrates:**
- Banking dashboard design
- Financial data presentation
- Reusable UI components

## 3. Insights Page

**Purpose:** AI-ready financial insights page.

**Features shown:**
- Spending summary
- Cash position summary
- Savings momentum insight
- Budget health progress indicator
- Local insight generation prepared for future Gemini/OpenAI integration

**What it demonstrates:**
- AI feature planning
- Financial analytics workflow
- Domain helper logic separated from UI

## 4. Transfer Money Page

**Purpose:** Send money to another recipient.

**Features shown:**
- Recipient input
- Amount input
- Transfer note
- Balance validation
- Transaction creation
- Notification creation

**What it demonstrates:**
- Secure payment workflow
- Business rule validation
- State update after financial actions

## 5. QR Payment Page

**Purpose:** Simulate merchant payment by QR code.

**Features shown:**
- QR-style visual preview
- Merchant input
- Amount input
- Payment validation
- Transaction history update
- Notification update

**What it demonstrates:**
- Mobile payment UX
- QR payment flow understanding
- Shared validation logic

## 6. Cards Page

**Purpose:** Manage debit card security and spending.

**Features shown:**
- Debit card preview
- Masked card number
- Freeze / unfreeze card
- Monthly card spending limit
- Remaining limit display
- Security notification after card changes

**What it demonstrates:**
- Card control workflow
- Fraud prevention awareness
- Customer security features

## 7. Beneficiaries Page

**Purpose:** Manage saved transfer recipients.

**Features shown:**
- Verified beneficiary list
- Pending beneficiary status
- Bank and masked account details
- Add new beneficiary form
- Notification after payee creation

**What it demonstrates:**
- Payee management workflow
- Transfer recipient modeling
- Banking verification concept

## 8. Bill Payments Page

**Purpose:** Pay utility and recurring bills.

**Features shown:**
- Electricity bill
- Internet bill
- Water bill
- Due amount display
- Pay action
- Balance-aware payment availability
- Transaction creation after payment

**What it demonstrates:**
- Real banking bill payment workflow
- Payee modeling
- Financial action integration

## 9. Loans Page

**Purpose:** Track loan balances and make loan payments.

**Features shown:**
- Auto loan and personal loan accounts
- Outstanding balance
- Principal amount
- Payment progress
- Next payment amount
- Due date
- Pay loan action

**What it demonstrates:**
- Lending product awareness
- Loan repayment workflow
- Progress calculation for financial accounts

## 10. Savings Goals Page

**Purpose:** Help customers track savings targets.

**Features shown:**
- Emergency fund goal
- Laptop goal
- Travel budget goal
- Progress indicator
- Saved amount and target amount
- Add contribution action

**What it demonstrates:**
- Personal finance features
- Progress calculation
- Goal-based banking UX

## 11. Transaction History Page

**Purpose:** Show customer financial activity.

**Features shown:**
- Deposits
- Card purchases
- Bill payments
- Transfers
- Savings contributions
- Status labels

**What it demonstrates:**
- Transaction data modeling
- Clear financial activity presentation
- Shared transaction row component

## 12. Notifications Page

**Purpose:** Show banking alerts and customer updates.

**Features shown:**
- New device sign-in alert
- Card control alert
- Transfer and payment alerts
- Support ticket alert
- Read/unread indicator

**What it demonstrates:**
- Notification UX
- Security alert workflow
- Event-driven app behavior

## 13. Branches and ATMs Page

**Purpose:** Help customers find nearby service points.

**Features shown:**
- Branch list
- ATM list
- Distance display
- Open / available status

**What it demonstrates:**
- Service location workflow
- Customer operations awareness
- Mobile banking convenience feature

## 14. Support Page

**Purpose:** Customer service and support ticket flow.

**Features shown:**
- Support categories
- Priority labels
- Ticket subject input
- Ticket message input
- Submit ticket action
- Notification after ticket creation

**What it demonstrates:**
- Customer support workflow
- Service request modeling
- Banking operations awareness

## 15. Settings Page

**Purpose:** Customer profile, preferences, and security controls.

**Features shown:**
- Customer profile summary
- Dark mode setting
- Biometric login setting
- Push notification setting
- Daily transfer limit slider
- Password reset action

**What it demonstrates:**
- Profile and settings UX
- Security preference handling
- Account control features

## Technical Architecture Summary

The project is organized into professional app layers:

- `domain/` contains models, seed data, validation, formatting, and financial insight helpers.
- `ui/components/` contains reusable UI components.
- `ui/screens/` contains page-level Compose screens.
- `ui/shell/` contains authenticated app layout and navigation.
- `ui/theme/` contains light and dark banking themes.
- `App.kt` controls session state and routes between pages.

## Portfolio Value

This project demonstrates:

- Mobile banking workflow knowledge
- Clean UI structure
- Kotlin Multiplatform and Compose Multiplatform experience
- Secure authentication concept
- Payment and transfer validation
- Card management workflow
- Beneficiary management workflow
- Bill payment workflow
- Loan account workflow
- Branch and ATM locator workflow
- Firebase Firestore database sync workflow
- Savings and financial insight features
- Support and notification flows
- Professional project organization

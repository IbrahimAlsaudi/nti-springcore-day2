# Spring Bean Configuration & Dependency Injection

## Project Structure

### 1. Repository Layer

**MyRepo**
- Has no dependencies.
- Contains a `pay()` method that mocks retrieving payment-related data from a database.

### 2. Service Layer

**MyService**
- Depends on:
  1. `MyRepo` – Field Injection.
  2. `FawryPaymentHandler` – Setter Injection (currently commented out in the implementation).
  3. `BetterPaymentService` – Constructor Injection.
- Contains a `pay()` method that mocks the business logic for payment processing.

**ExcludedService**
- An empty bean created specifically to test excluding components through component scanning filters.

### 3. Controller Layer

**MyController**
- Depends on `MyService` through Constructor Injection.
- Contains a `pay()` method that mocks the remaining steps of the payment process.

### 4. Helper Beans

**FawryPaymentHandler**
- Has no dependencies.
- A helper bean that mocks communication with the Fawry payment gateway through its `pay()` method.

**BetterPaymentService**
- Has no dependencies.
- A custom bean annotated with `@BetterService`.
- Represents an alternative payment handler that is assumed to be better than Fawry.
- Contains a `pay()` method.

### 5. Custom Annotation

**@BetterService**
- A custom annotation created to identify the alternative payment service.
- Used in `AppConfig` as part of the component scanning configuration.

### 6. Configuration

**AppConfig**
- The global Spring configuration class.
- Declares `FawryPaymentHandler` as a bean using `@Bean`.
- Includes components annotated with `@BetterService` through component scanning filters.
- Excludes `ExcludedService` through component scanning filters.


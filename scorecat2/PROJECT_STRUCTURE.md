# ScoreCat - Project Structure & Original Architecture

## Overview
ScoreCat is a modern Android application for USPSA / PCSL practical shooting match scoring, similar to Practiscore.
This is a modular Clean Architecture project built with Kotlin, Jetpack Compose, Hilt DI, and Room database.

---

## ✅ Project Architecture (Clean Architecture)
This project follows strict **separation of concerns** with layered architecture across multiple Gradle modules:

```
┌───────────────────────────────────────────────────┐
│                     APP UI                        │
│  Jetpack Compose, ViewModels, Navigation, Screens │
└───────────────────────────────────────────────────┘
                              ↓
┌───────────────────────────────────────────────────┐
│                    USE CASES                      │
│          Domain business operations               │
└───────────────────────────────────────────────────┘
                              ↓
┌───────────────────────────────────────────────────┐
│                    DATA API                       │
│     Repository interfaces, Domain models         │
└───────────────────────────────────────────────────┘
                              ↓
┌───────────────────────────────────────────────────┐
│                   DATA IMPL                       │
│        Repository implementations                 │
└───────────────────────────────────────────────────┘
                              ↓
┌───────────────────────────────────────────────────┐
│                   LOCAL API                       │
│      Local datasource interfaces, DAO contracts   │
└───────────────────────────────────────────────────┘
                              ↓
┌───────────────────────────────────────────────────┐
│                   LOCAL IMPL                      │
│     Room database, DAO implementations, Entities  │
└───────────────────────────────────────────────────┘
```

---

## 📦 Gradle Modules

| Module | Purpose |
|--------|---------|
| `:app` | Main application module - contains all UI code, Compose screens, navigation, themes, view models |
| `:use-cases` | Pure domain logic layer - contains business use cases that operate on domain models |
| `:data:api` | Domain contracts layer - defines repository interfaces and pure data classes / domain models |
| `:data:impl` | Data layer implementation - concrete repository implementations that call data sources |
| `:data:local:api` | Local datasource contracts - defines interfaces and database entity APIs |
| `:data:local:impl` | Local datasource implementation - Room database, DAO classes, local storage logic |

---

## 🎯 Domain Models (Core Business Entities)

Located in `:data:api` module:
| Class | Purpose |
|-------|---------|
| `Competitor` | Match competitor / shooter profile |
| `Stage` | Match stage definition, contains targets |
| `Target` | Individual target on a stage |
| `Score` | Score entry for a competitor on a stage |
| `TargetScore` | Individual hits on a single target |
| `Penalty` | Penalty types and values |
| `UspsaHitZone` / `PcslHitZone` | Hit zone definitions for both rule sets |
| `StageType` | Type of stage: USPSA, PCSL, Steel Challenge, etc |
| `TargetType` | Paper target, steel target, popper, etc |
| `Power` | Caliber power factor (Minor / Major) |

All domain models are pure Kotlin data classes with no Android dependencies.

---

## 🎨 UI Structure (:app module)

### Screens:
✅ **Match Management**
- Match List Screen
- Match Edit Screen
- Match Results Screen
- Match Edit Squad Screen

✅ **Competitor Management**
- Competitor List Screen
- Competitor Edit Screen
- Competitor Selection Screen

✅ **Stage Management**
- Stage List Screen
- Stage Edit Screen
- Stage Selection Screen

✅ **Scoring**
- Scoring Screen (main scoring interface)
- Squad Selection Screen

✅ **Utility**
- Home Screen
- Settings Screen

### UI Components:
- ScoreButton
- ScoringElement
- AddTargetModal
- LoadingSpinner

### Architecture:
- **Jetpack Compose** declarative UI
- **MVVM pattern** with ViewModels
- Jetpack Navigation component with NavGraph
- Material 3 Theme system

---

## 💾 Data Layer

### Repositories:
- `CompetitorRepository`
- `StageRepository`
- `ScoreRepository`

All repositories implement interfaces defined in `:data:api` and are injected via Hilt DI.

### Database:
- Room Persistence Library
- Entities are separate from domain models (mapping between layers)
- DAO interfaces are defined in `:data:local:api`
- Full database implementation in `:data:local:impl`

---

## 🔍 Missing / Deducted Components

Gaps that existed in the broken project, but logically should be present:

1. **Missing Use Cases**:
   - Only `GetStagesUseCase` and `GetScoresForTarget` survived. Was likely many more:
     - CreateMatchUseCase, AddCompetitorUseCase, CalculateStageScoreUseCase, SaveScoreUseCase etc

2. **Missing ViewModels**:
   - Only `StageListViewModel` remains. Each screen should have its own ViewModel.

3. **Missing Database Module**:
   - Room Database class is missing (was in local/impl module)
   - Database migrations are missing

4. **Missing Hilt DI Modules**:
   - DataModule exists, but missing AppModule, UseCaseModule, LocalDataModule

5. **Missing Domain Logic**:
   - Hit factor calculation logic
   - Score ranking algorithms
   - USPSA / PCSL rule validation

6. **Missing Match Domain Model**:
   - Match data class is missing (obviously required)
   - Squad data class is missing

---

## 🛠️ Tech Stack

- **Language**: 100% Kotlin
- **UI**: Jetpack Compose (Material 3)
- **DI**: Hilt (Dagger)
- **Database**: Room
- **Navigation**: Jetpack Navigation Compose
- **Build**: Gradle Kotlin DSL with Version Catalogs (libs.versions.toml)
- **Async**: Coroutines + Flow

---

## 📐 Architecture Principles Followed

1. **Dependency Rule**: All dependencies point inwards. UI depends on Domain, Domain depends on nothing.
2. **Interface Segregation**: Every layer defines its own interfaces that lower layers implement.
3. **Separation of Concerns**: No business logic in UI, no Android code in domain layer.
4. **Testability**: Every component is easily testable with fakes/mocks.

This was an extremely well structured and properly architected Android application before it broke.
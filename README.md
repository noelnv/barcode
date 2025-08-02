# 📱 Barcode Scanner Demo App

> A modern Android application demonstrating enterprise-grade barcode scanning simulation with real-time database integration

## 🎯 Project Overview

This Android application showcases a complete barcode scanning solution built with modern Android architecture patterns. Originally designed as a portfolio piece to demonstrate proficiency in Android development, database integration, and enterprise application design.

### ✨ Key Features

- **Simulated Barcode Scanning**: Clean, intuitive interface for barcode data entry and processing
- **Real-time Database Sync**: Direct MySQL integration via JDBC for immediate data persistence
- **Enterprise Architecture**: MVVM pattern with Dagger 2 dependency injection
- **Transaction Management**: Complete audit trail with timestamps and device tracking
- **Configurable Settings**: Dynamic database connection management

## 🏗️ Technical Architecture

**Frontend**: Modern Android (API 21+) with Architecture Components
- MVVM pattern with LiveData and ViewModels
- Fragment-based navigation with Material Design
- Butterknife for clean view binding

**Backend**: Dual-database approach
- Local SQLite for offline capability
- Remote MySQL via direct JDBC connection
- Docker containerized database stack

**Dependencies**: Production-ready stack
- Dagger 2 for dependency injection
- Android Architecture Components
- MySQL Connector for direct database access

## 🚀 Quick Start

### Database Setup
```bash
# Launch containerized MySQL stack
cd db/
docker-compose up -d

# Access database admin panel
open http://localhost:8080
# Login: root / admin
```

### Android Development
```bash
cd Barcodes/
./gradlew assembleDebug
./gradlew installDebug
```

## 🛠️ Development Environment

**Requirements:**
- Android Studio Arctic Fox+
- Docker Desktop
- Java 8 (for Gradle compatibility)

**Build Commands:**
```bash
# Debug build
./gradlew assembleDebug

# Release build (signed)
./gradlew assembleRelease

# Run tests
./gradlew test connectedAndroidTest
```

## 📊 Data Flow

1. User simulates barcode scan through intuitive UI
2. Transaction data formatted with device metadata
3. Dual persistence: local SQLite + remote MySQL
4. Real-time sync with audit logging
5. Admin panel for data visualization and management

## 🎨 Portfolio Highlights

This project demonstrates:
- **Modern Android Development**: Latest architecture patterns and best practices
- **Database Integration**: Multiple persistence strategies with JDBC
- **Enterprise Patterns**: Dependency injection, repository pattern, clean architecture
- **DevOps Integration**: Docker containerization and automated builds
- **Production Readiness**: Signed APKs, proper error handling, configuration management

---

*Built as a portfolio demonstration of Android development capabilities and enterprise application architecture.*


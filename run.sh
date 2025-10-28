#!/bin/bash

# Order Tracking System - Run Script
# This script helps you quickly start the application

echo "=========================================="
echo "📦 Order Tracking System"
echo "=========================================="
echo ""

# Check if Java is installed
if ! command -v java &> /dev/null
then
    echo "❌ Java is not installed. Please install Java 17 or higher."
    exit 1
fi

# Check Java version
JAVA_VERSION=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}' | cut -d'.' -f1)
if [ "$JAVA_VERSION" -lt 17 ]; then
    echo "❌ Java 17 or higher is required. Current version: $JAVA_VERSION"
    exit 1
fi

echo "✅ Java version: $(java -version 2>&1 | head -n 1)"
echo ""

# Check if Maven is installed
if ! command -v mvn &> /dev/null
then
    echo "❌ Maven is not installed. Please install Maven 3.6 or higher."
    exit 1
fi

echo "✅ Maven version: $(mvn -version | head -n 1)"
echo ""

# Check if MySQL is running
if ! command -v mysql &> /dev/null
then
    echo "⚠️  MySQL client not found. Make sure MySQL server is running."
else
    echo "✅ MySQL client found"
fi

echo ""
echo "=========================================="
echo "Starting application..."
echo "=========================================="
echo ""

# Run the application
mvn spring-boot:run

# If Maven run fails, try running the JAR
if [ $? -ne 0 ]; then
    echo ""
    echo "Maven run failed. Trying to run JAR file..."
    if [ -f "target/order-tracking-system-1.0.0.jar" ]; then
        java -jar target/order-tracking-system-1.0.0.jar
    else
        echo "❌ JAR file not found. Please build the project first:"
        echo "   mvn clean install"
        exit 1
    fi
fi


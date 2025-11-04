#!/bin/bash

# Script untuk compile dan run semua source code
# Usage: ./compile.sh

echo "============================================"
echo "  Compile KRS-Testing Project"
echo "============================================"

# Compile source files
echo ""
echo "📦 Compiling source files..."
cd src
javac *.java

if [ $? -eq 0 ]; then
    echo "✅ Compilation successful!"
else
    echo "❌ Compilation failed!"
    exit 1
fi

echo ""
echo "============================================"
echo "  Running KRS Demo"
echo "============================================"
echo ""

java KRSDemo

echo ""
echo "============================================"
echo "  Done!"
echo "============================================"

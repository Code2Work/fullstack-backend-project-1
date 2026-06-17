#!/usr/bin/env bash
# Banka Hesap Yönetimi — Test Çalıştırıcı (Mac / Linux)
# JUnit testlerini derleyip çalıştırır.

set -e

JUNIT_VERSION="1.10.2"
JUNIT_JAR="lib/junit-platform-console-standalone-${JUNIT_VERSION}.jar"
JUNIT_URL="https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/${JUNIT_VERSION}/junit-platform-console-standalone-${JUNIT_VERSION}.jar"

# 1. JUnit JAR yoksa indir
if [ ! -f "$JUNIT_JAR" ]; then
    echo "→ JUnit kütüphanesi indiriliyor (~6 MB, tek seferlik)..."
    mkdir -p lib
    if command -v curl >/dev/null 2>&1; then
        curl -sSL -o "$JUNIT_JAR" "$JUNIT_URL"
    elif command -v wget >/dev/null 2>&1; then
        wget -q -O "$JUNIT_JAR" "$JUNIT_URL"
    else
        echo "❌ curl veya wget bulunamadı. Lütfen JUnit JAR'ı manuel indir:"
        echo "   $JUNIT_URL"
        echo "   → lib/junit-platform-console-standalone-${JUNIT_VERSION}.jar"
        exit 1
    fi
    echo "✓ JUnit indirildi."
fi

# 2. Derle (src + tests → bin)
echo "→ Kaynak ve testler derleniyor..."
rm -rf bin
mkdir -p bin

javac -d bin -cp "$JUNIT_JAR" \
    $(find src -name "*.java") \
    $(find tests -name "*.java")

if [ $? -ne 0 ]; then
    echo "❌ Derleme hatası — yukarıdaki mesajlara bak."
    exit 1
fi

# 3. Testleri çalıştır
echo "→ Testler çalışıyor..."
echo ""
java -jar "$JUNIT_JAR" --class-path bin --scan-class-path --details=tree --disable-banner

EXIT=$?
echo ""
if [ $EXIT -eq 0 ]; then
    echo "✅ Tüm testler GEÇTİ! Platformda 'Tamamladım' butonuna basabilirsin."
else
    echo "❌ Bazı testler başarısız. Yukarıdaki kırmızıları çöz ve tekrar dene."
fi
exit $EXIT

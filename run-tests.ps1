# Banka Hesap Yönetimi — Test Çalıştırıcı (Windows PowerShell)

$ErrorActionPreference = 'Stop'

$JunitVersion = '1.10.2'
$JunitJar = "lib/junit-platform-console-standalone-$JunitVersion.jar"
$JunitUrl = "https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/$JunitVersion/junit-platform-console-standalone-$JunitVersion.jar"

# 1. JUnit JAR yoksa indir
if (-not (Test-Path $JunitJar)) {
    Write-Host "-> JUnit kütüphanesi indiriliyor (~6 MB, tek seferlik)..."
    New-Item -ItemType Directory -Force -Path lib | Out-Null
    Invoke-WebRequest -Uri $JunitUrl -OutFile $JunitJar -UseBasicParsing
    Write-Host "OK JUnit indirildi."
}

# 2. Derle (src + tests -> bin)
Write-Host "-> Kaynak ve testler derleniyor..."
if (Test-Path bin) { Remove-Item -Recurse -Force bin }
New-Item -ItemType Directory -Force -Path bin | Out-Null

$srcFiles = Get-ChildItem -Recurse -Filter *.java -Path src,tests | ForEach-Object { $_.FullName }
& javac -d bin -cp $JunitJar $srcFiles
if ($LASTEXITCODE -ne 0) {
    Write-Host "X Derleme hatasi - yukaridaki mesajlara bak." -ForegroundColor Red
    exit 1
}

# 3. Testleri çalıştır
Write-Host "-> Testler calisiyor..."
Write-Host ""
& java -jar $JunitJar --class-path bin --scan-class-path --details=tree --disable-banner
$exit = $LASTEXITCODE

Write-Host ""
if ($exit -eq 0) {
    Write-Host "OK Tum testler GECTI! Platformda 'Tamamladim' butonuna basabilirsin." -ForegroundColor Green
} else {
    Write-Host "X Bazi testler basarisiz. Yukaridaki kirmizilari coz ve tekrar dene." -ForegroundColor Red
}
exit $exit

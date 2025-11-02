Param(
    [switch]$Clean
)

$ErrorActionPreference = 'Stop'
Set-Location -LiteralPath $PSScriptRoot

$lib = Join-Path $PSScriptRoot 'lib'
$classes = Join-Path $PSScriptRoot 'target/classes'
$testClasses = Join-Path $PSScriptRoot 'target/test-classes'

New-Item -ItemType Directory -Path $lib -Force | Out-Null
New-Item -ItemType Directory -Path $classes -Force | Out-Null
New-Item -ItemType Directory -Path $testClasses -Force | Out-Null

$junitJar = Join-Path $lib 'junit-4.13.2.jar'
$hamcrestJar = Join-Path $lib 'hamcrest-core-1.3.jar'

if (-not (Test-Path $junitJar)) {
    Invoke-WebRequest -UseBasicParsing -Uri 'https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar' -OutFile $junitJar
}
if (-not (Test-Path $hamcrestJar)) {
    Invoke-WebRequest -UseBasicParsing -Uri 'https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar' -OutFile $hamcrestJar
}

if ($Clean) {
    Remove-Item -Recurse -Force $classes,$testClasses -ErrorAction SilentlyContinue
    New-Item -ItemType Directory -Path $classes,$testClasses -Force | Out-Null
}

$cp = "$junitJar;$hamcrestJar"

# Compile sources
javac -cp $cp -d $classes 'src/main/java/numberrangesummarizer/NumberRangeSummarizer.java' 'src/main/java/ImpactTest.java'

# Compile tests
javac -cp "$cp;$classes" -d $testClasses 'src/test/java/ImpactTestTest.java'

# Run JUnit
java -cp "$cp;$classes;$testClasses" org.junit.runner.JUnitCore ImpactTestTest
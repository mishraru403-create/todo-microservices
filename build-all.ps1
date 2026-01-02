$ErrorActionPreference = "Stop"

function Build-Module ($path) {
    Write-Host "Building $path..." -ForegroundColor Cyan
    Push-Location $path
    if (Test-Path "mvnw.cmd") {
        ./mvnw.cmd clean install "-Dmaven.test.skip=true"
    }
    else {
        mvn clean install "-Dmaven.test.skip=true"
    }
    if ($LASTEXITCODE -ne 0) {
        Write-Error "Build failed for $path"
        exit 1
    }
    Pop-Location
}

# Build Order
Build-Module "todo-infra"
Build-Module "mail-service"
Build-Module "jmx-monitoring"
Build-Module "config-server"
Build-Module "remainder-service"
Build-Module "eureka-server"
# Build-Module "oauth-server" # Removed
Build-Module "user-service"
Build-Module "api-gateway"
Build-Module "admin-server"

Write-Host "All modules built successfully!" -ForegroundColor Green

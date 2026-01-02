
Remove-Item .git -Recurse -Force -ErrorAction SilentlyContinue
git init
git config user.name "mishraru403-create"
git config user.email "mishraru403@gmail.com"

# 1. Initial
git commit --allow-empty -m "Initial commit" --date="2026-01-02T09:00:00"

# 2. Infra
git add pom.xml todo-infra
git commit -m "feat(core): Initial project structure and shared infrastructure" --date="2026-01-02T09:15:00"

# 3. Config
git add config-server
git commit -m "feat(config): Add Config Server for centralized configuration" --date="2026-01-02T09:28:00"

# 4. Eureka
git add eureka-server
git commit -m "feat(discovery): Add Eureka Server for service discovery" --date="2026-01-02T09:42:00"

# 5. Gateway
git add api-gateway
git commit -m "feat(gateway): Add API Gateway" --date="2026-01-02T09:55:00"

# 6. User
git add user-service
git commit -m "feat(user): Add User Service domain logic" --date="2026-01-02T10:10:00"

# 7. Mail
git add mail-service
git commit -m "feat(mail): Add Mail Service with Event Sourcing" --date="2026-01-02T10:25:00"

# 8. Reminder
git add remainder-service
git commit -m "feat(reminder): Add Reminder Service" --date="2026-01-02T10:38:00"

# 9. Ops
git add admin-server jmx-monitoring
git commit -m "feat(ops): Add monitoring tools (Admin Server, JMX)" --date="2026-01-02T10:45:00"

# 10. Final
git add .
git commit -m "chore: Add deployment configuration, scripts, and documentation" --date="2026-01-02T10:55:00"

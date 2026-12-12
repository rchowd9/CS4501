class UserService {
void authenticate() { }
}
class AuditService {
void recordLogin() { }
}
class NotificationService {
void sendWelcome() { }
}
class UserController {
void login() {
userService.authenticate();
auditService.recordLogin();
notificationService.sendWelcome();
}
}

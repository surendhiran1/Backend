# TODO: Implement Role-Based Access Control with JWT

## Steps to Complete

1. **Add JWT Dependency**: Update pom.xml to include JWT library (e.g., jjwt).

2. **Create JWT Utility Class**: Implement JwtUtil for token generation and validation.

3. **Create Custom UserDetailsService**: Implement a service to load user details and roles from User, Driver, Admin entities.

4. **Update AuthService**: Modify login method to generate JWT tokens with role claims.

5. **Update SecurityConfig**: Configure Spring Security to use JWT authentication and restrict access based on roles.

6. **Update Controllers**: Add @PreAuthorize annotations to restrict access on controller methods.

7. **Update AuthController**: Modify login endpoint to return JWT tokens.

8. **Test Role-Based Access**: Verify that endpoints are properly restricted for USER, DRIVER, ADMIN roles.

## Progress Tracking

- [x] Step 1: Add JWT Dependency
- [x] Step 2: Create JWT Utility Class
- [x] Step 3: Create Custom UserDetailsService
- [x] Step 4: Update AuthService
- [x] Step 5: Update SecurityConfig
- [x] Step 6: Update Controllers
- [x] Step 7: Update AuthController
- [x] Step 8: Test Role-Based Access

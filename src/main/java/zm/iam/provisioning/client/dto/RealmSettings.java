package zm.iam.provisioning.client.dto;

/**
 * Realm-level settings. Null = "let Keycloak default stand" (additive).
 *
 * <p>The two session lifespans are in seconds: how long a session survives
 * with nobody using it, and how long it can last at all. Together they decide
 * how long a refresh token keeps someone signed in.
 *
 * <p>From 0.1.4: brute-force protection (wrong passwords before a lock, and the
 * first and longest lock in seconds) and refresh-token rotation. A null one is
 * left out of the JSON or sent as null, which the service reads as "not set".
 */
public record RealmSettings(
        Boolean loginWithEmailAllowed,
        Boolean registrationAllowed,
        Boolean resetPasswordAllowed,
        Boolean rememberMe,
        Boolean verifyEmail,
        Integer ssoSessionIdleTimeoutSeconds,
        Integer ssoSessionMaxLifespanSeconds,
        Boolean bruteForceProtected,
        Integer failureFactor,
        Integer waitIncrementSeconds,
        Integer maxFailureWaitSeconds,
        Boolean revokeRefreshToken,
        Integer refreshTokenMaxReuse
) {

    /** The settings 0.1.3 had; the newer ones stay unset. */
    public RealmSettings(Boolean loginWithEmailAllowed, Boolean registrationAllowed,
                         Boolean resetPasswordAllowed, Boolean rememberMe, Boolean verifyEmail,
                         Integer ssoSessionIdleTimeoutSeconds, Integer ssoSessionMaxLifespanSeconds) {
        this(loginWithEmailAllowed, registrationAllowed, resetPasswordAllowed, rememberMe, verifyEmail,
                ssoSessionIdleTimeoutSeconds, ssoSessionMaxLifespanSeconds,
                null, null, null, null, null, null);
    }
}

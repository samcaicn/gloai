package android.security.keystore;

import java.security.InvalidKeyException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class UserPresenceUnavailableException extends InvalidKeyException {
    public UserPresenceUnavailableException() {
        super("No Strong Box available.");
    }

    public UserPresenceUnavailableException(String message) {
        super(message);
    }

    public UserPresenceUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}

package android.hardware.fingerprint;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.SystemProperties;
import android.util.Slog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public class FingerprintCallback {
    private static final boolean DEBUG_FINGER;
    public static final int REMOVE_ALL = 2;
    public static final int REMOVE_SINGLE = 1;
    private static final String TAG = "FingerprintCallback";
    private FingerprintManager.AuthenticationCallback mAuthenticationCallback;
    private FingerprintManager.CryptoObject mCryptoObject;
    private FingerprintManager.EnrollmentCallback mEnrollmentCallback;
    private FingerprintManager.FingerprintDetectionCallback mFingerprintDetectionCallback;
    private FingerprintManager.GenerateChallengeCallback mGenerateChallengeCallback;
    private FingerprintManager.RemovalCallback mRemovalCallback;
    private Fingerprint mRemoveFingerprint;
    private int mRemoveRequest;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public @interface RemoveRequest {
    }

    static {
        DEBUG_FINGER = SystemProperties.getBoolean("persist.sys.assert.panic", false) || SystemProperties.getBoolean("persist.sys.alwayson.enable", false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FingerprintCallback(FingerprintManager.AuthenticationCallback authenticationCallback, FingerprintManager.CryptoObject cryptoObject) {
        this.mAuthenticationCallback = authenticationCallback;
        this.mCryptoObject = cryptoObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FingerprintCallback(FingerprintManager.FingerprintDetectionCallback fingerprintDetectionCallback) {
        this.mFingerprintDetectionCallback = fingerprintDetectionCallback;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FingerprintCallback(FingerprintManager.EnrollmentCallback enrollmentCallback) {
        this.mEnrollmentCallback = enrollmentCallback;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FingerprintCallback(FingerprintManager.GenerateChallengeCallback generateChallengeCallback) {
        this.mGenerateChallengeCallback = generateChallengeCallback;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FingerprintCallback(FingerprintManager.RemovalCallback removalCallback, int removeRequest, Fingerprint removeFingerprint) {
        this.mRemovalCallback = removalCallback;
        this.mRemoveRequest = removeRequest;
        this.mRemoveFingerprint = removeFingerprint;
    }

    public void sendEnrollResult(int remaining) {
        if (this.mEnrollmentCallback != null) {
            if (DEBUG_FINGER) {
                Slog.d(TAG, "sendEnrollResult remaining:" + remaining);
            }
            this.mEnrollmentCallback.onEnrollmentProgress(remaining);
        }
    }

    public void sendRemovedResult(Fingerprint fingerprint, int remaining) {
        if (DEBUG_FINGER) {
            Slog.d(TAG, "sendRemovedResult callback start");
        }
        if (this.mRemovalCallback == null) {
            return;
        }
        if (this.mRemoveRequest == 1) {
            if (fingerprint == null) {
                Slog.e(TAG, "Received MSG_REMOVED, but fingerprint is null");
                return;
            }
            if (this.mRemoveFingerprint == null) {
                Slog.e(TAG, "Missing fingerprint");
                return;
            }
            int fingerId = fingerprint.getBiometricId();
            int reqFingerId = this.mRemoveFingerprint.getBiometricId();
            if (reqFingerId != 0 && fingerId != 0 && fingerId != reqFingerId) {
                Slog.w(TAG, "Finger id didn't match: " + fingerId + " != " + reqFingerId);
                return;
            }
        }
        this.mRemovalCallback.onRemovalSucceeded(fingerprint, remaining);
        if (DEBUG_FINGER) {
            Slog.d(TAG, "sendRemovedResult finish");
        }
    }

    public void sendAuthenticatedSucceeded(Fingerprint fingerprint, int userId, boolean isStrongBiometric) {
        if (this.mAuthenticationCallback == null) {
            Slog.e(TAG, "Authentication succeeded but callback is null.");
            return;
        }
        if (DEBUG_FINGER) {
            Slog.d(TAG, "sendAuthenticatedSucceeded callback start");
        }
        FingerprintManager.AuthenticationResult result = new FingerprintManager.AuthenticationResult(this.mCryptoObject, fingerprint, userId, isStrongBiometric);
        this.mAuthenticationCallback.onAuthenticationSucceeded(result);
        if (DEBUG_FINGER) {
            Slog.d(TAG, "sendAuthenticatedSucceeded finish");
        }
    }

    public void sendAuthenticatedFailed() {
        if (this.mAuthenticationCallback != null) {
            this.mAuthenticationCallback.onAuthenticationFailed();
        }
    }

    public void sendAcquiredResult(Context context, int acquireInfo, int vendorCode) {
        if (DEBUG_FINGER) {
            Slog.d(TAG, "sendAcquiredResult callback start");
        }
        if (this.mAuthenticationCallback != null) {
            this.mAuthenticationCallback.onAuthenticationAcquired(acquireInfo);
        }
        if (this.mEnrollmentCallback != null && acquireInfo != 7) {
            this.mEnrollmentCallback.onAcquired(acquireInfo == 0);
        }
        String msg = FingerprintManager.getAcquiredString(context, acquireInfo, vendorCode);
        if (msg == null) {
            return;
        }
        int clientInfo = acquireInfo == 6 ? vendorCode + 1000 : acquireInfo;
        if (this.mEnrollmentCallback != null) {
            this.mEnrollmentCallback.onEnrollmentHelp(clientInfo, msg);
        } else if (this.mAuthenticationCallback != null && acquireInfo != 7) {
            this.mAuthenticationCallback.onAuthenticationHelp(clientInfo, msg);
        }
        if (DEBUG_FINGER) {
            Slog.d(TAG, "sendAcquiredResult finish");
        }
    }

    public void sendErrorResult(Context context, int errMsgId, int vendorCode) {
        if (DEBUG_FINGER) {
            Slog.d(TAG, "sendErrorResult callback start");
        }
        int clientErrMsgId = errMsgId == 8 ? vendorCode + 1000 : errMsgId;
        if (this.mEnrollmentCallback != null) {
            this.mEnrollmentCallback.onEnrollmentError(clientErrMsgId, FingerprintManager.getErrorString(context, errMsgId, vendorCode));
        } else if (this.mAuthenticationCallback != null) {
            this.mAuthenticationCallback.onAuthenticationError(clientErrMsgId, FingerprintManager.getErrorString(context, errMsgId, vendorCode));
        } else if (this.mRemovalCallback != null) {
            this.mRemovalCallback.onRemovalError(this.mRemoveFingerprint, clientErrMsgId, FingerprintManager.getErrorString(context, errMsgId, vendorCode));
        } else if (this.mFingerprintDetectionCallback != null) {
            this.mFingerprintDetectionCallback.onDetectionError(errMsgId);
            this.mFingerprintDetectionCallback = null;
        }
        if (DEBUG_FINGER) {
            Slog.d(TAG, "sendErrorResult finish");
        }
    }

    public void sendChallengeGenerated(long challenge, int sensorId, int userId) {
        if (this.mGenerateChallengeCallback == null) {
            Slog.e(TAG, "sendChallengeGenerated, callback null");
        } else {
            this.mGenerateChallengeCallback.onChallengeGenerated(sensorId, userId, challenge);
        }
    }

    public void sendFingerprintDetected(int sensorId, int userId, boolean isStrongBiometric) {
        if (this.mFingerprintDetectionCallback == null) {
            Slog.e(TAG, "sendFingerprintDetected, callback null");
        } else {
            this.mFingerprintDetectionCallback.onFingerprintDetected(sensorId, userId, isStrongBiometric);
        }
    }

    public void sendUdfpsPointerDown(int sensorId) {
        if (this.mAuthenticationCallback == null) {
            Slog.e(TAG, "sendUdfpsPointerDown, callback null");
        } else {
            this.mAuthenticationCallback.onUdfpsPointerDown(sensorId);
        }
        if (this.mEnrollmentCallback != null) {
            this.mEnrollmentCallback.onUdfpsPointerDown(sensorId);
        }
    }

    public void sendUdfpsPointerUp(int sensorId) {
        if (this.mAuthenticationCallback == null) {
            Slog.e(TAG, "sendUdfpsPointerUp, callback null");
        } else {
            this.mAuthenticationCallback.onUdfpsPointerUp(sensorId);
        }
        if (this.mEnrollmentCallback != null) {
            this.mEnrollmentCallback.onUdfpsPointerUp(sensorId);
        }
    }

    public void sendUdfpsOverlayShown() {
        if (this.mEnrollmentCallback != null) {
            this.mEnrollmentCallback.onUdfpsOverlayShown();
        }
    }
}

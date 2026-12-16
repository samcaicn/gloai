package android.hardware.fingerprint;

import android.R;
import android.app.ActivityManager;
import android.content.Context;
import android.hardware.biometrics.BiometricAuthenticator;
import android.hardware.biometrics.BiometricFingerprintConstants;
import android.hardware.biometrics.BiometricStateListener;
import android.hardware.biometrics.BiometricTestSession;
import android.hardware.biometrics.IBiometricServiceLockoutResetCallback;
import android.hardware.biometrics.ITestSession;
import android.hardware.biometrics.ITestSessionCallback;
import android.hardware.biometrics.SensorProperties;
import android.hardware.biometrics.fingerprint.PointerContext;
import android.hardware.camera2.params.TonemapCurve;
import android.hardware.fingerprint.FingerprintAuthenticateOptions;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.IFingerprintAuthenticatorsRegisteredCallback;
import android.hardware.fingerprint.IFingerprintServiceReceiver;
import android.os.Binder;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.IBinder;
import android.os.IRemoteCallback;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.security.identity.IdentityCredential;
import android.security.identity.PresentationSession;
import android.util.Slog;
import com.android.internal.util.FrameworkStatsLog;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.security.Signature;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import system.ext.loader.core.ExtLoader;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public class FingerprintManager implements BiometricAuthenticator, BiometricFingerprintConstants {
    private static final boolean AIDL_SUPPORT;
    private static final boolean DEBUG_FINGER;
    public static final int ENROLL_ENROLL = 2;
    public static final int ENROLL_FIND_SENSOR = 1;
    private static final String KEYGUARD = "com.android.systemui";
    public static final int SENSOR_ID_ANY = -1;
    private static final String TAG = "FingerprintManager";
    public static final int UDFPS_UI_OVERLAY_SHOWN = 1;
    public static final int UDFPS_UI_READY = 2;
    private static IFingerprintManagerExt mFingerprintManagerExt;
    private final Context mContext;
    private float[] mEnrollStageThresholds;
    private HandlerExecutor mExecutor;
    private Handler mHandler;
    private final IFingerprintService mService;
    private final IBinder mToken = new Binder();
    private List<FingerprintSensorPropertiesInternal> mProps = new ArrayList();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public @interface EnrollReason {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public interface GenerateChallengeCallback {
        void onChallengeGenerated(int i, int i2, long j);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public @interface UdfpsUiEvent {
    }

    static {
        DEBUG_FINGER = SystemProperties.getBoolean("persist.sys.assert.panic", false) || SystemProperties.getBoolean("persist.sys.alwayson.enable", false);
        mFingerprintManagerExt = (IFingerprintManagerExt) ExtLoader.type(IFingerprintManagerExt.class).create();
        AIDL_SUPPORT = "1".equals(SystemProperties.get("vendor.fingerprint.aidl.support", "0")) || "vsoc_arm64".equals(SystemProperties.get("ro.soc.model"));
    }

    public List<SensorProperties> getSensorProperties() {
        List<SensorProperties> properties = new ArrayList<>();
        List<FingerprintSensorPropertiesInternal> internalProperties = getSensorPropertiesInternal();
        for (FingerprintSensorPropertiesInternal internalProp : internalProperties) {
            properties.add(FingerprintSensorProperties.from(internalProp));
        }
        return properties;
    }

    public BiometricTestSession createTestSession(int sensorId) {
        try {
            return new BiometricTestSession(this.mContext, sensorId, new BiometricTestSession.TestSessionProvider() { // from class: android.hardware.fingerprint.FingerprintManager$$ExternalSyntheticLambda1
                @Override // android.hardware.biometrics.BiometricTestSession.TestSessionProvider
                public final ITestSession createTestSession(Context context, int i, ITestSessionCallback iTestSessionCallback) {
                    ITestSession lambda$createTestSession$0;
                    lambda$createTestSession$0 = FingerprintManager.this.lambda$createTestSession$0(context, i, iTestSessionCallback);
                    return lambda$createTestSession$0;
                }
            });
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ITestSession lambda$createTestSession$0(Context context, int sensorId1, ITestSessionCallback callback) throws RemoteException {
        return this.mService.createTestSession(sensorId1, callback, context.getOpPackageName());
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    private class OnEnrollCancelListener implements CancellationSignal.OnCancelListener {
        private final long mAuthRequestId;

        private OnEnrollCancelListener(long id) {
            this.mAuthRequestId = id;
        }

        @Override // android.os.CancellationSignal.OnCancelListener
        public void onCancel() {
            Slog.d(FingerprintManager.TAG, "Cancel fingerprint enrollment requested for: " + this.mAuthRequestId);
            FingerprintManager.this.cancelEnrollment(this.mAuthRequestId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public class OnAuthenticationCancelListener implements CancellationSignal.OnCancelListener {
        private final long mAuthRequestId;

        OnAuthenticationCancelListener(long id) {
            this.mAuthRequestId = id;
        }

        @Override // android.os.CancellationSignal.OnCancelListener
        public void onCancel() {
            Slog.d(FingerprintManager.TAG, "Cancel fingerprint authentication requested for: " + this.mAuthRequestId);
            FingerprintManager.this.cancelAuthentication(this.mAuthRequestId);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    private class OnFingerprintDetectionCancelListener implements CancellationSignal.OnCancelListener {
        private final long mAuthRequestId;

        OnFingerprintDetectionCancelListener(long id) {
            this.mAuthRequestId = id;
        }

        @Override // android.os.CancellationSignal.OnCancelListener
        public void onCancel() {
            Slog.d(FingerprintManager.TAG, "Cancel fingerprint detect requested for: " + this.mAuthRequestId);
            FingerprintManager.this.cancelFingerprintDetect(this.mAuthRequestId);
        }
    }

    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static final class CryptoObject extends android.hardware.biometrics.CryptoObject {
        public CryptoObject(Signature signature) {
            super(signature);
        }

        public CryptoObject(Cipher cipher) {
            super(cipher);
        }

        public CryptoObject(Mac mac) {
            super(mac);
        }

        @Override // android.hardware.biometrics.CryptoObject
        public Signature getSignature() {
            return super.getSignature();
        }

        @Override // android.hardware.biometrics.CryptoObject
        public Cipher getCipher() {
            return super.getCipher();
        }

        @Override // android.hardware.biometrics.CryptoObject
        public Mac getMac() {
            return super.getMac();
        }

        @Override // android.hardware.biometrics.CryptoObject
        @Deprecated
        public IdentityCredential getIdentityCredential() {
            return super.getIdentityCredential();
        }

        @Override // android.hardware.biometrics.CryptoObject
        public PresentationSession getPresentationSession() {
            return super.getPresentationSession();
        }

        @Override // android.hardware.biometrics.CryptoObject
        public KeyAgreement getKeyAgreement() {
            return super.getKeyAgreement();
        }
    }

    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static class AuthenticationResult {
        private CryptoObject mCryptoObject;
        private Fingerprint mFingerprint;
        private boolean mIsStrongBiometric;
        private int mUserId;

        public AuthenticationResult(CryptoObject crypto, Fingerprint fingerprint, int userId, boolean isStrongBiometric) {
            this.mCryptoObject = crypto;
            this.mFingerprint = fingerprint;
            this.mUserId = userId;
            this.mIsStrongBiometric = isStrongBiometric;
        }

        public CryptoObject getCryptoObject() {
            return this.mCryptoObject;
        }

        public Fingerprint getFingerprint() {
            return this.mFingerprint;
        }

        public int getUserId() {
            return this.mUserId;
        }

        public boolean isStrongBiometric() {
            return this.mIsStrongBiometric;
        }
    }

    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static abstract class AuthenticationCallback extends BiometricAuthenticator.AuthenticationCallback {
        @Override // android.hardware.biometrics.BiometricAuthenticator.AuthenticationCallback
        public void onAuthenticationError(int errorCode, CharSequence errString) {
        }

        @Override // android.hardware.biometrics.BiometricAuthenticator.AuthenticationCallback
        public void onAuthenticationHelp(int helpCode, CharSequence helpString) {
        }

        public void onAuthenticationSucceeded(AuthenticationResult result) {
        }

        @Override // android.hardware.biometrics.BiometricAuthenticator.AuthenticationCallback
        public void onAuthenticationFailed() {
        }

        @Override // android.hardware.biometrics.BiometricAuthenticator.AuthenticationCallback
        public void onAuthenticationAcquired(int acquireInfo) {
        }

        public void onUdfpsPointerDown(int sensorId) {
        }

        public void onUdfpsPointerUp(int sensorId) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public interface FingerprintDetectionCallback {
        void onFingerprintDetected(int i, int i2, boolean z);

        default void onDetectionError(int errorMsgId) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static abstract class EnrollmentCallback {
        public void onEnrollmentError(int errMsgId, CharSequence errString) {
        }

        public void onEnrollmentHelp(int helpMsgId, CharSequence helpString) {
        }

        public void onEnrollmentProgress(int remaining) {
        }

        public void onAcquired(boolean isAcquiredGood) {
        }

        public void onUdfpsPointerDown(int sensorId) {
        }

        public void onUdfpsPointerUp(int sensorId) {
        }

        public void onUdfpsOverlayShown() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static abstract class RemovalCallback {
        public void onRemovalError(Fingerprint fp, int errMsgId, CharSequence errString) {
        }

        public void onRemovalSucceeded(Fingerprint fp, int remaining) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static abstract class LockoutResetCallback {
        public void onLockoutReset(int sensorId) {
        }
    }

    private void useHandler(Handler handler) {
        if (handler != null) {
            this.mHandler = handler;
            this.mExecutor = new HandlerExecutor(this.mHandler);
        } else if (this.mHandler != this.mContext.getMainThreadHandler()) {
            this.mHandler = this.mContext.getMainThreadHandler();
            this.mExecutor = new HandlerExecutor(this.mHandler);
        }
    }

    @Deprecated
    public void authenticate(CryptoObject crypto, CancellationSignal cancel, int flags, AuthenticationCallback callback, Handler handler) {
        authenticate(crypto, cancel, callback, handler, -1, this.mContext.getUserId(), flags);
    }

    @Deprecated
    public void authenticate(CryptoObject crypto, CancellationSignal cancel, AuthenticationCallback callback, Handler handler, int userId) {
        authenticate(crypto, cancel, callback, handler, -1, userId, 0);
    }

    @Deprecated
    public void authenticate(CryptoObject crypto, CancellationSignal cancel, AuthenticationCallback callback, Handler handler, int sensorId, int userId, int flags) {
        authenticate(crypto, cancel, callback, handler, new FingerprintAuthenticateOptions.Builder().setSensorId(sensorId).setUserId(userId).setIgnoreEnrollmentState(flags != 0).build());
    }

    public void authenticate(CryptoObject crypto, CancellationSignal cancel, AuthenticationCallback callback, Handler handler, FingerprintAuthenticateOptions options) {
        FingerprintCallback fingerprintCallback;
        FrameworkStatsLog.write(356, 1, this.mContext.getApplicationInfo().uid, this.mContext.getApplicationInfo().targetSdkVersion);
        if (callback == null) {
            throw new IllegalArgumentException("Must supply an authentication callback");
        }
        if (cancel != null && cancel.isCanceled()) {
            Slog.w(TAG, "authentication already canceled");
            return;
        }
        options.setOpPackageName(this.mContext.getOpPackageName());
        options.setAttributionTag(this.mContext.getAttributionTag());
        if (DEBUG_FINGER) {
            Slog.d(TAG, "FingerSensor:" + options.getSensorId() + " called authentication in user:" + options.getUserId() + " by " + this.mContext.getOpPackageName() + " ignoreEnrollmentState:" + options.isIgnoreEnrollmentState());
        }
        if (this.mService != null) {
            try {
                fingerprintCallback = new FingerprintCallback(callback, crypto);
            } catch (RemoteException e) {
                e = e;
            }
            try {
                useHandler(handler);
                long operationId = crypto != null ? crypto.getOpId() : 0L;
                long authId = this.mService.authenticate(this.mToken, operationId, new FingerprintServiceReceiver(fingerprintCallback), options);
                if (cancel != null) {
                    cancel.setOnCancelListener(new OnAuthenticationCancelListener(authId));
                }
            } catch (RemoteException e2) {
                e = e2;
                Slog.w(TAG, "Remote exception while authenticating: ", e);
                callback.onAuthenticationError(1, getErrorString(this.mContext, 1, 0));
            }
        }
    }

    public void detectFingerprint(CancellationSignal cancel, FingerprintDetectionCallback callback, FingerprintAuthenticateOptions options) {
        if (this.mService == null) {
            return;
        }
        if (cancel.isCanceled()) {
            Slog.w(TAG, "Detection already cancelled");
            return;
        }
        options.setOpPackageName(this.mContext.getOpPackageName());
        options.setAttributionTag(this.mContext.getAttributionTag());
        FingerprintCallback fingerprintCallback = new FingerprintCallback(callback);
        try {
            boolean shouldCallback = KEYGUARD.equals(this.mContext.getOpPackageName()) && !AIDL_SUPPORT;
            if (DEBUG_FINGER) {
                Slog.d(TAG, "detectFingerprint in user:" + options.getUserId() + " called by " + this.mContext.getOpPackageName() + " shouldCallback: " + shouldCallback);
            }
            long authId = this.mService.detectFingerprint(this.mToken, shouldCallback ? new FingerprintServiceReceiver(fingerprintCallback) : null, options);
            cancel.setOnCancelListener(new OnFingerprintDetectionCancelListener(authId));
        } catch (RemoteException e) {
            Slog.w(TAG, "Remote exception when requesting finger detect", e);
        }
    }

    public void setIgnoreDisplayTouches(long requestId, int sensorId, boolean ignoreTouch) {
        if (this.mService == null) {
            Slog.w(TAG, "setIgnoreDisplayTouches: no fingerprint service");
            return;
        }
        try {
            this.mService.setIgnoreDisplayTouches(requestId, sensorId, ignoreTouch);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void enroll(byte[] hardwareAuthToken, CancellationSignal cancel, int userId, EnrollmentCallback callback, int enrollReason, FingerprintEnrollOptions options) {
        int userId2;
        if (userId != -2) {
            userId2 = userId;
        } else {
            userId2 = getCurrentUserId();
        }
        if (callback == null) {
            throw new IllegalArgumentException("Must supply an enrollment callback");
        }
        if (cancel != null && cancel.isCanceled()) {
            Slog.w(TAG, "enrollment already canceled");
            return;
        }
        if (DEBUG_FINGER) {
            Slog.d(TAG, "enroll in user:" + userId2 + " called by " + this.mContext.getOpPackageName());
        }
        if (hardwareAuthToken == null) {
            callback.onEnrollmentError(2, getErrorString(this.mContext, 2, 0));
            return;
        }
        if (this.mService != null) {
            try {
                FingerprintCallback fingerprintCallback = new FingerprintCallback(callback);
                long enrollId = this.mService.enroll(this.mToken, hardwareAuthToken, userId2, new FingerprintServiceReceiver(fingerprintCallback), this.mContext.getOpPackageName(), enrollReason, options);
                if (cancel != null) {
                    cancel.setOnCancelListener(new OnEnrollCancelListener(enrollId));
                }
            } catch (RemoteException e) {
                Slog.w(TAG, "Remote exception in enroll: ", e);
                callback.onEnrollmentError(1, getErrorString(this.mContext, 1, 0));
            }
        }
    }

    public void generateChallenge(int sensorId, int userId, GenerateChallengeCallback callback) {
        if (DEBUG_FINGER) {
            Slog.d(TAG, "FingerSensor:" + sensorId + " called generateChallenge in user:" + userId + " by " + this.mContext.getOpPackageName());
        }
        if (this.mService != null) {
            try {
                FingerprintCallback fingerprintCallback = new FingerprintCallback(callback);
                this.mService.generateChallenge(this.mToken, sensorId, userId, new FingerprintServiceReceiver(fingerprintCallback), this.mContext.getOpPackageName());
            } catch (RemoteException e) {
                Slog.w(TAG, "Remote exception in generateChallenge: ", e);
            }
        }
    }

    public void generateChallenge(int userId, GenerateChallengeCallback callback) {
        FingerprintSensorPropertiesInternal sensorProps = getFirstFingerprintSensor();
        if (sensorProps == null) {
            Slog.e(TAG, "No sensors");
        } else {
            generateChallenge(sensorProps.sensorId, userId, callback);
        }
    }

    public void revokeChallenge(int userId, long challenge) {
        if (this.mService != null) {
            try {
                FingerprintSensorPropertiesInternal sensorProps = getFirstFingerprintSensor();
                if (sensorProps == null) {
                    Slog.e(TAG, "No sensors");
                    return;
                }
                if (DEBUG_FINGER) {
                    Slog.d(TAG, "FingerSensor:" + sensorProps.sensorId + " called revokeChallenge in user:" + userId + " by " + this.mContext.getOpPackageName());
                }
                this.mService.revokeChallenge(this.mToken, sensorProps.sensorId, userId, this.mContext.getOpPackageName(), challenge);
            } catch (RemoteException e) {
                Slog.w(TAG, "Remote exception in revokeChallenge: ", e);
            }
        }
    }

    public void resetLockout(int sensorId, int userId, byte[] hardwareAuthToken) {
        if (DEBUG_FINGER) {
            Slog.d(TAG, "resetLockout in user:" + userId + " called by " + this.mContext.getOpPackageName() + " sensorId: " + sensorId);
        }
        if (this.mService != null) {
            try {
                this.mService.resetLockout(this.mToken, sensorId, userId, hardwareAuthToken, this.mContext.getOpPackageName());
            } catch (RemoteException e) {
                Slog.w(TAG, "Remote exception in resetLockout: ", e);
            }
        }
    }

    public void remove(Fingerprint fp, int userId, RemovalCallback callback) {
        if (this.mService != null) {
            try {
                if (DEBUG_FINGER) {
                    Slog.d(TAG, "remove in user:" + userId + " fp " + fp.getBiometricId() + " called by " + this.mContext.getOpPackageName());
                }
                FingerprintCallback fingerprintCallback = new FingerprintCallback(callback, 1, fp);
                this.mService.remove(this.mToken, fp.getBiometricId(), userId, new FingerprintServiceReceiver(fingerprintCallback), this.mContext.getOpPackageName());
            } catch (RemoteException e) {
                Slog.w(TAG, "Remote exception in remove: ", e);
            }
        }
    }

    public void removeAll(int userId, RemovalCallback callback) {
        if (this.mService != null) {
            try {
                FingerprintCallback fingerprintCallback = new FingerprintCallback(callback, 2, null);
                this.mService.removeAll(this.mToken, userId, new FingerprintServiceReceiver(fingerprintCallback), this.mContext.getOpPackageName());
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    }

    public void rename(int fpId, int userId, String newName) {
        if (DEBUG_FINGER) {
            Slog.d(TAG, "rename name:" + newName + "fpId:" + fpId + " in user:" + userId + " called by " + this.mContext.getOpPackageName());
        }
        if (this.mService != null) {
            try {
                this.mService.rename(fpId, userId, newName);
                return;
            } catch (RemoteException e) {
                Slog.w(TAG, "Remote exception in rename: ", e);
                return;
            }
        }
        Slog.w(TAG, "rename(): Service not connected!");
    }

    public List<Fingerprint> getEnrolledFingerprints(int userId) {
        if (this.mService != null) {
            try {
                return this.mService.getEnrolledFingerprints(userId, this.mContext.getOpPackageName(), this.mContext.getAttributionTag());
            } catch (RemoteException e) {
                Slog.w(TAG, "Remote exception in getEnrolledFingerprints: ", e);
                return null;
            }
        }
        return null;
    }

    public List<Fingerprint> getEnrolledFingerprints() {
        return getEnrolledFingerprints(this.mContext.getUserId());
    }

    public boolean hasEnrolledTemplates() {
        return hasEnrolledFingerprints();
    }

    public boolean hasEnrolledTemplates(int userId) {
        return hasEnrolledFingerprints(userId);
    }

    public void setUdfpsOverlayController(IUdfpsOverlayController controller) {
        if (this.mService == null) {
            Slog.w(TAG, "setUdfpsOverlayController: no fingerprint service");
            return;
        }
        try {
            this.mService.setUdfpsOverlayController(controller);
        } catch (RemoteException e) {
            Slog.w(TAG, "Remote exception in setUdfpsOverlayController: ", e);
        }
    }

    public void registerBiometricStateListener(BiometricStateListener listener) {
        try {
            this.mService.registerBiometricStateListener(listener);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void onPointerDown(long requestId, int sensorId, int x, int y, float minor, float major) {
        if (this.mService == null) {
            Slog.w(TAG, "onPointerDown: no fingerprint service");
            return;
        }
        PointerContext pc = new PointerContext();
        pc.x = x;
        pc.y = y;
        pc.minor = minor;
        pc.major = major;
        try {
            this.mService.onPointerDown(requestId, sensorId, pc);
        } catch (RemoteException e) {
            Slog.w(TAG, "Remote exception in onPointerDown: ", e);
        }
    }

    public void onPointerUp(long requestId, int sensorId) {
        if (this.mService == null) {
            Slog.w(TAG, "onPointerUp: no fingerprint service");
            return;
        }
        PointerContext pc = new PointerContext();
        try {
            this.mService.onPointerUp(requestId, sensorId, pc);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void onPointerDown(long requestId, int sensorId, int pointerId, float x, float y, float minor, float major, float orientation, long time, long gestureStart, boolean isAod) {
        if (this.mService == null) {
            Slog.w(TAG, "onPointerDown: no fingerprint service");
            return;
        }
        PointerContext pc = new PointerContext();
        pc.pointerId = pointerId;
        pc.x = x;
        pc.y = y;
        pc.minor = minor;
        pc.major = major;
        pc.orientation = orientation;
        pc.time = time;
        pc.gestureStart = gestureStart;
        pc.isAod = isAod;
        try {
            try {
                this.mService.onPointerDown(requestId, sensorId, pc);
            } catch (RemoteException e) {
                e = e;
                throw e.rethrowFromSystemServer();
            }
        } catch (RemoteException e2) {
            e = e2;
        }
    }

    public void onPointerUp(long requestId, int sensorId, int pointerId, float x, float y, float minor, float major, float orientation, long time, long gestureStart, boolean isAod) {
        if (this.mService == null) {
            Slog.w(TAG, "onPointerUp: no fingerprint service");
            return;
        }
        PointerContext pc = new PointerContext();
        pc.pointerId = pointerId;
        pc.x = x;
        pc.y = y;
        pc.minor = minor;
        pc.major = major;
        pc.orientation = orientation;
        pc.time = time;
        pc.gestureStart = gestureStart;
        pc.isAod = isAod;
        try {
            try {
                this.mService.onPointerUp(requestId, sensorId, pc);
            } catch (RemoteException e) {
                e = e;
                Slog.w(TAG, "Remote exception in onPointerUp: ", e);
            }
        } catch (RemoteException e2) {
            e = e2;
        }
    }

    public void onUdfpsUiEvent(int event, long requestId, int sensorId) {
        if (this.mService == null) {
            Slog.w(TAG, "onUdfpsUiEvent: no fingerprint service");
            return;
        }
        try {
            this.mService.onUdfpsUiEvent(event, requestId, sensorId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void onPowerPressed() {
        Slog.i(TAG, "onPowerPressed");
        this.mExecutor.execute(new Runnable() { // from class: android.hardware.fingerprint.FingerprintManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                FingerprintManager.this.lambda$onPowerPressed$1();
            }
        });
    }

    @Deprecated
    public boolean hasEnrolledFingerprints() {
        FrameworkStatsLog.write(356, 2, this.mContext.getApplicationInfo().uid, this.mContext.getApplicationInfo().targetSdkVersion);
        return hasEnrolledFingerprints(UserHandle.myUserId());
    }

    public boolean hasEnrolledFingerprints(int userId) {
        if (this.mService != null) {
            try {
                return this.mService.hasEnrolledFingerprintsDeprecated(userId, this.mContext.getOpPackageName(), this.mContext.getAttributionTag());
            } catch (RemoteException e) {
                Slog.w(TAG, "Remote exception in hasEnrolledFingerprints: ", e);
                return false;
            }
        }
        return false;
    }

    @Deprecated
    public boolean isHardwareDetected() {
        if (DEBUG_FINGER) {
            Slog.d(TAG, "isHardwareDetected called by " + this.mContext.getOpPackageName());
        }
        FrameworkStatsLog.write(356, 3, this.mContext.getApplicationInfo().uid, this.mContext.getApplicationInfo().targetSdkVersion);
        if (this.mService != null) {
            try {
                return this.mService.isHardwareDetectedDeprecated(this.mContext.getOpPackageName(), this.mContext.getAttributionTag());
            } catch (RemoteException e) {
                Slog.w(TAG, "Remote exception in isHardwareDetected: ", e);
                return false;
            }
        }
        Slog.w(TAG, "isFingerprintHardwareDetected(): Service not connected!");
        return false;
    }

    public List<FingerprintSensorPropertiesInternal> getSensorPropertiesInternal() {
        try {
            if (this.mProps.isEmpty() && this.mService != null) {
                return this.mService.getSensorPropertiesInternal(this.mContext.getOpPackageName());
            }
            return this.mProps;
        } catch (RemoteException e) {
            Slog.w(TAG, "Remote exception in getSensorPropertiesInternal: ", e);
            return null;
        }
    }

    public boolean isPowerbuttonFps() {
        FingerprintSensorPropertiesInternal sensorProps = getFirstFingerprintSensor();
        return sensorProps != null && sensorProps.sensorType == 4;
    }

    public void addAuthenticatorsRegisteredCallback(IFingerprintAuthenticatorsRegisteredCallback callback) {
        if (this.mService != null) {
            try {
                this.mService.addAuthenticatorsRegisteredCallback(callback);
                return;
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        Slog.w(TAG, "addProvidersAvailableCallback(): Service not connected!");
    }

    public int getLockoutModeForUser(int sensorId, int userId) {
        if (this.mService != null) {
            try {
                return this.mService.getLockoutModeForUser(sensorId, userId);
            } catch (RemoteException e) {
                e.rethrowFromSystemServer();
                return 0;
            }
        }
        return 0;
    }

    public void scheduleWatchdog() {
        try {
            this.mService.scheduleWatchdog();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void addLockoutResetCallback(LockoutResetCallback callback) {
        if (this.mService != null) {
            try {
                PowerManager powerManager = (PowerManager) this.mContext.getSystemService(PowerManager.class);
                this.mService.addLockoutResetCallback(new AnonymousClass1(powerManager, callback), this.mContext.getOpPackageName());
                return;
            } catch (RemoteException e) {
                Slog.w(TAG, "Remote exception in addLockoutResetCallback: ", e);
                return;
            }
        }
        Slog.w(TAG, "addLockoutResetCallback(): Service not connected!");
    }

    /* renamed from: android.hardware.fingerprint.FingerprintManager$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    class AnonymousClass1 extends IBiometricServiceLockoutResetCallback.Stub {
        final /* synthetic */ LockoutResetCallback val$callback;
        final /* synthetic */ PowerManager val$powerManager;

        AnonymousClass1(PowerManager powerManager, LockoutResetCallback lockoutResetCallback) {
            this.val$powerManager = powerManager;
            this.val$callback = lockoutResetCallback;
        }

        @Override // android.hardware.biometrics.IBiometricServiceLockoutResetCallback
        public void onLockoutReset(final int sensorId, IRemoteCallback serverCallback) throws RemoteException {
            try {
                final PowerManager.WakeLock wakeLock = this.val$powerManager.newWakeLock(1, "lockoutResetCallback");
                wakeLock.acquire();
                Handler handler = FingerprintManager.this.mHandler;
                final LockoutResetCallback lockoutResetCallback = this.val$callback;
                handler.post(new Runnable() { // from class: android.hardware.fingerprint.FingerprintManager$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        FingerprintManager.AnonymousClass1.lambda$onLockoutReset$0(FingerprintManager.LockoutResetCallback.this, sensorId, wakeLock);
                    }
                });
            } finally {
                serverCallback.sendResult((Bundle) null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onLockoutReset$0(LockoutResetCallback callback, int sensorId, PowerManager.WakeLock wakeLock) {
            try {
                callback.onLockoutReset(sensorId);
            } finally {
                wakeLock.release();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sendPowerPressed, reason: merged with bridge method [inline-methods] */
    public void lambda$onPowerPressed$1() {
        try {
            this.mService.onPowerPressed();
        } catch (RemoteException e) {
            Slog.e(TAG, "Error sending power press", e);
        }
    }

    public FingerprintManager(Context context, IFingerprintService service) {
        this.mContext = context;
        this.mService = service;
        if (this.mService == null) {
            Slog.v(TAG, "FingerprintService was null");
        }
        if (context.checkCallingOrSelfPermission("android.permission.USE_BIOMETRIC_INTERNAL") == 0) {
            addAuthenticatorsRegisteredCallback(new IFingerprintAuthenticatorsRegisteredCallback.Stub() { // from class: android.hardware.fingerprint.FingerprintManager.2
                @Override // android.hardware.fingerprint.IFingerprintAuthenticatorsRegisteredCallback
                public void onAllAuthenticatorsRegistered(List<FingerprintSensorPropertiesInternal> sensors) {
                    FingerprintManager.this.mProps = sensors;
                }
            });
        }
        this.mHandler = context.getMainThreadHandler();
        this.mExecutor = new HandlerExecutor(this.mHandler);
    }

    private int getCurrentUserId() {
        try {
            return ActivityManager.getService().getCurrentUser().id;
        } catch (RemoteException e) {
            Slog.w(TAG, "Remote exception in getCurrentUserId: ", e);
            return 0;
        }
    }

    private FingerprintSensorPropertiesInternal getFirstFingerprintSensor() {
        List<FingerprintSensorPropertiesInternal> allSensors = getSensorPropertiesInternal();
        if (allSensors.isEmpty()) {
            return null;
        }
        return allSensors.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelEnrollment(long requestId) {
        if (DEBUG_FINGER) {
            Slog.d(TAG, "cancelEnrollment called by " + this.mContext.getOpPackageName());
        }
        if (this.mService != null) {
            try {
                this.mService.cancelEnrollment(this.mToken, requestId);
            } catch (RemoteException e) {
                Slog.w(TAG, "Remote exception in cancelEnrollment: ", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelAuthentication(long requestId) {
        if (DEBUG_FINGER) {
            Slog.d(TAG, "cancelAuthentication called by " + this.mContext.getOpPackageName());
        }
        if (this.mService != null) {
            try {
                this.mService.cancelAuthentication(this.mToken, this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), requestId);
            } catch (RemoteException e) {
                Slog.w(TAG, "Remote exception in cancelAuthentication: ", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelFingerprintDetect(long requestId) {
        if (this.mService == null) {
            return;
        }
        if (DEBUG_FINGER) {
            Slog.d(TAG, "cancelFingerprintDetect called by " + this.mContext.getOpPackageName());
        }
        try {
            this.mService.cancelFingerprintDetect(this.mToken, this.mContext.getOpPackageName(), requestId);
        } catch (RemoteException e) {
            Slog.w(TAG, "Remote exception in cancelFingerprintDetect: ", e);
        }
    }

    public int getEnrollStageCount() {
        if (this.mEnrollStageThresholds == null) {
            this.mEnrollStageThresholds = createEnrollStageThresholds(this.mContext);
        }
        return this.mEnrollStageThresholds.length + 1;
    }

    public float getEnrollStageThreshold(int index) {
        if (this.mEnrollStageThresholds == null) {
            this.mEnrollStageThresholds = createEnrollStageThresholds(this.mContext);
        }
        if (index < 0 || index > this.mEnrollStageThresholds.length) {
            Slog.w(TAG, "Unsupported enroll stage index: " + index);
            if (index < 0) {
                return TonemapCurve.LEVEL_BLACK;
            }
            return 1.0f;
        }
        if (index == this.mEnrollStageThresholds.length) {
            return 1.0f;
        }
        return this.mEnrollStageThresholds[index];
    }

    private float[] createEnrollStageThresholds(Context context) {
        String[] enrollStageThresholdStrings;
        if (isPowerbuttonFps()) {
            enrollStageThresholdStrings = context.getResources().getStringArray(17236162);
        } else {
            enrollStageThresholdStrings = context.getResources().getStringArray(17236185);
        }
        float[] enrollStageThresholds = new float[enrollStageThresholdStrings.length];
        for (int i = 0; i < enrollStageThresholds.length; i++) {
            enrollStageThresholds[i] = Float.parseFloat(enrollStageThresholdStrings[i]);
        }
        return enrollStageThresholds;
    }

    public static String getErrorString(Context context, int errMsg, int vendorCode) {
        switch (errMsg) {
            case 1:
                return context.getString(R.string.lockscreen_failed_attempts_now_wiping);
            case 2:
                return context.getString(R.string.lockscreen_glogin_username_hint);
            case 3:
                return context.getString(R.string.lockscreen_glogin_too_many_attempts);
            case 4:
                return context.getString(R.string.lockscreen_glogin_instructions);
            case 5:
                return context.getString(R.string.lockscreen_failed_attempts_almost_glogin);
            case 7:
                return context.getString(R.string.lockscreen_glogin_account_recovery_hint);
            case 8:
                String[] msgArray = context.getResources().getStringArray(17236212);
                if (vendorCode < msgArray.length) {
                    return msgArray[vendorCode];
                }
                break;
            case 9:
                return context.getString(R.string.lockscreen_glogin_checking_password);
            case 10:
                return context.getString(R.string.lockscreen_instructions_when_pattern_disabled);
            case 11:
                return context.getString(R.string.lockscreen_glogin_forgot_pattern);
            case 12:
                return context.getString(R.string.lockscreen_forgot_pattern_button_text);
            case 15:
                return context.getString(R.string.lockscreen_glogin_submit_button);
            case 18:
                return context.getString(R.string.lockscreen_failed_attempts_almost_at_wipe);
            case 19:
                return context.getString(R.string.lockscreen_glogin_password_hint);
        }
        Slog.w(TAG, "Invalid error message: " + errMsg + ", " + vendorCode);
        return context.getString(R.string.lockscreen_instructions_when_pattern_enabled);
    }

    public static String getAcquiredString(Context context, int acquireInfo, int vendorCode) {
        switch (acquireInfo) {
            case 0:
                return null;
            case 1:
                return context.getString(R.string.location_changed_notification_text);
            case 2:
                return context.getString(R.string.locale_search_menu);
            case 3:
                return context.getString(R.string.leave_accessibility_shortcut_on);
            case 4:
                return context.getString(R.string.lock_to_app_unlock_password);
            case 5:
                return context.getString(R.string.lock_pattern_view_aspect);
            case 6:
                String[] msgArray = context.getResources().getStringArray(17236211);
                if (vendorCode < msgArray.length) {
                    return msgArray[vendorCode];
                }
                break;
            case 7:
                return null;
            case 9:
                return context.getString(R.string.locale_replacement);
            case 10:
                return context.getString(R.string.location_service);
            case 11:
                return context.getString(R.string.location_changed_notification_title);
        }
        String mAcquireString = mFingerprintManagerExt.getAcquiredString(acquireInfo, vendorCode);
        if (mAcquireString != null) {
            return mAcquireString;
        }
        Slog.w(TAG, "Invalid acquired message: " + acquireInfo + ", " + vendorCode);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public class FingerprintServiceReceiver extends IFingerprintServiceReceiver.Stub {
        private final FingerprintCallback mFingerprintCallback;

        FingerprintServiceReceiver(FingerprintCallback fingerprintCallback) {
            this.mFingerprintCallback = fingerprintCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onEnrollResult$0(int remaining) {
            this.mFingerprintCallback.sendEnrollResult(remaining);
        }

        @Override // android.hardware.fingerprint.IFingerprintServiceReceiver
        public void onEnrollResult(Fingerprint fp, final int remaining) {
            FingerprintManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.fingerprint.FingerprintManager$FingerprintServiceReceiver$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    FingerprintManager.FingerprintServiceReceiver.this.lambda$onEnrollResult$0(remaining);
                }
            });
        }

        @Override // android.hardware.fingerprint.IFingerprintServiceReceiver
        public void onAcquired(final int acquireInfo, final int vendorCode) {
            if (FingerprintManager.DEBUG_FINGER) {
                Slog.d(FingerprintManager.TAG, "onAcquired acquireInfo: " + acquireInfo);
            }
            FingerprintManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.fingerprint.FingerprintManager$FingerprintServiceReceiver$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    FingerprintManager.FingerprintServiceReceiver.this.lambda$onAcquired$1(acquireInfo, vendorCode);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAcquired$1(int acquireInfo, int vendorCode) {
            this.mFingerprintCallback.sendAcquiredResult(FingerprintManager.this.mContext, acquireInfo, vendorCode);
        }

        @Override // android.hardware.fingerprint.IFingerprintServiceReceiver
        public void onAuthenticationSucceeded(final Fingerprint fp, final int userId, final boolean isStrongBiometric) {
            if (FingerprintManager.DEBUG_FINGER) {
                Slog.d(FingerprintManager.TAG, "onAuthenticationSucceeded userId: " + userId + " ,PackageName: " + FingerprintManager.this.mContext.getOpPackageName());
            }
            if (FingerprintManager.KEYGUARD.equals(FingerprintManager.this.mContext.getOpPackageName())) {
                this.mFingerprintCallback.sendAuthenticatedSucceeded(fp, userId, isStrongBiometric);
            } else {
                FingerprintManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.fingerprint.FingerprintManager$FingerprintServiceReceiver$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        FingerprintManager.FingerprintServiceReceiver.this.lambda$onAuthenticationSucceeded$2(fp, userId, isStrongBiometric);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAuthenticationSucceeded$2(Fingerprint fp, int userId, boolean isStrongBiometric) {
            this.mFingerprintCallback.sendAuthenticatedSucceeded(fp, userId, isStrongBiometric);
        }

        @Override // android.hardware.fingerprint.IFingerprintServiceReceiver
        public void onFingerprintDetected(final int sensorId, final int userId, final boolean isStrongBiometric) {
            if (FingerprintManager.DEBUG_FINGER) {
                Slog.d(FingerprintManager.TAG, "onFingerprintDetected userId: " + userId + " ,PackageName: " + FingerprintManager.this.mContext.getOpPackageName());
            }
            FingerprintManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.fingerprint.FingerprintManager$FingerprintServiceReceiver$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    FingerprintManager.FingerprintServiceReceiver.this.lambda$onFingerprintDetected$3(sensorId, userId, isStrongBiometric);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFingerprintDetected$3(int sensorId, int userId, boolean isStrongBiometric) {
            this.mFingerprintCallback.sendFingerprintDetected(sensorId, userId, isStrongBiometric);
        }

        @Override // android.hardware.fingerprint.IFingerprintServiceReceiver
        public void onAuthenticationFailed() {
            if (FingerprintManager.DEBUG_FINGER) {
                Slog.d(FingerprintManager.TAG, "onAuthenticationFailed");
            }
            HandlerExecutor handlerExecutor = FingerprintManager.this.mExecutor;
            final FingerprintCallback fingerprintCallback = this.mFingerprintCallback;
            Objects.requireNonNull(fingerprintCallback);
            handlerExecutor.execute(new Runnable() { // from class: android.hardware.fingerprint.FingerprintManager$FingerprintServiceReceiver$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    FingerprintCallback.this.sendAuthenticatedFailed();
                }
            });
        }

        @Override // android.hardware.fingerprint.IFingerprintServiceReceiver
        public void onError(final int error, final int vendorCode) {
            if (FingerprintManager.DEBUG_FINGER) {
                Slog.d(FingerprintManager.TAG, "onError userId: " + error + " vendorCode: " + vendorCode + " ,PackageName: " + FingerprintManager.this.mContext.getOpPackageName());
            }
            FingerprintManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.fingerprint.FingerprintManager$FingerprintServiceReceiver$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    FingerprintManager.FingerprintServiceReceiver.this.lambda$onError$4(error, vendorCode);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onError$4(int error, int vendorCode) {
            this.mFingerprintCallback.sendErrorResult(FingerprintManager.this.mContext, error, vendorCode);
        }

        @Override // android.hardware.fingerprint.IFingerprintServiceReceiver
        public void onRemoved(final Fingerprint fp, final int remaining) {
            if (FingerprintManager.DEBUG_FINGER) {
                Slog.d(FingerprintManager.TAG, "onRemoved remaining: " + remaining);
            }
            FingerprintManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.fingerprint.FingerprintManager$FingerprintServiceReceiver$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    FingerprintManager.FingerprintServiceReceiver.this.lambda$onRemoved$5(fp, remaining);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRemoved$5(Fingerprint fp, int remaining) {
            this.mFingerprintCallback.sendRemovedResult(fp, remaining);
        }

        @Override // android.hardware.fingerprint.IFingerprintServiceReceiver
        public void onChallengeGenerated(final int sensorId, final int userId, final long challenge) {
            if (FingerprintManager.DEBUG_FINGER) {
                Slog.d(FingerprintManager.TAG, "onChallengeGenerated challenge: " + challenge + " userId:" + userId + " sensorId:" + sensorId + " ,PackageName: " + FingerprintManager.this.mContext.getOpPackageName());
            }
            FingerprintManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.fingerprint.FingerprintManager$FingerprintServiceReceiver$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    FingerprintManager.FingerprintServiceReceiver.this.lambda$onChallengeGenerated$6(challenge, sensorId, userId);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onChallengeGenerated$6(long challenge, int sensorId, int userId) {
            this.mFingerprintCallback.sendChallengeGenerated(challenge, sensorId, userId);
        }

        @Override // android.hardware.fingerprint.IFingerprintServiceReceiver
        public void onUdfpsPointerDown(final int sensorId) {
            if (FingerprintManager.DEBUG_FINGER) {
                Slog.d(FingerprintManager.TAG, "onUdfpsPointerDown sensorId: " + sensorId);
            }
            FingerprintManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.fingerprint.FingerprintManager$FingerprintServiceReceiver$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    FingerprintManager.FingerprintServiceReceiver.this.lambda$onUdfpsPointerDown$7(sensorId);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onUdfpsPointerDown$7(int sensorId) {
            this.mFingerprintCallback.sendUdfpsPointerDown(sensorId);
        }

        @Override // android.hardware.fingerprint.IFingerprintServiceReceiver
        public void onUdfpsPointerUp(final int sensorId) {
            if (FingerprintManager.DEBUG_FINGER) {
                Slog.d(FingerprintManager.TAG, "onUdfpsPointerUp sensorId: " + sensorId);
            }
            FingerprintManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.fingerprint.FingerprintManager$FingerprintServiceReceiver$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    FingerprintManager.FingerprintServiceReceiver.this.lambda$onUdfpsPointerUp$8(sensorId);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onUdfpsPointerUp$8(int sensorId) {
            this.mFingerprintCallback.sendUdfpsPointerUp(sensorId);
        }

        @Override // android.hardware.fingerprint.IFingerprintServiceReceiver
        public void onUdfpsOverlayShown() {
            if (FingerprintManager.DEBUG_FINGER) {
                Slog.d(FingerprintManager.TAG, "onUdfpsOverlayShown");
            }
            HandlerExecutor handlerExecutor = FingerprintManager.this.mExecutor;
            final FingerprintCallback fingerprintCallback = this.mFingerprintCallback;
            Objects.requireNonNull(fingerprintCallback);
            handlerExecutor.execute(new Runnable() { // from class: android.hardware.fingerprint.FingerprintManager$FingerprintServiceReceiver$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    FingerprintCallback.this.sendUdfpsOverlayShown();
                }
            });
        }
    }
}

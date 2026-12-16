package android.hardware.face;

import android.R;
import android.content.Context;
import android.hardware.biometrics.BiometricAuthenticator;
import android.hardware.biometrics.BiometricStateListener;
import android.hardware.biometrics.CryptoObject;
import android.hardware.biometrics.IBiometricServiceLockoutResetCallback;
import android.hardware.face.FaceAuthenticateOptions;
import android.hardware.face.FaceEnrollOptions;
import android.hardware.face.FaceManager;
import android.hardware.face.IFaceAuthenticatorsRegisteredCallback;
import android.hardware.face.IFaceServiceReceiver;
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
import android.os.Trace;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.Slog;
import android.view.Surface;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public class FaceManager implements BiometricAuthenticator {
    private static final boolean DEBUG_FACE = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final String TAG = "FaceManager";
    private final Context mContext;
    private HandlerExecutor mExecutor;
    private Handler mHandler;
    private final IFaceService mService;
    private final IBinder mToken = new Binder();
    private List<FaceSensorPropertiesInternal> mProps = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public interface GenerateChallengeCallback {
        void onGenerateChallengeResult(int i, int i2, long j);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static abstract class GetFeatureCallback {
        public abstract void onCompleted(boolean z, int[] iArr, boolean[] zArr);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static abstract class SetFeatureCallback {
        public abstract void onCompleted(boolean z, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public class FaceServiceReceiver extends IFaceServiceReceiver.Stub {
        private final FaceCallback mFaceCallback;

        FaceServiceReceiver(FaceCallback faceCallback) {
            this.mFaceCallback = faceCallback;
        }

        @Override // android.hardware.face.IFaceServiceReceiver
        public void onEnrollResult(Face face, final int remaining) {
            if (FaceManager.DEBUG_FACE) {
                Slog.d(FaceManager.TAG, "onEnrollResult!");
            }
            FaceManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.face.FaceManager$FaceServiceReceiver$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    FaceManager.FaceServiceReceiver.this.lambda$onEnrollResult$0(remaining);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onEnrollResult$0(int remaining) {
            this.mFaceCallback.sendEnrollResult(remaining);
        }

        @Override // android.hardware.face.IFaceServiceReceiver
        public void onAcquired(final int acquireInfo, final int vendorCode) {
            if (FaceManager.DEBUG_FACE) {
                Slog.d(FaceManager.TAG, "onAcquired and acquireInfo = " + acquireInfo);
            }
            FaceManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.face.FaceManager$FaceServiceReceiver$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    FaceManager.FaceServiceReceiver.this.lambda$onAcquired$1(acquireInfo, vendorCode);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAcquired$1(int acquireInfo, int vendorCode) {
            this.mFaceCallback.sendAcquiredResult(FaceManager.this.mContext, acquireInfo, vendorCode);
        }

        @Override // android.hardware.face.IFaceServiceReceiver
        public void onAuthenticationSucceeded(final Face face, final int userId, final boolean isStrongBiometric) {
            if (FaceManager.DEBUG_FACE) {
                Slog.d(FaceManager.TAG, "onAuthenticationSucceeded!");
            }
            if ("com.android.systemui".equals(FaceManager.this.mContext.getOpPackageName())) {
                this.mFaceCallback.sendAuthenticatedSucceeded(face, userId, isStrongBiometric);
            } else {
                FaceManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.face.FaceManager$FaceServiceReceiver$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        FaceManager.FaceServiceReceiver.this.lambda$onAuthenticationSucceeded$2(face, userId, isStrongBiometric);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAuthenticationSucceeded$2(Face face, int userId, boolean isStrongBiometric) {
            this.mFaceCallback.sendAuthenticatedSucceeded(face, userId, isStrongBiometric);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFaceDetected$3(int sensorId, int userId, boolean isStrongBiometric) {
            this.mFaceCallback.sendFaceDetected(sensorId, userId, isStrongBiometric);
        }

        @Override // android.hardware.face.IFaceServiceReceiver
        public void onFaceDetected(final int sensorId, final int userId, final boolean isStrongBiometric) {
            FaceManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.face.FaceManager$FaceServiceReceiver$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    FaceManager.FaceServiceReceiver.this.lambda$onFaceDetected$3(sensorId, userId, isStrongBiometric);
                }
            });
        }

        @Override // android.hardware.face.IFaceServiceReceiver
        public void onAuthenticationFailed() {
            if (FaceManager.DEBUG_FACE) {
                Slog.d(FaceManager.TAG, "onAuthenticationFailed!");
            }
            HandlerExecutor handlerExecutor = FaceManager.this.mExecutor;
            final FaceCallback faceCallback = this.mFaceCallback;
            Objects.requireNonNull(faceCallback);
            handlerExecutor.execute(new Runnable() { // from class: android.hardware.face.FaceManager$FaceServiceReceiver$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    FaceCallback.this.sendAuthenticatedFailed();
                }
            });
        }

        @Override // android.hardware.face.IFaceServiceReceiver
        public void onError(final int error, final int vendorCode) {
            if (FaceManager.DEBUG_FACE) {
                Slog.d(FaceManager.TAG, "onError!");
            }
            FaceManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.face.FaceManager$FaceServiceReceiver$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    FaceManager.FaceServiceReceiver.this.lambda$onError$4(error, vendorCode);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onError$4(int error, int vendorCode) {
            this.mFaceCallback.sendErrorResult(FaceManager.this.mContext, error, vendorCode);
        }

        @Override // android.hardware.face.IFaceServiceReceiver
        public void onRemoved(final Face face, final int remaining) {
            if (FaceManager.DEBUG_FACE) {
                Slog.d(FaceManager.TAG, "onRemoved remaining = " + remaining);
            }
            FaceManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.face.FaceManager$FaceServiceReceiver$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    FaceManager.FaceServiceReceiver.this.lambda$onRemoved$5(face, remaining);
                }
            });
            if (remaining == 0) {
                Settings.Secure.putIntForUser(FaceManager.this.mContext.getContentResolver(), "face_unlock_re_enroll", 0, -2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRemoved$5(Face face, int remaining) {
            this.mFaceCallback.sendRemovedResult(face, remaining);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFeatureSet$6(boolean success, int feature) {
            this.mFaceCallback.sendSetFeatureCompleted(success, feature);
        }

        @Override // android.hardware.face.IFaceServiceReceiver
        public void onFeatureSet(final boolean success, final int feature) {
            FaceManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.face.FaceManager$FaceServiceReceiver$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    FaceManager.FaceServiceReceiver.this.lambda$onFeatureSet$6(success, feature);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFeatureGet$7(boolean success, int[] features, boolean[] featureState) {
            this.mFaceCallback.sendGetFeatureCompleted(success, features, featureState);
        }

        @Override // android.hardware.face.IFaceServiceReceiver
        public void onFeatureGet(final boolean success, final int[] features, final boolean[] featureState) {
            FaceManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.face.FaceManager$FaceServiceReceiver$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    FaceManager.FaceServiceReceiver.this.lambda$onFeatureGet$7(success, features, featureState);
                }
            });
        }

        @Override // android.hardware.face.IFaceServiceReceiver
        public void onChallengeGenerated(final int sensorId, final int userId, final long challenge) {
            if (FaceManager.DEBUG_FACE) {
                Slog.d(FaceManager.TAG, "onChallengeGenerated!");
            }
            FaceManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.face.FaceManager$FaceServiceReceiver$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    FaceManager.FaceServiceReceiver.this.lambda$onChallengeGenerated$8(sensorId, userId, challenge);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onChallengeGenerated$8(int sensorId, int userId, long challenge) {
            this.mFaceCallback.sendChallengeGenerated(sensorId, userId, challenge);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAuthenticationFrame$9(FaceAuthenticationFrame frame) {
            this.mFaceCallback.sendAuthenticationFrame(FaceManager.this.mContext, frame);
        }

        @Override // android.hardware.face.IFaceServiceReceiver
        public void onAuthenticationFrame(final FaceAuthenticationFrame frame) {
            FaceManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.face.FaceManager$FaceServiceReceiver$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    FaceManager.FaceServiceReceiver.this.lambda$onAuthenticationFrame$9(frame);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onEnrollmentFrame$10(FaceEnrollFrame frame) {
            this.mFaceCallback.sendEnrollmentFrame(FaceManager.this.mContext, frame);
        }

        @Override // android.hardware.face.IFaceServiceReceiver
        public void onEnrollmentFrame(final FaceEnrollFrame frame) {
            FaceManager.this.mExecutor.execute(new Runnable() { // from class: android.hardware.face.FaceManager$FaceServiceReceiver$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    FaceManager.FaceServiceReceiver.this.lambda$onEnrollmentFrame$10(frame);
                }
            });
        }
    }

    public FaceManager(Context context, IFaceService service) {
        this.mContext = context;
        this.mService = service;
        if (this.mService == null) {
            Slog.v(TAG, "FaceAuthenticationManagerService was null");
        }
        this.mHandler = context.getMainThreadHandler();
        this.mExecutor = new HandlerExecutor(this.mHandler);
        if (context.checkCallingOrSelfPermission("android.permission.USE_BIOMETRIC_INTERNAL") == 0) {
            addAuthenticatorsRegisteredCallback(new IFaceAuthenticatorsRegisteredCallback.Stub() { // from class: android.hardware.face.FaceManager.1
                @Override // android.hardware.face.IFaceAuthenticatorsRegisteredCallback
                public void onAllAuthenticatorsRegistered(List<FaceSensorPropertiesInternal> sensors) {
                    FaceManager.this.mProps = sensors;
                }
            });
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
    public void authenticate(CryptoObject crypto, CancellationSignal cancel, AuthenticationCallback callback, Handler handler, int userId) {
        authenticate(crypto, cancel, callback, handler, new FaceAuthenticateOptions.Builder().setUserId(userId).build());
    }

    public void authenticate(CryptoObject crypto, CancellationSignal cancel, AuthenticationCallback callback, Handler handler, FaceAuthenticateOptions options) {
        if (callback == null) {
            throw new IllegalArgumentException("Must supply an authentication callback");
        }
        if (cancel != null && cancel.isCanceled()) {
            Slog.w(TAG, "authentication already canceled");
            return;
        }
        options.setOpPackageName(this.mContext.getOpPackageName());
        options.setAttributionTag(this.mContext.getAttributionTag());
        try {
            if (this.mService != null) {
                try {
                    FaceCallback faceCallback = new FaceCallback(callback, crypto);
                    useHandler(handler);
                    long operationId = crypto != null ? crypto.getOpId() : 0L;
                    Trace.beginSection("FaceManager#authenticate");
                    Slog.d(TAG, "FaceManager#authenticate called by " + this.mContext.getOpPackageName());
                    long authId = this.mService.authenticate(this.mToken, operationId, new FaceServiceReceiver(faceCallback), options);
                    if (cancel != null) {
                        cancel.setOnCancelListener(new OnAuthenticationCancelListener(authId));
                    }
                } catch (RemoteException e) {
                    Slog.w(TAG, "Remote exception while authenticating: ", e);
                    callback.onAuthenticationError(1, getErrorString(this.mContext, 1, 0));
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public void detectFace(CancellationSignal cancel, FaceDetectionCallback callback, FaceAuthenticateOptions options) {
        if (this.mService == null) {
            return;
        }
        if (cancel.isCanceled()) {
            Slog.w(TAG, "Detection already cancelled");
            return;
        }
        options.setOpPackageName(this.mContext.getOpPackageName());
        options.setAttributionTag(this.mContext.getAttributionTag());
        FaceCallback faceCallback = new FaceCallback(callback);
        try {
            long authId = this.mService.detectFace(this.mToken, new FaceServiceReceiver(faceCallback), options);
            cancel.setOnCancelListener(new OnFaceDetectionCancelListener(authId));
        } catch (RemoteException e) {
            Slog.w(TAG, "Remote exception when requesting finger detect", e);
        }
    }

    public void enroll(int userId, byte[] hardwareAuthToken, CancellationSignal cancel, EnrollmentCallback callback, int[] disabledFeatures) {
        enroll(userId, hardwareAuthToken, cancel, callback, disabledFeatures, null, false, new FaceEnrollOptions.Builder().build());
    }

    public void enroll(int userId, byte[] hardwareAuthToken, CancellationSignal cancel, EnrollmentCallback callback, int[] disabledFeatures, Surface previewSurface, boolean debugConsent, FaceEnrollOptions options) {
        int i;
        if (callback == null) {
            throw new IllegalArgumentException("Must supply an enrollment callback");
        }
        if (cancel != null && cancel.isCanceled()) {
            Slog.w(TAG, "enrollment already canceled");
            return;
        }
        if (hardwareAuthToken == null) {
            callback.onEnrollmentError(2, getErrorString(this.mContext, 2, 0));
            return;
        }
        if (getEnrolledFaces(userId).size() >= this.mContext.getResources().getInteger(R.integer.config_notificationsBatteryLedOff)) {
            callback.onEnrollmentError(1, getErrorString(this.mContext, 1, 0));
            return;
        }
        if (this.mService == null) {
            return;
        }
        try {
            try {
                FaceCallback faceCallback = new FaceCallback(callback);
                Trace.beginSection("FaceManager#enroll");
                Slog.d(TAG, "FaceManager#enroll called by " + this.mContext.getOpPackageName());
                i = 1;
                try {
                    long enrollId = this.mService.enroll(userId, this.mToken, hardwareAuthToken, new FaceServiceReceiver(faceCallback), this.mContext.getOpPackageName(), disabledFeatures, previewSurface, debugConsent, options);
                    if (cancel != null) {
                        cancel.setOnCancelListener(new OnEnrollCancelListener(enrollId));
                    }
                    Trace.endSection();
                } catch (RemoteException e) {
                    e = e;
                    Slog.w(TAG, "Remote exception in enroll: ", e);
                    try {
                        callback.onEnrollmentError(i, getErrorString(this.mContext, i, 0));
                        Trace.endSection();
                    } catch (Throwable th) {
                        th = th;
                        Trace.endSection();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                Trace.endSection();
                throw th;
            }
        } catch (RemoteException e2) {
            e = e2;
            i = 1;
        }
    }

    public void enrollRemotely(int userId, byte[] hardwareAuthToken, CancellationSignal cancel, EnrollmentCallback callback, int[] disabledFeatures) {
        if (callback == null) {
            throw new IllegalArgumentException("Must supply an enrollment callback");
        }
        if (cancel != null && cancel.isCanceled()) {
            Slog.w(TAG, "enrollRemotely is already canceled.");
            return;
        }
        try {
            if (this.mService != null) {
                try {
                    FaceCallback faceCallback = new FaceCallback(callback);
                    Trace.beginSection("FaceManager#enrollRemotely");
                    long enrolId = this.mService.enrollRemotely(userId, this.mToken, hardwareAuthToken, new FaceServiceReceiver(faceCallback), this.mContext.getOpPackageName(), disabledFeatures);
                    if (cancel != null) {
                        cancel.setOnCancelListener(new OnEnrollCancelListener(enrolId));
                    }
                } catch (RemoteException e) {
                    Slog.w(TAG, "Remote exception in enrollRemotely: ", e);
                    callback.onEnrollmentError(1, getErrorString(this.mContext, 1, 0));
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public void generateChallenge(int sensorId, int userId, GenerateChallengeCallback callback) {
        if (this.mService != null) {
            try {
                FaceCallback faceCallback = new FaceCallback(callback);
                this.mService.generateChallenge(this.mToken, sensorId, userId, new FaceServiceReceiver(faceCallback), this.mContext.getOpPackageName());
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    }

    public void generateChallenge(int userId, GenerateChallengeCallback callback) {
        List<FaceSensorPropertiesInternal> faceSensorProperties = getSensorPropertiesInternal();
        if (faceSensorProperties.isEmpty()) {
            Slog.e(TAG, "No sensors");
        } else {
            int sensorId = faceSensorProperties.get(0).sensorId;
            generateChallenge(sensorId, userId, callback);
        }
    }

    public void revokeChallenge(int sensorId, int userId, long challenge) {
        if (this.mService != null) {
            try {
                this.mService.revokeChallenge(this.mToken, sensorId, userId, this.mContext.getOpPackageName(), challenge);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    }

    public void resetLockout(int sensorId, int userId, byte[] hardwareAuthToken) {
        if (this.mService != null) {
            try {
                Slog.d(TAG, "FaceManager#resetLockout called by " + this.mContext.getOpPackageName() + " userId: " + userId + " sensorId: " + sensorId);
                this.mService.resetLockout(this.mToken, sensorId, userId, hardwareAuthToken, this.mContext.getOpPackageName());
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    }

    public void setFeature(int userId, int feature, boolean enabled, byte[] hardwareAuthToken, SetFeatureCallback callback) {
        if (this.mService != null) {
            try {
                FaceCallback faceCallback = new FaceCallback(callback);
                this.mService.setFeature(this.mToken, userId, feature, enabled, hardwareAuthToken, new FaceServiceReceiver(faceCallback), this.mContext.getOpPackageName());
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    }

    public void getFeature(int userId, int feature, GetFeatureCallback callback) {
        if (this.mService != null) {
            try {
                FaceCallback faceCallback = new FaceCallback(callback);
                this.mService.getFeature(this.mToken, userId, feature, new FaceServiceReceiver(faceCallback), this.mContext.getOpPackageName());
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    }

    public void remove(Face face, int userId, RemovalCallback callback) {
        if (this.mService != null) {
            try {
                Slog.d(TAG, "FaceManager#remove called by " + this.mContext.getOpPackageName() + " userId: " + userId);
                FaceCallback faceCallback = new FaceCallback(callback, face);
                this.mService.remove(this.mToken, face.getBiometricId(), userId, new FaceServiceReceiver(faceCallback), this.mContext.getOpPackageName());
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    }

    public void removeAll(int userId, RemovalCallback callback) {
        if (this.mService != null) {
            try {
                FaceCallback faceCallback = new FaceCallback(callback);
                this.mService.removeAll(this.mToken, userId, new FaceServiceReceiver(faceCallback), this.mContext.getOpPackageName());
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    }

    public List<Face> getEnrolledFaces(int userId) {
        List<FaceSensorPropertiesInternal> faceSensorProperties = getSensorPropertiesInternal();
        if (faceSensorProperties.isEmpty()) {
            Slog.e(TAG, "No sensors");
            return new ArrayList();
        }
        if (this.mService != null) {
            try {
                return this.mService.getEnrolledFaces(faceSensorProperties.get(0).sensorId, userId, this.mContext.getOpPackageName());
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        return null;
    }

    public List<Face> getEnrolledFaces() {
        return getEnrolledFaces(UserHandle.myUserId());
    }

    public boolean hasEnrolledTemplates() {
        return hasEnrolledTemplates(UserHandle.myUserId());
    }

    public boolean hasEnrolledTemplates(int userId) {
        List<FaceSensorPropertiesInternal> faceSensorProperties = getSensorPropertiesInternal();
        if (faceSensorProperties.isEmpty()) {
            Slog.e(TAG, "No sensors");
            return false;
        }
        if (this.mService == null) {
            return false;
        }
        try {
            return this.mService.hasEnrolledFaces(faceSensorProperties.get(0).sensorId, userId, this.mContext.getOpPackageName());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isHardwareDetected() {
        List<FaceSensorPropertiesInternal> faceSensorProperties = getSensorPropertiesInternal();
        if (faceSensorProperties.isEmpty()) {
            Slog.e(TAG, "No sensors");
            return false;
        }
        if (this.mService != null) {
            try {
                return this.mService.isHardwareDetected(faceSensorProperties.get(0).sensorId, this.mContext.getOpPackageName());
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        Slog.w(TAG, "isFaceHardwareDetected(): Service not connected!");
        return false;
    }

    public List<FaceSensorProperties> getSensorProperties() {
        List<FaceSensorProperties> properties = new ArrayList<>();
        List<FaceSensorPropertiesInternal> internalProperties = getSensorPropertiesInternal();
        for (FaceSensorPropertiesInternal internalProp : internalProperties) {
            properties.add(FaceSensorProperties.from(internalProp));
        }
        return properties;
    }

    public List<FaceSensorPropertiesInternal> getSensorPropertiesInternal() {
        try {
            if (this.mProps.isEmpty() && this.mService != null) {
                return this.mService.getSensorPropertiesInternal(this.mContext.getOpPackageName());
            }
            return this.mProps;
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
            return this.mProps;
        }
    }

    public void registerBiometricStateListener(BiometricStateListener listener) {
        try {
            this.mService.registerBiometricStateListener(listener);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void addAuthenticatorsRegisteredCallback(IFaceAuthenticatorsRegisteredCallback callback) {
        if (this.mService != null) {
            try {
                this.mService.addAuthenticatorsRegisteredCallback(callback);
                return;
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        Slog.w(TAG, "addAuthenticatorsRegisteredCallback(): Service not connected!");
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

    public void addLockoutResetCallback(LockoutResetCallback callback) {
        if (this.mService != null) {
            try {
                PowerManager powerManager = (PowerManager) this.mContext.getSystemService(PowerManager.class);
                this.mService.addLockoutResetCallback(new AnonymousClass2(powerManager, callback), this.mContext.getOpPackageName());
                return;
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
        Slog.w(TAG, "addLockoutResetCallback(): Service not connected!");
    }

    /* renamed from: android.hardware.face.FaceManager$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    class AnonymousClass2 extends IBiometricServiceLockoutResetCallback.Stub {
        final /* synthetic */ LockoutResetCallback val$callback;
        final /* synthetic */ PowerManager val$powerManager;

        AnonymousClass2(PowerManager powerManager, LockoutResetCallback lockoutResetCallback) {
            this.val$powerManager = powerManager;
            this.val$callback = lockoutResetCallback;
        }

        @Override // android.hardware.biometrics.IBiometricServiceLockoutResetCallback
        public void onLockoutReset(final int sensorId, IRemoteCallback serverCallback) throws RemoteException {
            try {
                final PowerManager.WakeLock wakeLock = this.val$powerManager.newWakeLock(1, "faceLockoutResetCallback");
                wakeLock.acquire();
                Handler handler = FaceManager.this.mHandler;
                final LockoutResetCallback lockoutResetCallback = this.val$callback;
                handler.post(new Runnable() { // from class: android.hardware.face.FaceManager$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        FaceManager.AnonymousClass2.lambda$onLockoutReset$0(FaceManager.LockoutResetCallback.this, sensorId, wakeLock);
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

    public void scheduleWatchdog() {
        try {
            this.mService.scheduleWatchdog();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelEnrollment(long requestId) {
        if (this.mService != null) {
            try {
                Slog.d(TAG, "FaceManager#cancelEnrollment called by " + this.mContext.getOpPackageName() + " requestId: " + requestId);
                this.mService.cancelEnrollment(this.mToken, requestId);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelAuthentication(long requestId) {
        if (this.mService != null) {
            try {
                Slog.d(TAG, "FaceManager#cancelAuthentication called by " + this.mContext.getOpPackageName() + " requestId: " + requestId);
                this.mService.cancelAuthentication(this.mToken, this.mContext.getOpPackageName(), requestId);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelFaceDetect(long requestId) {
        if (this.mService == null) {
            return;
        }
        try {
            this.mService.cancelFaceDetect(this.mToken, this.mContext.getOpPackageName(), requestId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public static String getErrorString(Context context, int errMsg, int vendorCode) {
        switch (errMsg) {
            case 1:
                return context.getString(R.string.kg_failed_attempts_now_wiping);
            case 2:
                return context.getString(R.string.kg_login_invalid_input);
            case 3:
                return context.getString(R.string.kg_login_instructions);
            case 4:
                return context.getString(R.string.kg_invalid_sim_puk_hint);
            case 5:
                return context.getString(R.string.kg_failed_attempts_almost_at_wipe);
            case 7:
                return context.getString(R.string.kg_invalid_confirm_pin_hint);
            case 8:
                String[] msgArray = context.getResources().getStringArray(17236210);
                if (vendorCode < msgArray.length) {
                    return msgArray[vendorCode];
                }
                break;
            case 9:
                return context.getString(R.string.kg_invalid_puk);
            case 10:
                return context.getString(R.string.kg_login_password_hint);
            case 11:
                return context.getString(R.string.kg_login_account_recovery_hint);
            case 12:
                return context.getString(R.string.kg_forgot_pattern_button_text);
            case 15:
                return context.getString(R.string.kg_login_checking_password);
            case 16:
                return context.getString(R.string.kg_pattern_instructions);
        }
        Slog.w(TAG, "Invalid error message: " + errMsg + ", " + vendorCode);
        return context.getString(R.string.kg_login_submit_button);
    }

    public static int getMappedAcquiredInfo(int acquireInfo, int vendorCode) {
        switch (acquireInfo) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return 1;
            case 10:
            case 11:
            case 12:
            case 13:
                return 2;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            default:
                return 0;
            case 22:
                return vendorCode + 1000;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static class AuthenticationResult {
        private final CryptoObject mCryptoObject;
        private final Face mFace;
        private final boolean mIsStrongBiometric;
        private final int mUserId;

        public AuthenticationResult(CryptoObject crypto, Face face, int userId, boolean isStrongBiometric) {
            this.mCryptoObject = crypto;
            this.mFace = face;
            this.mUserId = userId;
            this.mIsStrongBiometric = isStrongBiometric;
        }

        public CryptoObject getCryptoObject() {
            return this.mCryptoObject;
        }

        public Face getFace() {
            return this.mFace;
        }

        public int getUserId() {
            return this.mUserId;
        }

        public boolean isStrongBiometric() {
            return this.mIsStrongBiometric;
        }
    }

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
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public interface FaceDetectionCallback {
        void onFaceDetected(int i, int i2, boolean z);

        default void onDetectionError(int errorMsgId) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static abstract class EnrollmentCallback {
        public void onEnrollmentError(int errMsgId, CharSequence errString) {
        }

        public void onEnrollmentHelp(int helpMsgId, CharSequence helpString) {
        }

        public void onEnrollmentFrame(int helpCode, CharSequence helpMessage, FaceEnrollCell cell, int stage, float pan, float tilt, float distance) {
            onEnrollmentHelp(helpCode, helpMessage);
        }

        public void onEnrollmentProgress(int remaining) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static abstract class RemovalCallback {
        public void onRemovalError(Face face, int errMsgId, CharSequence errString) {
        }

        public void onRemovalSucceeded(Face face, int remaining) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static abstract class LockoutResetCallback {
        public void onLockoutReset(int sensorId) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public class OnEnrollCancelListener implements CancellationSignal.OnCancelListener {
        private final long mAuthRequestId;

        private OnEnrollCancelListener(long id) {
            this.mAuthRequestId = id;
        }

        @Override // android.os.CancellationSignal.OnCancelListener
        public void onCancel() {
            Slog.d(FaceManager.TAG, "Cancel face enrollment requested for: " + this.mAuthRequestId);
            FaceManager.this.cancelEnrollment(this.mAuthRequestId);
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
            Slog.d(FaceManager.TAG, "Cancel face authentication requested for: " + this.mAuthRequestId);
            FaceManager.this.cancelAuthentication(this.mAuthRequestId);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    private class OnFaceDetectionCancelListener implements CancellationSignal.OnCancelListener {
        private final long mAuthRequestId;

        OnFaceDetectionCancelListener(long id) {
            this.mAuthRequestId = id;
        }

        @Override // android.os.CancellationSignal.OnCancelListener
        public void onCancel() {
            Slog.d(FaceManager.TAG, "Cancel face detect requested for: " + this.mAuthRequestId);
            FaceManager.this.cancelFaceDetect(this.mAuthRequestId);
        }
    }

    public static String getAuthHelpMessage(Context context, int acquireInfo, int vendorCode) {
        switch (acquireInfo) {
            case 0:
            case 20:
                return null;
            case 1:
                return context.getString(R.string.keyguard_accessibility_password_unlock);
            case 2:
                return context.getString(R.string.keyguard_accessibility_widget);
            case 3:
                return context.getString(R.string.keyguard_accessibility_widget_deleted);
            case 4:
                return context.getString(R.string.keyguard_accessibility_widget_changed);
            case 5:
                return context.getString(R.string.keyguard_accessibility_widget_reorder_end);
            case 6:
                return context.getString(R.string.keyguard_password_enter_password_code);
            case 7:
                return context.getString(R.string.keyguard_accessibility_widget_reorder_start);
            case 8:
                return context.getString(R.string.keyguard_label_text);
            case 9:
                return context.getString(R.string.keyguard_password_enter_pin_password_code);
            case 10:
                return context.getString(R.string.keyguard_accessibility_slide_area);
            case 11:
                return context.getString(R.string.keyguard_accessibility_pin_unlock);
            case 12:
                return context.getString(R.string.keyguard_password_enter_pin_code);
            case 13:
                return context.getString(R.string.keyguard_accessibility_slide_unlock);
            case 14:
                return context.getString(R.string.keyguard_accessibility_widget_empty_slot);
            case 15:
                return context.getString(R.string.keyguard_password_enter_pin_prompt);
            case 16:
                return context.getString(R.string.keyguard_accessibility_sim_puk_unlock);
            case 17:
                return context.getString(R.string.keyguard_accessibility_user_selector);
            case 18:
                return context.getString(R.string.keyguard_accessibility_unlock_area_collapsed);
            case 19:
                return context.getString(R.string.keyguard_accessibility_sim_pin_unlock);
            case 21:
                return context.getString(R.string.keyguard_accessibility_unlock_area_expanded);
            case 22:
                String[] msgArray = context.getResources().getStringArray(17236209);
                if (vendorCode < msgArray.length) {
                    return msgArray[vendorCode];
                }
                break;
            case 25:
                return context.getString(R.string.keyguard_accessibility_expand_lock_area);
            case 26:
                return context.getString(R.string.keyguard_accessibility_pattern_area);
        }
        Slog.w(TAG, "Unknown authentication acquired message: " + acquireInfo + ", " + vendorCode);
        return null;
    }

    public static String getEnrollHelpMessage(Context context, int acquireInfo, int vendorCode) {
        switch (acquireInfo) {
            case 0:
            case 20:
                return null;
            case 1:
                return context.getString(R.string.keyguard_accessibility_password_unlock);
            case 2:
                return context.getString(R.string.keyguard_accessibility_widget);
            case 3:
                return context.getString(R.string.keyguard_accessibility_widget_deleted);
            case 4:
                return context.getString(R.string.keyguard_accessibility_widget_changed);
            case 5:
                return context.getString(R.string.keyguard_accessibility_widget_reorder_end);
            case 6:
                return context.getString(R.string.keyguard_password_enter_password_code);
            case 7:
                return context.getString(R.string.keyguard_accessibility_widget_reorder_start);
            case 8:
                return context.getString(R.string.keyguard_label_text);
            case 9:
                return context.getString(R.string.keyguard_password_enter_pin_password_code);
            case 10:
                return context.getString(R.string.keyguard_accessibility_slide_area);
            case 11:
                return context.getString(R.string.keyguard_accessibility_pin_unlock);
            case 12:
                return context.getString(R.string.keyguard_password_enter_pin_code);
            case 13:
                return context.getString(R.string.keyguard_accessibility_slide_unlock);
            case 14:
                return context.getString(R.string.keyguard_accessibility_widget_empty_slot);
            case 15:
                return context.getString(R.string.keyguard_password_enter_pin_prompt);
            case 16:
                return context.getString(R.string.keyguard_accessibility_sim_puk_unlock);
            case 17:
                return context.getString(R.string.keyguard_accessibility_user_selector);
            case 18:
                return context.getString(R.string.keyguard_accessibility_unlock_area_collapsed);
            case 19:
                return context.getString(R.string.keyguard_accessibility_sim_pin_unlock);
            case 21:
                return context.getString(R.string.keyguard_accessibility_unlock_area_expanded);
            case 22:
                String[] msgArray = context.getResources().getStringArray(17236209);
                if (vendorCode < msgArray.length) {
                    return msgArray[vendorCode];
                }
                break;
            case 25:
                return context.getString(R.string.keyguard_accessibility_expand_lock_area);
            case 26:
                return context.getString(R.string.keyguard_accessibility_pattern_area);
        }
        Slog.w(TAG, "Unknown enrollment acquired message: " + acquireInfo + ", " + vendorCode);
        return null;
    }
}

package android.hardware.fingerprint;

import android.R;
import android.app.ActivityManager;
import android.content.Context;
import android.hardware.fingerprint.FingerprintAuthenticateOptions;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.IFingerprintCommandCallback;
import android.hardware.fingerprint.IFingerprintService;
import android.hardware.fingerprint.IOplusFingerprintManager;
import android.hardware.fingerprint.IOplusFingerprintServiceReceiver;
import android.hardware.fingerprint.util.OplusFingerprintSupportUtils;
import android.os.Binder;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.UserHandle;
import android.util.Log;
import android.util.Singleton;
import com.oplus.wrapper.hardware.fingerprint.Fingerprint;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusFingerprintManager implements OplusBiometricFingerprintConstantsEx {
    private static final String BIOMETRICS_FINGERPRINTCALLBACK_CLASS = "android.hardware.fingerprint.FingerprintCallback";
    private static final String BIOMETRICS_FINGERPRINTMANAGER_CLASS = "android.hardware.fingerprint.FingerprintManager";
    private static final String FIELD_AUTHENTICATE_CALLBACK = "mAuthenticationCallback";
    private static final Singleton<IOplusFingerprintManager> IOplusFingerprintManagerSingleton = new Singleton<IOplusFingerprintManager>() { // from class: android.hardware.fingerprint.OplusFingerprintManager.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: create, reason: merged with bridge method [inline-methods] */
        public IOplusFingerprintManager m97create() {
            try {
                return IOplusFingerprintManager.Stub.asInterface(ServiceManager.getService("fingerprint").getExtension());
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    };
    private static final String METHED_USE_HANDLER = "useHandler";
    private static final int MSG_ERROR = 104;
    private static final String TAG = "Biometrics/Fingerprint21/OplusFingerprintManager";
    private final Context mContext;
    private FingerprintExtraInfoCallback mFingerprintExtraInfoCallback;
    private FingerprintInputCallback mFingerprintInputCallback;
    private MyHandler mHandler;
    private IBinder mRemote;
    private IFingerprintService mService;
    private final IBinder mToken = new Binder();
    private IOplusFingerprintServiceReceiver mServiceReceiver = new IOplusFingerprintServiceReceiver.Stub() { // from class: android.hardware.fingerprint.OplusFingerprintManager.4
        @Override // android.hardware.fingerprint.IOplusFingerprintServiceReceiver
        public void onFingerprintEngineeringInfoUpdated(EngineeringInfo info) {
            Log.d(OplusFingerprintManager.TAG, "onFingerprintEngineeringInfoUpdated： " + info);
            OplusFingerprintManager.this.mHandler.obtainMessage(1005, 0, 0, info).sendToTarget();
        }

        @Override // android.hardware.fingerprint.IOplusFingerprintServiceReceiver
        public void onError(int error, int vendorCode) {
            Log.d(OplusFingerprintManager.TAG, "onError error:" + error + " vendorCode:" + vendorCode);
            OplusFingerprintManager.this.mHandler.obtainMessage(104, error, vendorCode).sendToTarget();
        }

        @Override // android.hardware.fingerprint.IOplusFingerprintServiceReceiver
        public void onTouchDown(int sensorId) {
            OplusFingerprintManager.this.mHandler.obtainMessage(1001, sensorId, 0).sendToTarget();
        }

        @Override // android.hardware.fingerprint.IOplusFingerprintServiceReceiver
        public void onTouchUp(int sensorId) {
            OplusFingerprintManager.this.mHandler.obtainMessage(1002, sensorId, 0).sendToTarget();
        }
    };

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface FingerprintCommandCallback {
        void onFingerprintCmd(int i, byte[] bArr);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface FingerprintExtraInfoCallback {
        void onError(int i, CharSequence charSequence);

        void onFingerprintEngineeringInfoUpdated(EngineeringInfo engineeringInfo);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface FingerprintInputCallback {
        void onTouchDown();

        void onTouchUp();
    }

    public static IOplusFingerprintManager getService() {
        return (IOplusFingerprintManager) IOplusFingerprintManagerSingleton.get();
    }

    public OplusFingerprintManager(Context context) {
        this.mContext = context;
        if (context != null) {
            this.mHandler = new MyHandler(context);
        }
        ensureRemoteFingerprintService();
    }

    private void ensureRemoteFingerprintService() {
        if (this.mRemote == null) {
            this.mRemote = ServiceManager.getService("fingerprint");
            this.mService = IFingerprintService.Stub.asInterface(this.mRemote);
            Log.d(TAG, "mRemote:" + this.mRemote);
        }
    }

    public int regsiterFingerprintCmdCallback(final FingerprintCommandCallback callback) {
        IFingerprintCommandCallback mIFingerprintCommandCallback = new IFingerprintCommandCallback.Stub() { // from class: android.hardware.fingerprint.OplusFingerprintManager.2
            @Override // android.hardware.fingerprint.IFingerprintCommandCallback
            public void onFingerprintCmd(int cmdId, byte[] result) {
                callback.onFingerprintCmd(cmdId, result);
            }
        };
        try {
            int res = getService().regsiterFingerprintCmdCallback(mIFingerprintCommandCallback);
            return res;
        } catch (RemoteException e) {
            Log.e(TAG, "regsiterFingerprintCmdCallback : " + e);
            return -1;
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
            return -1;
        }
    }

    public int unregsiterFingerprintCmdCallback(final FingerprintCommandCallback callback) {
        IFingerprintCommandCallback mIFingerprintCommandCallback = new IFingerprintCommandCallback.Stub() { // from class: android.hardware.fingerprint.OplusFingerprintManager.3
            @Override // android.hardware.fingerprint.IFingerprintCommandCallback
            public void onFingerprintCmd(int cmdId, byte[] result) {
                callback.onFingerprintCmd(cmdId, result);
            }
        };
        try {
            int res = getService().unregsiterFingerprintCmdCallback(mIFingerprintCommandCallback);
            return res;
        } catch (RemoteException e) {
            Log.e(TAG, "unregsiterFingerprintCmdCallback : " + e);
            return -1;
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
            return -1;
        }
    }

    public void setFingerKeymode(int enable, int sensorId) {
        try {
            getService().setFingerKeymode(enable, sensorId);
        } catch (RemoteException e) {
            Log.e(TAG, "setFingerKeymode : " + e);
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
        }
    }

    public int pauseEnroll(int sensorId) {
        try {
            int result = getService().pauseEnroll(sensorId);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "pauseEnroll : " + e);
            return 0;
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
            return 0;
        }
    }

    public int continueEnroll(int sensorId) {
        try {
            int result = getService().continueEnroll(sensorId);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "continueEnroll : " + e);
            return 0;
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
            return 0;
        }
    }

    public int getEnrollmentTotalTimes(int sensorId) {
        try {
            int result = getService().getEnrollmentTotalTimes(sensorId);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "getEnrollmentTotalTimes : " + e);
            return 0;
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
            return 0;
        }
    }

    public long getLockoutAttemptDeadline(int userId) {
        try {
            long result = getService().getLockoutAttemptDeadline(userId);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "getLockoutAttemptDeadline : " + e);
            return -1L;
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
            return -1L;
        }
    }

    public int getFailedAttempts() {
        try {
            int result = getService().getFailedAttempts();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "getFailedAttempts : " + e);
            return -1;
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
            return -1;
        }
    }

    public int sendFingerprintCmd(int sensorId, int cmdId, byte[] inbuf) {
        try {
            int res = getService().sendFingerprintCmd(sensorId, cmdId, inbuf);
            return res;
        } catch (RemoteException e) {
            Log.e(TAG, "Remote exception in sendFingerprintCmd(): " + e);
            return -1;
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
            return -1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private class OnEngineeringMonitorCancelListener implements CancellationSignal.OnCancelListener {
        private final long mAuthRequestId;

        public OnEngineeringMonitorCancelListener(long authId) {
            this.mAuthRequestId = authId;
        }

        @Override // android.os.CancellationSignal.OnCancelListener
        public void onCancel() {
            OplusFingerprintManager.this.cancelGetFingerprintExtraInfo(this.mAuthRequestId);
        }
    }

    public void getFingerprintExtraInfo(FingerprintExtraInfoCallback callback, CancellationSignal cancel, int type, int sensorId) {
        if (callback == null) {
            throw new IllegalArgumentException("Must supply an getFingerprintExtraInfo callback");
        }
        this.mFingerprintExtraInfoCallback = callback;
        if (cancel != null && cancel.isCanceled()) {
            Log.w(TAG, "authentication already canceled");
            return;
        }
        try {
            long authId = getService().getFingerprintExtraInfo(this.mToken, this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), UserHandle.myUserId(), this.mServiceReceiver, type, sensorId);
            if (cancel != null) {
                cancel.setOnCancelListener(new OnEngineeringMonitorCancelListener(authId));
            }
        } catch (RemoteException e) {
            Log.e(TAG, "Remote exception in getFingerprintExtraInfo(): " + e);
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
        }
    }

    public void cancelGetFingerprintExtraInfo(long requestId) {
        try {
            getService().cancelFingerprintExtraInfo(this.mToken, this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), requestId);
            this.mFingerprintExtraInfoCallback = null;
        } catch (RemoteException e) {
            Log.e(TAG, "Remote exception in cancelGetFingerprintExtraInfo(): " + e);
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private class OnTouchEventMonitorCancelListener implements CancellationSignal.OnCancelListener {
        private final long mAuthRequestId;

        public OnTouchEventMonitorCancelListener(long authId) {
            this.mAuthRequestId = authId;
        }

        @Override // android.os.CancellationSignal.OnCancelListener
        public void onCancel() {
            OplusFingerprintManager.this.cancelTouchEventListener(this.mAuthRequestId);
        }
    }

    public void setTouchEventListener(FingerprintInputCallback callback, CancellationSignal cancel, int sensorId) {
        if (callback == null) {
            throw new IllegalArgumentException("Must supply an setTouchEventListener callback");
        }
        this.mFingerprintInputCallback = callback;
        if (cancel != null && cancel.isCanceled()) {
            Log.w(TAG, "authentication already canceled");
            return;
        }
        try {
            long authId = getService().setTouchEventListener(this.mToken, this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), ActivityManager.getCurrentUser(), this.mServiceReceiver, sensorId);
            if (cancel != null) {
                cancel.setOnCancelListener(new OnTouchEventMonitorCancelListener(authId));
            }
        } catch (RemoteException e) {
            Log.e(TAG, "Remote exception in setTouchEventListener(): " + e);
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
        }
    }

    public void cancelTouchEventListener(long requestId) {
        try {
            getService().cancelTouchEventListener(this.mToken, this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), requestId);
            this.mFingerprintInputCallback = null;
        } catch (RemoteException e) {
            Log.e(TAG, "Remote exception in setTouchEventListener(): " + e);
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
        }
    }

    public void showFingerprintIcon() {
        try {
            getService().showFingerprintIcon(this.mToken, this.mContext.getOpPackageName());
        } catch (RemoteException e) {
            Log.e(TAG, "Remote exception in showFingerprintIcon(): " + e);
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
        }
    }

    public void hideFingerprintIcon() {
        try {
            getService().hideFingerprintIcon(this.mToken, this.mContext.getOpPackageName());
        } catch (RemoteException e) {
            Log.e(TAG, "Remote exception in hideFingerprintIcon(): " + e);
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
        }
    }

    public int getCurrentIconStatus() {
        try {
            int res = getService().getCurrentIconStatus(this.mToken, this.mContext.getOpPackageName());
            return res;
        } catch (RemoteException e) {
            Log.e(TAG, "Remote exception in getCurrentIconStatus(): " + e);
            return -1;
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
            return -1;
        }
    }

    public int getAuthRegisteredResult() {
        String pkgName = this.mContext.getOpPackageName();
        try {
            return getService().getAuthRegisteredResult(pkgName);
        } catch (RemoteException re) {
            Log.e(TAG, "Remote exception in getAuthRegisteredResult for package: " + pkgName + ", " + re.getMessage());
            return -1;
        }
    }

    public boolean needForceUseFingerprintFirst(String pkgName) {
        try {
            boolean result = getService().needForceUseFingerprintFirst(pkgName);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "needForceUseFingerprintFirst : " + e);
            return false;
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
            return false;
        }
    }

    public boolean isFingerprintPay(String pkgName) {
        try {
            boolean result = getService().isFingerprintPay(pkgName);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "isFingerprintPay : " + e);
            return false;
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
            return false;
        }
    }

    public boolean hasEnrolledTemplates(int userId) {
        try {
            boolean result = getService().hasEnrolledTemplates(userId);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "hasEnrolledTemplates : " + e);
            return false;
        } catch (Exception e2) {
            Log.e(TAG, Log.getStackTraceString(e2));
            return false;
        }
    }

    public void remove(Fingerprint fp, int userId) {
        Fingerprint fingerprint = fp.getFingerprint();
        if (fingerprint == null) {
            Log.e(TAG, "Fingerprint is null");
            return;
        }
        try {
            getService().remove(fingerprint, userId);
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
        }
    }

    public void setSkipAuthPrompt(boolean skip, String opPackageName) {
        try {
            getService().setSkipAuthPrompt(skip, opPackageName);
        } catch (Exception e) {
            Log.e(TAG, "setSkipAuthPrompt for " + opPackageName + " with some problems");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private class MyHandler extends Handler {
        private MyHandler(Context context) {
            super(context.getMainLooper());
        }

        private MyHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 104:
                    OplusFingerprintManager.this.sendErrorResult(msg.arg1, msg.arg2);
                    return;
                case 1001:
                    OplusFingerprintManager.this.sendTouchDownEvent(msg.arg1);
                    return;
                case 1002:
                    OplusFingerprintManager.this.sendTouchUpEvent(msg.arg1);
                    return;
                case 1005:
                    OplusFingerprintManager.this.sendFingerprintEngineeringInfo((EngineeringInfo) msg.obj);
                    return;
                default:
                    Log.w(OplusFingerprintManager.TAG, "Unknown message: " + msg.what);
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendErrorResult(int errMsgId, int vendorCode) {
        int clientErrMsgId = errMsgId == 8 ? vendorCode + 1000 : errMsgId;
        if (this.mFingerprintExtraInfoCallback != null) {
            this.mFingerprintExtraInfoCallback.onError(clientErrMsgId, FingerprintManager.getErrorString(this.mContext, errMsgId, vendorCode));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendTouchDownEvent(int sensorId) {
        if (this.mFingerprintInputCallback != null) {
            this.mFingerprintInputCallback.onTouchDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendTouchUpEvent(int sensorId) {
        if (this.mFingerprintInputCallback != null) {
            this.mFingerprintInputCallback.onTouchUp();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendFingerprintEngineeringInfo(EngineeringInfo info) {
        Log.d(TAG, "sendFingerprintEngineeringInfo");
        if (this.mFingerprintExtraInfoCallback != null) {
            this.mFingerprintExtraInfoCallback.onFingerprintEngineeringInfoUpdated(info);
        }
    }

    public void authenticateFido(long challenge, CancellationSignal cancel, int flags, FingerprintManager.AuthenticationCallback callback, Handler handler) {
        Log.d(TAG, "authenticateFido called by " + this.mContext.getOpPackageName() + " AttributionTag:" + this.mContext.getAttributionTag());
        FingerprintManager fingerprintManager = (FingerprintManager) this.mContext.getSystemService("fingerprint");
        FingerprintCallback fingerprintCallback = new FingerprintCallback(callback, (FingerprintManager.CryptoObject) null);
        int userId = this.mContext.getUserId();
        if (callback == null) {
            throw new IllegalArgumentException("Must supply an authentication callback");
        }
        if (cancel != null && cancel.isCanceled()) {
            Log.w(TAG, "authentication already canceled");
            return;
        }
        try {
            OplusFingerprintSupportUtils.invokeDeclaredMethod(fingerprintManager, BIOMETRICS_FINGERPRINTMANAGER_CLASS, METHED_USE_HANDLER, new Class[]{Handler.class}, new Object[]{handler});
            OplusFingerprintSupportUtils.setDeclaredField(fingerprintCallback, BIOMETRICS_FINGERPRINTCALLBACK_CLASS, FIELD_AUTHENTICATE_CALLBACK, callback);
            if (this.mService != null) {
                IFingerprintService iFingerprintService = this.mService;
                IBinder iBinder = this.mToken;
                Objects.requireNonNull(fingerprintManager);
                long authId = iFingerprintService.authenticate(iBinder, challenge, new FingerprintManager.FingerprintServiceReceiver(fingerprintManager, fingerprintCallback), new FingerprintAuthenticateOptions.Builder().setSensorId(-1).setUserId(userId).setOpPackageName(this.mContext.getOpPackageName()).setAttributionTag(this.mContext.getAttributionTag()).setIgnoreEnrollmentState(flags != 0).build());
                if (cancel != null) {
                    cancel.setOnCancelListener(new OnAuthenticationCancelListener(authId));
                }
            }
        } catch (RemoteException e) {
            Log.w(TAG, "Remote exception while authenticating: ", e);
            callback.onAuthenticationError(1, this.mContext.getString(R.string.lockscreen_failed_attempts_now_wiping));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private class OnAuthenticationCancelListener implements CancellationSignal.OnCancelListener {
        private final long mAuthRequestId;

        public OnAuthenticationCancelListener(long authId) {
            this.mAuthRequestId = authId;
        }

        @Override // android.os.CancellationSignal.OnCancelListener
        public void onCancel() {
            Log.d(OplusFingerprintManager.TAG, "onCancel fingerprint authentication requested for RequestId: " + this.mAuthRequestId);
            OplusFingerprintManager.this.cancelAuthenticationFido(this.mAuthRequestId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelAuthenticationFido(long requestId) {
        Log.d(TAG, "cancelAuthenticationFido called by " + this.mContext.getOpPackageName() + " AttributionTag:" + this.mContext.getAttributionTag() + " requestId:" + requestId + " mService: " + this.mService);
        if (this.mService != null) {
            try {
                this.mService.cancelAuthentication(this.mToken, this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), requestId);
            } catch (RemoteException e) {
                Log.e(TAG, "Remote exception in setTouchEventListener(): " + e);
            } catch (Exception e2) {
                Log.e(TAG, Log.getStackTraceString(e2));
            }
        }
    }
}

package com.oplus.os;

import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import android.util.Singleton;
import com.android.internal.widget.VerifyCredentialResponse;
import com.oplus.os.IOplusLockPatternUtils;
import com.oplus.wrapper.widget.LockscreenCredential;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusLockPatternUtils {
    private static final Singleton<IOplusLockPatternUtils> IOplusLockPatternUtilsSingleton = new Singleton<IOplusLockPatternUtils>() { // from class: com.oplus.os.OplusLockPatternUtils.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: create, reason: merged with bridge method [inline-methods] */
        public IOplusLockPatternUtils m1055create() {
            try {
                return IOplusLockPatternUtils.Stub.asInterface(ServiceManager.getService("lock_settings").getExtension());
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    };
    private static final String TAG = "OplusLockPatternUtils";

    public static IOplusLockPatternUtils getService() {
        return (IOplusLockPatternUtils) IOplusLockPatternUtilsSingleton.get();
    }

    public byte[] getVersionInfo() {
        try {
            byte[] versionInfo = getService().getVersionInfo();
            return versionInfo;
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return null;
        }
    }

    public void notifySrpLockVerify(byte[] eSalt) {
        try {
            getService().notifySrpLockVerify(eSalt);
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
        }
    }

    public void registSrpCredential() {
        try {
            getService().registSrpCredential();
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
        }
    }

    public void unRegistSrpCredential() {
        try {
            getService().unRegistSrpCredential();
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
        }
    }

    public Map<String, byte[]> getDerivedPasswordInfo(byte[] pubkeyForPassword, byte[] pubkeyForSalt) {
        if (pubkeyForPassword == null || pubkeyForSalt == null) {
            Log.e(TAG, "Failure to getDerivedPasswordInfo, pubKey is null");
            return null;
        }
        try {
            Map<String, byte[]> derivedInfo = getService().getDerivedPasswordInfo(pubkeyForPassword, pubkeyForSalt);
            return derivedInfo;
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return null;
        }
    }

    public byte[] getPublicKey() {
        try {
            byte[] publicKey = getService().getPublicKey();
            return publicKey;
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return null;
        }
    }

    public byte[] generateDerivedPassword(byte[] pubKey, byte[] ePassword, byte[] eSalt) {
        if (pubKey == null || ePassword == null || eSalt == null) {
            Log.e(TAG, "Failure to generateDerivedPassword, account or salt byte is null");
            return null;
        }
        try {
            byte[] passwordVerify = getService().generateDerivedPassword(pubKey, ePassword, eSalt);
            return passwordVerify;
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return null;
        }
    }

    public byte[] getGateKeeperAuthToken() {
        IOplusLockPatternUtils oplusLockPatternUtils = getService();
        if (oplusLockPatternUtils == null) {
            Log.w(TAG, "can not find lock patter service");
            return null;
        }
        try {
            return oplusLockPatternUtils.getGateKeeperAuthToken();
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return null;
        }
    }

    public int getLockPasswordMinLength(int def, int userHandle) {
        try {
            return getService().getLockPasswordMinLength(def, userHandle);
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return def;
        }
    }

    public boolean isSecure(int userId) {
        try {
            return getService().isSecure(userId);
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return false;
        }
    }

    public boolean setLockCredential(LockscreenCredential newCredential, LockscreenCredential savedCredential, int userHandle) {
        if (newCredential == null || savedCredential == null || newCredential.getLockscreenCredential() == null || savedCredential.getLockscreenCredential() == null) {
            Log.e(TAG, "Failure to setLockCredential, credential is null.");
            return false;
        }
        try {
            return getService().setLockCredentialOplus((com.android.internal.widget.LockscreenCredential) newCredential.getLockscreenCredential(), (com.android.internal.widget.LockscreenCredential) savedCredential.getLockscreenCredential(), userHandle);
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return false;
        }
    }

    public byte[] verifyCredential(LockscreenCredential credential, int userId, int flags) {
        if (credential == null || credential.getLockscreenCredential() == null) {
            Log.e(TAG, "Failure to verifyCredential, credential is null.");
            return null;
        }
        if (userId < 0) {
            Log.e(TAG, "Call does not support special user #" + userId);
            return null;
        }
        try {
            VerifyCredentialResponse verifyCredentialResponse = getService().verifyCredential((com.android.internal.widget.LockscreenCredential) credential.getLockscreenCredential(), userId, flags);
            if (!verifyCredentialResponse.isMatched()) {
                return null;
            }
            byte[] resultByteArrays = verifyCredentialResponse.getGatekeeperHAT();
            return resultByteArrays;
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return null;
        }
    }

    public int getKeyguardStoredPasswordQuality(int userHandle) {
        try {
            return getService().getKeyguardStoredPasswordQuality(userHandle);
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return -1;
        }
    }

    public boolean isLockScreenDisabled(int userId) {
        try {
            return getService().isLockScreenDisabled(userId);
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return false;
        }
    }

    public boolean isLockPatternEnabled(int userId) {
        try {
            return getService().isLockPatternEnabled(userId);
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return false;
        }
    }

    public boolean isLockPasswordEnabled(int userId) {
        try {
            return getService().isLockPasswordEnabled(userId);
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return false;
        }
    }

    public void setLockScreenDisabled(boolean disable, int userId) {
        try {
            getService().setLockScreenDisabled(disable, userId);
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
        }
    }

    public boolean unlockUserWithToken(long tokenHandle, byte[] token, int userId) {
        try {
            boolean successUnlock = getService().unlockUserWithToken(tokenHandle, token, userId);
            return successUnlock;
        } catch (Exception e) {
            Log.e(TAG, "Failure to unlockUserWithToken");
            return false;
        }
    }

    public byte[] cryptoEngCommand(byte[] params) {
        try {
            return getService().cryptoEngCommand(params);
        } catch (Exception e) {
            Log.e(TAG, "Failure to cryptoEngCommand");
            return null;
        }
    }

    public int getFailedAttempts(int userId) {
        try {
            return getService().getFailedAttempts(userId);
        } catch (RemoteException re) {
            Log.e(TAG, "Failure to getFailedAttempts: " + re.getMessage());
            return 0;
        }
    }
}

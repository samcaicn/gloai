package com.mediatek.networkpolicymanager.booster;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.mediatek.networkpolicymanager.INetworkPolicyService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class NPMBooster {
    private static final String TAG = "NPMBooster";
    private static volatile NPMBooster sInstance = null;
    private static final Object sNPMBoosterLock = new Object();
    private Context mContext;

    private NPMBooster(Context context) {
        this.mContext = null;
        this.mContext = context;
    }

    public static NPMBooster getInstance(Context context) {
        if (sInstance == null) {
            synchronized (sNPMBoosterLock) {
                if (sInstance == null) {
                    sInstance = new NPMBooster(context);
                }
            }
        }
        return sInstance;
    }

    public boolean configBoosterInfo(BoosterInfo info, INetworkPolicyService service) {
        if (!isValid(info, service)) {
            return false;
        }
        try {
            boolean status = service.configBoosterInfo(info);
            return status;
        } catch (RemoteException e) {
            loge("[Booster]: configBoosterInfo fail: " + e);
            return false;
        }
    }

    private boolean isValid(BoosterInfo info, INetworkPolicyService service) {
        if (info == null || service == null) {
            loge(true, "[Booster]: info is null:" + (info == null) + ", service is null:" + (service == null));
            return false;
        }
        if (info.getGroup() <= 4 && info.getGroup() > 0) {
            return true;
        }
        loge(true, "[Booster]: Unsupported group " + info.getGroup());
        return false;
    }

    private static String getMethodName(boolean moreDepth) {
        return null;
    }

    private static void logd(String message) {
        Log.d(TAG, "JXNPS: " + getMethodName(false) + ":" + message);
    }

    private static void logi(String message) {
        Log.i(TAG, "JXNPS: " + getMethodName(false) + ":" + message);
    }

    private static void loge(String message) {
        Log.e(TAG, "JXNPS: " + getMethodName(false) + ":" + message);
    }

    private static void loge(boolean moreDepth, String message) {
        Log.e(TAG, "JXNPS: " + getMethodName(moreDepth) + ":" + message);
    }
}

package com.android.internal.telephony;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.UserHandle;
import android.util.Log;
import com.android.internal.telephony.common.IOplusCommonFactory;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import com.android.telephony.Rlog;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Constructor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class OplusTelephonyFactory implements IOplusCommonFactory {
    protected static final String TAG = "OplusTelephonyFactory";
    private static Handler mHandler = null;
    private static final Object mLock = new Object();
    private static OplusTelephonyFactory sInstance = null;
    private static boolean sIsValidOplusFeature = false;

    public boolean isValidOplusAidlOrHidlService() {
        return true;
    }

    public static OplusTelephonyFactory getInstance() {
        OplusTelephonyFactory oplusTelephonyFactory;
        synchronized (mLock) {
            try {
                if (sInstance == null) {
                    try {
                        if (UserHandle.myUserId() == 0) {
                            sInstance = (OplusTelephonyFactory) newInstance("/system_ext/framework/oplus-telephony-common.jar", "com.oplus.internal.telephony.OplusTelephonyFactoryImpl");
                            sIsValidOplusFeature = true;
                        } else {
                            Rlog.e(TAG, "OplusTelephonyFactoryImpl not create for current user:" + UserHandle.myUserId());
                            sInstance = new OplusTelephonyFactory();
                            sIsValidOplusFeature = false;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Rlog.e(TAG, "Reflect exception getInstance: " + e.toString());
                        sInstance = new OplusTelephonyFactory();
                        sIsValidOplusFeature = false;
                    }
                }
                oplusTelephonyFactory = sInstance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oplusTelephonyFactory;
    }

    public static Object newInstance(String str, String str2) throws Exception {
        setPhonePriority(-19);
        createMsgHandler();
        mHandler.sendEmptyMessageDelayed(1, 60000L);
        PathClassLoader pathClassLoader = new PathClassLoader(str, OplusTelephonyFactory.class.getClassLoader());
        Rlog.d(TAG, "classLoader = " + pathClassLoader);
        Class<?> cls = Class.forName(str2, true, pathClassLoader);
        Rlog.d(TAG, "clazz = " + cls);
        Class[] clsArr = new Class[0];
        Constructor<?> constructor = cls.getConstructor(null);
        Rlog.d(TAG, "constructor = " + constructor);
        return constructor.newInstance(null);
    }

    public static <T extends IOplusCommonFeature> T getFeatureFromCache(int i, T t) {
        T t2;
        synchronized (mLock) {
            try {
                if (sInstance == null) {
                    getInstance().getFeatureInCache(i, t);
                }
                t2 = (T) sInstance.getFeatureInCache(i, t);
            } catch (Throwable th) {
                throw th;
            }
        }
        return t2;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFactory
    public boolean isValid(int i) {
        boolean z = i < OplusFeatureList.OplusIndex.End.ordinal() && i > OplusFeatureList.OplusIndex.Start.ordinal();
        Log.i(TAG, "isValid = " + z + "index = " + i);
        return z;
    }

    public boolean isValidOplusService() {
        return isValidOplusFeature() && isValidOplusAidlOrHidlService();
    }

    public boolean isValidOplusFeature() {
        boolean z;
        synchronized (mLock) {
            z = sIsValidOplusFeature;
        }
        return z;
    }

    private static void createMsgHandler() {
        mHandler = new Handler(Looper.myLooper()) { // from class: com.android.internal.telephony.OplusTelephonyFactory.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    OplusTelephonyFactory.setPhonePriority(0);
                } else {
                    Rlog.i(OplusTelephonyFactory.TAG, "invalid message");
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setPhonePriority(int i) {
        int myTid = Process.myTid();
        Rlog.i(TAG, "before sTid = " + myTid + ", Process.getThreadPriority = " + Process.getThreadPriority(myTid));
        try {
            Process.setThreadPriority(myTid, i);
        } catch (Exception e) {
            Rlog.e(TAG, "setThreadPriority err" + e);
        }
        Rlog.i(TAG, "after sTid = " + myTid + ", Process.getThreadPriority = " + Process.getThreadPriority(myTid));
    }
}

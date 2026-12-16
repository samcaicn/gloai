package com.mob;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.mob.commons.C0244r;
import com.mob.commons.CSCenter;
import com.mob.commons.InternationalDomain;
import com.mob.commons.MobProduct;
import com.mob.commons.s;
import com.mob.commons.u;
import com.mob.commons.v;
import com.mob.commons.x;
import com.mob.tools.MobLog;
import com.mob.tools.proguard.PublicMemberKeeper;
import com.mob.tools.utils.ReflectHelper;
import com.mob.tools.utils.UIHandler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MobSDK implements PublicMemberKeeper {
    public static final int CHANNEL_APICLOUD = 5;
    public static final int CHANNEL_COCOS = 1;
    public static final int CHANNEL_FLUTTER = 4;
    public static final int CHANNEL_JS = 3;
    public static final int CHANNEL_NATIVE = 0;
    public static final int CHANNEL_QUICKSDK = 6;
    public static final int CHANNEL_REACT_NATIVE = 8;
    public static final int CHANNEL_UNIAPP = 7;
    public static final int CHANNEL_UNITY = 2;
    public static final int SDK_VERSION_CODE;
    public static final String SDK_VERSION_NAME;
    private static volatile Context a;

    static {
        int i;
        String str = "1.0.0";
        try {
            str = "2024-10-16".replace("-", ".");
            i = Integer.parseInt("2024-10-16".replace("-", ""));
        } catch (Throwable unused) {
            i = 1;
        }
        SDK_VERSION_CODE = i;
        SDK_VERSION_NAME = str;
    }

    @Deprecated
    public static void canIContinueBusiness(final MobProduct mobProduct, Object obj, final Object obj2) {
        if (obj2 != null) {
            new Thread(new Runnable() { // from class: com.mob.MobSDK.2
                @Override // java.lang.Runnable
                public void run() {
                    if (MobProduct.this == null) {
                        ReflectHelper.invokeInstanceMethodNoThrow(obj2, "onFailure", null, new Throwable("Product can not be null"));
                    } else {
                        ReflectHelper.invokeInstanceMethodNoThrow(obj2, "onComplete", null, Boolean.TRUE);
                    }
                }
            }).start();
            return;
        }
        throw new IllegalArgumentException("callback can not be null");
    }

    public static boolean checkForceHttps() {
        return C0244r.f270f;
    }

    @Deprecated
    public static String checkRequestUrl(String str) {
        return v.a(str);
    }

    public static boolean checkV6() {
        return C0244r.g;
    }

    @Deprecated
    public static String dynamicModifyUrl(String str) {
        return v.a(str);
    }

    public static String getAppSecret() {
        if (TextUtils.isEmpty(C0244r.b)) {
            return C0244r.d;
        }
        return C0244r.b;
    }

    public static String getAppkey() {
        if (x.h()) {
            return u.a();
        }
        return null;
    }

    public static Context getContext() {
        if (a == null) {
            try {
                Context a2 = v.a();
                if (a2 != null) {
                    init(a2);
                }
            } catch (Throwable unused) {
            }
        }
        return a;
    }

    public static Context getContextSafely() {
        return a;
    }

    public static boolean getDefaultPrivacy() {
        return true;
    }

    public static InternationalDomain getDomain() {
        return C0244r.e == null ? InternationalDomain.DEFAULT : C0244r.e;
    }

    public static int getPrivacyGrantedStatus() {
        return x.c();
    }

    public static synchronized void init(Context context) {
        synchronized (MobSDK.class) {
            init(context, null, null);
        }
    }

    public static final int isAuth() {
        return u.b();
    }

    public static final boolean isForb() {
        return u.d();
    }

    public static final boolean isGppVer() {
        return C0244r.i;
    }

    public static final boolean isMob() {
        return u.c();
    }

    public static void setChannel(MobProduct mobProduct, int i) {
        if (isForb()) {
            MobLog.getInstance().d("isForb: true", new Object[0]);
        } else {
            s.a().a(mobProduct, i);
        }
    }

    public static void submitPolicyGrantResult(boolean z) {
        x.b(z);
    }

    public static String syncGetBSDM(String str, String str2, String str3, boolean z) {
        return u.a(str, str2, str3, z);
    }

    public static void updateMobCustomController(MobCustomController mobCustomController) {
        CSCenter.getInstance().updateCustomController(mobCustomController);
    }

    public static void submitPolicyGrantResult(MobCustomController mobCustomController, boolean z) {
        submitPolicyGrantResult(z);
        updateMobCustomController(mobCustomController);
    }

    public static synchronized void init(Context context, String str) {
        synchronized (MobSDK.class) {
            init(context, str, null);
        }
    }

    @Deprecated
    public static void submitPolicyGrantResult(boolean z, final OperationCallback<Void> operationCallback) {
        x.b(z);
        if (operationCallback != null) {
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.MobSDK.1
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    OperationCallback operationCallback2 = OperationCallback.this;
                    if (operationCallback2 == null) {
                        return false;
                    }
                    operationCallback2.onComplete(null);
                    return false;
                }
            });
        }
    }

    public static synchronized void init(Context context, String str, String str2) {
        synchronized (MobSDK.class) {
            if (context == null) {
                Log.e("SDK", "Init error, context is null");
                return;
            }
            if (a == null) {
                a = context.getApplicationContext();
                C0244r.a = str;
                C0244r.b = str2;
                u.a(false);
            } else if (!TextUtils.isEmpty(str) && !str.equals(C0244r.a)) {
                C0244r.a = str;
                C0244r.b = str2;
                u.a(true);
            }
        }
    }
}

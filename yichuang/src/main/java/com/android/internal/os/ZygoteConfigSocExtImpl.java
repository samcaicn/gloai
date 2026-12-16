package com.android.internal.os;

import android.content.ContentResolver;
import android.os.Build;
import android.util.Log;
import com.mediatek.internal.os.AppDispatchPolicy;
import com.mediatek.internal.os.PolicySelector;
import dalvik.system.ZygoteHooks;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class ZygoteConfigSocExtImpl implements IZygoteConfigSocExt {
    private static final String LOG_TAG = "app32_boost";
    private static final int NOT_ALLOW_DYNAMIC_HBT = 3;
    private static volatile ZygoteConfigSocExtImpl sInstance;
    public static AppDispatchPolicy sDispatchPolicy = PolicySelector.get();
    public static int DYNAMIC_POLICY = PolicySelector.getDyn();

    public ZygoteConfigSocExtImpl(Object base) {
    }

    public static ZygoteConfigSocExtImpl getInstance(Object base) {
        if (sInstance == null) {
            synchronized (ZygoteConfigSocExtImpl.class) {
                if (sInstance == null) {
                    sInstance = new ZygoteConfigSocExtImpl(base);
                }
            }
        }
        return sInstance;
    }

    @Override // com.android.internal.os.IZygoteConfigSocExt
    public boolean isApp32BoostEnabled() {
        return sDispatchPolicy != null;
    }

    @Override // com.android.internal.os.IZygoteConfigSocExt
    public boolean shouldAttemptApp32Boost(int zygotePolicyFlags, int runtimeFlags) {
        if (!isApp32BoostEnabled()) {
            return false;
        }
        if (Build.MTK_HBT_ON_64BIT_ONLY_CHIP) {
            return true;
        }
        return sDispatchPolicy.checkZygotePolicy(zygotePolicyFlags) && sDispatchPolicy.checkruntimeFlags(runtimeFlags);
    }

    @Override // com.android.internal.os.IZygoteConfigSocExt
    public boolean shouldAllowUSAP() {
        return DYNAMIC_POLICY == 3;
    }

    @Override // com.android.internal.os.IZygoteConfigSocExt
    public int updateZygotePolicyFlags(ContentResolver cr, int zygotePolicyFlags) {
        if (isApp32BoostEnabled()) {
            int zygoteFlags = zygotePolicyFlags | Integer.MIN_VALUE;
            return zygoteFlags;
        }
        return zygotePolicyFlags;
    }

    @Override // com.android.internal.os.IZygoteConfigSocExt
    public boolean checkPolicy(String packageName) {
        if (packageName != null) {
            boolean enableBoost = sDispatchPolicy.checkPackageName(packageName);
            if (enableBoost) {
                Log.i(LOG_TAG, "run " + packageName);
                return enableBoost;
            }
            return enableBoost;
        }
        if (!Build.MTK_HBT_ON_64BIT_ONLY_CHIP) {
            return false;
        }
        return true;
    }

    @Override // com.android.internal.os.IZygoteConfigSocExt
    public ZygoteServer createTertiaryZygote(String zygoteSocketName) {
        if (!zygoteSocketName.equals(Zygote.TERTIARY_SOCKET_NAME)) {
            return null;
        }
        Zygote.initNativeState();
        ZygoteHooks.stopZygoteNoThreadCreation();
        ZygoteServer zygoteServer = new ZygoteServer(zygoteSocketName, Zygote.USAP_POOL_TERTIARY_SOCKET_NAME);
        return zygoteServer;
    }
}

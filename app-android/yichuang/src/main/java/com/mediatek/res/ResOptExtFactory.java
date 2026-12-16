package com.mediatek.res;

import android.util.Log;
import java.lang.reflect.Constructor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class ResOptExtFactory {
    private static final String TAG = "ResOptExtFactory";
    private static ResOptExtFactory sInstance = null;
    protected static ResOptExt sResOptExt = null;

    public static ResOptExtFactory getInstance() {
        ResOptExtFactory resOptExtFactory;
        if (sInstance == null) {
            try {
                try {
                    Class<?> clazz = Class.forName("com.mediatek.res.ResOptExtFactoryImpl", false, null);
                    Constructor constructorFunc = clazz.getConstructor(new Class[0]);
                    sInstance = (ResOptExtFactory) constructorFunc.newInstance(new Object[0]);
                } catch (Exception e) {
                    Log.w(TAG, "ResOptExtFactoryImpl not found");
                    if (sInstance == null) {
                        resOptExtFactory = new ResOptExtFactory();
                    }
                }
                if (sInstance == null) {
                    resOptExtFactory = new ResOptExtFactory();
                    sInstance = resOptExtFactory;
                }
            } catch (Throwable th) {
                if (sInstance == null) {
                    sInstance = new ResOptExtFactory();
                }
                throw th;
            }
        }
        return sInstance;
    }

    public ResOptExt makeResOptExt() {
        if (sResOptExt == null) {
            sResOptExt = new ResOptExt();
        }
        return sResOptExt;
    }
}

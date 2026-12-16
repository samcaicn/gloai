package com.bytedance.common.jato.boost;

import com.bytedance.common.jato.Jato;
import com.bytedance.common.jato.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CpusetManager {
    private static volatile int[] bigCoreNum = null;
    private static volatile int[] littleCoreNum = null;
    private static boolean mHasInited = false;
    private static final Object mInitLock = new Object();

    private static native void resetCpuSetTid(int i);

    private static native void setCpuSetTid(int i, int[] iArr);

    public static void init() {
        boolean a = a.a();
        synchronized (mInitLock) {
            if (mHasInited) {
                return;
            }
            if (a) {
                littleCoreNum = a.b();
                bigCoreNum = a.c();
            }
            mHasInited = true;
        }
    }

    private static boolean isReady() {
        return (littleCoreNum == null || bigCoreNum == null) ? false : true;
    }

    public static void bindBigCore() {
        bindCore(-1, bigCoreNum);
    }

    public static void bindBigCore(int i) {
        bindCore(i, bigCoreNum);
    }

    public static void bindLittleCore() {
        bindCore(-1, littleCoreNum);
    }

    public static void bindLittleCore(int i) {
        bindCore(i, littleCoreNum);
    }

    public static void resetCoreBind() {
        resetCoreBind(-1);
    }

    private static void bindCore(int i, int[] iArr) {
        if (d.a()) {
            synchronized (mInitLock) {
                if (iArr != null) {
                    if (isReady()) {
                        setCpuSetTid(i, iArr);
                    }
                }
                Jato.getListener().onDebugInfo("cpuset before core fetch or can't work");
            }
        }
    }

    public static void resetCoreBind(int i) {
        if (d.a()) {
            synchronized (mInitLock) {
                if (isReady()) {
                    resetCpuSetTid(i);
                } else {
                    Jato.getListener().onDebugInfo("cpuset before core fetch or can't work");
                }
            }
        }
    }
}

package com.oplus.wrapper.os;

import android.os.Build;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Build {
    public static final boolean IS_ENG = isIsEng();

    private Build() {
    }

    private static boolean isIsEng() {
        return android.os.Build.IS_ENG;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class VERSION {
        public static final int RESOURCES_SDK_INT = getResourcesSdkInt();

        private VERSION() {
        }

        private static int getResourcesSdkInt() {
            return Build.VERSION.RESOURCES_SDK_INT;
        }
    }
}

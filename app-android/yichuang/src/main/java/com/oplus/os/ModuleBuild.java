package com.oplus.os;

import android.os.SystemProperties;
import com.oplus.os.OplusBuild;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ModuleBuild {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class ModuleVersionCodes {
        public static final int OS_14_0 = 30;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class VERSION {
        public static final int SDK_VERSION = OplusBuild.VERSION.SDK_VERSION;
        public static final int SDK_SUB_VERSION = SystemProperties.getInt("ro.build.version.module.sub_api", 1);
    }
}

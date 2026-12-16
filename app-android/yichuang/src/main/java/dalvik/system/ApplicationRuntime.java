package dalvik.system;

import dalvik.system.DexFile;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class ApplicationRuntime {
    private ApplicationRuntime() {
    }

    public static DexFile.OptimizationInfo getBaseApkOptimizationInfo() {
        return VMRuntime.getBaseApkOptimizationInfo();
    }
}

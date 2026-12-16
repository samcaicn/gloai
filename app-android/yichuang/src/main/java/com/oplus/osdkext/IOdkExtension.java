package com.oplus.osdkext;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOdkExtension {
    default int getModuleVersion(String moduleName) {
        return 0;
    }

    default int getOsdkExtVersion(String moduleName) {
        return 0;
    }
}

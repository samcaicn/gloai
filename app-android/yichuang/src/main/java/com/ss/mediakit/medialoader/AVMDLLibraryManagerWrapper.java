package com.ss.mediakit.medialoader;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AVMDLLibraryManagerWrapper {
    public static final int LOADBASELIB = 4;
    public static final int LOADP2PLIB = 1;
    public static final int LOADSSL = 32;
    public static final int LOADTTNETLIB = 2;
    public static final int LOADV1LIB = 8;
    public static final int LOADV2LIB = 16;
    public static final int LOADVCN = 64;

    public static void setLibraryLoadLevel(int i) {
        AVMDLLibraryManager.setLibraryLoadLevel(i);
    }

    public static void setBoringSSLDependency(boolean z) {
        AVMDLLibraryManager.setBoringSSLDependency(z);
    }

    public static void setEnableV2(boolean z) {
        AVMDLLibraryManager.setEnableV2(z);
    }

    public static void setVcnDependency(boolean z) {
        AVMDLLibraryManager.setVcnDependency(z);
    }

    public static void setLibraryLoader(IAVMDLLibraryLoader iAVMDLLibraryLoader) {
        AVMDLLibraryManager.setLibraryLoader((IAVMDLLibraryLoader) ZeusTransformUtils.wrapperContextForParams(iAVMDLLibraryLoader, IAVMDLLibraryLoader.class, "com.byted.broadcast.lite"));
    }

    public static void setNeedBase(boolean z) {
        AVMDLLibraryManager.setNeedBase(z);
    }
}

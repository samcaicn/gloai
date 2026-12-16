package com.mediatek.common.amsplus;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public interface IAmsPlusProcessRecord {
    int getAdj();

    String getPackageName();

    long getPause3DUsage();

    long getPauseAppMemUsage();

    int getPid();

    boolean isLowMemory();

    int setKilledLTK(boolean z);
}

package com.android.internal.content;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IPackageMonitorWrapper {
    default IPackageMonitorExt getExtImpl() {
        return new IPackageMonitorExt() { // from class: com.android.internal.content.IPackageMonitorWrapper.1
        };
    }
}

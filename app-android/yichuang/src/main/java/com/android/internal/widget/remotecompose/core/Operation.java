package com.android.internal.widget.remotecompose.core;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface Operation {
    void apply(RemoteContext remoteContext);

    String deepToString(String str);

    void write(WireBuffer wireBuffer);
}

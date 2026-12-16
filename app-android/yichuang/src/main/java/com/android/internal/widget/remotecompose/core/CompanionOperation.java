package com.android.internal.widget.remotecompose.core;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface CompanionOperation {
    int id();

    String name();

    void read(WireBuffer wireBuffer, List<Operation> list);
}

package com.mediatek.common.net;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public interface IConnectivityServiceExt {
    void UserPrompt();

    boolean ignoreRequest(Object obj);

    void init(Context context);

    boolean isControlBySetting(int i, int i2);
}

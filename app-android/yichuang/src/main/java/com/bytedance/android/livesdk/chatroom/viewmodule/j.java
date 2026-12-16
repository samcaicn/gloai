package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;

/* compiled from: IWidget.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface j extends LifecycleOwner, com.bytedance.ies.a.a {
    void a(Throwable th);

    @Deprecated
    <T> com.bytedance.android.live.core.rxutils.a<T> getAutoUnbindTransformer();

    Context getContext();

    com.bytedance.ies.sdk.widgets.a getDataCenter();

    String j_();

    /* compiled from: IWidget.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.j$-CC, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final /* synthetic */ class CC {
    }
}

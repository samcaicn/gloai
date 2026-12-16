package com.ss.android.ugc.aweme.live.alphaplayer;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: Configuration.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private Context a;
    private LifecycleOwner b;
    private int c = 0;

    /* renamed from: d, reason: collision with root package name */
    private String f243d = "alpha-play-thread";

    public Context getContext() {
        return this.a;
    }

    public c a(Context context) {
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        return this;
    }

    public LifecycleOwner a() {
        return this.b;
    }

    public c a(LifecycleOwner lifecycleOwner) {
        this.b = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        return this;
    }

    public int b() {
        return this.c;
    }

    public c a(int i) {
        this.c = i;
        return this;
    }

    public String c() {
        return this.f243d;
    }
}

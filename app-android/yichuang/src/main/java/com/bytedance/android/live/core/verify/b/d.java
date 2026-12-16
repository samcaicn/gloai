package com.bytedance.android.live.core.verify.b;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VerifyParam.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private Context f3719a;

    public Context getContext() {
        return this.f3719a;
    }

    public void a(Context context) {
        this.f3719a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }
}

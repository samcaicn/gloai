package com.bytedance.android.live.core;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InnerSDKCore.java */
@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static a f3295a;

    public static void a(a aVar) {
        f3295a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public static Context getContext() {
        a aVar = f3295a;
        if (aVar == null) {
            return null;
        }
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
    }
}

package com.bytedance.android.livesdk.livebuild;

import android.content.Context;
import com.airbnb.lottie.Cancellable;
import com.airbnb.lottie.OnCompositionLoadedListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: ILottieDiff.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class c {
    public abstract Cancellable a(Context context, String str, OnCompositionLoadedListener onCompositionLoadedListener);

    public abstract Cancellable a(Context context, JSONObject jSONObject, OnCompositionLoadedListener onCompositionLoadedListener);

    public static void a() {
        a.a(c.class, new b<c>() { // from class: com.bytedance.android.livesdk.livebuild.c.1
            @Override // com.bytedance.android.livesdk.livebuild.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public c a() {
                try {
                    return (c) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.bytedance.android.livesdk.livebuild.Lottie261DiffManager", "com.byted.broadcast.lite").newInstance(), c.class, "com.byted.broadcast.lite");
                } catch (Throwable unused) {
                    return null;
                }
            }
        });
    }
}

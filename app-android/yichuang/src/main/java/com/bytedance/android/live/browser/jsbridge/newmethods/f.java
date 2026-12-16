package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BottomBannerVisibilityMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f extends com.bytedance.ies.web.jsbridge2.f<a, Object> {
    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.live.browser.jsbridge.event.b(aVar.f2990a));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BottomBannerVisibilityMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("visible")
        int f2990a;

        a() {
        }
    }
}

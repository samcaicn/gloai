package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.text.TextUtils;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SetHotsoonMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class bh extends com.bytedance.ies.web.jsbridge2.f<a, Object> {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.android.live.browser.webview.fragment.r f2931a;

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public bh(com.bytedance.android.live.browser.webview.fragment.r rVar) {
        this.f2931a = rVar;
    }

    public Object a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        if (TextUtils.equals("webview_popup", aVar.f2932a)) {
            a.C0090a c0090a = aVar.f2933b;
            this.f2931a.a(c0090a.f2934a, c0090a.f2935b, c0090a.f2936c, c0090a.d, c0090a.e, BaseHybridParamVo.b.H5);
            return null;
        }
        if (TextUtils.equals("lynxview_popup", aVar.f2932a)) {
            a.C0090a c0090a2 = aVar.f2933b;
            this.f2931a.a(c0090a2.f2934a, c0090a2.f2935b, c0090a2.f2936c, c0090a2.d, c0090a2.e, BaseHybridParamVo.b.LYNX);
            return null;
        }
        terminate();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SetHotsoonMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("type")
        String f2932a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("args")
        C0090a f2933b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: SetHotsoonMethod.java */
        /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bh$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class C0090a {

            /* renamed from: a, reason: collision with root package name */
            @SerializedName("url")
            String f2934a;

            /* renamed from: b, reason: collision with root package name */
            @SerializedName("width")
            int f2935b;

            /* renamed from: c, reason: collision with root package name */
            @SerializedName("height")
            int f2936c;

            @SerializedName("radius")
            int d;

            @SerializedName("close_by_mask")
            int e;
        }

        a() {
        }
    }
}

package com.bytedance.android.live.browser.jsbridge.d.a;

import com.bytedance.android.live.browser.webview.fragment.r;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: HalfFullSwitchMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends f<a, Object> {

    /* renamed from: a, reason: collision with root package name */
    private r f2563a;

    public /* synthetic */ Object invoke(Object obj, g gVar) throws Exception {
        return a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public b(r rVar) {
        this.f2563a = rVar;
    }

    public Object a(a aVar, g gVar) throws Exception {
        this.f2563a.b(aVar.f2565b == 1);
        this.f2563a.c(aVar.f2564a == 1);
        this.f2563a.d(aVar.f2566c == 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HalfFullSwitchMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("enable_to_full")
        int f2564a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("enable_to_half")
        int f2565b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("show_close_icon")
        int f2566c;

        a() {
        }
    }
}

package com.bytedance.android.live.browser.jsbridge.f;

import android.app.Activity;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GotoLiveMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends f<C0085a, Object> {

    /* renamed from: a, reason: collision with root package name */
    private Activity f2660a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f2661b;

    /* compiled from: GotoLiveMethod.java */
    /* renamed from: com.bytedance.android.live.browser.jsbridge.f.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class C0085a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("enter_live_source")
        public String f2662a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("user_id")
        public long f2663b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("room_id")
        public long f2664c;
    }

    public /* synthetic */ Object invoke(Object obj, g gVar) throws Exception {
        return a((C0085a) ZeusTransformUtils.preCheckCast(obj, C0085a.class, "com.byted.broadcast.lite"), gVar);
    }

    public a(Activity activity, com.bytedance.ies.sdk.widgets.a aVar) {
        this.f2660a = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.f2661b = aVar;
    }

    public Object a(C0085a c0085a, g gVar) throws Exception {
        ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).gotoLiveByProfile(this.f2660a, this.f2661b, c0085a.f2662a, c0085a.f2663b, c0085a.f2664c);
        return null;
    }
}

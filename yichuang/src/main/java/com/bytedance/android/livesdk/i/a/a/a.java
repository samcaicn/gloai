package com.bytedance.android.livesdk.i.a.a;

import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ChiJiPKActionMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends f<C0146a, Void> {
    private b a;

    /* compiled from: ChiJiPKActionMethod.java */
    /* renamed from: com.bytedance.android.livesdk.i.a.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class C0146a {

        @SerializedName("type")
        public String a;

        @SerializedName("args")
        public C0147a b;

        /* compiled from: ChiJiPKActionMethod.java */
        /* renamed from: com.bytedance.android.livesdk.i.a.a.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0147a {

            @SerializedName("join")
            public int a;

            @SerializedName("rest_time")
            public int b;
        }
    }

    /* compiled from: ChiJiPKActionMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a(C0146a c0146a);
    }

    public /* synthetic */ Object invoke(Object obj, g gVar) throws Exception {
        return a((C0146a) ZeusTransformUtils.preCheckCast(obj, C0146a.class, "com.byted.broadcast.lite"), gVar);
    }

    public a(b bVar) {
        this.a = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
    }

    public Void a(C0146a c0146a, g gVar) throws Exception {
        b bVar = this.a;
        if (bVar == null) {
            return null;
        }
        bVar.a(c0146a);
        return null;
    }
}

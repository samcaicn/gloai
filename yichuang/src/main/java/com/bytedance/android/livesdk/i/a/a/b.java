package com.bytedance.android.livesdk.i.a.a;

import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: NotifyPKEndMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends f<a, Void> {
    private InterfaceC0148b a;

    /* compiled from: NotifyPKEndMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {

        @SerializedName("status")
        public int a;
    }

    /* compiled from: NotifyPKEndMethod.java */
    /* renamed from: com.bytedance.android.livesdk.i.a.a.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0148b {
        void a(a aVar);
    }

    public /* synthetic */ Object invoke(Object obj, g gVar) throws Exception {
        return a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public b(InterfaceC0148b interfaceC0148b) {
        this.a = (InterfaceC0148b) ZeusTransformUtils.wrapperContextForParams(interfaceC0148b, InterfaceC0148b.class, "com.byted.broadcast.lite");
    }

    public Void a(a aVar, g gVar) throws Exception {
        InterfaceC0148b interfaceC0148b = this.a;
        if (interfaceC0148b == null) {
            return null;
        }
        interfaceC0148b.a(aVar);
        return null;
    }
}

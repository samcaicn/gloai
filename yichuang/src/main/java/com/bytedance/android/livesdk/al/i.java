package com.bytedance.android.livesdk.al;

import com.bytedance.android.live.core.utils.u;
import com.bytedance.android.livesdk.aj.b;
import com.bytedance.android.livesdk.al.g;
import com.bytedance.android.livesdk.widget.a_.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SingletonsImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class i implements f {
    public void a(g.c cVar) {
        cVar.a(u.class, new a.a());
        cVar.a(com.bytedance.android.livesdk.aj.a.class, new b.a());
    }

    @Override // com.bytedance.android.livesdk.al.f
    public u a() {
        return (u) ZeusTransformUtils.preCheckCast(a(u.class), u.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.al.f
    public com.bytedance.android.livesdk.aj.a b() {
        return (com.bytedance.android.livesdk.aj.a) ZeusTransformUtils.preCheckCast(a(com.bytedance.android.livesdk.aj.a.class), com.bytedance.android.livesdk.aj.a.class, "com.byted.broadcast.lite");
    }

    private i() {
    }

    private <T> T a(Class<T> cls) {
        return (T) g.a(cls);
    }

    /* compiled from: SingletonsImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements g.b<f> {
        @Override // com.bytedance.android.livesdk.al.g.b
        public g.b.a<f> setup(g.b.a<f> aVar) {
            return aVar.a(new i()).a();
        }
    }
}

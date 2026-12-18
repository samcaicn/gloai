package com.bytedance.android.livesdk.al;

import com.bytedance.android.live.room.n;
import com.bytedance.android.livesdk.al.g;
import com.bytedance.android.livesdk.aq.a;
import com.bytedance.android.livesdk.aq.b;
import com.bytedance.android.livesdk.aq.c;
import com.bytedance.android.livesdk.aq.d;
import com.bytedance.android.livesdk.provideservices.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FlavorImplProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements c {
    private g.c a;

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(g.c cVar) {
        this.a = cVar;
        a(n.class, new glide.a());
        a(com.bytedance.android.livesdk.ae.a.class, new d.a());
        a(com.bytedance.android.livesdk.x.a.a.class, new a.C0042a());
        a(com.bytedance.android.livesdk.ae.b.class, new b.a());
        a(com.bytedance.android.livesdk.ae.c.class, new c.a());
    }

    @Override // com.bytedance.android.livesdk.al.c
    public <T> T a(Class<T> cls) {
        return (T) g.b(cls);
    }

    public <T> void a(Class<T> cls, g.b<T> bVar) {
        this.a.a(cls, (g.b) ZeusTransformUtils.wrapperContextForParams(bVar, g.b.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: FlavorImplProvider.java */
    /* renamed from: com.bytedance.android.livesdk.al.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class C0040a implements g.b<c> {
        @Override // com.bytedance.android.livesdk.al.g.b
        public g.b.a<c> setup(g.b.a<c> aVar) {
            return aVar.a(new a()).a();
        }
    }
}

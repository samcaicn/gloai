package com.bytedance.android.livesdk.live.d;

import com.bytedance.android.livesdk.al.g;

/* compiled from: EntryInfoContainer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public com.bytedance.android.livesdk.live.b.a a;

    public com.bytedance.android.livesdk.live.b.a a(boolean z) {
        com.bytedance.android.livesdk.live.b.a aVar = this.a;
        if (z) {
            this.a = null;
        }
        return aVar;
    }

    public void a(com.bytedance.android.livesdk.live.b.a aVar) {
        this.a = aVar;
    }

    /* compiled from: EntryInfoContainer.java */
    /* renamed from: com.bytedance.android.livesdk.live.d.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class C0170a implements g.b<a> {
        @Override // com.bytedance.android.livesdk.al.g.b
        public g.b.a<a> setup(g.b.a<a> aVar) {
            return aVar.a(new a()).a();
        }
    }
}

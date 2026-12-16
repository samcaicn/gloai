package com.bytedance.android.livesdk.gift.effect.entry.d;

import com.bytedance.android.livesdk.gift.effect.entry.d.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: EntryInterceptorChain.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements b.a {
    private List<b> a;
    private com.bytedance.android.livesdk.gift.effect.entry.c.b b;
    private int c;

    public a(int i, List<b> list, com.bytedance.android.livesdk.gift.effect.entry.c.b bVar) {
        List<b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.effect.entry.c.b bVar2 = (com.bytedance.android.livesdk.gift.effect.entry.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.gift.effect.entry.c.b.class, "com.byted.broadcast.lite");
        this.c = i;
        this.a = list2;
        this.b = bVar2;
    }

    @Override // com.bytedance.android.livesdk.gift.effect.entry.d.b.a
    public boolean a(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        if (this.c >= this.a.size()) {
            return false;
        }
        return ((b) ZeusTransformUtils.preCheckCast(this.a.get(this.c), b.class, "com.byted.broadcast.lite")).a(new a(this.c + 1, this.a, this.b), aVar);
    }

    @Override // com.bytedance.android.livesdk.gift.effect.entry.d.b.a
    public com.bytedance.android.livesdk.gift.effect.entry.c.b a() {
        return this.b;
    }
}

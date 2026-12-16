package com.bytedance.android.livesdk.gift.platform.core.manager;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: AnimationEngineManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private static a a;
    private Map<com.bytedance.android.live.gift.b, com.bytedance.android.live.gift.c> b = new HashMap();

    public static a a() {
        if (a == null) {
            a = new a();
        }
        return a;
    }

    private a() {
    }

    public void a(com.bytedance.android.live.gift.b bVar, com.bytedance.android.live.gift.c cVar) throws Exception {
        com.bytedance.android.live.gift.c cVar2 = (com.bytedance.android.live.gift.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.live.gift.c.class, "com.byted.broadcast.lite");
        if (this.b.containsKey(bVar)) {
            throw new Exception("GiftType " + bVar.toString() + " already has been set, or you should call release firstly.");
        }
        this.b.put(bVar, cVar2);
    }

    public com.bytedance.android.live.gift.c a(com.bytedance.android.live.gift.b bVar) {
        return (com.bytedance.android.live.gift.c) ZeusTransformUtils.preCheckCast(this.b.get(bVar), com.bytedance.android.live.gift.c.class, "com.byted.broadcast.lite");
    }

    public void b(com.bytedance.android.live.gift.b bVar) {
        if (this.b.containsKey(bVar)) {
            com.bytedance.android.live.gift.c cVar = (com.bytedance.android.live.gift.c) ZeusTransformUtils.preCheckCast(this.b.get(bVar), com.bytedance.android.live.gift.c.class, "com.byted.broadcast.lite");
            if (cVar != null) {
                cVar.b();
                cVar.c();
            }
            this.b.remove(bVar);
        }
    }
}

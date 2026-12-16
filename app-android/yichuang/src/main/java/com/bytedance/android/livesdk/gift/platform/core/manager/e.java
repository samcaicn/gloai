package com.bytedance.android.livesdk.gift.platform.core.manager;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MonkeyGameEngineManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e {
    private static volatile e a;
    private com.bytedance.android.live.gift.a.a.a b;

    public static e a() {
        if (a == null) {
            synchronized (e.class) {
                if (a == null) {
                    a = new e();
                }
            }
        }
        return a;
    }

    private e() {
    }

    public void a(com.bytedance.android.live.gift.a.a.a aVar) {
        this.b = (com.bytedance.android.live.gift.a.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.gift.a.a.a.class, "com.byted.broadcast.lite");
    }

    public void b() {
        this.b = null;
    }
}

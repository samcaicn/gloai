package com.bytedance.android.livesdk.gift.doodle;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: DoodleGift.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    private List<g> a;
    private int b;
    private int c;
    private int d;

    public b(List<g> list, int i, int i2, int i3) {
        this.a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public List<g> a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }
}

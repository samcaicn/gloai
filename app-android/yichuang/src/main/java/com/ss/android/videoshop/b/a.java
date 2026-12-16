package com.ss.android.videoshop.b;

import com.ss.ttvideoengine.Resolution;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AutoResolutionChangeEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends d {
    private Resolution a;
    private int b;

    public a() {
        super(119);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Resolution resolution, int i) {
        super(119);
        Resolution resolution2 = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
        this.a = resolution2;
        this.b = i;
    }
}

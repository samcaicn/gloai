package com.ss.android.videoshop.b;

import com.ss.ttvideoengine.Resolution;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DefinitionChangeEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f extends d {
    private String a;
    private boolean b;
    private Resolution c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i, Resolution resolution, boolean z) {
        super(i);
        Resolution resolution2 = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
        this.b = false;
        this.c = resolution2;
        if (resolution2 != null) {
            this.a = resolution2.toString();
        }
        this.b = z;
    }
}

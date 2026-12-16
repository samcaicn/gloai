package com.ss.android.videoshop.b;

import com.ss.ttvideoengine.utils.Error;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ExternalSubtitlesPathInfoEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h extends d {
    private Error a;
    private String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, Error error) {
        super(213);
        Error error2 = (Error) ZeusTransformUtils.wrapperContextForParams(error, Error.class, "com.byted.broadcast.lite");
        this.a = null;
        this.b = null;
        this.a = error2;
        this.b = str;
    }
}

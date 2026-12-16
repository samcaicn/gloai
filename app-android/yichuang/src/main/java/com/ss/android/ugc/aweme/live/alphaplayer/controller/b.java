package com.ss.android.ugc.aweme.live.alphaplayer.controller;

import com.ss.android.ugc.aweme.live.alphaplayer.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PlayerControllerFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    public static a a(boolean z, c cVar, com.ss.android.ugc.aweme.live.alphaplayer.d.c cVar2) {
        com.ss.android.ugc.aweme.live.alphaplayer.d.c cVar3 = (com.ss.android.ugc.aweme.live.alphaplayer.d.c) ZeusTransformUtils.wrapperContextForParams(cVar2, com.ss.android.ugc.aweme.live.alphaplayer.d.c.class, "com.byted.broadcast.lite");
        if (z) {
            return PlayerController.a(cVar, cVar3);
        }
        return PlayerControllerNormal.a(cVar, cVar3);
    }
}

package com.ss.bytertc.engine.handler;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class RTCEngineEventHandler {
    private a a = a.IDLE;
    private long b = 0;
    private WeakReference<com.ss.bytertc.engine.d_.a> c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private enum a {
        IDLE,
        IN_ROOM;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public RTCEngineEventHandler(com.ss.bytertc.engine.d_.a aVar) {
        this.c = new WeakReference<>(aVar);
    }
}

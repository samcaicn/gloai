package com.apm.insight.l;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class x {
    public static Thread a(Runnable runnable, String str) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (runnable2 == null) {
            return null;
        }
        Thread thread = str == null ? new Thread(runnable2) : new Thread(runnable2, str);
        thread.start();
        return thread;
    }
}

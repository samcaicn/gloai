package com.ss.avframework.livestreamv2.k;

import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: TimerTaskUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private static Map<String, Timer> a = new HashMap();

    public static void a(Runnable runnable, int i, String str) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        a(str);
        PthreadTimer pthreadTimer = new PthreadTimer("imerTaskUtils");
        long j = i;
        pthreadTimer.schedule(new TimerTask(runnable2) { // from class: com.ss.avframework.livestreamv2.k.c.1
            final /* synthetic */ Runnable a;

            {
                this.a = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                this.a.run();
            }
        }, j, j);
        a.put(str, pthreadTimer);
    }

    public static void a(String str) {
        Timer timer = (Timer) ZeusTransformUtils.preCheckCast(a.get(str), Timer.class, "com.byted.broadcast.lite");
        if (timer != null) {
            timer.cancel();
            a.remove(str);
        }
    }
}

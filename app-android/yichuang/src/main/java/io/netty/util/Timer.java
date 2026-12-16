package io.netty.util;

import java.util.Set;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface Timer {
    Timeout newTimeout(TimerTask timerTask, long j2, TimeUnit timeUnit);

    Set<Timeout> stop();
}

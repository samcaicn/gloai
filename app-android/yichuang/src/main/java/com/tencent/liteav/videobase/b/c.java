package com.tencent.liteav.videobase.b;

import android.os.Looper;
import android.os.SystemClock;
import com.tencent.liteav.base.util.CustomHandler;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class c {
    public e c;
    private final CustomHandler e;
    public final AtomicInteger a = new AtomicInteger(-1);
    public Object b = null;
    private final String d = String.format(Locale.ENGLISH, "// %s-%s E8083882-0D59-47A1-B4B6-25C15A69875A\nvoid main() {gl_FragColor = vec4(0, 0, 0, 0);}", Integer.valueOf(hashCode()), Long.valueOf(SystemClock.uptimeMillis()));

    public c(Looper looper) {
        this.e = new CustomHandler(looper);
    }

    public final void a() {
        this.e.post(d.a(this));
    }
}

package com.ss.avframework.livestreamv2;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: VideoFrameStatics.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class q {
    private List<Long> a = new ArrayList();
    private final int b;

    private void update() {
        if (this.a.isEmpty()) {
            return;
        }
        Long valueOf = Long.valueOf(System.currentTimeMillis() - this.b);
        while (!this.a.isEmpty()) {
            Long l = (Long) ZeusTransformUtils.preCheckCast(this.a.get(0), Long.class, "com.byted.broadcast.lite");
            if (l.longValue() >= valueOf.longValue()) {
                return;
            } else {
                this.a.remove(l);
            }
        }
    }

    public q(int i) {
        this.b = i;
    }

    public void a() {
        synchronized (this.a) {
            update();
            this.a.add(Long.valueOf(System.currentTimeMillis()));
        }
    }

    public float b() {
        synchronized (this.a) {
            update();
            if (this.a.isEmpty()) {
                return 0.0f;
            }
            Long l = (Long) ZeusTransformUtils.preCheckCast(this.a.get(0), Long.class, "com.byted.broadcast.lite");
            Long valueOf = Long.valueOf(((Long) ZeusTransformUtils.preCheckCast(this.a.get(r3.size() - 1), Long.class, "com.byted.broadcast.lite")).longValue() - l.longValue());
            if (valueOf.longValue() == 0) {
                return 0.0f;
            }
            return (this.a.size() * 1000.0f) / ((float) valueOf.longValue());
        }
    }
}

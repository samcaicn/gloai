package com.bytedance.android.livesdk.performance.c_;

import java.util.HashMap;
import java.util.Map;

/* compiled from: LivePlayerStallMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements a {
    private b a;
    private long b = 0;
    private long c = 0;
    private long d = 0;
    private long e = 0;
    private long f = 0;
    private long g = 0;
    private volatile boolean h = false;

    public c(b bVar) {
        this.a = bVar;
    }

    public synchronized void a() {
        if (!this.h && this.a != null) {
            this.h = true;
            d();
            this.a.a(this);
        }
    }

    public synchronized Map<String, Long> b() {
        if (this.h && this.a != null) {
            this.h = false;
            this.a.b(this);
            Map<String, Long> c = c();
            d();
            return c;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.performance.c_.a
    public void a(Long l) {
        this.b++;
        this.c += l.longValue();
    }

    @Override // com.bytedance.android.livesdk.performance.c_.a
    public void b(Long l) {
        this.d++;
        this.e += l.longValue();
    }

    @Override // com.bytedance.android.livesdk.performance.c_.a
    public void c(Long l) {
        this.f++;
        this.g += l.longValue();
    }

    private Map<String, Long> c() {
        HashMap hashMap = new HashMap();
        hashMap.put("video_render_stall_count", Long.valueOf(this.b));
        hashMap.put("video_render_stall_duration", Long.valueOf(this.c));
        hashMap.put("audio_stall_count", Long.valueOf(this.d));
        hashMap.put("audio_stall_duration", Long.valueOf(this.e));
        hashMap.put("net_stall_count", Long.valueOf(this.f));
        hashMap.put("net_stall_duration", Long.valueOf(this.g));
        return hashMap;
    }

    private void d() {
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
    }
}

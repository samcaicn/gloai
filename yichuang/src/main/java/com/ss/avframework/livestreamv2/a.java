package com.ss.avframework.livestreamv2;

import com.ss.avframework.engine.AudioSink;
import com.ss.avframework.livestreamv2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AudioFrameAvailableSink.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends AudioSink {
    private List<e.b> a = new ArrayList();
    private List<e.b> b = new ArrayList();
    private List<e.b> c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final Object f515d = new Object();

    public void a(e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        synchronized (this.f515d) {
            this.c.remove(bVar2);
            if (!this.a.contains(bVar2) && !this.b.contains(bVar2)) {
                this.b.add(bVar2);
            }
        }
    }

    public void b(e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        synchronized (this.f515d) {
            this.b.remove(bVar2);
            if (this.a.contains(bVar2) && !this.c.contains(bVar2)) {
                this.c.add(bVar2);
            }
        }
    }
}

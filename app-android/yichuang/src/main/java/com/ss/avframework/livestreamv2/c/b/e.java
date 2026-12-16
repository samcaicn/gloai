package com.ss.avframework.livestreamv2.c.b;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InteractAudioSinkFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e implements com.ss.avframework.livestreamv2.c.b.a.e {
    private final f a;
    private int b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private int f583d;

    /* renamed from: e, reason: collision with root package name */
    private int f584e;

    @Override // com.ss.avframework.livestreamv2.c.b.a.e
    public int c() {
        return 10;
    }

    public e(f fVar) {
        this.b = 2;
        this.c = 44100;
        this.a = fVar;
        if (fVar != null) {
            this.b = fVar.e();
            this.c = fVar.f();
        }
    }

    @Override // com.ss.avframework.livestreamv2.c.b.a.e
    public com.ss.avframework.livestreamv2.c.b.a.d a(String str) {
        this.f583d++;
        if (str == null) {
            str = com.ss.avframework.livestreamv2.c.h.a;
        }
        return new d(this.a, str, this.c, this.b);
    }

    @Override // com.ss.avframework.livestreamv2.c.b.a.e
    public void a(com.ss.avframework.livestreamv2.c.b.a.d dVar) {
        com.ss.avframework.livestreamv2.c.b.a.d dVar2 = (com.ss.avframework.livestreamv2.c.b.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.avframework.livestreamv2.c.b.a.d.class, "com.byted.broadcast.lite");
        this.f584e++;
        if (ZeusTransformUtils.instanceOf(dVar2, d.class)) {
            ((d) ZeusTransformUtils.preCheckCast(dVar2, d.class, "com.byted.broadcast.lite")).a();
        }
    }

    @Override // com.ss.avframework.livestreamv2.c.b.a.e
    public int a() {
        return this.c;
    }

    @Override // com.ss.avframework.livestreamv2.c.b.a.e
    public int b() {
        return this.b;
    }
}

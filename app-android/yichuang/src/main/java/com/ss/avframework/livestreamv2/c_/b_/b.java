package com.ss.avframework.livestreamv2.c_.b_;

import com.ss.avframework.livestreamv2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InteractAudioClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class b implements com.ss.avframework.livestreamv2.c_.b_.a_.b, e.b {
    private com.ss.avframework.livestreamv2.c_.b_.a_.a a;
    private int b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f560d = false;

    /* renamed from: e, reason: collision with root package name */
    private com.ss.avframework.livestreamv2.c_.b_.f_.i f561e = new com.ss.avframework.livestreamv2.c_.b_.f_.i(1000);

    public b(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.a_.b
    public void a(com.ss.avframework.livestreamv2.c_.b_.a_.a aVar) {
        this.a = (com.ss.avframework.livestreamv2.c_.b_.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.avframework.livestreamv2.c_.b_.a_.a.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.a_.b
    public void a() {
        this.f560d = false;
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.a_.b
    public void b() {
        this.a = null;
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.a_.b
    public com.ss.avframework.livestreamv2.c_.b_.f_.i c() {
        return this.f561e;
    }
}

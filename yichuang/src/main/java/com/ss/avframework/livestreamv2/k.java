package com.ss.avframework.livestreamv2;

import com.ss.avframework.b.b;
import com.ss.avframework.utils.TEBundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* compiled from: LiveStreamStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class k extends com.ss.avframework.b.b {
    private final WeakReference<TEBundle> b;
    private final WeakReference<TEBundle> c;

    /* renamed from: d, reason: collision with root package name */
    private final TEBundle f857d;

    /* renamed from: e, reason: collision with root package name */
    private i f858e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f859f;

    public k(TEBundle tEBundle, TEBundle tEBundle2, b.a aVar) {
        super((b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite"));
        this.b = new WeakReference<>(tEBundle);
        this.c = new WeakReference<>(tEBundle2);
        this.f857d = new TEBundle();
    }

    @Override // com.ss.avframework.b.b, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        this.f859f = true;
        this.f857d.a();
        super.a();
    }

    public void a(i iVar) {
        this.f858e = iVar;
    }
}

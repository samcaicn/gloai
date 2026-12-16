package com.facebook.imagepipeline.d;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.aj;
import com.facebook.imagepipeline.producers.at;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: AbstractProducerToDataSourceAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a<T> extends com.facebook.b.a<T> {
    private final at a;
    private final com.facebook.imagepipeline.h.c b;

    public a(aj<T> ajVar, at atVar, com.facebook.imagepipeline.h.c cVar) {
        aj ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.h.c cVar2 = (com.facebook.imagepipeline.h.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.h.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("AbstractProducerToDataSourceAdapter()");
        }
        this.a = atVar;
        this.b = cVar2;
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("AbstractProducerToDataSourceAdapter()->onRequestStart");
        }
        cVar2.a(atVar.a(), atVar.d(), atVar.b(), atVar.f());
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("AbstractProducerToDataSourceAdapter()->produceResult");
        }
        ajVar2.a(k(), atVar);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
    }

    private Consumer<T> k() {
        return new com.facebook.imagepipeline.producers.b<T>() { // from class: com.facebook.imagepipeline.d.a.1
            @Override // com.facebook.imagepipeline.producers.b
            public void a(@Nullable T t, int i) {
                a.this.a((a) t, i);
            }

            @Override // com.facebook.imagepipeline.producers.b
            public void a(Throwable th) {
                a.this.b(th);
            }

            @Override // com.facebook.imagepipeline.producers.b
            public void a() {
                a.this.l();
            }

            @Override // com.facebook.imagepipeline.producers.b
            public void a(float f) {
                a.this.a(f);
            }
        };
    }

    public void a(@Nullable T t, int i) {
        boolean a = com.facebook.imagepipeline.producers.b.a(i);
        if (super.setResult(t, a) && a) {
            this.b.a(this.a.a(), this.a.b(), this.a.f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Throwable th) {
        if (super.a(th)) {
            this.b.a(this.a.a(), this.a.b(), th, this.a.f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void l() {
        h.b(a());
    }

    @Override // com.facebook.b.a, com.facebook.b.c
    public boolean h() {
        if (!super.h()) {
            return false;
        }
        if (super.b()) {
            return true;
        }
        this.b.a(this.a.b());
        this.a.i();
        return true;
    }
}

package com.facebook.imagepipeline.producers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DelegatingConsumer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class m<I, O> extends b<I> {
    private final Consumer<O> a;

    public m(Consumer<O> consumer) {
        this.a = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Consumer<O> d() {
        return this.a;
    }

    @Override // com.facebook.imagepipeline.producers.b
    public void a(Throwable th) {
        this.a.b(th);
    }

    @Override // com.facebook.imagepipeline.producers.b
    public void a() {
        this.a.b();
    }

    @Override // com.facebook.imagepipeline.producers.b
    public void a(float f) {
        this.a.b(f);
    }
}

package com.facebook.imagepipeline.producers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: StatefulProducerRunnable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class au<T> extends com.facebook.common.b.h<T> {
    private final Consumer<T> b;
    private final am c;
    private final String d;
    private final String e;

    public Map<String, String> b(Exception exc) {
        return null;
    }

    public Map<String, String> c(T t) {
        return null;
    }

    public Map<String, String> e() {
        return null;
    }

    public au(Consumer<T> consumer, am amVar, String str, String str2) {
        Consumer<T> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        am amVar2 = (am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = consumer2;
        this.c = amVar2;
        this.d = str;
        this.e = str2;
        amVar2.a(str2, str);
    }

    @Override // com.facebook.common.b.h
    public void a(T t) {
        am amVar = this.c;
        String str = this.e;
        amVar.a(str, this.d, amVar.c(str) ? c(t) : null);
        this.b.b(t, 1);
    }

    @Override // com.facebook.common.b.h
    public void a(Exception exc) {
        am amVar = this.c;
        String str = this.e;
        amVar.a(str, this.d, exc, amVar.c(str) ? b(exc) : null);
        this.b.b(exc);
    }

    @Override // com.facebook.common.b.h
    public void b() {
        am amVar = this.c;
        String str = this.e;
        amVar.b(str, this.d, amVar.c(str) ? e() : null);
        this.b.b();
    }
}

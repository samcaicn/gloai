package com.facebook.imagepipeline.producers;

import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import javax.annotation.Nullable;

/* compiled from: FetchState.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class s {
    private final Consumer<com.facebook.imagepipeline.g.e> a;
    private final ak b;
    private long c;
    private int d;

    @Nullable
    private com.facebook.imagepipeline.common.a e;

    public s(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        Consumer<com.facebook.imagepipeline.g.e> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = consumer2;
        this.b = akVar2;
        this.c = 0L;
    }

    public Consumer<com.facebook.imagepipeline.g.e> a() {
        return this.a;
    }

    public ak getContext() {
        return this.b;
    }

    public String b() {
        return this.b.b();
    }

    public am c() {
        return this.b.c();
    }

    public Uri d() {
        return this.b.a().b();
    }

    @Nullable
    public List<Uri> e() {
        return this.b.a().c();
    }

    public long f() {
        return this.c;
    }

    public void a(long j) {
        this.c = j;
    }

    public int g() {
        return this.d;
    }

    @Nullable
    public com.facebook.imagepipeline.common.a h() {
        return this.e;
    }
}

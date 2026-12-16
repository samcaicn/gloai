package com.facebook.imagepipeline.a.a;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;

/* compiled from: AnimatedImageResultBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    private final c a;
    private com.facebook.common.g.a<Bitmap> b;
    private List<com.facebook.common.g.a<Bitmap>> c;
    private int d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(c cVar) {
        this.a = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public c a() {
        return this.a;
    }

    public com.facebook.common.g.a<Bitmap> b() {
        return com.facebook.common.g.a.b(this.b);
    }

    public f a(com.facebook.common.g.a<Bitmap> aVar) {
        this.b = com.facebook.common.g.a.b(aVar);
        return this;
    }

    public int c() {
        return this.d;
    }

    public f a(int i) {
        this.d = i;
        return this;
    }

    public List<com.facebook.common.g.a<Bitmap>> d() {
        return com.facebook.common.g.a.a((Collection) this.c);
    }

    public f a(List<com.facebook.common.g.a<Bitmap>> list) {
        this.c = com.facebook.common.g.a.a((Collection) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e e() {
        try {
            return new e(this);
        } finally {
            com.facebook.common.g.a.c(this.b);
            this.b = null;
            com.facebook.common.g.a.a((Iterable<? extends com.facebook.common.g.a<?>>) this.c);
            this.c = null;
        }
    }
}

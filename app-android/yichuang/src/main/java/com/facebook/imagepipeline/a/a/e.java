package com.facebook.imagepipeline.a.a;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import javax.annotation.Nullable;

/* compiled from: AnimatedImageResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    private final c a;
    private final int b;

    @Nullable
    private com.facebook.common.g.a<Bitmap> c;

    @Nullable
    private List<com.facebook.common.g.a<Bitmap>> d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(f fVar) {
        this.a = (c) ZeusTransformUtils.preCheckCast(h.a(fVar.a()), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = fVar.c();
        this.c = fVar.b();
        this.d = fVar.d();
    }

    private e(c cVar) {
        this.a = (c) ZeusTransformUtils.preCheckCast(h.a((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = 0;
    }

    public static e a(c cVar) {
        return new e((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static f b(c cVar) {
        return new f((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public c a() {
        return this.a;
    }

    @Nullable
    public synchronized com.facebook.common.g.a<Bitmap> a(int i) {
        List<com.facebook.common.g.a<Bitmap>> list = this.d;
        if (list == null) {
            return null;
        }
        return com.facebook.common.g.a.b((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(list.get(i), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public synchronized boolean b(int i) {
        boolean z;
        List<com.facebook.common.g.a<Bitmap>> list = this.d;
        if (list != null) {
            z = list.get(i) != null;
        }
        return z;
    }

    public synchronized com.facebook.common.g.a<Bitmap> b() {
        return com.facebook.common.g.a.b(this.c);
    }

    public synchronized void c() {
        com.facebook.common.g.a.c(this.c);
        this.c = null;
        com.facebook.common.g.a.a((Iterable<? extends com.facebook.common.g.a<?>>) this.d);
        this.d = null;
    }

    public synchronized int d() {
        List<com.facebook.common.g.a<Bitmap>> list;
        list = this.d;
        return list != null ? list.size() : 0;
    }
}

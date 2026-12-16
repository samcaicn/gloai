package com.facebook.imagepipeline.g;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: CloseableStaticBitmap.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d extends b {
    private com.facebook.common.g.a<Bitmap> b;
    private volatile Bitmap c;
    private final i d;
    private final int e;
    private final int f;

    public d(Bitmap bitmap, com.facebook.common.g.c<Bitmap> cVar, i iVar, int i) {
        this(bitmap, (com.facebook.common.g.c<Bitmap>) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.common.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, 0);
    }

    public d(Bitmap bitmap, com.facebook.common.g.c<Bitmap> cVar, i iVar, int i, int i2) {
        com.facebook.common.g.c cVar2 = (com.facebook.common.g.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.common.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = (Bitmap) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(bitmap), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = com.facebook.common.g.a.a(this.c, (com.facebook.common.g.c) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(cVar2), com.facebook.common.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.d = iVar2;
        this.e = i;
        this.f = i2;
    }

    public d(com.facebook.common.g.a<Bitmap> aVar, i iVar, int i) {
        this(aVar, (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, 0);
    }

    public d(com.facebook.common.g.a<Bitmap> aVar, i iVar, int i, int i2) {
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.g.a<Bitmap> aVar2 = (com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(aVar.c()), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = aVar2;
        this.c = (Bitmap) ZeusTransformUtils.preCheckCast(aVar2.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = iVar2;
        this.e = i;
        this.f = i2;
    }

    public d(com.facebook.common.g.a<Bitmap> aVar, i iVar, int i, int i2, com.facebook.d.c cVar) {
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.g.a<Bitmap> aVar2 = (com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(aVar.c()), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = aVar2;
        this.c = (Bitmap) ZeusTransformUtils.preCheckCast(aVar2.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = iVar2;
        this.e = i;
        this.f = i2;
        this.a = cVar;
    }

    @Override // com.facebook.imagepipeline.g.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.facebook.common.g.a<Bitmap> m = m();
        if (m != null) {
            m.close();
        }
    }

    private synchronized com.facebook.common.g.a<Bitmap> m() {
        com.facebook.common.g.a<Bitmap> aVar;
        aVar = this.b;
        this.b = null;
        this.c = null;
        return aVar;
    }

    @Nullable
    public synchronized com.facebook.common.g.a<Bitmap> g() {
        return com.facebook.common.g.a.b(this.b);
    }

    @Override // com.facebook.imagepipeline.g.c
    public synchronized boolean c() {
        return this.b == null;
    }

    @Override // com.facebook.imagepipeline.g.b
    public Bitmap f() {
        return this.c;
    }

    @Override // com.facebook.imagepipeline.g.c
    public int d() {
        return com.facebook.imageutils.a.a(this.c);
    }

    @Override // com.facebook.imagepipeline.g.f
    public int a() {
        int i;
        if (this.e % 180 != 0 || (i = this.f) == 5 || i == 7) {
            return b(this.c);
        }
        return a(this.c);
    }

    @Override // com.facebook.imagepipeline.g.f
    public int b() {
        int i;
        if (this.e % 180 != 0 || (i = this.f) == 5 || i == 7) {
            return a(this.c);
        }
        return b(this.c);
    }

    private static int a(@Nullable Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getWidth();
    }

    private static int b(@Nullable Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getHeight();
    }

    public int k() {
        return this.e;
    }

    public int l() {
        return this.f;
    }

    @Override // com.facebook.imagepipeline.g.c
    public i h() {
        return this.d;
    }
}

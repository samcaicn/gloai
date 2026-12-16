package com.facebook.imagepipeline.memory;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LruBitmapPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class r implements d {
    protected final ac<Bitmap> a;
    private final int b;
    private int c;
    private final ag d;
    private int e;

    @Override // com.facebook.common.f.f, com.facebook.common.g.c
    public /* synthetic */ void a(Object obj) {
        a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public r(int i, int i2, ag agVar) {
        ag agVar2 = (ag) ZeusTransformUtils.wrapperContextForParams(agVar, ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = new e();
        this.b = i;
        this.c = i2;
        this.d = agVar2;
    }

    @Override // com.facebook.common.f.c
    public void a(com.facebook.common.f.b bVar) {
        c((int) (this.b * (1.0d - bVar.a())));
    }

    private synchronized void c(int i) {
        Bitmap bitmap;
        while (this.e > i && (bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(this.a.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            int b = this.a.b((ac<Bitmap>) bitmap);
            this.e -= b;
            this.d.c(b);
        }
    }

    @Override // com.facebook.common.f.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized Bitmap a(int i) {
        int i2 = this.e;
        int i3 = this.b;
        if (i2 > i3) {
            c(i3);
        }
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(this.a.b(i), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bitmap != null) {
            int b = this.a.b((ac<Bitmap>) bitmap);
            this.e -= b;
            this.d.a(b);
            return bitmap;
        }
        return d(i);
    }

    private Bitmap d(int i) {
        this.d.b(i);
        return Bitmap.createBitmap(1, i, Bitmap.Config.ALPHA_8);
    }

    public synchronized void a(Bitmap bitmap) {
        int b = this.a.b((ac<Bitmap>) bitmap);
        if (b <= this.c) {
            this.d.d(b);
            this.a.a(bitmap);
            this.e += b;
        }
    }
}

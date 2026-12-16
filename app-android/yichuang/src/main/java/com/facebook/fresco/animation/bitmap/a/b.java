package com.facebook.fresco.animation.bitmap.a;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.fresco.animation.bitmap.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: KeepLastFrameCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements com.facebook.fresco.animation.bitmap.a {
    private int a = -1;

    @Nullable
    private a.InterfaceC0124a b;

    @Nullable
    private com.facebook.common.g.a<Bitmap> c;

    @Override // com.facebook.fresco.animation.bitmap.a
    public void b(int i, com.facebook.common.g.a<Bitmap> aVar, int i2) {
    }

    @Override // com.facebook.fresco.animation.bitmap.a
    @Nullable
    public synchronized com.facebook.common.g.a<Bitmap> a(int i) {
        if (this.a != i) {
            return null;
        }
        return com.facebook.common.g.a.b(this.c);
    }

    @Override // com.facebook.fresco.animation.bitmap.a
    @Nullable
    public synchronized com.facebook.common.g.a<Bitmap> b(int i) {
        return com.facebook.common.g.a.b(this.c);
    }

    @Override // com.facebook.fresco.animation.bitmap.a
    public synchronized com.facebook.common.g.a<Bitmap> a(int i, int i2, int i3) {
        try {
        } finally {
            b();
        }
        return com.facebook.common.g.a.b(this.c);
    }

    @Override // com.facebook.fresco.animation.bitmap.a
    public synchronized boolean c(int i) {
        boolean z;
        if (i == this.a) {
            z = com.facebook.common.g.a.a((com.facebook.common.g.a<?>) this.c);
        }
        return z;
    }

    @Override // com.facebook.fresco.animation.bitmap.a
    public synchronized void a() {
        b();
    }

    @Override // com.facebook.fresco.animation.bitmap.a
    public synchronized void a(int i, com.facebook.common.g.a<Bitmap> aVar, int i2) {
        int i3;
        if (aVar != null) {
            if (this.c != null && ((Bitmap) ZeusTransformUtils.preCheckCast(aVar.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).equals(this.c.a())) {
                return;
            }
        }
        com.facebook.common.g.a.c(this.c);
        a.InterfaceC0124a interfaceC0124a = this.b;
        if (interfaceC0124a != null && (i3 = this.a) != -1) {
            interfaceC0124a.b(this, i3);
        }
        this.c = com.facebook.common.g.a.b(aVar);
        a.InterfaceC0124a interfaceC0124a2 = this.b;
        if (interfaceC0124a2 != null) {
            interfaceC0124a2.a(this, i);
        }
        this.a = i;
    }

    private synchronized void b() {
        int i;
        a.InterfaceC0124a interfaceC0124a = this.b;
        if (interfaceC0124a != null && (i = this.a) != -1) {
            interfaceC0124a.b(this, i);
        }
        com.facebook.common.g.a.c(this.c);
        this.c = null;
        this.a = -1;
    }
}

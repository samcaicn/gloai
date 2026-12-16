package com.facebook.imagepipeline.memory;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BitmapCounter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private int a;
    private long b;
    private final int c;
    private final int d;
    private final com.facebook.common.g.c<Bitmap> e;

    public b(int i, int i2) {
        com.facebook.common.internal.h.a(i > 0);
        com.facebook.common.internal.h.a(i2 > 0);
        this.c = i;
        this.d = i2;
        this.e = new com.facebook.common.g.c<Bitmap>() { // from class: com.facebook.imagepipeline.memory.b.1
            @Override // com.facebook.common.g.c
            public /* synthetic */ void a(Bitmap bitmap) {
                a2((Bitmap) ZeusTransformUtils.preCheckCast(bitmap, Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(Bitmap bitmap) {
                try {
                    b.this.b(bitmap);
                } finally {
                    bitmap.recycle();
                }
            }
        };
    }

    public synchronized boolean a(Bitmap bitmap) {
        int a = com.facebook.imageutils.a.a(bitmap);
        int i = this.a;
        if (i < this.c) {
            long j = this.b;
            long j2 = a;
            if (j + j2 <= this.d) {
                this.a = i + 1;
                this.b = j + j2;
                return true;
            }
        }
        return false;
    }

    public synchronized void b(Bitmap bitmap) {
        int a = com.facebook.imageutils.a.a(bitmap);
        com.facebook.common.internal.h.a(this.a > 0, "No bitmaps registered.");
        long j = a;
        com.facebook.common.internal.h.a(j <= this.b, "Bitmap size bigger than the total registered size: %d, %d", Integer.valueOf(a), Long.valueOf(this.b));
        this.b -= j;
        this.a--;
    }

    public synchronized int a() {
        return this.a;
    }

    public synchronized long b() {
        return this.b;
    }

    public synchronized int c() {
        return this.c;
    }

    public synchronized int d() {
        return this.d;
    }

    public com.facebook.common.g.c<Bitmap> e() {
        return this.e;
    }
}

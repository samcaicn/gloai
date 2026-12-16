package com.lynx.b;

import android.graphics.Bitmap;
import android.net.Uri;
import com.lynx.tasm.utils.k;

/* compiled from: ImageLoadListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class e {
    public abstract void b(Uri uri, com.lynx.d.b<Bitmap> bVar);

    public abstract void c(Uri uri, com.lynx.d.b<Bitmap> bVar);

    public abstract void c(Uri uri, Throwable th);

    public abstract void d(Uri uri, Throwable th);

    public final void a(final Uri uri, final com.lynx.d.b<Bitmap> bVar) {
        if (k.a()) {
            b(uri, bVar);
        } else {
            k.a(new Runnable() { // from class: com.lynx.b.e.1
                @Override // java.lang.Runnable
                public void run() {
                    e.this.b(uri, bVar);
                }
            });
        }
    }

    public final void update(final Uri uri, final com.lynx.d.b<Bitmap> bVar) {
        if (k.a()) {
            c(uri, bVar);
        } else {
            k.a(new Runnable() { // from class: com.lynx.b.e.2
                @Override // java.lang.Runnable
                public void run() {
                    e.this.c(uri, bVar);
                }
            });
        }
    }

    public final void a(final Uri uri, final Throwable th) {
        if (k.a()) {
            c(uri, th);
        } else {
            k.a(new Runnable() { // from class: com.lynx.b.e.3
                @Override // java.lang.Runnable
                public void run() {
                    e.this.c(uri, th);
                }
            });
        }
    }

    public final void b(final Uri uri, final Throwable th) {
        if (k.a()) {
            d(uri, th);
        } else {
            k.a(new Runnable() { // from class: com.lynx.b.e.4
                @Override // java.lang.Runnable
                public void run() {
                    e.this.d(uri, th);
                }
            });
        }
    }
}

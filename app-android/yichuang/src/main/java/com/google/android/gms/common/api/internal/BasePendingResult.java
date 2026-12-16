package com.google.android.gms.common.api.internal;

import WV.AH;
import WV.BH;
import WV.C0415Qa;
import WV.C1120gs;
import WV.HandlerC0710aW;
import android.os.Looper;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class BasePendingResult extends BH {
    public static final C0415Qa h = new ThreadLocal();
    public Status e;
    public boolean f;
    public final Object a = new Object();
    public final CountDownLatch b = new CountDownLatch(1);
    public final ArrayList c = new ArrayList();
    public final AtomicReference d = new AtomicReference();
    public boolean g = false;

    public BasePendingResult(C1120gs c1120gs) {
        Looper mainLooper;
        if (c1120gs != null) {
            mainLooper = c1120gs.a.g;
        } else {
            mainLooper = Looper.getMainLooper();
        }
        new HandlerC0710aW(mainLooper);
        new WeakReference(c1120gs);
    }

    public final void a(AH ah) {
        synchronized (this.a) {
            try {
                if (c()) {
                    ah.a(this.e);
                } else {
                    this.c.add(ah);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Status status) {
        synchronized (this.a) {
            try {
                if (!c()) {
                    d(status);
                    this.f = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        if (this.b.getCount() == 0) {
            return true;
        }
        return false;
    }

    public final void d(Status status) {
        synchronized (this.a) {
            try {
                if (!this.f) {
                    c();
                    c();
                    status.getClass();
                    this.e = status;
                    this.b.countDown();
                    ArrayList arrayList = this.c;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((AH) obj).a(this.e);
                    }
                    arrayList.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

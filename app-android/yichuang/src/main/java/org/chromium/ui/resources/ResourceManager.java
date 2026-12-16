package org.chromium.ui.resources;

import WV.AbstractC1047fk;
import WV.AbstractC1135h4;
import WV.AbstractC1600oL;
import WV.C0244Jk;
import WV.C1225iT;
import WV.C1350kR;
import android.content.Context;
import android.content.res.Resources;
import android.util.SparseArray;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ResourceManager {
    public final SparseArray a;
    public final SparseArray b;
    public final float c;
    public long d;

    public ResourceManager(Resources resources, int i, long j) {
        SparseArray sparseArray = new SparseArray();
        this.a = sparseArray;
        this.b = new SparseArray();
        this.c = 1.0f / resources.getDisplayMetrics().density;
        sparseArray.put(0, new AbstractC1135h4(0, this, new C1350kR(resources)));
        sparseArray.put(1, new C0244Jk(1, this));
        sparseArray.put(2, new C0244Jk(2, this));
        sparseArray.put(3, new AbstractC1135h4(3, this, new C1225iT(i)));
        this.d = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ResourceManager create(WindowAndroid windowAndroid, long j) {
        Context context = (Context) windowAndroid.d.get();
        if (context != null) {
            AbstractC1047fk abstractC1047fk = windowAndroid.c;
            return new ResourceManager(context.getResources(), Math.min(abstractC1047fk.d.width(), abstractC1047fk.d.height()), j);
        }
        throw new IllegalStateException("Context should not be null during initialization.");
    }

    public final void destroy() {
        this.d = 0L;
    }

    public final long getNativePtr() {
        return this.d;
    }

    public final void preloadResource(int i, int i2) {
        AbstractC1600oL abstractC1600oL = (AbstractC1600oL) this.a.get(i);
        if (abstractC1600oL != null) {
            abstractC1600oL.c(i2);
        }
    }

    public final void resourceRequested(int i, int i2) {
        AbstractC1600oL abstractC1600oL = (AbstractC1600oL) this.a.get(i);
        if (abstractC1600oL != null) {
            abstractC1600oL.a(i2);
        }
    }
}

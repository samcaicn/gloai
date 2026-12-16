package WV;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.chromium.android_webview.AwTracingController;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ZO {
    public final WZ a;
    public final AwTracingController b;

    public ZO(WZ wz, AwTracingController awTracingController) {
        this.a = wz;
        this.b = awTracingController;
    }

    public static boolean a(int i, int i2) {
        if ((i & i2) == i2) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        boolean f = ThreadUtils.f();
        final AwTracingController awTracingController = this.b;
        if (!f) {
            Objects.requireNonNull(awTracingController);
            return ((Boolean) this.a.d(new Callable() { // from class: WV.UO
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    AwTracingController awTracingController2 = AwTracingController.this;
                    return Boolean.valueOf(J.N.ZJO(9, awTracingController2.b, awTracingController2));
                }
            })).booleanValue();
        }
        return J.N.ZJO(9, awTracingController.b, awTracingController);
    }

    public final void c(final int i, final Collection collection, final int i2) {
        int d;
        if (!ThreadUtils.f()) {
            d = ((Integer) this.a.d(new Callable() { // from class: WV.VO
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Integer.valueOf(ZO.this.d(i, collection, i2));
                }
            })).intValue();
        } else {
            d = d(i, collection, i2);
        }
        if (d != 0) {
            if (d != 1) {
                if (d != 2) {
                    if (d == 3) {
                        throw new IllegalArgumentException("invalid tracing mode");
                    }
                    return;
                }
                throw new IllegalArgumentException("category patterns starting with '-' or containing ',' are not allowed");
            }
            throw new IllegalStateException("cannot start tracing: tracing is already enabled");
        }
    }

    public final int d(int i, Collection collection, int i2) {
        int i3;
        ArrayList arrayList = new ArrayList();
        if (a(i, 1)) {
            arrayList.add(0);
        }
        if (a(i, 2)) {
            arrayList.add(1);
        }
        if (a(i, 4)) {
            arrayList.add(2);
        }
        if (a(i, 8)) {
            arrayList.add(3);
        }
        if (a(i, 16)) {
            arrayList.add(4);
        }
        if (a(i, 32)) {
            arrayList.add(5);
        }
        if (a(i, 64)) {
            arrayList.add(6);
        }
        if (i2 != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        AwTracingController awTracingController = this.b;
        if (J.N.ZJO(9, awTracingController.b, awTracingController)) {
            return 1;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.startsWith("-") || str.contains(",")) {
                return 2;
            }
        }
        if (i3 != 0 && i3 != 1) {
            return 3;
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            hashSet.addAll((Collection) AwTracingController.c.get(((Integer) obj).intValue()));
        }
        hashSet.addAll(collection);
        if (hashSet.isEmpty()) {
            hashSet.add("-*");
        }
        J.N.ZIJOO(0, i3, awTracingController.b, awTracingController, TextUtils.join(",", hashSet));
        return 0;
    }
}

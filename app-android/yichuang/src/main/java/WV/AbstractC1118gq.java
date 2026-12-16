package WV;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.UUID;
import java.util.WeakHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gq, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1118gq {
    public static final WeakHashMap a = new WeakHashMap();
    public static final WeakHashMap b = new WeakHashMap();

    public static void a(Throwable th) {
        Throwable th2;
        boolean z;
        Object obj;
        Closeable closeable;
        synchronized (b) {
            th2 = th;
            while (th2 != null) {
                try {
                    if (b.containsKey(th2)) {
                        break;
                    } else {
                        th2 = th2.getCause();
                    }
                } finally {
                }
            }
            WeakHashMap weakHashMap = b;
            if (th2 != null) {
                z = true;
            } else {
                z = false;
            }
            weakHashMap.put(th, Boolean.valueOf(z));
        }
        if (th2 == null) {
            synchronized (a) {
                Throwable th3 = th;
                while (th3 != null) {
                    try {
                        if (a.containsKey(th3)) {
                            break;
                        } else {
                            th3 = th3.getCause();
                        }
                    } finally {
                    }
                }
                if (th3 == null) {
                    obj = null;
                } else {
                    WeakHashMap weakHashMap2 = a;
                    weakHashMap2.put(th, (B5) weakHashMap2.get(th3));
                    obj = new Object();
                }
            }
            if (obj != null || (closeable = AbstractC1375kq.a().b) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (closeable = AbstractC1375kq.a().b; closeable != null; closeable = ((E) closeable).a) {
                arrayList.add(closeable);
            }
            UUID uuid = ((E) ((LV) arrayList.get(0))).b;
            if (uuid != null) {
                int size = arrayList.size();
                C0047Bv c0047Bv = AbstractC0125Ev.b;
                AbstractC0627Ye.a(size, "expectedSize");
                AbstractC0627Ye.a(size, "initialCapacity");
                Object[] objArr = new Object[size];
                int size2 = arrayList.size();
                AbstractC0627Ye.a(size2, "expectedSize");
                AbstractC0627Ye.a(size2, "initialCapacity");
                Object[] objArr2 = new Object[size2];
                int i = 0;
                boolean z2 = false;
                int i2 = 0;
                boolean z3 = false;
                for (LV lv : AbstractC2279yz.a(arrayList)) {
                    String str = ((E) lv).c;
                    int d = AbstractC2211xv.d(objArr2.length, i2 + 1);
                    if (d > objArr2.length || z3) {
                        objArr2 = Arrays.copyOf(objArr2, d);
                        z3 = false;
                    }
                    int i3 = i2 + 1;
                    objArr2[i2] = str;
                    AbstractC1477mQ o = lv.o();
                    int d2 = AbstractC2211xv.d(objArr.length, i + 1);
                    if (d2 > objArr.length || z2) {
                        objArr = Arrays.copyOf(objArr, d2);
                        z2 = false;
                    }
                    objArr[i] = o;
                    i++;
                    i2 = i3;
                }
                WeakHashMap weakHashMap3 = a;
                synchronized (weakHashMap3) {
                    try {
                        LK i4 = AbstractC0125Ev.i(i2, objArr2);
                        if (i4 != null) {
                            LK i5 = AbstractC0125Ev.i(i, objArr);
                            if (i5 != null) {
                                weakHashMap3.put(th, new B5(i4, i5, uuid));
                            } else {
                                throw new NullPointerException("Null extras");
                            }
                        } else {
                            throw new NullPointerException("Null spansNames");
                        }
                    } finally {
                    }
                }
                return;
            }
            throw new NullPointerException("Null rootTraceId");
        }
    }
}

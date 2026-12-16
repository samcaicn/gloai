package WV;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.chromium.base.TraceEvent;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.eq, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0988eq {
    public long a = -1;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final HashMap e;
    public final HashMap f;

    public C0988eq() {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.c = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.d = arrayList3;
        this.e = new HashMap();
        this.f = new HashMap();
        arrayList.add(0L);
        arrayList2.add(0L);
        arrayList3.add(0);
    }

    public static C0049Bx a(List list, List list2, List list3) {
        long[] jArr = new long[list.size()];
        for (int i = 0; i < list.size(); i++) {
            jArr[i] = ((Long) list.get(i)).longValue();
        }
        long[] jArr2 = new long[list2.size()];
        for (int i2 = 0; i2 < list2.size(); i2++) {
            jArr2[i2] = ((Long) list2.get(i2)).longValue();
        }
        int[] iArr = new int[list3.size()];
        for (int i3 = 0; i3 < list3.size(); i3++) {
            iArr[i3] = ((Integer) list3.get(i3)).intValue();
        }
        return new C0049Bx(jArr, jArr2, iArr);
    }

    public static String c(int i) {
        switch (i) {
            case 1:
                return "Total";
            case 2:
                return "OmniboxFocus";
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return "NewTabPage";
            case 4:
                return "Startup";
            case 5:
                return "TabSwitcher";
            case 6:
                return "OpenLinkInNewTab";
            case 7:
                return "StartSurfaceHomepage";
            case 8:
                return "StartSurfaceTabSwitcher";
            case 9:
                return "FeedScrolling";
            case 10:
                return "WebviewScrolling";
            case 11:
                return "CombinedWebviewScrolling";
            default:
                throw new IllegalArgumentException("Invalid scenario value");
        }
    }

    public final void b() {
        int indexOf;
        HashMap hashMap = this.e;
        boolean isEmpty = hashMap.isEmpty();
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.c;
        ArrayList arrayList3 = this.b;
        if (isEmpty) {
            TraceEvent.h("removeUnusedFrames", Long.toString(arrayList3.size()));
            arrayList3.subList(1, arrayList3.size()).clear();
            arrayList2.subList(1, arrayList2.size()).clear();
            arrayList.subList(1, arrayList.size()).clear();
            return;
        }
        Iterator it = hashMap.values().iterator();
        long j = Long.MAX_VALUE;
        while (it.hasNext()) {
            long longValue = ((Long) it.next()).longValue();
            if (longValue < j) {
                j = longValue;
            }
        }
        if (j == 0 || (indexOf = arrayList3.indexOf(Long.valueOf(j))) == -1) {
            return;
        }
        TraceEvent.h("removeUnusedFrames", Long.toString(indexOf));
        arrayList3.subList(1, indexOf).clear();
        arrayList2.subList(1, indexOf).clear();
        arrayList.subList(1, indexOf).clear();
    }

    public final void d(C0205Hx c0205Hx) {
        int i = c0205Hx.a;
        TraceEvent i2 = TraceEvent.i("startTrackingScenario: ".concat(c(i)), null);
        HashMap hashMap = this.e;
        try {
            if (hashMap.containsKey(c0205Hx)) {
                this.f.put(c0205Hx, Long.valueOf(SystemClock.uptimeMillis() * 1000000));
                if (i2 != null) {
                    i2.close();
                    return;
                }
                return;
            }
            TraceEvent.k(i + 84186319646187624L, "JankCUJ:".concat(c(i)));
            hashMap.put(c0205Hx, (Long) this.b.get(r8.size() - 1));
            if (i2 != null) {
                i2.close();
            }
        } catch (Throwable th) {
            if (i2 != null) {
                try {
                    i2.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    public final C0049Bx e(C0205Hx c0205Hx, long j) {
        int i = c0205Hx.a;
        TraceEvent i2 = TraceEvent.i("finishTrackingScenario: ".concat(c(i)), Long.toString(j));
        try {
            TraceEvent.c(i + 84186319646187624L, "JankCUJ:".concat(c(i)));
            Long l = (Long) this.e.remove(c0205Hx);
            if (l == null) {
                b();
                C0049Bx c0049Bx = new C0049Bx();
                if (i2 != null) {
                    i2.close();
                }
                return c0049Bx;
            }
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(l) + 1;
            if (indexOf >= arrayList.size()) {
                C0049Bx c0049Bx2 = new C0049Bx();
                if (i2 != null) {
                    i2.close();
                }
                return c0049Bx2;
            }
            int size = arrayList.size();
            if (j > 0) {
                int binarySearch = Collections.binarySearch(arrayList, Long.valueOf(j));
                if (binarySearch < 0) {
                    size = (binarySearch + 1) * (-1);
                } else {
                    size = Math.min(binarySearch + 1, arrayList.size());
                }
                if (size <= indexOf) {
                    TraceEvent.e("FrameMetricsStore invalid endScenarioTimeNs");
                    size = arrayList.size();
                }
            }
            C0049Bx a = a(arrayList.subList(indexOf, size), this.c.subList(indexOf, size), this.d.subList(indexOf, size));
            b();
            Long l2 = (Long) this.f.remove(c0205Hx);
            if (l2 != null && l2.longValue() > j) {
                d(c0205Hx);
            }
            if (i2 != null) {
                i2.close();
            }
            return a;
        } catch (Throwable th) {
            if (i2 != null) {
                try {
                    i2.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }
}

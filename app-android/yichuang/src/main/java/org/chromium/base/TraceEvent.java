package org.chromium.base;

import J.N;
import WV.C0503Tk;
import WV.OV;
import WV.QV;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TraceEvent implements AutoCloseable {
    public static volatile boolean b;
    public static volatile boolean c;
    public static boolean d;
    public final String a;

    public TraceEvent(String str, String str2) {
        this.a = str;
        a(str, str2);
    }

    public static void a(String str, String str2) {
        EarlyTraceEvent.a(str, false);
        if (b) {
            N.VOO(4, str, str2);
        }
    }

    public static void b(String str) {
        EarlyTraceEvent.d(str, false);
        if (b) {
            N.VJO(35, 0L, null);
        }
    }

    public static void c(long j, String str) {
        if (EarlyTraceEvent.c()) {
            C0503Tk c0503Tk = new C0503Tk(j, str, false);
            synchronized (EarlyTraceEvent.b) {
                try {
                    if (EarlyTraceEvent.c()) {
                        EarlyTraceEvent.d.add(c0503Tk);
                    }
                } finally {
                }
            }
        }
        if (b) {
            N.VJ(22, j);
        }
    }

    public static void dumpViewHierarchy(long j, Object obj) {
        synchronized (ApplicationStatus.a) {
        }
    }

    public static void e(String str) {
        if (b) {
            N.VOO(5, str, null);
        }
    }

    public static void h(String str, String str2) {
        if (b) {
            N.VOO(5, str, str2);
        }
    }

    public static TraceEvent i(String str, String str2) {
        if (!EarlyTraceEvent.c() && !b) {
            return null;
        }
        return new TraceEvent(str, str2);
    }

    public static void k(long j, String str) {
        if (EarlyTraceEvent.c()) {
            C0503Tk c0503Tk = new C0503Tk(j, str, true);
            synchronized (EarlyTraceEvent.b) {
                try {
                    if (EarlyTraceEvent.c()) {
                        EarlyTraceEvent.d.add(c0503Tk);
                    }
                } finally {
                }
            }
        }
        if (b) {
            N.VJO(38, j, str);
        }
    }

    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Object, java.lang.Runnable] */
    public static void setEnabled(boolean z) {
        OV ov;
        if (z) {
            synchronized (EarlyTraceEvent.b) {
                try {
                    if (EarlyTraceEvent.c()) {
                        if (!EarlyTraceEvent.c.isEmpty()) {
                            EarlyTraceEvent.b(EarlyTraceEvent.c);
                            EarlyTraceEvent.c.clear();
                        }
                        if (!EarlyTraceEvent.d.isEmpty()) {
                            ArrayList arrayList = EarlyTraceEvent.d;
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                C0503Tk c0503Tk = (C0503Tk) obj;
                                if (c0503Tk.a) {
                                    N.VJJO(4, c0503Tk.c, c0503Tk.d, c0503Tk.b);
                                } else {
                                    N.VJJ(2, c0503Tk.c, c0503Tk.d);
                                }
                            }
                            EarlyTraceEvent.d.clear();
                        }
                        EarlyTraceEvent.a = 2;
                        EarlyTraceEvent.c = null;
                        EarlyTraceEvent.d = null;
                    }
                } finally {
                }
            }
        }
        if (b != z) {
            b = z;
            Looper c2 = ThreadUtils.c();
            if (z) {
                ov = QV.a;
            } else {
                ov = null;
            }
            c2.setMessageLogging(ov);
        }
        if (b) {
            synchronized (EarlyTraceEvent.b) {
                try {
                    ArrayList arrayList2 = EarlyTraceEvent.e;
                    if (!arrayList2.isEmpty()) {
                        Iterator it = arrayList2.iterator();
                        if (!it.hasNext()) {
                            arrayList2.clear();
                        } else {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ArrayList arrayList3 = EarlyTraceEvent.f;
                    if (!arrayList3.isEmpty()) {
                        Iterator it2 = arrayList3.iterator();
                        if (!it2.hasNext()) {
                            arrayList3.clear();
                        } else {
                            if (it2.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                } finally {
                }
            }
        }
        if (c) {
            PostTask.d(7, new Object());
        }
    }

    public static void setEventNameFilteringEnabled(boolean z) {
        d = z;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        b(this.a);
    }

    public TraceEvent(int i, String str) {
        this.a = str;
        EarlyTraceEvent.a(str, false);
        if (b) {
            N.VIO(1, i, str);
        }
    }
}

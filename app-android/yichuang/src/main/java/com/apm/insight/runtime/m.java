package com.apm.insight.runtime;

import android.os.SystemClock;
import android.util.Printer;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private static Printer f853a;

    /* renamed from: b, reason: collision with root package name */
    private static m f854b;
    private static final Printer f = new Printer() { // from class: com.apm.insight.runtime.m.1
        @Override // android.util.Printer
        public void println(String str) {
            if (str == null) {
                return;
            }
            if (str.charAt(0) == '>') {
                m.a().a(str);
            } else if (str.charAt(0) == '<') {
                m.a().b(str);
            }
            if (m.f853a == null || m.f853a == m.f) {
                return;
            }
            m.f853a.println(str);
        }
    };

    /* renamed from: c, reason: collision with root package name */
    private long f855c = -1;
    private final List<Printer> d = new ArrayList();
    private final List<Printer> e = new ArrayList();
    private boolean g = false;

    private m() {
    }

    public static m a() {
        if (f854b == null) {
            synchronized (m.class) {
                if (f854b == null) {
                    f854b = new m();
                }
            }
        }
        return f854b;
    }

    private static void a(List<? extends Printer> list, String str) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        try {
            int size = list2.size();
            for (int i = 0; i < size; i++) {
                Printer printer = (Printer) ZeusTransformUtils.preCheckCast(list2.get(i), Printer.class, "com.byted.broadcast.lite");
                if (printer == null) {
                    return;
                }
                printer.println(str);
            }
        } catch (Throwable th) {
            com.apm.insight.l.q.a(th);
        }
    }

    void a(String str) {
        com.apm.insight.b.f.a(false);
        this.f855c = -1L;
        try {
            a(this.d, str);
        } catch (Exception e) {
            com.apm.insight.l.q.a((Throwable) e);
        }
    }

    void b(String str) {
        this.f855c = SystemClock.uptimeMillis();
        try {
            a(this.e, str);
        } catch (Exception e) {
            com.apm.insight.l.q.b((Throwable) e);
        }
    }

    public boolean b() {
        return this.f855c != -1 && SystemClock.uptimeMillis() - this.f855c > PushUIConfigWrapper.dismissTime;
    }
}

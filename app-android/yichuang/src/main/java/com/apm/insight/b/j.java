package com.apm.insight.b;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private static int f578a = 5;

    /* renamed from: b, reason: collision with root package name */
    private static b f579b;

    /* renamed from: c, reason: collision with root package name */
    private static a f580c;
    private static boolean d;
    private static Printer e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a(long j);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static class b implements Printer {

        /* renamed from: a, reason: collision with root package name */
        List<Printer> f581a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        List<Printer> f582b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        List<Printer> f583c = new ArrayList();
        boolean d = false;
        boolean e = false;

        b() {
        }

        @Override // android.util.Printer
        public void println(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            long currentTimeMillis = j.f580c != null ? System.currentTimeMillis() : 0L;
            if (str.charAt(0) == '>' && this.e) {
                Iterator<Printer> it = this.f583c.iterator();
                while (it.hasNext()) {
                    Printer printer = (Printer) ZeusTransformUtils.preCheckCast(it.next(), Printer.class, "com.byted.broadcast.lite");
                    if (!this.f581a.contains(printer)) {
                        this.f581a.add(printer);
                    }
                }
                this.f583c.clear();
                this.e = false;
            }
            if (this.f581a.size() > j.f578a) {
                Log.e("LooperPrinterUtils", "wrapper contains too many printer,please check if the useless printer have been removed");
            }
            Iterator<Printer> it2 = this.f581a.iterator();
            while (it2.hasNext()) {
                Printer printer2 = (Printer) ZeusTransformUtils.preCheckCast(it2.next(), Printer.class, "com.byted.broadcast.lite");
                if (printer2 != null) {
                    printer2.println(str);
                }
            }
            if (str.charAt(0) == '<' && this.d) {
                Iterator<Printer> it3 = this.f582b.iterator();
                while (it3.hasNext()) {
                    Printer printer3 = (Printer) ZeusTransformUtils.preCheckCast(it3.next(), Printer.class, "com.byted.broadcast.lite");
                    this.f581a.remove(printer3);
                    this.f583c.remove(printer3);
                }
                this.f582b.clear();
                this.d = false;
            }
            if (j.f580c == null || currentTimeMillis <= 0) {
                return;
            }
            j.f580c.a(System.currentTimeMillis() - currentTimeMillis);
        }
    }

    public static void a() {
        if (d) {
            return;
        }
        d = true;
        f579b = new b();
        Printer d2 = d();
        e = d2;
        if (d2 != null) {
            f579b.f581a.add(e);
        }
        Looper.getMainLooper().setMessageLogging(f579b);
    }

    public static void a(Printer printer) {
        Printer printer2 = (Printer) ZeusTransformUtils.wrapperContextForParams(printer, Printer.class, "com.byted.broadcast.lite");
        if (printer2 == null || f579b.f583c.contains(printer2)) {
            return;
        }
        f579b.f583c.add(printer2);
        f579b.e = true;
    }

    private static Printer d() {
        try {
            Field declaredField = ZeusTransformUtils.forName("android.os.Looper", "com.byted.broadcast.lite").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) ZeusTransformUtils.preCheckCast(declaredField.get(Looper.getMainLooper()), Printer.class, "com.byted.broadcast.lite");
        } catch (Exception unused) {
            return null;
        }
    }
}

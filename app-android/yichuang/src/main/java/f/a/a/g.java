package f.a.a;

import android.os.Build;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Log;
import f.a.c.s;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class g {
    public static String[] h = {"677", "679", "MT689", "MSM8939", "MSM8974", "MT6", "Kirin810", "Kirin820", "Kirin985", "Kirin990", "Kirin9000", "SDM660"};
    public l a;
    public m b;

    /* renamed from: d, reason: collision with root package name */
    public HandlerThread f368d;

    /* renamed from: e, reason: collision with root package name */
    public h f369e;
    public CountDownLatch g;

    /* renamed from: c, reason: collision with root package name */
    public AtomicInteger f367c = new AtomicInteger(0);

    /* renamed from: f, reason: collision with root package name */
    public c f370f = null;

    public static boolean k() {
        String upperCase;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (readLine.contains("Hardware")) {
                    s.f("get cpu info is :-->" + readLine + "<--");
                }
            }
            bufferedReader.close();
        } catch (IOException unused) {
            s.d("read  proc cpu info  error.");
        }
        if (f.a.c.n.f500c || "PGJM10".equals(Build.MODEL)) {
            return true;
        }
        s.f("checking....".concat("MIUI"));
        if (d.f360e == null) {
            if (TextUtils.isEmpty(d.a("ro.miui.ui.version.name"))) {
                if (!TextUtils.isEmpty(d.a("ro.build.version.emui"))) {
                    upperCase = "EMUI";
                } else if (!TextUtils.isEmpty(d.a("ro.build.version.opporom"))) {
                    upperCase = "OPPO";
                } else if (!TextUtils.isEmpty(d.a("ro.vivo.os.version"))) {
                    upperCase = "VIVO";
                } else if (!TextUtils.isEmpty(d.a("ro.smartisan.version"))) {
                    upperCase = "SMARTISAN";
                } else if (Build.DISPLAY.toUpperCase().contains("FLYME")) {
                    d.f360e = "FLYME";
                } else {
                    upperCase = Build.MANUFACTURER.toUpperCase();
                }
                d.f360e = upperCase;
            } else {
                d.f360e = "MIUI";
            }
        }
        if (d.f360e.equals("MIUI")) {
            return true;
        }
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/cpuinfo"));
            boolean z = false;
            while (true) {
                String readLine2 = bufferedReader2.readLine();
                if (readLine2 == null) {
                    bufferedReader2.close();
                    return z;
                }
                if (readLine2.contains("Hardware")) {
                    s.f("get cpu info is :-->" + readLine2 + "<--");
                    String[] strArr = h;
                    int length = strArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        if (readLine2.contains(strArr[i])) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                }
            }
        } catch (IOException unused2) {
            s.d("read  proc cpu info  error.");
            return false;
        }
    }

    public final void a() {
        HandlerThread handlerThread = new HandlerThread("LSOLoadModel");
        this.f368d = handlerThread;
        handlerThread.start();
        this.f369e = new h(this, this.f368d.getLooper());
        this.g = new CountDownLatch(1);
        e();
    }

    public final byte[] c(byte[] bArr) {
        if (h()) {
            l lVar = this.a;
            if (lVar != null) {
                return lVar.d(bArr);
            }
            if (this.b != null) {
                try {
                    return m.c(bArr);
                } catch (Exception e2) {
                    s.d("LSOMattingWrapper mace rgba  error. " + Log.getStackTraceString(e2));
                }
            }
        }
        s.d("LSOMattingWrapper mattingRgba error. return null ");
        return null;
    }

    public final void e() {
        if (this.f369e == null || this.f367c.get() == 1 || this.f367c.get() == 2) {
            return;
        }
        this.f367c.set(1);
        this.f369e.removeMessages(102);
        this.f369e.sendEmptyMessage(101);
    }

    public final int g() {
        if (h()) {
            l lVar = this.a;
            if (lVar != null) {
                return lVar.a();
            }
            m mVar = this.b;
            if (mVar != null) {
                return mVar.e();
            }
        }
        s.d("LSOMattingWrapper get width error, return -1");
        return 0;
    }

    public final boolean h() {
        return this.f367c.get() == 2 || this.f367c.get() == 4;
    }

    public final void i() {
        l lVar = this.a;
        if (lVar != null) {
            lVar.f();
            this.a = null;
        }
        m mVar = this.b;
        if (mVar != null) {
            mVar.d();
            this.b = null;
        }
        this.f367c.set(0);
    }
}

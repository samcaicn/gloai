package f.a.c;

import cn.sharesdk.onekeyshare.BuildConfig;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class t6 {

    /* renamed from: c, reason: collision with root package name */
    public static t6 f574c;
    public boolean a = false;
    public String b = BuildConfig.FLAVOR;

    public t6() {
        b();
    }

    public static t6 a() {
        if (f574c == null) {
            f574c = new t6();
        }
        return f574c;
    }

    public final void b() {
        String substring;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (readLine.contains("Hardware")) {
                    if (!readLine.contains("Kirin810")) {
                        readLine.contains("Kirin820");
                    }
                    if (!readLine.contains("Kirin985") && !readLine.contains("Kirin990")) {
                        readLine.contains("Kirin9000");
                    }
                    if (readLine.contains("Qualcomm")) {
                        readLine.contains("SDM660");
                        this.a = readLine.contains("SDM7");
                        if (!readLine.contains("SM8350") && !readLine.contains("SM8250")) {
                            readLine.contains("MT689");
                        }
                        substring = readLine.substring(readLine.lastIndexOf("Inc") + 4);
                    } else {
                        substring = readLine.contains("vendor") ? readLine.substring(readLine.lastIndexOf("vendor") + 6) : readLine.substring(readLine.length() - 8);
                    }
                    this.b = substring;
                    s.f(" cpuInfo  is :" + this.b);
                }
            }
            bufferedReader.close();
        } catch (IOException unused) {
            s.d("read  proc cpu info  error.");
        }
    }
}

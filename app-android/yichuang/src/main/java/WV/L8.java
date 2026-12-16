package WV;

import android.app.Application;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.chromium.base.BuildInfo;
import org.chromium.components.crash.CrashKeys;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class L8 {
    public static boolean g;
    public boolean a;
    public HashMap b;
    public File c;
    public FileOutputStream d;
    public final String e = UUID.randomUUID().toString().replace("-", "").substring(0, 16);
    public final String f = AbstractC1915tH.a("------------", String.valueOf(UUID.randomUUID()), "\r\n");

    public final void a(String str) {
        try {
            this.d.write(str.getBytes(StandardCharsets.UTF_8));
        } catch (IOException unused) {
        }
    }

    public final void b(Throwable th) {
        String processName = Application.getProcessName();
        if (processName == null || !processName.contains(":")) {
            processName = "browser";
        }
        BuildInfo buildInfo = AbstractC0468Sb.a;
        HashMap hashMap = new HashMap();
        this.b = hashMap;
        hashMap.put("prod", "AndroidWebView");
        this.b.put("ptype", processName);
        this.b.put("device", Build.DEVICE);
        this.b.put("ver", "134.0.6998.135");
        this.b.put("channel", "stable");
        this.b.put("android_build_id", Build.ID);
        this.b.put("model", Build.MODEL);
        this.b.put("brand", Build.BRAND);
        this.b.put("board", Build.BOARD);
        this.b.put("android_build_fp", buildInfo.i);
        HashMap hashMap2 = this.b;
        int i = Build.VERSION.SDK_INT;
        hashMap2.put("sdk", String.valueOf(i));
        this.b.put("android-sdk-int", String.valueOf(i));
        this.b.put("gms_core_version", buildInfo.r);
        this.b.put("installer_package_name", buildInfo.g);
        this.b.put("abi_name", buildInfo.h);
        this.b.put("exception_info", AbstractC0761bI.a(Log.getStackTraceString(th)));
        this.b.put("early_java_exception", "true");
        this.b.put("package", buildInfo.e + " v699813531 (" + buildInfo.f + ")");
        this.b.put("custom_themes", buildInfo.j);
        this.b.put("resources_version", buildInfo.k);
        AtomicReferenceArray atomicReferenceArray = AbstractC0344Nh.a.a;
        for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
            String str = (String) atomicReferenceArray.get(i2);
            if (str != null) {
                this.b.put(CrashKeys.c[i2], str);
            }
        }
    }

    public final void c() {
        String str;
        String b;
        try {
            String str2 = "nonembeded-webview-minidump-" + this.e + ".dmp";
            boolean z = true;
            if (!g) {
                File b2 = AbstractC1416lT.b();
                if (!b2.mkdir() && !b2.isDirectory()) {
                    b2 = null;
                }
                new File(b2, "Crash Reports").mkdirs();
                g = true;
            }
            File file = new File(AbstractC1416lT.b(), "Crash Reports");
            this.a = file.exists();
            C0109Ef c0109Ef = C0109Ef.d;
            if (c0109Ef == null) {
                z = false;
            }
            if (z && (b = c0109Ef.b("breakpad-dump-location")) != null) {
                file = new File(b);
                file.mkdirs();
            }
            this.c = new File(file, str2);
            this.d = new FileOutputStream(this.c);
            Iterator it = this.b.entrySet().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                str = this.f;
                if (!hasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                a(str);
                a("Content-Disposition: form-data; name=\"" + str3 + "\"");
                a("\r\n\r\n" + str4 + "\r\n");
            }
            a(str);
            FileOutputStream fileOutputStream = this.d;
            if (fileOutputStream != null) {
                try {
                    try {
                        fileOutputStream.flush();
                        this.d.close();
                    } catch (Throwable unused) {
                        this.c = null;
                    }
                } finally {
                    this.d = null;
                }
            }
        } catch (FileNotFoundException unused2) {
            this.c = null;
        }
        File file2 = this.c;
        if (file2 != null) {
            AbstractC0370Oh.a(AbstractC1416lT.a(file2.getName()), this.c, this.b);
        }
    }
}

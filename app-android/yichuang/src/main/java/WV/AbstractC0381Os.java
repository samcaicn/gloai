package WV;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Os, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0381Os {
    public static C0397Pi a(Context context, File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                C2243yP c2243yP = new C2243yP(0);
                HashMap hashMap = new HashMap();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        String[] split = readLine.split(" ", 3);
                        if (split.length != 3) {
                            Log.e("HermeticFileOverrides", "Invalid: " + readLine);
                        } else {
                            String str = new String(split[0]);
                            String decode = Uri.decode(new String(split[1]));
                            String str2 = (String) hashMap.get(split[2]);
                            if (str2 == null) {
                                String str3 = new String(split[2]);
                                str2 = Uri.decode(str3);
                                if (str2.length() < 1024 || str2 == str3) {
                                    hashMap.put(str3, str2);
                                }
                            }
                            C2243yP c2243yP2 = (C2243yP) c2243yP.get(str);
                            if (c2243yP2 == null) {
                                c2243yP2 = new C2243yP(0);
                                c2243yP.put(str, c2243yP2);
                            }
                            c2243yP2.put(decode, str2);
                        }
                    } else {
                        Log.w("HermeticFileOverrides", "Parsed " + String.valueOf(file) + " for Android package " + context.getPackageName());
                        C0397Pi c0397Pi = new C0397Pi(c2243yP);
                        bufferedReader.close();
                        return c0397Pi;
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #1 {all -> 0x0077, blocks: (B:16:0x0039, B:18:0x003c, B:19:0x004a, B:21:0x0050, B:22:0x0061, B:24:0x0067, B:31:0x0059), top: B:15:0x0039, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static WV.ZG b(android.content.Context r5) {
        /*
            WV.Y3 r0 = WV.KH.a
            java.lang.String r0 = android.os.Build.TYPE
            java.lang.String r1 = "eng"
            boolean r1 = r0.equals(r1)
            WV.b r2 = WV.C0740b.a
            if (r1 != 0) goto L16
            java.lang.String r1 = "userdebug"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L29
        L16:
            java.lang.String r0 = android.os.Build.TAGS
            java.lang.String r1 = "dev-keys"
            boolean r1 = r0.contains(r1)
            if (r1 != 0) goto L2a
            java.lang.String r1 = "test-keys"
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L29
            goto L2a
        L29:
            return r2
        L2a:
            boolean r0 = r5.isDeviceProtectedStorage()
            if (r0 == 0) goto L31
            goto L35
        L31:
            android.content.Context r5 = r5.createDeviceProtectedStorageContext()
        L35:
            android.os.StrictMode$ThreadPolicy r0 = android.os.StrictMode.allowThreadDiskReads()
            android.os.StrictMode.allowThreadDiskWrites()     // Catch: java.lang.Throwable -> L77
            java.io.File r1 = new java.io.File     // Catch: java.lang.RuntimeException -> L58 java.lang.Throwable -> L77
            java.lang.String r3 = "phenotype_hermetic"
            r4 = 0
            java.io.File r3 = r5.getDir(r3, r4)     // Catch: java.lang.RuntimeException -> L58 java.lang.Throwable -> L77
            java.lang.String r4 = "overrides.txt"
            r1.<init>(r3, r4)     // Catch: java.lang.RuntimeException -> L58 java.lang.Throwable -> L77
            boolean r3 = r1.exists()     // Catch: java.lang.Throwable -> L77
            if (r3 == 0) goto L56
            WV.MI r3 = new WV.MI     // Catch: java.lang.Throwable -> L77
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L77
            goto L61
        L56:
            r3 = r2
            goto L61
        L58:
            r1 = move-exception
            java.lang.String r3 = "HermeticFileOverrides"
            java.lang.String r4 = "no data dir"
            android.util.Log.e(r3, r4, r1)     // Catch: java.lang.Throwable -> L77
            goto L56
        L61:
            boolean r1 = r3.b()     // Catch: java.lang.Throwable -> L77
            if (r1 == 0) goto L79
            java.lang.Object r1 = r3.a()     // Catch: java.lang.Throwable -> L77
            java.io.File r1 = (java.io.File) r1     // Catch: java.lang.Throwable -> L77
            WV.Pi r5 = a(r5, r1)     // Catch: java.lang.Throwable -> L77
            WV.MI r2 = new WV.MI     // Catch: java.lang.Throwable -> L77
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L77
            goto L79
        L77:
            r5 = move-exception
            goto L7d
        L79:
            android.os.StrictMode.setThreadPolicy(r0)
            return r2
        L7d:
            android.os.StrictMode.setThreadPolicy(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.AbstractC0381Os.b(android.content.Context):WV.ZG");
    }
}

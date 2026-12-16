package yu.yu.yu.yu;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import yu.yu.yu.ab.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public abstract class b implements yu.yu.yu.Vb.a {
    public final File a;
    public final yu.yu.yu.Vb.b b;
    public String c;

    public b(yu.yu.yu.Vb.b bVar, File file, String str) {
        String str2 = "rpt_cache";
        if (!TextUtils.isEmpty(str)) {
            str2 = str + "_rpt_cache";
        }
        this.a = new File(file, str2);
        this.b = bVar;
    }

    public abstract void a();

    public void a(boolean z) {
        if (this.a.length() > 4194304) {
            d.e("cache file was corrupted,del=%b", Boolean.valueOf(this.a.delete()));
            return;
        }
        if (this.a.length() <= 0) {
            d.a(3, "empty cache file");
            return;
        }
        this.c = "";
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(this.a);
                byte[] bArr = new byte[32768];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    if (read != 32768) {
                        bArr = Arrays.copyOf(bArr, read);
                    }
                    a(new String(bArr));
                }
                fileInputStream.close();
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder();
                sb.append("report loadCache:");
                sb.append(e.toString());
                d.a(2, sb.toString());
            }
        } finally {
            a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r6, boolean r7) {
        /*
            r5 = this;
            r0 = 5
            r1 = 0
            java.io.File r2 = r5.a     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            boolean r2 = r2.exists()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            if (r2 != 0) goto Lf
            java.io.File r2 = r5.a     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r2.createNewFile()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
        Lf:
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            java.io.File r3 = r5.a     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            java.lang.String r4 = "rws"
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            if (r7 == 0) goto L20
            r3 = 0
            r2.setLength(r3)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            goto L29
        L20:
            java.io.File r7 = r5.a     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            long r3 = r7.length()     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            r2.seek(r3)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
        L29:
            java.lang.String r7 = "UTF-8"
            byte[] r6 = r6.getBytes(r7)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            r2.write(r6)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            r2.close()     // Catch: java.lang.Exception -> L4d
            goto L55
        L36:
            r6 = move-exception
            r1 = r2
            goto L57
        L39:
            r6 = move-exception
            r1 = r2
            goto L3f
        L3c:
            r6 = move-exception
            goto L57
        L3e:
            r6 = move-exception
        L3f:
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L56
            r7 = 6
            yu.yu.yu.ab.d.a(r7, r6)     // Catch: java.lang.Throwable -> L56
            if (r1 == 0) goto L55
            r1.close()     // Catch: java.lang.Exception -> L4d
            goto L55
        L4d:
            r6 = move-exception
            java.lang.String r6 = r6.toString()
            yu.yu.yu.ab.d.a(r0, r6)
        L55:
            return
        L56:
            r6 = move-exception
        L57:
            if (r1 == 0) goto L65
            r1.close()     // Catch: java.lang.Exception -> L5d
            goto L65
        L5d:
            r7 = move-exception
            java.lang.String r7 = r7.toString()
            yu.yu.yu.ab.d.a(r0, r7)
        L65:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: yu.yu.yu.yu.b.a(java.lang.String, boolean):void");
    }

    public final void a(String str) {
        String str2 = this.c + str;
        this.c = str2;
        String[] split = str2.split("\\|");
        boolean z = str.lastIndexOf("|") == str.length() - 1;
        if (z) {
            this.c = "";
        }
        int length = split.length;
        for (int i = 0; i < length; i++) {
            String str3 = split[i];
            if (!z && i == length - 1) {
                this.c = str3;
                return;
            }
            String a = yu.yu.yu.ab.a.a(str3, yu.yu.yu.ZP.a.j);
            if (TextUtils.isEmpty(a)) {
                d.a(6, "encrypt cache item error");
            } else {
                int length2 = a.length();
                if (length2 > 32768) {
                    d.e("cache is too large[%d], continued", Integer.valueOf(length2));
                } else {
                    yu.yu.yu.ab.b bVar = (yu.yu.yu.ab.b) this;
                    synchronized (bVar) {
                        int length3 = a.length();
                        StringBuilder sb = new StringBuilder();
                        sb.append("");
                        sb.append(length3);
                        String sb2 = sb.toString();
                        if (yu.yu.yu.ZP.a.c) {
                            sb2 = a;
                        }
                        d.a("pushCache:%s", sb2);
                        if (bVar.g + length3 > 32768) {
                            bVar.c();
                        }
                        bVar.g += length3;
                        bVar.d.add(a);
                    }
                }
            }
        }
    }
}

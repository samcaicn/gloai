package com.bytedance.android.live.core.utils;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: FileUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class q {
    public static File a(Context context) {
        File file = new File(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getCacheDir().getPath());
        if (!a(file)) {
            return null;
        }
        Logger.d("file_path", "internal cache path:" + file.getAbsolutePath());
        return file;
    }

    public static boolean a(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.exists();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    public static boolean a(InputStream e, String str) {
        IOException iOException;
        IOException iOException2;
        FileOutputStream fileOutputStream;
        int read;
        IOException iOException3;
        File file = new File(str);
        boolean z = false;
        OutputStream outputStream = null;
        FileOutputStream fileOutputStream2 = null;
        FileOutputStream fileOutputStream3 = null;
        outputStream = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (FileNotFoundException e3) {
                e = e3;
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                read = e.read(bArr);
                if (read <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            }
            fileOutputStream.flush();
            z = true;
            try {
                e.close();
                iOException3 = e;
            } catch (IOException e5) {
                e5.printStackTrace();
                iOException3 = e5;
            }
            fileOutputStream.close();
            outputStream = read;
            e = iOException3;
        } catch (FileNotFoundException e6) {
            e = e6;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            try {
                e.close();
                iOException2 = e;
            } catch (IOException e7) {
                e7.printStackTrace();
                iOException2 = e7;
            }
            fileOutputStream2.close();
            outputStream = fileOutputStream2;
            e = iOException2;
            return z;
        } catch (IOException e8) {
            e = e8;
            fileOutputStream3 = fileOutputStream;
            e.printStackTrace();
            try {
                e.close();
                iOException = e;
            } catch (IOException e9) {
                e9.printStackTrace();
                iOException = e9;
            }
            fileOutputStream3.close();
            outputStream = fileOutputStream3;
            e = iOException;
            return z;
        } catch (Throwable th2) {
            th = th2;
            outputStream = fileOutputStream;
            try {
                e.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            try {
                outputStream.close();
                throw th;
            } catch (IOException e11) {
                e11.printStackTrace();
                throw th;
            }
        }
        return z;
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x003a -> B:15:0x0065). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(java.io.File r5) {
        /*
            java.lang.String r0 = r5.getPath()
            boolean r0 = a(r0)
            java.lang.String r1 = ""
            if (r0 == 0) goto L7c
            r0 = 0
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4f
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4f
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L45
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L45
        L17:
            java.lang.String r0 = r5.readLine()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L66
            if (r0 == 0) goto L2d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L66
            r3.<init>()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L66
            r3.append(r1)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L66
            r3.append(r0)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L66
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L66
            goto L17
        L2d:
            r2.close()     // Catch: java.io.IOException -> L31
            goto L35
        L31:
            r0 = move-exception
            r0.printStackTrace()
        L35:
            r5.close()     // Catch: java.io.IOException -> L39
            goto L65
        L39:
            r5 = move-exception
            r5.printStackTrace()
            goto L65
        L3e:
            r0 = move-exception
            goto L53
        L40:
            r5 = move-exception
            r4 = r0
            r0 = r5
            r5 = r4
            goto L67
        L45:
            r5 = move-exception
            r4 = r0
            r0 = r5
            r5 = r4
            goto L53
        L4a:
            r5 = move-exception
            r2 = r0
            r0 = r5
            r5 = r2
            goto L67
        L4f:
            r5 = move-exception
            r2 = r0
            r0 = r5
            r5 = r2
        L53:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L66
            if (r2 == 0) goto L60
            r2.close()     // Catch: java.io.IOException -> L5c
            goto L60
        L5c:
            r0 = move-exception
            r0.printStackTrace()
        L60:
            if (r5 == 0) goto L65
            r5.close()     // Catch: java.io.IOException -> L39
        L65:
            return r1
        L66:
            r0 = move-exception
        L67:
            if (r2 == 0) goto L71
            r2.close()     // Catch: java.io.IOException -> L6d
            goto L71
        L6d:
            r1 = move-exception
            r1.printStackTrace()
        L71:
            if (r5 == 0) goto L7b
            r5.close()     // Catch: java.io.IOException -> L77
            goto L7b
        L77:
            r5 = move-exception
            r5.printStackTrace()
        L7b:
            throw r0
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.utils.q.b(java.io.File):java.lang.String");
    }
}

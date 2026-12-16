package WV;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AX {
    public static byte[] a(byte[] bArr, byte[] bArr2) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                AbstractC0471Se h = AbstractC0471Se.h(ByteBuffer.wrap(bArr2), false);
                while (!h.e()) {
                    int C = h.C();
                    if (C != 0) {
                        byteArrayOutputStream.write(h.t(C), 0, C);
                    } else {
                        int C2 = h.C();
                        int C3 = h.C();
                        byteArrayOutputStream.write(Arrays.copyOfRange(bArr, C2, Math.addExact(C2, C3)), 0, C3);
                    }
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        } catch (IOException | ArithmeticException | ArrayIndexOutOfBoundsException e) {
            Log.w("cr_VariationsUtils", "Delta patch failed.", e);
            throw new Exception("Failed to delta patch variations seed");
        }
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, WV.zX] */
    public static C2315zX b(String str) {
        ?? r5;
        List arrayList = new ArrayList();
        if (str.length() > 0) {
            arrayList = Arrays.asList(str.split("\\s*,\\s*"));
        }
        int indexOf = arrayList.indexOf("x-bm");
        int indexOf2 = arrayList.indexOf("gzip");
        ?? r3 = 0;
        if (indexOf >= 0) {
            r5 = 1;
        } else {
            r5 = 0;
        }
        if (indexOf2 >= 0) {
            r3 = 1;
        }
        if (r5 + r3 == arrayList.size()) {
            if (r5 != 0 && r3 != 0 && indexOf > indexOf2) {
                throw new Exception("Unsupported instance manipulations order: expected x-bm,gzip, but received gzip,x-bm");
            }
            ?? obj = new Object();
            obj.a = r3;
            obj.b = r5;
            return obj;
        }
        throw new Exception(AbstractC1915tH.a("Unrecognized instance manipulations in ", str, "; only x-bm and gzip are supported"));
    }

    public static byte[] c(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                gZIPOutputStream.close();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    gZIPOutputStream.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable unused2) {
            }
            throw th2;
        }
    }

    public static byte[] d(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                try {
                    byte[] bArr2 = new byte[1024];
                    while (true) {
                        int read = gZIPInputStream.read(bArr2);
                        if (read != -1) {
                            byteArrayOutputStream.write(bArr2, 0, read);
                        } else {
                            gZIPInputStream.close();
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            gZIPInputStream.close();
                            byteArrayOutputStream.close();
                            byteArrayInputStream.close();
                            return byteArray;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        gZIPInputStream.close();
                    } catch (Throwable unused) {
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable unused2) {
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable unused3) {
            }
            throw th3;
        }
    }
}

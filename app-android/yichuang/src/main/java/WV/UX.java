package WV;

import android.util.Log;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import org.chromium.base.BuildInfo;
import org.chromium.base.PathUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class UX {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                Log.e("cr_VariationsUtils", "Failed to close ".concat(String.valueOf(closeable)));
            }
        }
    }

    public static void b(String str) {
        if (BuildInfo.a()) {
            Log.i("cr_VariationsUtils", str);
        }
    }

    public static long c(long j, String str) {
        C0109Ef c0109Ef = C0109Ef.d;
        if (c0109Ef.c(str)) {
            try {
                return TimeUnit.SECONDS.toMillis(Long.parseLong(c0109Ef.b(str)));
            } catch (NumberFormatException e) {
                Log.e("cr_VariationsUtils", "Invalid value for flag ".concat(str), e);
            }
        }
        return j;
    }

    public static File d() {
        return new File(PathUtils.b(0), "variations_seed_new");
    }

    public static File e() {
        return new File(PathUtils.b(0), "variations_seed");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [WV.D9, java.lang.Object, WV.q, WV.rr] */
    /* JADX WARN: Type inference failed for: r4v4, types: [WV.EX, java.lang.Object] */
    public static EX f(File file) {
        FileInputStream fileInputStream;
        byte[] bArr;
        FileInputStream fileInputStream2 = null;
        if (!file.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                try {
                    D9 d9 = D9.l;
                    AbstractC0471Se g = AbstractC0471Se.g(fileInputStream);
                    C0984em c0984em = C0984em.b;
                    C2109wJ c2109wJ = C2109wJ.c;
                    C0984em c0984em2 = C0984em.c;
                    d9.getClass();
                    ?? obj = new Object();
                    obj.a = 0;
                    obj.b = -1;
                    obj.c = NW.f;
                    obj.f = "";
                    obj.g = "";
                    obj.h = "";
                    obj.j = C0716ac.c;
                    try {
                        InterfaceC1154hN b = C2109wJ.c.b(obj);
                        C0497Te c0497Te = g.c;
                        if (c0497Te == null) {
                            c0497Te = new C0497Te(g);
                        }
                        b.g(obj, c0497Te, c0984em2);
                        b.i(obj);
                        AbstractC1823rr.e(obj);
                        try {
                            int i = obj.e;
                            if ((i & 1) != 0 && (i & 2) != 0 && (i & 32) != 0 && (i & 8) != 0 && (i & 16) != 0) {
                                ?? obj2 = new Object();
                                obj2.a = obj.f;
                                obj2.b = obj.g;
                                obj2.d = obj.i;
                                C0716ac c0716ac = obj.j;
                                int size = c0716ac.size();
                                if (size == 0) {
                                    bArr = AbstractC0152Fw.b;
                                } else {
                                    byte[] bArr2 = new byte[size];
                                    c0716ac.e(bArr2, size);
                                    bArr = bArr2;
                                }
                                obj2.e = bArr;
                                obj2.c = obj.k;
                                a(fileInputStream);
                                return obj2;
                            }
                            a(fileInputStream);
                            return null;
                        } catch (IOException e) {
                            e = e;
                            Log.e("cr_VariationsUtils", "Failed reading seed file \"" + String.valueOf(file) + "\": " + e.getMessage());
                            a(fileInputStream);
                            return null;
                        }
                    } catch (InvalidProtocolBufferException e2) {
                        if (e2.a) {
                            throw new IOException(e2.getMessage(), e2);
                        }
                        throw e2;
                    } catch (UninitializedMessageException e3) {
                        throw e3.a();
                    } catch (IOException e4) {
                        if (e4.getCause() instanceof InvalidProtocolBufferException) {
                            throw ((InvalidProtocolBufferException) e4.getCause());
                        }
                        throw new IOException(e4.getMessage(), e4);
                    } catch (RuntimeException e5) {
                        if (e5.getCause() instanceof InvalidProtocolBufferException) {
                            throw ((InvalidProtocolBufferException) e5.getCause());
                        }
                        throw e5;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    a(fileInputStream2);
                    throw th;
                }
            } catch (Exception unused) {
                a(fileInputStream);
                return null;
            }
        } catch (IOException e6) {
            e = e6;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void g() {
        File e = e();
        File d = d();
        if (!d.renameTo(e)) {
            Log.e("cr_VariationsUtils", "Failed to replace old seed " + String.valueOf(e) + " with new seed " + String.valueOf(d));
        }
    }

    public static void h() {
        long time = new Date().getTime();
        File file = new File(PathUtils.b(0), "variations_stamp");
        try {
            if (!file.createNewFile()) {
                file.setLastModified(time);
            }
        } catch (IOException unused) {
            Log.e("cr_VariationsUtils", "Failed to write ".concat(String.valueOf(file)));
        }
    }

    public static boolean i(FileOutputStream fileOutputStream, EX ex) {
        try {
            D9 d9 = D9.l;
            d9.getClass();
            C1376kr c1376kr = new C1376kr(d9);
            String str = ex.a;
            if (!c1376kr.b.k()) {
                c1376kr.f();
            }
            D9 d92 = (D9) c1376kr.b;
            d92.getClass();
            str.getClass();
            d92.e |= 1;
            d92.f = str;
            String str2 = ex.b;
            if (!c1376kr.b.k()) {
                c1376kr.f();
            }
            D9 d93 = (D9) c1376kr.b;
            d93.getClass();
            str2.getClass();
            d93.e |= 2;
            d93.g = str2;
            long j = ex.c;
            if (!c1376kr.b.k()) {
                c1376kr.f();
            }
            AbstractC1823rr abstractC1823rr = c1376kr.b;
            D9 d94 = (D9) abstractC1823rr;
            d94.e |= 32;
            d94.k = j;
            boolean z = ex.d;
            if (!abstractC1823rr.k()) {
                c1376kr.f();
            }
            D9 d95 = (D9) c1376kr.b;
            d95.e |= 8;
            d95.i = z;
            byte[] bArr = ex.e;
            C0716ac d = C0716ac.d(bArr, 0, bArr.length);
            if (!c1376kr.b.k()) {
                c1376kr.f();
            }
            D9 d96 = (D9) c1376kr.b;
            d96.getClass();
            d96.e |= 16;
            d96.j = d;
            ((D9) c1376kr.c()).d(fileOutputStream);
            return true;
        } catch (IOException e) {
            Log.e("cr_VariationsUtils", "Failed writing seed file: " + e.getMessage());
            return false;
        } finally {
            a(fileOutputStream);
        }
    }
}

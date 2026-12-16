package WV;

import android.util.Log;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import java.io.IOException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EX {
    public String a;
    public String b;
    public long c;
    public boolean d;
    public byte[] e;

    public static byte[] b(byte[] bArr, byte[] bArr2, boolean z) {
        if (z) {
            try {
                bArr = AX.d(bArr);
            } catch (IOException e) {
                Log.w("cr_VariationsSeedFetch", "Failed to resolve delta patch.", e);
                throw new Exception("Error resolving delta patch");
            }
        }
        return AX.a(bArr2, bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [WV.QX, java.lang.Object, WV.q, WV.rr] */
    public final QX a() {
        byte[] bArr = this.e;
        if (bArr != null) {
            try {
                if (this.d) {
                    bArr = AX.d(bArr);
                }
                byte[] bArr2 = bArr;
                QX qx = QX.j;
                int length = bArr2.length;
                C0984em c0984em = C0984em.b;
                C2109wJ c2109wJ = C2109wJ.c;
                if (length != 0) {
                    qx.getClass();
                    ?? obj = new Object();
                    obj.a = 0;
                    obj.b = -1;
                    obj.c = NW.f;
                    obj.i = (byte) 2;
                    obj.f = "";
                    Object[] objArr = C2173xJ.d;
                    obj.g = "";
                    obj.h = "";
                    try {
                        C2109wJ c2109wJ2 = C2109wJ.c;
                        c2109wJ2.getClass();
                        InterfaceC1154hN a = c2109wJ2.a(QX.class);
                        a.j(obj, bArr2, 0, length, new P3());
                        a.i(obj);
                        qx = obj;
                    } catch (InvalidProtocolBufferException e) {
                        if (e.a) {
                            throw new IOException(e.getMessage(), e);
                        }
                        throw e;
                    } catch (UninitializedMessageException e2) {
                        throw e2.a();
                    } catch (IOException e3) {
                        if (e3.getCause() instanceof InvalidProtocolBufferException) {
                            throw ((InvalidProtocolBufferException) e3.getCause());
                        }
                        throw new IOException(e3.getMessage(), e3);
                    } catch (IndexOutOfBoundsException unused) {
                        throw InvalidProtocolBufferException.h();
                    }
                }
                AbstractC1823rr.e(qx);
                return qx;
            } catch (InvalidProtocolBufferException e4) {
                Log.w("cr_VariationsSeedFetch", "InvalidProtocolBufferException when parsing the variations seed.", e4);
                return null;
            } catch (IOException e5) {
                Log.w("cr_VariationsSeedFetch", "IOException when un-gzipping the variations seed.", e5);
                return null;
            }
        }
        return null;
    }
}

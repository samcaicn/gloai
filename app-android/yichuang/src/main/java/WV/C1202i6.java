package WV;

import android.util.Log;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import java.io.IOException;
import org.chromium.android_webview.AwBrowserProcess;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.i6, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1202i6 implements J1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, WV.q, WV.ge, WV.rr] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, WV.lI] */
    @Override // WV.J1
    public final int a(byte[] bArr) {
        int i = AwBrowserProcess.a;
        C1469mI a = C1469mI.a();
        a.getClass();
        try {
            C1670pR c = C1670pR.c();
            try {
                if (a.b == null) {
                    C1938te c1938te = new C1938te(AbstractC0721ah.a);
                    a.b = c1938te;
                    c1938te.b = 1;
                }
                C1938te c1938te2 = a.b;
                C1106ge c1106ge = C1106ge.i;
                int length = bArr.length;
                C0984em c0984em = C0984em.b;
                C2109wJ c2109wJ = C2109wJ.c;
                if (length != 0) {
                    c1106ge.getClass();
                    ?? obj = new Object();
                    obj.a = 0;
                    obj.b = -1;
                    obj.c = NW.f;
                    C2173xJ c2173xJ = C2173xJ.e;
                    obj.g = c2173xJ;
                    obj.h = c2173xJ;
                    try {
                        try {
                            InterfaceC1154hN b = C2109wJ.c.b(obj);
                            b.j(obj, bArr, 0, length, new P3());
                            b.i(obj);
                            c1106ge = obj;
                        } catch (InvalidProtocolBufferException e) {
                            if (e.a) {
                                throw new IOException(e.getMessage(), e);
                            }
                            throw e;
                        } catch (IndexOutOfBoundsException unused) {
                            throw InvalidProtocolBufferException.h();
                        }
                    } catch (UninitializedMessageException e2) {
                        throw e2.a();
                    } catch (IOException e3) {
                        if (e3.getCause() instanceof InvalidProtocolBufferException) {
                            throw ((InvalidProtocolBufferException) e3.getCause());
                        }
                        throw new IOException(e3.getMessage(), e3);
                    }
                }
                AbstractC1823rr.e(c1106ge);
                ?? obj2 = new Object();
                c1938te2.getClass();
                C1874se c1874se = new C1874se(c1938te2, c1106ge);
                c1874se.h = obj2;
                c1874se.c();
                c.close();
                return 200;
            } finally {
            }
        } catch (InvalidProtocolBufferException unused2) {
            Log.e("cr_PlatformSer-Internal", "Unable to parse UMA metrics log");
            return 200;
        }
    }
}

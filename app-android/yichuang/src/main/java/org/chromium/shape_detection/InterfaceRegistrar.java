package org.chromium.shape_detection;

import WV.AbstractC0122Es;
import WV.AbstractC0721ah;
import WV.AbstractC1171he;
import WV.AbstractC1430lh;
import WV.AbstractC1468mH;
import WV.AbstractC1573nw;
import WV.C1864sU;
import WV.C1928tU;
import WV.InterfaceC1637ow;
import WV.KL;
import android.util.Log;
import com.google.android.gms.vision.text.internal.client.TextRecognizerOptions;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class InterfaceRegistrar {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [WV.ZC, WV.Es] */
    public static void bindBarcodeDetectionProvider(long j) {
        CoreImpl coreImpl = AbstractC1430lh.a;
        coreImpl.getClass();
        ?? abstractC0122Es = new AbstractC0122Es(new AbstractC0122Es(coreImpl, j));
        InterfaceC1637ow interfaceC1637ow = null;
        interfaceC1637ow = null;
        interfaceC1637ow = null;
        if (!AbstractC1171he.a(AbstractC0721ah.a)) {
            Log.w("cr_BarcodeProviderImpl", "Google Play Services not available");
        } else {
            int c = AbstractC1468mH.c("com.google.android.gms");
            if (c < 19742000) {
                if (c < 0) {
                    Log.w("cr_BarcodeProviderImpl", "Google Play Services not available");
                } else {
                    Log.w("cr_BarcodeProviderImpl", "Detection disabled (" + c + " < 19.7.42)");
                }
            } else {
                interfaceC1637ow = new Object();
            }
        }
        if (interfaceC1637ow == null) {
            abstractC0122Es.close();
            return;
        }
        KL kl = new KL(abstractC0122Es);
        CoreImpl coreImpl2 = abstractC0122Es.b;
        kl.a.e = interfaceC1637ow;
        kl.b = new AbstractC1573nw(coreImpl2, interfaceC1637ow);
        kl.a();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.sg, WV.ow, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [WV.ZC, WV.Es] */
    public static void bindFaceDetectionProvider(long j) {
        ?? obj = new Object();
        CoreImpl coreImpl = AbstractC1430lh.a;
        coreImpl.getClass();
        ?? abstractC0122Es = new AbstractC0122Es(new AbstractC0122Es(coreImpl, j));
        KL kl = new KL(abstractC0122Es);
        CoreImpl coreImpl2 = abstractC0122Es.b;
        kl.a.e = obj;
        kl.b = new AbstractC1573nw(coreImpl2, obj);
        kl.a();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [WV.ZC, WV.Es] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, WV.hU] */
    public static void bindTextDetection(long j) {
        InterfaceC1637ow interfaceC1637ow;
        CoreImpl coreImpl = AbstractC1430lh.a;
        coreImpl.getClass();
        ?? abstractC0122Es = new AbstractC0122Es(new AbstractC0122Es(coreImpl, j));
        if (!AbstractC1171he.a(AbstractC0721ah.a)) {
            Log.e("cr_TextDetectionImpl", "Google Play Services not available");
            interfaceC1637ow = null;
        } else {
            ?? obj = new Object();
            obj.a = new C1928tU(new C1864sU(AbstractC0721ah.a, new TextRecognizerOptions()));
            interfaceC1637ow = obj;
        }
        if (interfaceC1637ow == null) {
            abstractC0122Es.close();
            return;
        }
        KL kl = new KL(abstractC0122Es);
        CoreImpl coreImpl2 = abstractC0122Es.b;
        kl.a.e = interfaceC1637ow;
        kl.b = new AbstractC1573nw(coreImpl2, interfaceC1637ow);
        kl.a();
    }
}

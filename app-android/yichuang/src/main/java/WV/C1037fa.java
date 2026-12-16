package WV;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.vision.barcode.internal.client.BarcodeDetectorOptions;
import org.chromium.mojo.system.MojoException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fa, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1037fa implements InterfaceC1637ow {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [WV.ow, java.lang.Object, WV.ea] */
    public final void b(C0022Aw c0022Aw, C2062va c2062va) {
        C1615oa c1615oa = AbstractC1934ta.a;
        ?? obj = new Object();
        int[] iArr = c2062va.b;
        int i = 0;
        if (iArr != null && iArr.length > 0) {
            int i2 = 0;
            while (true) {
                int[] iArr2 = c2062va.b;
                if (i >= iArr2.length) {
                    break;
                }
                int i3 = iArr2[i];
                if (i3 == 0) {
                    i2 |= 4096;
                } else if (i3 == 1) {
                    i2 |= 1;
                } else if (i3 == 2) {
                    i2 |= 2;
                } else if (i3 == 3) {
                    i2 |= 4;
                } else if (i3 == 4) {
                    i2 |= 8;
                } else if (i3 == 5) {
                    i2 |= 16;
                } else if (i3 == 6) {
                    i2 |= 32;
                } else if (i3 == 7) {
                    i2 |= 64;
                } else if (i3 == 8) {
                    i2 |= 128;
                } else if (i3 == 9) {
                    i2 |= 2048;
                } else if (i3 == 10) {
                    i2 |= 256;
                } else if (i3 == 12) {
                    i2 |= 512;
                } else if (i3 == 13) {
                    i2 |= 1024;
                } else {
                    Log.e("cr_BarcodeDetectionImpl", "Unsupported barcode format hint: " + i3);
                }
                i++;
            }
            i = i2;
        }
        Context context = AbstractC0721ah.a;
        BarcodeDetectorOptions barcodeDetectorOptions = new BarcodeDetectorOptions();
        barcodeDetectorOptions.a = i;
        obj.a = new C1998ua(new C2190xa(context, barcodeDetectorOptions));
        c1615oa.b(obj, c0022Aw);
    }

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
    }
}

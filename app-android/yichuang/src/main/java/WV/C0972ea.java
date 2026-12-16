package WV;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.android.gms.vision.internal.client.FrameMetadataParcel;
import java.nio.ByteBuffer;
import org.chromium.mojo.system.MojoException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ea, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0972ea implements InterfaceC1637ow {
    public C1998ua a;

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
        close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(C2127wb c2127wb, C1806ra c1806ra) {
        Barcode[] barcodeArr;
        int i;
        C1998ua c1998ua = this.a;
        if (!c1998ua.b.e()) {
            Log.e("cr_BarcodeDetectionImpl", "BarcodeDetector is not operational");
            c1806ra.a(new C1551na[0]);
            return;
        }
        C0730aq b = AbstractC2255yb.b(c2127wb);
        if (b == null) {
            Log.e("cr_BarcodeDetectionImpl", "Error converting Mojom Bitmap to Frame");
            c1806ra.a(new C1551na[0]);
            return;
        }
        FrameMetadataParcel a = WY.a(b);
        Bitmap bitmap = b.b;
        C2190xa c2190xa = c1998ua.b;
        if (bitmap != null) {
            if (!c2190xa.e()) {
                barcodeArr = new Barcode[0];
            } else {
                try {
                    ObjectWrapper objectWrapper = new ObjectWrapper(bitmap);
                    C1443lu c1443lu = (C1443lu) ((InterfaceC1571nu) c2190xa.d());
                    Parcel n = c1443lu.n();
                    AbstractC0367Oe.c(n, objectWrapper);
                    AbstractC0367Oe.b(n, a);
                    Parcel t = c1443lu.t(n, 2);
                    Barcode[] barcodeArr2 = (Barcode[]) t.createTypedArray(Barcode.CREATOR);
                    t.recycle();
                    barcodeArr = barcodeArr2;
                } catch (RemoteException e) {
                    Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                    barcodeArr = new Barcode[0];
                }
            }
            if (barcodeArr == null) {
                throw new IllegalArgumentException("Internal barcode detector error; check logcat output.");
            }
        } else {
            ByteBuffer a2 = b.a();
            if (!c2190xa.e()) {
                barcodeArr = new Barcode[0];
            } else {
                try {
                    ObjectWrapper objectWrapper2 = new ObjectWrapper(a2);
                    C1443lu c1443lu2 = (C1443lu) ((InterfaceC1571nu) c2190xa.d());
                    Parcel n2 = c1443lu2.n();
                    AbstractC0367Oe.c(n2, objectWrapper2);
                    AbstractC0367Oe.b(n2, a);
                    Parcel t2 = c1443lu2.t(n2, 1);
                    Barcode[] barcodeArr3 = (Barcode[]) t2.createTypedArray(Barcode.CREATOR);
                    t2.recycle();
                    barcodeArr = barcodeArr3;
                } catch (RemoteException e2) {
                    Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                    barcodeArr = new Barcode[0];
                }
            }
        }
        SparseArray sparseArray = new SparseArray(barcodeArr.length);
        for (Barcode barcode : barcodeArr) {
            sparseArray.append(barcode.b.hashCode(), barcode);
        }
        C1551na[] c1551naArr = new C1551na[sparseArray.size()];
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            c1551naArr[i2] = new AbstractC1925tR(40);
            Barcode barcode2 = (Barcode) sparseArray.valueAt(i2);
            c1551naArr[i2].b = barcode2.b;
            int i3 = Integer.MAX_VALUE;
            int i4 = 0;
            int i5 = Integer.MIN_VALUE;
            int i6 = Integer.MIN_VALUE;
            int i7 = Integer.MAX_VALUE;
            while (true) {
                Point[] pointArr = barcode2.e;
                if (i4 < pointArr.length) {
                    Point point = pointArr[i4];
                    i3 = Math.min(i3, point.x);
                    i5 = Math.max(i5, point.x);
                    i7 = Math.min(i7, point.y);
                    i6 = Math.max(i6, point.y);
                    i4++;
                } else {
                    Rect rect = new Rect(i3, i7, i5, i6);
                    c1551naArr[i2].c = new C1918tK();
                    C1918tK c1918tK = c1551naArr[i2].c;
                    c1918tK.b = rect.left;
                    c1918tK.c = rect.top;
                    c1918tK.d = rect.width();
                    c1551naArr[i2].c.e = rect.height();
                    c1551naArr[i2].e = new C1788rI[pointArr.length];
                    for (int i8 = 0; i8 < pointArr.length; i8++) {
                        c1551naArr[i2].e[i8] = new C1788rI();
                        C1788rI c1788rI = c1551naArr[i2].e[i8];
                        Point point2 = pointArr[i8];
                        c1788rI.b = point2.x;
                        c1788rI.c = point2.y;
                    }
                    C1551na c1551na = c1551naArr[i2];
                    int i9 = barcode2.a;
                    if (i9 != 1) {
                        if (i9 != 2) {
                            switch (i9) {
                                case 4:
                                    i = 3;
                                    break;
                                case 8:
                                    i = 4;
                                    break;
                                case 16:
                                    i = 5;
                                    break;
                                case 32:
                                    i = 6;
                                    break;
                                case 64:
                                    i = 7;
                                    break;
                                case 128:
                                    i = 8;
                                    break;
                                case 256:
                                    i = 10;
                                    break;
                                case 512:
                                    i = 12;
                                    break;
                                case 1024:
                                    i = 13;
                                    break;
                                case 2048:
                                    i = 9;
                                    break;
                                case 4096:
                                    i = 0;
                                    break;
                                default:
                                    i = 11;
                                    break;
                            }
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                    c1551na.d = i;
                }
            }
        }
        c1806ra.a(c1551naArr);
    }

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C1998ua c1998ua = this.a;
        synchronized (c1998ua.a) {
        }
        c1998ua.b.b();
    }
}

package WV;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.vision.barcode.internal.client.BarcodeDetectorOptions;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xa, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2190xa extends AbstractC0389Pa {
    public final BarcodeDetectorOptions h;

    public C2190xa(Context context, BarcodeDetectorOptions barcodeDetectorOptions) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.h = barcodeDetectorOptions;
        d();
    }

    @Override // WV.AbstractC0389Pa
    public final Object a(C0477Sk c0477Sk, Context context) {
        IInterface abstractC0467Sa;
        IBinder g = c0477Sk.g("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
        int i = AbstractBinderC1699pu.a;
        Object obj = null;
        if (g == null) {
            abstractC0467Sa = null;
        } else {
            IInterface queryLocalInterface = g.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
            if (queryLocalInterface instanceof InterfaceC1763qu) {
                abstractC0467Sa = (InterfaceC1763qu) queryLocalInterface;
            } else {
                abstractC0467Sa = new AbstractC0467Sa(g, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
            }
        }
        if (abstractC0467Sa == null) {
            return null;
        }
        ObjectWrapper objectWrapper = new ObjectWrapper(context);
        C1635ou c1635ou = (C1635ou) abstractC0467Sa;
        Parcel n = c1635ou.n();
        AbstractC0367Oe.c(n, objectWrapper);
        AbstractC0367Oe.b(n, this.h);
        Parcel t = c1635ou.t(n, 1);
        IBinder readStrongBinder = t.readStrongBinder();
        int i2 = AbstractBinderC1507mu.a;
        if (readStrongBinder != null) {
            IInterface queryLocalInterface2 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            if (queryLocalInterface2 instanceof InterfaceC1571nu) {
                obj = (InterfaceC1571nu) queryLocalInterface2;
            } else {
                obj = new AbstractC0467Sa(readStrongBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            }
        }
        t.recycle();
        return obj;
    }

    @Override // WV.AbstractC0389Pa
    public final void c() {
        if (e()) {
            C1443lu c1443lu = (C1443lu) ((InterfaceC1571nu) d());
            c1443lu.w(c1443lu.n(), 3);
        }
    }
}

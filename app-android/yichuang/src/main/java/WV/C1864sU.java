package WV;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.vision.text.internal.client.TextRecognizerOptions;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sU, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1864sU extends AbstractC0389Pa {
    public final TextRecognizerOptions h;

    public C1864sU(Context context, TextRecognizerOptions textRecognizerOptions) {
        super(context, "TextNativeHandle", "ocr");
        this.h = textRecognizerOptions;
        d();
    }

    @Override // WV.AbstractC0389Pa
    public final Object a(C0477Sk c0477Sk, Context context) {
        IInterface abstractC0467Sa;
        IBinder g = c0477Sk.g("com.google.android.gms.vision.text.ChimeraNativeTextRecognizerCreator");
        int i = AbstractBinderC0046Bu.a;
        Object obj = null;
        if (g == null) {
            abstractC0467Sa = null;
        } else {
            IInterface queryLocalInterface = g.queryLocalInterface("com.google.android.gms.vision.text.internal.client.INativeTextRecognizerCreator");
            if (queryLocalInterface instanceof InterfaceC0072Cu) {
                abstractC0467Sa = (InterfaceC0072Cu) queryLocalInterface;
            } else {
                abstractC0467Sa = new AbstractC0467Sa(g, "com.google.android.gms.vision.text.internal.client.INativeTextRecognizerCreator");
            }
        }
        if (abstractC0467Sa == null) {
            return null;
        }
        ObjectWrapper objectWrapper = new ObjectWrapper(context);
        C0020Au c0020Au = (C0020Au) abstractC0467Sa;
        Parcel n = c0020Au.n();
        AbstractC0367Oe.c(n, objectWrapper);
        AbstractC0367Oe.b(n, this.h);
        Parcel t = c0020Au.t(n, 1);
        IBinder readStrongBinder = t.readStrongBinder();
        int i2 = AbstractBinderC2274yu.a;
        if (readStrongBinder != null) {
            IInterface queryLocalInterface2 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.text.internal.client.INativeTextRecognizer");
            if (queryLocalInterface2 instanceof InterfaceC2338zu) {
                obj = (InterfaceC2338zu) queryLocalInterface2;
            } else {
                obj = new AbstractC0467Sa(readStrongBinder, "com.google.android.gms.vision.text.internal.client.INativeTextRecognizer");
            }
        }
        t.recycle();
        return obj;
    }

    @Override // WV.AbstractC0389Pa
    public final void c() {
        C2210xu c2210xu = (C2210xu) ((InterfaceC2338zu) d());
        c2210xu.w(c2210xu.n(), 2);
    }
}

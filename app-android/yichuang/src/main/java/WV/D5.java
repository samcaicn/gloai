package WV;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class D5 extends Binder implements IInterface {
    public final /* synthetic */ E5 a;

    public D5(E5 e5) {
        this.a = e5;
        attachInterface(this, "org.chromium.components.autofill_public.IAutofillHintsService");
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, WV.iv] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        C1251iv c1251iv;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("org.chromium.components.autofill_public.IAutofillHintsService");
        }
        if (i == 1598968902) {
            parcel2.writeString("org.chromium.components.autofill_public.IAutofillHintsService");
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder == null) {
            c1251iv = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("org.chromium.components.autofill_public.IViewTypeCallback");
            if (queryLocalInterface != null && (queryLocalInterface instanceof C1251iv)) {
                c1251iv = (C1251iv) queryLocalInterface;
            } else {
                ?? obj = new Object();
                obj.a = readStrongBinder;
                c1251iv = obj;
            }
        }
        E5 e5 = this.a;
        e5.b = c1251iv;
        ArrayList arrayList = e5.c;
        if (arrayList != null) {
            try {
                c1251iv.n(arrayList);
            } catch (Exception e) {
                Log.e("cr_AutofillHintsService", "onViewTypeAvailable ", e);
            }
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}

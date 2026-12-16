package WV;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import org.chromium.android_webview.services.VariationsSeedServer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SX extends Binder implements InterfaceC1058fv {
    public static final /* synthetic */ int a = 0;

    @Override // WV.InterfaceC1058fv
    public final void e(ParcelFileDescriptor parcelFileDescriptor, long j, InterfaceC1188hv interfaceC1188hv) {
        int i = VariationsSeedServer.b;
        Context context = AbstractC0721ah.a;
        TX a2 = TX.a(context);
        Bundle bundle = a2.a;
        Bundle bundle2 = new Bundle(bundle);
        if (!bundle2.isEmpty()) {
            try {
                interfaceC1188hv.o(bundle2);
                bundle.remove("job_interval");
                bundle.remove("job_queue_time");
                if (!a2.b(context)) {
                    Log.e("cr_VariationsSeedServer", "Failed to write variations SharedPreferences to disk");
                }
            } catch (RemoteException e) {
                Log.e("cr_VariationsSeedServer", "Error calling reportVariationsServiceMetrics", e);
            }
        }
        KX kx = GX.a;
        kx.a.post(new JX(kx, parcelFileDescriptor, j));
    }

    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, WV.gv] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        Object obj;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("org.chromium.android_webview.common.services.IVariationsSeedServer");
        }
        if (i == 1598968902) {
            parcel2.writeString("org.chromium.android_webview.common.services.IVariationsSeedServer");
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        InterfaceC1188hv interfaceC1188hv = null;
        if (parcel.readInt() != 0) {
            obj = ParcelFileDescriptor.CREATOR.createFromParcel(parcel);
        } else {
            obj = null;
        }
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
        long readLong = parcel.readLong();
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder != null) {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("org.chromium.android_webview.common.services.IVariationsSeedServerCallback");
            if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC1188hv)) {
                interfaceC1188hv = (InterfaceC1188hv) queryLocalInterface;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder;
                interfaceC1188hv = obj2;
            }
        }
        e(parcelFileDescriptor, readLong, interfaceC1188hv);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}

package WV;

import android.content.ComponentName;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import org.chromium.android_webview.variations.VariationsSeedLoader;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class PX extends AbstractServiceConnectionC1922tO {
    public final ParcelFileDescriptor c;
    public final long d;
    public final /* synthetic */ VariationsSeedLoader e;

    public PX(VariationsSeedLoader variationsSeedLoader, ParcelFileDescriptor parcelFileDescriptor, long j) {
        this.e = variationsSeedLoader;
        this.c = parcelFileDescriptor;
        this.d = j;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [WV.ev, java.lang.Object] */
    @Override // WV.AbstractServiceConnectionC1922tO
    public final void a(IBinder iBinder) {
        InterfaceC1058fv interfaceC1058fv;
        ParcelFileDescriptor parcelFileDescriptor = this.c;
        try {
            if (parcelFileDescriptor.getFd() >= 0) {
                int i = SX.a;
                if (iBinder == null) {
                    interfaceC1058fv = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("org.chromium.android_webview.common.services.IVariationsSeedServer");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC1058fv)) {
                        interfaceC1058fv = (InterfaceC1058fv) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        interfaceC1058fv = obj;
                    }
                }
                interfaceC1058fv.e(parcelFileDescriptor, this.d, this.e.b);
            }
        } catch (RemoteException e) {
            Log.e("cr_VariationsSeedLoader", "Faild requesting seed", e);
        } finally {
            AbstractC0721ah.a.unbindService(this);
            UX.a(parcelFileDescriptor);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}

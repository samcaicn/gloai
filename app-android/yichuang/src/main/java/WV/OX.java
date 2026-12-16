package WV;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.concurrent.TimeUnit;
import org.chromium.android_webview.variations.VariationsSeedLoader;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class OX extends Binder implements InterfaceC1188hv {
    @Override // WV.InterfaceC1188hv
    public final void o(Bundle bundle) {
        boolean containsKey = bundle.containsKey("job_interval");
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        if (containsKey) {
            long minutes = timeUnit2.toMinutes(bundle.getLong("job_interval"));
            long minutes2 = timeUnit.toMinutes(30L);
            int i = VariationsSeedLoader.g;
            AbstractC1663pK.f((int) minutes, "Variations.WebViewDownloadJobInterval", (int) minutes2, 50);
        }
        if (bundle.containsKey("job_queue_time")) {
            long minutes3 = timeUnit2.toMinutes(bundle.getLong("job_queue_time"));
            long minutes4 = timeUnit.toMinutes(30L);
            int i2 = VariationsSeedLoader.g;
            AbstractC1663pK.f((int) minutes3, "Variations.WebViewDownloadJobQueueTime", (int) minutes4, 50);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        Object obj;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("org.chromium.android_webview.common.services.IVariationsSeedServerCallback");
        }
        if (i == 1598968902) {
            parcel2.writeString("org.chromium.android_webview.common.services.IVariationsSeedServerCallback");
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        if (parcel.readInt() != 0) {
            obj = Bundle.CREATOR.createFromParcel(parcel);
        } else {
            obj = null;
        }
        o((Bundle) obj);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}

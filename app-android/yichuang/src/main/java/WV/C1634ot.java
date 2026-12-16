package WV;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ResultReceiver;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ot, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1634ot implements InterfaceC1698pt {
    public IBinder a;

    @Override // WV.InterfaceC1698pt
    public final void a(String str, ResultReceiver resultReceiver) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("org.chromium.components.component_updater.IComponentsProviderService");
            obtain.writeString(str);
            obtain.writeInt(1);
            resultReceiver.writeToParcel(obtain, 0);
            this.a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}

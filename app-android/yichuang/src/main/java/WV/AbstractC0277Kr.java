package WV;

import android.os.Parcel;
import com.google.android.gms.common.internal.GetServiceRequest;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Kr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0277Kr {
    public static void a(InterfaceC0382Ot interfaceC0382Ot, BinderC0156Ga binderC0156Ga, GetServiceRequest getServiceRequest) {
        C0330Mt c0330Mt = (C0330Mt) interfaceC0382Ot;
        c0330Mt.getClass();
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(binderC0156Ga);
            obtain.writeInt(1);
            getServiceRequest.writeToParcel(obtain, 0);
            c0330Mt.a.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}

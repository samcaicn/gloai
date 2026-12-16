package WV;

import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.Surface;
import android.window.InputTransferToken;
import org.chromium.base.TraceEvent;
import org.chromium.base.UnguessableToken;
import org.chromium.content.common.InputTransferTokenWrapper;
import org.chromium.content.common.SurfaceWrapper;
import org.chromium.content_public.browser.InputTransferHandler;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ts, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC1952ts extends Binder implements InterfaceC0538Ut {
    public static final /* synthetic */ int a = 0;

    @Override // WV.InterfaceC0538Ut
    public final void E(int i, InputTransferTokenWrapper inputTransferTokenWrapper) {
        InputTransferHandler inputTransferHandler;
        if (Build.VERSION.SDK_INT >= 35 && (inputTransferHandler = (InputTransferHandler) QS.a.a.get(Integer.valueOf(i))) != null) {
            InputTransferToken inputTransferToken = inputTransferTokenWrapper.a;
            TraceEvent.e("Storing InputTransferToken");
            inputTransferHandler.a = inputTransferToken;
        }
    }

    @Override // WV.InterfaceC0538Ut
    public final SurfaceWrapper H(int i) {
        return (SurfaceWrapper) J.N.OI(1, i);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        Object obj;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("org.chromium.content.common.IGpuProcessCallback");
        }
        if (i == 1598968902) {
            parcel2.writeString("org.chromium.content.common.IGpuProcessCallback");
            return true;
        }
        Object obj2 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                int readInt = parcel.readInt();
                Parcelable.Creator creator = InputTransferTokenWrapper.CREATOR;
                if (parcel.readInt() != 0) {
                    obj2 = creator.createFromParcel(parcel);
                }
                E(readInt, (InputTransferTokenWrapper) obj2);
                return true;
            }
            SurfaceWrapper H = H(parcel.readInt());
            parcel2.writeNoException();
            AbstractC0512Tt.a(parcel2, H, 1);
            return true;
        }
        Parcelable.Creator creator2 = UnguessableToken.CREATOR;
        if (parcel.readInt() != 0) {
            obj = creator2.createFromParcel(parcel);
        } else {
            obj = null;
        }
        UnguessableToken unguessableToken = (UnguessableToken) obj;
        if (parcel.readInt() != 0) {
            obj2 = Surface.CREATOR.createFromParcel(parcel);
        }
        z(unguessableToken, (Surface) obj2);
        return true;
    }

    @Override // WV.InterfaceC0538Ut
    public final void z(UnguessableToken unguessableToken, Surface surface) {
        J.N.VOO(9, unguessableToken, surface);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}

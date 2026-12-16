package WV;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC1893sx extends Binder implements IInterface {
    public final /* synthetic */ int a;
    public final C1702px b;

    public BinderC1893sx(C1702px c1702px, int i) {
        this.a = i;
        switch (i) {
            case 1:
                attachInterface(this, "org.chromium.components.ip_protection_auth.common.IIpProtectionGetInitialDataCallback");
                this.b = c1702px;
                return;
            case 2:
                attachInterface(this, "org.chromium.components.ip_protection_auth.common.IIpProtectionGetProxyConfigCallback");
                this.b = c1702px;
                return;
            default:
                attachInterface(this, "org.chromium.components.ip_protection_auth.common.IIpProtectionAuthAndSignCallback");
                this.b = c1702px;
                return;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i = this.a;
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (this.a) {
            case 0:
                if (i >= 1 && i <= 16777215) {
                    parcel.enforceInterface("org.chromium.components.ip_protection_auth.common.IIpProtectionAuthAndSignCallback");
                }
                if (i == 1598968902) {
                    parcel2.writeString("org.chromium.components.ip_protection_auth.common.IIpProtectionAuthAndSignCallback");
                    return true;
                }
                int i3 = 2;
                C1702px c1702px = this.b;
                if (i != 1) {
                    if (i != 2) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    int readInt = parcel.readInt();
                    if (readInt != 0) {
                        if (readInt == 1) {
                            i3 = 1;
                        }
                    } else {
                        i3 = 0;
                    }
                    c1702px.onError(i3);
                    return true;
                }
                byte[] createByteArray = parcel.createByteArray();
                if (createByteArray == null) {
                    Log.e("cr_IppAuthClient", "null authAndSign response");
                    c1702px.onError(2);
                    return true;
                }
                c1702px.a(createByteArray);
                return true;
            case 1:
                if (i >= 1 && i <= 16777215) {
                    parcel.enforceInterface("org.chromium.components.ip_protection_auth.common.IIpProtectionGetInitialDataCallback");
                }
                if (i == 1598968902) {
                    parcel2.writeString("org.chromium.components.ip_protection_auth.common.IIpProtectionGetInitialDataCallback");
                    return true;
                }
                int i4 = 2;
                C1702px c1702px2 = this.b;
                if (i != 1) {
                    if (i != 2) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    int readInt2 = parcel.readInt();
                    if (readInt2 != 0) {
                        if (readInt2 == 1) {
                            i4 = 1;
                        }
                    } else {
                        i4 = 0;
                    }
                    c1702px2.onError(i4);
                    return true;
                }
                byte[] createByteArray2 = parcel.createByteArray();
                if (createByteArray2 == null) {
                    Log.e("cr_IppAuthClient", "null getInitialData response");
                    c1702px2.onError(2);
                    return true;
                }
                c1702px2.a(createByteArray2);
                return true;
            default:
                if (i >= 1 && i <= 16777215) {
                    parcel.enforceInterface("org.chromium.components.ip_protection_auth.common.IIpProtectionGetProxyConfigCallback");
                }
                if (i == 1598968902) {
                    parcel2.writeString("org.chromium.components.ip_protection_auth.common.IIpProtectionGetProxyConfigCallback");
                    return true;
                }
                int i5 = 2;
                C1702px c1702px3 = this.b;
                if (i != 1) {
                    if (i != 2) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    int readInt3 = parcel.readInt();
                    if (readInt3 != 0) {
                        if (readInt3 == 1) {
                            i5 = 1;
                        }
                    } else {
                        i5 = 0;
                    }
                    c1702px3.onError(i5);
                    return true;
                }
                byte[] createByteArray3 = parcel.createByteArray();
                if (createByteArray3 == null) {
                    Log.e("cr_IppAuthClient", "null getProxyConfig response");
                    c1702px3.onError(2);
                    return true;
                }
                c1702px3.a(createByteArray3);
                return true;
        }
    }
}

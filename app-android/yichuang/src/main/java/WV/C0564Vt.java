package WV;

import android.os.IBinder;
import android.os.Parcel;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Vt, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0564Vt implements InterfaceC0616Xt {
    public IBinder a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }

    public final void n(byte[] bArr, BinderC1893sx binderC1893sx) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("org.chromium.components.ip_protection_auth.common.IIpProtectionAuthService");
            obtain.writeByteArray(bArr);
            obtain.writeStrongInterface(binderC1893sx);
            this.a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final void t(byte[] bArr, BinderC1893sx binderC1893sx) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("org.chromium.components.ip_protection_auth.common.IIpProtectionAuthService");
            obtain.writeByteArray(bArr);
            obtain.writeStrongInterface(binderC1893sx);
            this.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final void w(byte[] bArr, BinderC1893sx binderC1893sx) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("org.chromium.components.ip_protection_auth.common.IIpProtectionAuthService");
            obtain.writeByteArray(bArr);
            obtain.writeStrongInterface(binderC1893sx);
            this.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}

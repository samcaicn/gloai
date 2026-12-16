package WV;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.is, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractBinderC1249is extends AbstractBinderC0597Xa implements InterfaceC0926dt {
    public final int a;

    public AbstractBinderC1249is(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData");
        int length = bArr.length;
        this.a = Arrays.hashCode(bArr);
    }

    public static byte[] L(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    @Override // WV.AbstractBinderC0597Xa
    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(this.a);
            return true;
        }
        ObjectWrapper objectWrapper = new ObjectWrapper(M());
        parcel2.writeNoException();
        AbstractC0367Oe.c(parcel2, objectWrapper);
        return true;
    }

    public abstract byte[] M();

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof InterfaceC0926dt)) {
            try {
                InterfaceC0926dt interfaceC0926dt = (InterfaceC0926dt) obj;
                if (((AbstractBinderC1249is) interfaceC0926dt).a == this.a) {
                    return Arrays.equals(M(), (byte[]) ObjectWrapper.L(new ObjectWrapper(((AbstractBinderC1249is) interfaceC0926dt).M())));
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}

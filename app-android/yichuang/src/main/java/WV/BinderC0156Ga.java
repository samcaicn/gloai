package WV;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.ConnectionInfo;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ga, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC0156Ga extends AbstractBinderC0597Xa {
    public com.google.android.gms.common.internal.a a;
    public final int b;

    public BinderC0156Ga(com.google.android.gms.common.internal.a aVar, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
        this.a = aVar;
        this.b = i;
    }

    @Override // WV.AbstractBinderC0597Xa
    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        RootTelemetryConfiguration rootTelemetryConfiguration;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                int readInt = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                ConnectionInfo connectionInfo = (ConnectionInfo) AbstractC0367Oe.a(parcel, ConnectionInfo.CREATOR);
                AbstractBinderC0597Xa.K(parcel);
                com.google.android.gms.common.internal.a aVar = this.a;
                aVar.v = connectionInfo;
                if (aVar.u()) {
                    ConnectionTelemetryConfiguration connectionTelemetryConfiguration = connectionInfo.d;
                    EL a = EL.a();
                    if (connectionTelemetryConfiguration == null) {
                        rootTelemetryConfiguration = null;
                    } else {
                        rootTelemetryConfiguration = connectionTelemetryConfiguration.a;
                    }
                    synchronized (a) {
                        try {
                            if (rootTelemetryConfiguration == null) {
                                a.a = EL.c;
                            } else {
                                RootTelemetryConfiguration rootTelemetryConfiguration2 = a.a;
                                if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.a < rootTelemetryConfiguration.a) {
                                    a.a = rootTelemetryConfiguration;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                Bundle bundle = connectionInfo.a;
                com.google.android.gms.common.internal.a aVar2 = this.a;
                aVar2.getClass();
                C0234Ja c0234Ja = new C0234Ja(aVar2, readInt, readStrongBinder, bundle);
                HandlerC0104Ea handlerC0104Ea = aVar2.e;
                handlerC0104Ea.sendMessage(handlerC0104Ea.obtainMessage(1, this.b, -1, c0234Ja));
                this.a = null;
            } else {
                parcel.readInt();
                AbstractBinderC0597Xa.K(parcel);
                Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
            }
        } else {
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            Bundle bundle2 = (Bundle) AbstractC0367Oe.a(parcel, Bundle.CREATOR);
            AbstractBinderC0597Xa.K(parcel);
            com.google.android.gms.common.internal.a aVar3 = this.a;
            aVar3.getClass();
            C0234Ja c0234Ja2 = new C0234Ja(aVar3, readInt2, readStrongBinder2, bundle2);
            HandlerC0104Ea handlerC0104Ea2 = aVar3.e;
            handlerC0104Ea2.sendMessage(handlerC0104Ea2.obtainMessage(1, this.b, -1, c0234Ja2));
            this.a = null;
        }
        parcel2.writeNoException();
        return true;
    }
}

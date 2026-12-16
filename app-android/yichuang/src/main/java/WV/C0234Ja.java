package WV;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ja, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0234Ja extends AbstractC0078Da {
    public final IBinder g;
    public final /* synthetic */ com.google.android.gms.common.internal.a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0234Ja(com.google.android.gms.common.internal.a aVar, int i, IBinder iBinder, Bundle bundle) {
        super(aVar, i, bundle);
        this.h = aVar;
        this.g = iBinder;
    }

    @Override // WV.AbstractC0078Da
    public final void a(ConnectionResult connectionResult) {
        C0147Fr c0147Fr = this.h.o;
        if (c0147Fr != null) {
            ((InterfaceC0562Vr) c0147Fr.a).n(connectionResult);
        }
        System.currentTimeMillis();
    }

    @Override // WV.AbstractC0078Da
    public final boolean b() {
        IBinder iBinder = this.g;
        try {
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            com.google.android.gms.common.internal.a aVar = this.h;
            if (!aVar.n().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + aVar.n() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface e = aVar.e(iBinder);
            if (e == null || (!com.google.android.gms.common.internal.a.c(aVar, 2, 4, e) && !com.google.android.gms.common.internal.a.c(aVar, 3, 4, e))) {
                return false;
            }
            aVar.t = null;
            C0147Fr c0147Fr = aVar.n;
            if (c0147Fr != null) {
                ((InterfaceC0536Ur) c0147Fr.a).w();
                return true;
            }
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}

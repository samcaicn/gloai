package WV;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ha, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ServiceConnectionC0182Ha implements ServiceConnection {
    public final int a;
    public final /* synthetic */ com.google.android.gms.common.internal.a b;

    public ServiceConnectionC0182Ha(com.google.android.gms.common.internal.a aVar, int i) {
        this.b = aVar;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC0382Ot c0330Mt;
        int i;
        boolean z = false;
        if (iBinder == null) {
            com.google.android.gms.common.internal.a aVar = this.b;
            synchronized (aVar.f) {
                if (aVar.m == 3) {
                    z = true;
                }
            }
            if (z) {
                aVar.u = true;
                i = 5;
            } else {
                i = 4;
            }
            HandlerC0104Ea handlerC0104Ea = aVar.e;
            handlerC0104Ea.sendMessage(handlerC0104Ea.obtainMessage(i, aVar.w.get(), 16));
            return;
        }
        synchronized (this.b.g) {
            com.google.android.gms.common.internal.a aVar2 = this.b;
            int i2 = AbstractBinderC0356Nt.a;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC0382Ot)) {
                c0330Mt = (InterfaceC0382Ot) queryLocalInterface;
            } else {
                c0330Mt = new C0330Mt(iBinder);
            }
            aVar2.h = c0330Mt;
        }
        com.google.android.gms.common.internal.a aVar3 = this.b;
        int i3 = this.a;
        aVar3.getClass();
        C0260Ka c0260Ka = new C0260Ka(aVar3, 0, null);
        HandlerC0104Ea handlerC0104Ea2 = aVar3.e;
        handlerC0104Ea2.sendMessage(handlerC0104Ea2.obtainMessage(7, i3, -1, c0260Ka));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.common.internal.a aVar;
        synchronized (this.b.g) {
            aVar = this.b;
            aVar.h = null;
        }
        HandlerC0104Ea handlerC0104Ea = aVar.e;
        handlerC0104Ea.sendMessage(handlerC0104Ea.obtainMessage(6, this.a, 1));
    }
}

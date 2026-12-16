package WV;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Nj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ServiceConnectionC0346Nj implements ServiceConnection {
    public final /* synthetic */ C0372Oj a;

    public ServiceConnectionC0346Nj(C0372Oj c0372Oj) {
        this.a = c0372Oj;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, WV.ut] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC2145wt interfaceC2145wt;
        C0372Oj c0372Oj = this.a;
        String str = c0372Oj.b;
        String.valueOf(componentName);
        int i = AbstractBinderC2081vt.a;
        if (iBinder == null) {
            interfaceC2145wt = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("android.widget.directwriting.IDirectWritingService");
            if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC2145wt)) {
                interfaceC2145wt = (InterfaceC2145wt) queryLocalInterface;
            } else {
                ?? obj = new Object();
                obj.a = iBinder;
                interfaceC2145wt = obj;
            }
        }
        c0372Oj.a = interfaceC2145wt;
        c0372Oj.b();
        if (c0372Oj.a()) {
            try {
                Bundle bundle = new Bundle();
                ((C2017ut) c0372Oj.a).n(bundle);
                c0372Oj.d.a(bundle);
            } catch (DeadObjectException e) {
                Log.e("cr_DWServiceBinder", "updateConfiguration failed due to DeadObjectException.", e);
                c0372Oj.c();
            } catch (Exception e2) {
                Log.e("cr_DWServiceBinder", "updateConfiguration failed.", e2);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C0372Oj c0372Oj = this.a;
        String str = c0372Oj.b;
        String.valueOf(componentName);
        c0372Oj.d(c0372Oj.e);
    }
}

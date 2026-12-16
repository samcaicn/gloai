package WV;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class A8 implements ServiceConnection {
    public final /* synthetic */ C8 a;

    public A8(C8 c8) {
        this.a = c8;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, WV.hu] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC1250iu interfaceC1250iu;
        synchronized (this.a.b) {
            try {
                C8 c8 = this.a;
                int i = BinderC2231yD.b;
                if (iBinder == null) {
                    interfaceC1250iu = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("org.chromium.android_webview.common.services.IMetricsBridgeService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC1250iu)) {
                        interfaceC1250iu = (InterfaceC1250iu) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        interfaceC1250iu = obj;
                    }
                }
                c8.c = interfaceC1250iu;
                ArrayList arrayList = this.a.d;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    this.a.h((C1975uD) obj2);
                }
                this.a.d.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.a.b) {
            this.a.c = null;
        }
    }
}

package WV;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.chromium.base.task.PostTask;
import org.chromium.components.component_updater.ComponentLoaderPolicyBridge;
import org.chromium.components.component_updater.EmbeddedComponentLoader$ComponentResultReceiver;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gl, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ServiceConnectionC1113gl implements ServiceConnection {
    public final HashSet a = new HashSet();

    public ServiceConnectionC1113gl(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.a.add(new EmbeddedComponentLoader$ComponentResultReceiver(this, (ComponentLoaderPolicyBridge) it.next()));
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        PostTask.d(7, new Runnable() { // from class: WV.fl
            /* JADX WARN: Type inference failed for: r2v7, types: [WV.ot, java.lang.Object] */
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1698pt interfaceC1698pt;
                ServiceConnectionC1113gl serviceConnectionC1113gl = ServiceConnectionC1113gl.this;
                HashSet hashSet = serviceConnectionC1113gl.a;
                try {
                    int i = BinderC1621og.b;
                    IBinder iBinder2 = iBinder;
                    if (iBinder2 == null) {
                        interfaceC1698pt = null;
                    } else {
                        IInterface queryLocalInterface = iBinder2.queryLocalInterface("org.chromium.components.component_updater.IComponentsProviderService");
                        if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC1698pt)) {
                            interfaceC1698pt = (InterfaceC1698pt) queryLocalInterface;
                        } else {
                            ?? obj = new Object();
                            obj.a = iBinder2;
                            interfaceC1698pt = obj;
                        }
                    }
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        EmbeddedComponentLoader$ComponentResultReceiver embeddedComponentLoader$ComponentResultReceiver = (EmbeddedComponentLoader$ComponentResultReceiver) it.next();
                        interfaceC1698pt.a((String) J.N.OJ(6, embeddedComponentLoader$ComponentResultReceiver.a.a), embeddedComponentLoader$ComponentResultReceiver);
                    }
                } catch (RemoteException unused) {
                    if (!hashSet.isEmpty()) {
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            ComponentLoaderPolicyBridge componentLoaderPolicyBridge = ((EmbeddedComponentLoader$ComponentResultReceiver) it2.next()).a;
                            J.N.VIJ(4, 2, componentLoaderPolicyBridge.a);
                            componentLoaderPolicyBridge.a = 0L;
                        }
                        hashSet.clear();
                        AbstractC0721ah.a.unbindService(serviceConnectionC1113gl);
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}

package WV;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.p8, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ServiceConnectionC1651p8 implements ServiceConnection {
    public final LinkedBlockingQueue a;

    public ServiceConnectionC1651p8(LinkedBlockingQueue linkedBlockingQueue) {
        this.a = linkedBlockingQueue;
    }

    public final int a(byte[] bArr) {
        try {
            try {
                InterfaceC1379ku interfaceC1379ku = (InterfaceC1379ku) this.a.poll(10000L, TimeUnit.MILLISECONDS);
                if (interfaceC1379ku == null) {
                    Log.e("cr_AwMetricsLogUploader", "Failed to receive response from upload service in time");
                    AbstractC0721ah.a.unbindService(this);
                    return 408;
                }
                return interfaceC1379ku.d(bArr);
            } catch (RemoteException unused) {
                AbstractC0721ah.a.unbindService(this);
                return 500;
            } catch (InterruptedException e) {
                Log.e("cr_AwMetricsLogUploader", "Request to send data interrupted while waiting", e);
                AbstractC0721ah.a.unbindService(this);
                return 503;
            }
        } finally {
            AbstractC0721ah.a.unbindService(this);
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, WV.ju] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC1379ku interfaceC1379ku;
        LinkedBlockingQueue linkedBlockingQueue = this.a;
        linkedBlockingQueue.clear();
        int i = AD.a;
        if (iBinder == null) {
            interfaceC1379ku = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("org.chromium.android_webview.common.services.IMetricsUploadService");
            if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC1379ku)) {
                interfaceC1379ku = (InterfaceC1379ku) queryLocalInterface;
            } else {
                ?? obj = new Object();
                obj.a = iBinder;
                interfaceC1379ku = obj;
            }
        }
        linkedBlockingQueue.offer(interfaceC1379ku);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a.clear();
    }
}

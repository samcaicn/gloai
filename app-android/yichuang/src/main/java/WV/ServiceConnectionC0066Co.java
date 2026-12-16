package WV;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Co, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ServiceConnectionC0066Co implements ServiceConnection {
    public final /* synthetic */ C0092Do a;

    public ServiceConnectionC0066Co(C0092Do c0092Do) {
        this.a = c0092Do;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [WV.st, java.lang.Object] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC1953tt interfaceC1953tt;
        C0092Do c0092Do = this.a;
        try {
            int i = BinderC1752qj.b;
            if (iBinder == null) {
                interfaceC1953tt = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("org.chromium.android_webview.common.services.IDeveloperUiService");
                if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC1953tt)) {
                    interfaceC1953tt = (InterfaceC1953tt) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = iBinder;
                    interfaceC1953tt = obj;
                }
            }
            interfaceC1953tt.G(c0092Do.a0);
        } catch (RemoteException e) {
            Log.e("cr_WebViewDevTools", "Failed to send flag overrides to service", e);
        } finally {
            c0092Do.c0.unbindService(this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}

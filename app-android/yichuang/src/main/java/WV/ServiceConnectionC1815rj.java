package WV;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ServiceConnectionC1815rj implements ServiceConnection {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ Context b;

    public ServiceConnectionC1815rj(HashMap hashMap, Context context) {
        this.a = hashMap;
        this.b = context;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [WV.st, java.lang.Object] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC1953tt interfaceC1953tt;
        Context context = this.b;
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
            interfaceC1953tt.G(this.a);
        } catch (RemoteException e) {
            Log.e("cr_WebViewDevTools", "Failed to send flag overrides to service", e);
        } finally {
            context.unbindService(this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}

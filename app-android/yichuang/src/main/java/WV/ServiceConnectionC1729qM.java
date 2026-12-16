package WV;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qM, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ServiceConnectionC1729qM implements ServiceConnection {
    public final /* synthetic */ C1537nM a;
    public final /* synthetic */ C1792rM b;

    public ServiceConnectionC1729qM(C1792rM c1792rM, C1537nM c1537nM) {
        this.a = c1537nM;
        this.b = c1792rM;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [WV.Nu, java.lang.Object] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC0383Ou interfaceC0383Ou;
        MainActivity mainActivity = this.b.a;
        int i = BinderC1920tM.a;
        if (iBinder == null) {
            interfaceC0383Ou = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("org.chromium.android_webview.common.services.ISafeModeService");
            if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC0383Ou)) {
                interfaceC0383Ou = (InterfaceC0383Ou) queryLocalInterface;
            } else {
                ?? obj = new Object();
                obj.a = iBinder;
                interfaceC0383Ou = obj;
            }
        }
        try {
            this.a.accept(interfaceC0383Ou.r());
        } catch (RemoteException e) {
            Log.e("cr_WebViewDevTools", "Failed to get SafeMode Activation Time from SafeModeService", e);
        } finally {
            mainActivity.unbindService(this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}

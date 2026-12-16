package WV;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zO, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ServiceConnectionC2306zO implements ServiceConnection {
    public final /* synthetic */ AO a;

    public ServiceConnectionC2306zO(AO ao) {
        this.a = ao;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AO ao = this.a;
        ao.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        ao.c(new C2242yO(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AO ao = this.a;
        ao.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        ao.c(new C2178xO(1, this));
    }
}

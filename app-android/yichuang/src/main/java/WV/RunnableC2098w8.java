package WV;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.w8, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC2098w8 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ServiceConnectionC2162x8 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ IBinder d;

    public /* synthetic */ RunnableC2098w8(ServiceConnectionC2162x8 serviceConnectionC2162x8, Context context, IBinder iBinder, int i) {
        this.a = i;
        this.b = serviceConnectionC2162x8;
        this.c = context;
        this.d = iBinder;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [WV.Du, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC0124Eu interfaceC0124Eu;
        IBinder iBinder = this.d;
        ServiceConnectionC2162x8 serviceConnectionC2162x8 = this.b;
        Context context = this.c;
        try {
            switch (this.a) {
                case 0:
                    if (AbstractC2226y8.a) {
                        PostTask.c(0, new RunnableC2098w8(serviceConnectionC2162x8, context, iBinder, 1));
                        return;
                    }
                    return;
                default:
                    try {
                        String packageName = context.getPackageName();
                        long currentTimeMillis = System.currentTimeMillis();
                        int i = BinderC1970u8.b;
                        if (iBinder == null) {
                            interfaceC0124Eu = null;
                        } else {
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("org.chromium.android_webview.common.services.INetLogService");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC0124Eu)) {
                                interfaceC0124Eu = (InterfaceC0124Eu) queryLocalInterface;
                            } else {
                                ?? obj = new Object();
                                obj.a = iBinder;
                                interfaceC0124Eu = obj;
                            }
                        }
                        ParcelFileDescriptor I = interfaceC0124Eu.I(currentTimeMillis, packageName);
                        if (I != null) {
                            J.N.VI(0, I.detachFd());
                        }
                    } catch (RemoteException e) {
                        Log.e("cr_AwNetLogsConnection", "Failed to get ParcelFileDescriptor from NetLogService", e);
                    }
                    return;
            }
        } finally {
            context.unbindService(serviceConnectionC2162x8);
        }
        context.unbindService(serviceConnectionC2162x8);
    }
}

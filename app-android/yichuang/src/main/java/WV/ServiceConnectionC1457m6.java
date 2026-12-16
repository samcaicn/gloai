package WV;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.chromium.android_webview.AwBrowserProcess;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.m6, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ServiceConnectionC1457m6 implements ServiceConnection {
    public boolean a;
    public final /* synthetic */ File[] b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ Context d;

    public ServiceConnectionC1457m6(File[] fileArr, HashMap hashMap, Context context) {
        this.b = fileArr;
        this.c = hashMap;
        this.d = context;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (this.a) {
            return;
        }
        this.a = true;
        InterfaceC1025fO interfaceC1025fO = AwBrowserProcess.b;
        final File[] fileArr = this.b;
        final HashMap hashMap = this.c;
        final Context context = this.d;
        interfaceC1025fO.execute(new Runnable() { // from class: WV.l6
            /* JADX WARN: Type inference failed for: r3v2, types: [WV.qt, java.lang.Object] */
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1825rt interfaceC1825rt;
                ParcelFileDescriptor parcelFileDescriptor;
                ServiceConnectionC1457m6 serviceConnectionC1457m6 = ServiceConnectionC1457m6.this;
                int i = BinderC0396Ph.b;
                IBinder iBinder2 = iBinder;
                if (iBinder2 == null) {
                    interfaceC1825rt = null;
                } else {
                    IInterface queryLocalInterface = iBinder2.queryLocalInterface("org.chromium.android_webview.common.services.ICrashReceiverService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC1825rt)) {
                        interfaceC1825rt = (InterfaceC1825rt) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder2;
                        interfaceC1825rt = obj;
                    }
                }
                int i2 = AwBrowserProcess.a;
                File[] fileArr2 = fileArr;
                int length = fileArr2.length;
                ParcelFileDescriptor[] parcelFileDescriptorArr = new ParcelFileDescriptor[length];
                Map[] mapArr = new Map[length];
                for (int i3 = 0; i3 < length; i3++) {
                    File file = fileArr2[i3];
                    try {
                        parcelFileDescriptor = ParcelFileDescriptor.open(file, 268435456);
                    } catch (IOException unused) {
                        parcelFileDescriptor = null;
                    }
                    parcelFileDescriptorArr[i3] = parcelFileDescriptor;
                    String name = file.getName();
                    int indexOf = name.indexOf(46);
                    if (indexOf == -1) {
                        indexOf = name.length();
                    }
                    mapArr[i3] = (Map) hashMap.get(name.substring(0, indexOf));
                }
                try {
                    interfaceC1825rt.h(parcelFileDescriptorArr, Arrays.asList(mapArr));
                } catch (Exception unused2) {
                }
                AwBrowserProcess.a(fileArr2);
                for (int i4 = 0; i4 < length; i4++) {
                    AbstractC1606oR.a(parcelFileDescriptorArr[i4]);
                }
                context.unbindService(serviceConnectionC1457m6);
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}

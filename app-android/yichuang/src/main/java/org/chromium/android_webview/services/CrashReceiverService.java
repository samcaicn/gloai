package org.chromium.android_webview.services;

import WV.AbstractC0370Oh;
import WV.AbstractC0721ah;
import WV.AbstractC1416lT;
import WV.AbstractC2269yp;
import WV.BinderC0396Ph;
import WV.C0267Kh;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class CrashReceiverService extends Service {
    public boolean b;
    public final Object a = new Object();
    public final BinderC0396Ph c = new BinderC0396Ph(this);

    public static boolean a(int i, ParcelFileDescriptor[] parcelFileDescriptorArr, List list) {
        File b = AbstractC1416lT.b();
        if (!b.mkdir() && !b.isDirectory()) {
            b = null;
        }
        C0267Kh c0267Kh = new C0267Kh(b);
        boolean z = false;
        for (int i2 = 0; i2 < parcelFileDescriptorArr.length; i2++) {
            ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorArr[i2];
            Map map = (Map) list.get(i2);
            if (parcelFileDescriptor != null) {
                try {
                    try {
                        File a = c0267Kh.a(parcelFileDescriptor.getFileDescriptor(), new File(AbstractC0721ah.a.getCacheDir(), "WebView_Crashes_Tmp"), i);
                        if (a == null) {
                            Log.w("cr_CrashReceiverService", "failed to copy minidump from " + String.valueOf(parcelFileDescriptor));
                        } else {
                            z = true;
                            AbstractC0370Oh.a(AbstractC1416lT.a(a.getName()), a, map);
                        }
                    } catch (IOException e) {
                        Log.w("cr_CrashReceiverService", "failed to copy minidump from " + String.valueOf(parcelFileDescriptor), e);
                    }
                } finally {
                    b();
                }
            }
        }
        return z;
    }

    public static void b() {
        File[] listFiles;
        File file = new File(AbstractC0721ah.a.getCacheDir(), "WebView_Crashes_Tmp");
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!file2.delete()) {
                    AbstractC2269yp.a("Couldn't delete file ", file2.getAbsolutePath(), "cr_CrashReceiverService");
                }
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.c;
    }
}

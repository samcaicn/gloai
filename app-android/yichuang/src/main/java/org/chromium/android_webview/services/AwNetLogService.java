package org.chromium.android_webview.services;

import WV.AbstractC0721ah;
import WV.BinderC1970u8;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.io.File;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class AwNetLogService extends Service {
    public static final File b = new File(String.valueOf(AbstractC0721ah.a.getFilesDir()).concat("/aw_net_logs"));
    public final BinderC1970u8 a = new BinderC1970u8(this);

    public static Long a(String str) {
        return Long.valueOf(Long.parseLong(str.split("_", 3)[1]));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.a;
    }
}

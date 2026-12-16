package com.android.webview.chromium;

import WV.AbstractC0587Wq;
import WV.AbstractC0843ca;
import WV.C1965u3;
import WV.C2029v3;
import WV.D3;
import WV.InterfaceFutureC1704pz;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.android.webview.chromium.SafeModeAppDoctorReceiver;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class SafeModeAppDoctorReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Type inference failed for: r0v3, types: [WV.A3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [WV.kM, java.lang.Object] */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, Intent intent) {
        final InterfaceFutureC1704pz b;
        if (!"com.google.android.libraries.appdoctor.ACTION_TELE_DOCTOR_FIX".equals(intent.getAction())) {
            Log.e("AppDoctorReceiver", "Wrong action.");
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras != null && extras.containsKey("com.google.android.libraries.appdoctor.EXTRA_TELE_FIX")) {
            C1965u3 c1965u3 = new C1965u3(new Object());
            c1965u3.b = new Object();
            final C2029v3 c2029v3 = new C2029v3(c1965u3);
            c2029v3.d.getClass();
            Uri uri = D3.c;
            int i = context.getApplicationInfo().uid;
            if (i != -1 && context.checkUriPermission(D3.c, 0, i, 1) == 0) {
                b = AbstractC0843ca.a(new Callable() { // from class: WV.t3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return Boolean.valueOf(C2029v3.this.a(context, EnumC2157x3.d));
                    }
                });
            } else {
                b = AbstractC0587Wq.b(Boolean.FALSE);
            }
            setResultCode(-1);
            if (b.isDone()) {
                Log.i("AppDoctorReceiver", "Fix has already been completed.");
                return;
            } else {
                final BroadcastReceiver.PendingResult goAsync = goAsync();
                AbstractC0843ca.a(new Callable() { // from class: WV.E3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        InterfaceFutureC1704pz interfaceFutureC1704pz = InterfaceFutureC1704pz.this;
                        BroadcastReceiver.PendingResult pendingResult = goAsync;
                        int i2 = SafeModeAppDoctorReceiver.a;
                        try {
                            try {
                                interfaceFutureC1704pz.get(8L, TimeUnit.SECONDS);
                            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                                Log.w("AppDoctorReceiver", "Failed to complete fix in time for broadcast.");
                            }
                            return null;
                        } finally {
                            Log.i("AppDoctorReceiver", "App doctor is complete.");
                            pendingResult.setResultCode(-1);
                            pendingResult.finish();
                        }
                    }
                });
                return;
            }
        }
        Log.w("AppDoctorReceiver", "No fix found in broadcast.");
    }
}

package WV;

import android.app.PendingIntent;
import android.util.Log;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import org.chromium.content.browser.sms.SmsProviderGms;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.eQ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C0962eQ implements HG, EG {
    public final /* synthetic */ C1092gQ a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C0962eQ(C1092gQ c1092gQ, boolean z) {
        this.a = c1092gQ;
        this.b = z;
    }

    @Override // WV.HG
    public void b(Object obj) {
        C1092gQ c1092gQ = this.a;
        c1092gQ.getClass();
        AbstractC1663pK.h(0, 4, "Blink.Sms.BackendAvailability");
        boolean z = this.b;
        SmsProviderGms smsProviderGms = c1092gQ.a;
        if (!z) {
            smsProviderGms.getClass();
            return;
        }
        C0898dQ c0898dQ = smsProviderGms.c;
        if (c0898dQ != null && !c0898dQ.b) {
            c0898dQ.b = true;
            c0898dQ.c.unregisterReceiver(c0898dQ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [WV.M00, java.lang.Object] */
    @Override // WV.EG
    public void d(Exception exc) {
        C1092gQ c1092gQ = this.a;
        c1092gQ.getClass();
        ApiException apiException = (ApiException) exc;
        int a = apiException.a();
        SmsProviderGms smsProviderGms = c1092gQ.a;
        boolean z = this.b;
        if (a == 17) {
            AbstractC1663pK.h(1, 4, "Blink.Sms.BackendAvailability");
            smsProviderGms.b(z);
        } else if (apiException.a() == 36500) {
            AbstractC1663pK.h(2, 4, "Blink.Sms.BackendAvailability");
            smsProviderGms.b(z);
        } else if (apiException.a() == 36501) {
            AbstractC1663pK.h(3, 4, "Blink.Sms.BackendAvailability");
            smsProviderGms.b(z);
        } else if (apiException.a() == 36502) {
            AbstractC1663pK.h(0, 4, "Blink.Sms.BackendAvailability");
            J.N.VJ(58, smsProviderGms.a);
        } else if (apiException.a() == 6) {
            if (apiException instanceof ResolvableApiException) {
                try {
                    PendingIntent pendingIntent = ((ResolvableApiException) apiException).a.c;
                    WindowAndroid windowAndroid = smsProviderGms.e;
                    ?? obj = new Object();
                    C1189hw c1189hw = windowAndroid.a;
                    if (c1189hw == 0) {
                        String.valueOf(pendingIntent);
                    } else {
                        c1189hw.a(pendingIntent, obj);
                    }
                } catch (Exception e) {
                    AbstractC1663pK.h(0, 4, "Blink.Sms.BackendAvailability");
                    J.N.VJ(58, smsProviderGms.a);
                    Log.e("cr_SmsVerification", "Cannot launch user permission", e);
                }
            }
        } else {
            Log.w("cr_SmsVerification", "Unexpected exception", exc);
        }
        if (!z) {
            smsProviderGms.getClass();
            return;
        }
        C1092gQ c1092gQ2 = smsProviderGms.d;
        if (c1092gQ2 != null && !c1092gQ2.b) {
            c1092gQ2.b = true;
            c1092gQ2.c.unregisterReceiver(c1092gQ2);
        }
    }
}

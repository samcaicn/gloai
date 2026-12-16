package WV;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.gms.common.api.Status;
import org.chromium.content.browser.sms.SmsProviderGms;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gQ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1092gQ extends BroadcastReceiver {
    public final SmsProviderGms a;
    public boolean b = false;
    public final w10 c;

    public C1092gQ(SmsProviderGms smsProviderGms, w10 w10Var) {
        this.a = smsProviderGms;
        this.c = w10Var;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.gms.auth.api.phone.SMS_CODE_RETRIEVED");
        w10Var.registerReceiver(this, intentFilter, "com.google.android.gms.auth.api.phone.permission.SEND", null, 2);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Status status;
        if (!this.b && "com.google.android.gms.auth.api.phone.SMS_CODE_RETRIEVED".equals(intent.getAction()) && intent.getExtras() != null && (status = (Status) AbstractC1252iw.c(intent, "com.google.android.gms.auth.api.phone.EXTRA_STATUS")) != null) {
            SmsProviderGms smsProviderGms = this.a;
            int i = status.a;
            if (i != 0) {
                if (i != 15) {
                    return;
                }
                J.N.VJ(60, smsProviderGms.a);
                return;
            }
            J.N.VIJO(19, 2, smsProviderGms.a, intent.getExtras().getString("com.google.android.gms.auth.api.phone.EXTRA_SMS_CODE_LINE"));
        }
    }
}

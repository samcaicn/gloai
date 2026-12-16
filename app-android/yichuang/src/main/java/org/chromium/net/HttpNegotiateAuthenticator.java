package org.chromium.net;

import WV.AbstractC0247Jn;
import WV.AbstractC0721ah;
import WV.C0615Xs;
import WV.C0667Zs;
import android.accounts.AccountManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import java.util.Map;
import org.chromium.base.ApplicationStatus;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class HttpNegotiateAuthenticator {
    public Bundle a;
    public final String b;

    public HttpNegotiateAuthenticator(String str) {
        this.b = str;
    }

    public static HttpNegotiateAuthenticator create(String str) {
        return new HttpNegotiateAuthenticator(str);
    }

    public final void getNextAuthToken(long j, String str, String str2, boolean z) {
        Context context = AbstractC0721ah.a;
        String[] strArr = {"SPNEGO"};
        Bundle bundle = new Bundle();
        if (str2 != null) {
            bundle.putString("incomingAuthToken", str2);
        }
        Bundle bundle2 = this.a;
        if (bundle2 != null) {
            bundle.putBundle("spnegoContext", bundle2);
        }
        bundle.putBoolean("canDelegate", z);
        AccountManager accountManager = AccountManager.get(context);
        C0667Zs c0667Zs = new C0667Zs(j, accountManager, bundle, AbstractC0247Jn.a("SPNEGO:HOSTBASED:", str));
        Map map = ApplicationStatus.a;
        accountManager.getAccountsByTypeAndFeatures(this.b, strArr, new C0615Xs(this, c0667Zs, 0), new Handler(ThreadUtils.c()));
    }
}

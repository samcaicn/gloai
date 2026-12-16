package WV;

import android.accounts.Account;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import java.io.IOException;
import org.chromium.base.ThreadUtils;
import org.chromium.net.HttpNegotiateAuthenticator;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Xs, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0615Xs implements AccountManagerCallback {
    public final /* synthetic */ int a;
    public final C0667Zs b;
    public final /* synthetic */ HttpNegotiateAuthenticator c;

    public /* synthetic */ C0615Xs(HttpNegotiateAuthenticator httpNegotiateAuthenticator, C0667Zs c0667Zs, int i) {
        this.a = i;
        this.c = httpNegotiateAuthenticator;
        this.b = c0667Zs;
    }

    @Override // android.accounts.AccountManagerCallback
    public final void run(AccountManagerFuture accountManagerFuture) {
        int i;
        switch (this.a) {
            case 0:
                C0667Zs c0667Zs = this.b;
                try {
                    Account[] accountArr = (Account[]) accountManagerFuture.getResult();
                    if (accountArr.length == 0) {
                        Log.w("cr_net_auth", "ERR_MISSING_AUTH_CREDENTIALS: No account provided for the kerberos authentication. Please verify the configuration policies and that the CONTACTS runtime permission is granted. ");
                        J.N.VIJOO(13, -341, c0667Zs.a, this.c, null);
                        return;
                    }
                    if (accountArr.length > 1) {
                        Log.w("cr_net_auth", "ERR_MISSING_AUTH_CREDENTIALS: Found " + accountArr.length + " accounts eligible for the kerberos authentication. Please fix the configuration by providing a single account.");
                        J.N.VIJOO(13, -341, c0667Zs.a, this.c, null);
                        return;
                    }
                    HttpNegotiateAuthenticator httpNegotiateAuthenticator = this.c;
                    httpNegotiateAuthenticator.getClass();
                    Account account = accountArr[0];
                    c0667Zs.e = account;
                    c0667Zs.b.getAuthToken(account, c0667Zs.d, c0667Zs.c, true, (AccountManagerCallback<Bundle>) new C0615Xs(httpNegotiateAuthenticator, c0667Zs, 1), new Handler(ThreadUtils.c()));
                    return;
                } catch (AuthenticatorException | OperationCanceledException | IOException e) {
                    Log.w("cr_net_auth", "ERR_UNEXPECTED: Error while attempting to retrieve accounts.", e);
                    J.N.VIJOO(13, -9, c0667Zs.a, this.c, null);
                    return;
                }
            default:
                HttpNegotiateAuthenticator httpNegotiateAuthenticator2 = this.c;
                C0667Zs c0667Zs2 = this.b;
                try {
                    Bundle bundle = (Bundle) accountManagerFuture.getResult();
                    if (bundle.containsKey("intent")) {
                        Context context = AbstractC0721ah.a;
                        AbstractC0721ah.c(context, new C0641Ys(this, context), new IntentFilter("android.accounts.LOGIN_ACCOUNTS_CHANGED"));
                        return;
                    }
                    httpNegotiateAuthenticator2.a = bundle.getBundle("spnegoContext");
                    int i2 = bundle.getInt("spnegoResult", 1);
                    if (i2 != 0) {
                        switch (i2) {
                            case 2:
                                i = -3;
                                break;
                            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                i = -342;
                                break;
                            case 4:
                                i = -320;
                                break;
                            case 5:
                                i = -338;
                                break;
                            case 6:
                                i = -339;
                                break;
                            case 7:
                                i = -341;
                                break;
                            case 8:
                                i = -344;
                                break;
                            case 9:
                                i = -329;
                                break;
                            default:
                                i = -9;
                                break;
                        }
                    } else {
                        i = 0;
                    }
                    J.N.VIJOO(13, i, c0667Zs2.a, httpNegotiateAuthenticator2, bundle.getString("authtoken"));
                    return;
                } catch (AuthenticatorException | OperationCanceledException | IOException e2) {
                    Log.w("cr_net_auth", "ERR_UNEXPECTED: Error while attempting to obtain a token.", e2);
                    J.N.VIJOO(13, -9, c0667Zs2.a, httpNegotiateAuthenticator2, null);
                    return;
                }
        }
    }
}

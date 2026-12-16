package WV;

import android.accounts.AccountManagerCallback;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ys, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0641Ys extends BroadcastReceiver {
    public final /* synthetic */ Context a;
    public final /* synthetic */ C0615Xs b;

    public C0641Ys(C0615Xs c0615Xs, Context context) {
        this.a = context;
        this.b = c0615Xs;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.a.unregisterReceiver(this);
        C0615Xs c0615Xs = this.b;
        C0667Zs c0667Zs = c0615Xs.b;
        c0667Zs.b.getAuthToken(c0667Zs.e, c0667Zs.d, c0667Zs.c, true, (AccountManagerCallback<Bundle>) new C0615Xs(c0615Xs.c, c0667Zs, 1), (Handler) null);
    }
}

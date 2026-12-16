package e.b.a.m;

import android.content.Context;

/* compiled from: PrivateAgreement.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class n implements Runnable {
    public final /* synthetic */ Context a;

    public n(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        m.b.b(this.a).edit().putBoolean("_install_started_v2", true).apply();
    }
}

package ca.da.ca.ja;

import android.content.Context;
import android.content.SharedPreferences;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PrivateAgreement.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f388a;

    public n(Context context) {
        this.f388a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    @Override // java.lang.Runnable
    public void run() {
        ((SharedPreferences) ZeusTransformUtils.preCheckCast(m.f387b.b(this.f388a), SharedPreferences.class, "com.byted.broadcast.lite")).edit().putBoolean("_install_started_v2", true).apply();
    }
}

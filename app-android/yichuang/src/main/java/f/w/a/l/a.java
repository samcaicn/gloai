package f.w.a.l;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.umeng.analytics.MobclickAgent;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.socialize.PlatformConfig;
import f.t.a.f;
import f.w.a.m.c;

/* compiled from: UmengClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class a {
    public static void a(Context context) {
        UMConfigure.init(context, f.w.a.b.a.o, c.n(), 1, "");
        MobclickAgent.setPageCollectionMode(MobclickAgent.PageMode.AUTO);
        UMConfigure.setProcessEvent(true);
        PlatformConfig.setWeixin(f.w.a.b.a.k, f.w.a.b.a.l);
        UMConfigure.setLogEnabled(false);
    }

    public static void b(Activity activity) {
        MobclickAgent.onKillProcess(activity);
    }

    public static void c(Application application) {
        String n = c.n();
        f.b("channel:" + n);
        UMConfigure.preInit(application, f.w.a.b.a.o, n);
    }
}

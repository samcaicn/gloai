package ca.da.ca.ab;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: UserProfileReporter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e implements Runnable {
    public static final Handler f = new Handler(Looper.getMainLooper());

    /* renamed from: a, reason: collision with root package name */
    public String f301a;

    /* renamed from: b, reason: collision with root package name */
    public String f302b;

    /* renamed from: c, reason: collision with root package name */
    public String f303c;
    public final a d;
    public Context e;

    public e(String str, String str2, String str3, a aVar, Context context) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f301a = str;
        this.f302b = str2;
        this.f303c = str3;
        this.d = aVar2;
        this.e = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!com.bytedance.apm.common.utility.b.a(this.e)) {
                f.post(new c(this, 0));
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/json");
            hashMap.put("X-APIKEY", this.f302b);
            com.apm.applog.a.a().post(this.f301a, this.f303c.getBytes(), hashMap);
            f.post(new d(this));
        } catch (Throwable th) {
            th.printStackTrace();
            f.post(new c(this, 1));
        }
    }
}

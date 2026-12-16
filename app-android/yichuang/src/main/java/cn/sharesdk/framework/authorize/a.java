package cn.sharesdk.framework.authorize;

import android.app.Activity;

/* compiled from: AuthorizeParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {
    private static volatile a a;
    private Activity b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f122c;

    public static a c() {
        synchronized (a.class) {
            if (a == null) {
                synchronized (a.class) {
                    if (a == null) {
                        a = new a();
                    }
                }
            }
        }
        return a;
    }

    public boolean a() {
        return this.f122c;
    }

    public Activity b() {
        return this.b;
    }

    public void a(boolean z) {
        this.f122c = z;
    }

    public void a(Activity activity) {
        this.b = activity;
    }
}

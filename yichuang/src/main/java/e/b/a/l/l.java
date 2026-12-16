package e.b.a.l;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* compiled from: SharedPreferenceCacheHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class l extends c {

    /* renamed from: c, reason: collision with root package name */
    public final SharedPreferences f335c;

    /* renamed from: d, reason: collision with root package name */
    public final SharedPreferences f336d;

    public l(Context context, String str) {
        if (context != null) {
            this.f335c = context.getSharedPreferences("snssdk_openudid", 0);
            this.f336d = context.getSharedPreferences(str, 0);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public static synchronized SharedPreferences i(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (l.class) {
            sharedPreferences = context.getSharedPreferences("_apm_global_cache", 0);
        }
        return sharedPreferences;
    }

    @Override // e.b.a.l.c
    public void c(String str) {
        SharedPreferences j = j(str);
        if (j != null && j.contains(str)) {
            j(str).edit().remove(str).apply();
        }
        super.c(str);
    }

    @Override // e.b.a.l.c
    public void d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor edit = j(str).edit();
        edit.putString(str, str2);
        edit.apply();
    }

    @Override // e.b.a.l.c
    public String e(String str) {
        return j(str).getString(str, null);
    }

    public final SharedPreferences j(String str) {
        return "device_id".equals(str) ? this.f336d : this.f335c;
    }
}

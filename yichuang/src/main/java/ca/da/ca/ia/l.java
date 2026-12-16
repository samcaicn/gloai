package ca.da.ca.ia;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SharedPreferenceCacheHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class l extends c {

    /* renamed from: c, reason: collision with root package name */
    public final SharedPreferences f372c;
    public final SharedPreferences d;

    public l(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 != null) {
            this.f372c = context2.getSharedPreferences("snssdk_openudid", 0);
            this.d = context2.getSharedPreferences(str, 0);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    @Override // ca.da.ca.ia.c
    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor edit = c(str).edit();
        edit.putString(str, str2);
        edit.apply();
    }

    @Override // ca.da.ca.ia.c
    public String b(String str) {
        return c(str).getString(str, null);
    }

    public final SharedPreferences c(String str) {
        return "device_id".equals(str) ? this.d : this.f372c;
    }

    @Override // ca.da.ca.ia.c
    public void a(String str) {
        SharedPreferences c2 = c(str);
        if (c2 != null && c2.contains(str)) {
            c(str).edit().remove(str).apply();
        }
        super.a(str);
    }

    public static synchronized SharedPreferences a(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (l.class) {
            sharedPreferences = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSharedPreferences("_apm_global_cache", 0);
        }
        return sharedPreferences;
    }
}

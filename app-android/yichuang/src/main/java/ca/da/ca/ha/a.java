package ca.da.ca.ha;

import android.accounts.AccountManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NewUserModeManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {
    public static volatile a f;

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f348a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f349b;

    /* renamed from: c, reason: collision with root package name */
    public ConcurrentHashMap<String, String> f350c;
    public WeakReference<Context> d;
    public volatile String e;

    public a(Context context) {
        String str;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f348a = false;
        this.f349b = false;
        this.f350c = new ConcurrentHashMap<>();
        this.d = new WeakReference<>(context2);
        if (a()) {
            String str2 = "";
            String string = ((Context) ZeusTransformUtils.preCheckCast(this.d.get(), Context.class, "com.byted.broadcast.lite")).getSharedPreferences("debug_new_user_mode_sp", 0).getString("new_user_mode_json_str", "");
            if (TextUtils.isEmpty(string)) {
                Context context3 = (Context) ZeusTransformUtils.preCheckCast(this.d.get(), Context.class, "com.byted.broadcast.lite");
                try {
                    str = AccountManager.get(context3).getUserData(b.a(context3), "new_user_mode_account");
                } catch (Throwable th) {
                    th.printStackTrace();
                    str = "";
                }
                if (str != null && str.startsWith("newUserModeUtil:")) {
                    str2 = str.substring(16);
                }
            } else {
                str2 = string;
            }
            try {
                a(str2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            SharedPreferences.Editor edit = ((Context) ZeusTransformUtils.preCheckCast(this.d.get(), Context.class, "com.byted.broadcast.lite")).getSharedPreferences("debug_new_user_mode_sp", 0).edit();
            edit.putString("new_user_mode_json_str", str2);
            edit.apply();
        }
    }

    public static a a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (f == null) {
            synchronized (a.class) {
                if (f == null) {
                    f = new a(context2);
                }
            }
        }
        return f;
    }

    public final boolean a() {
        if (TextUtils.isEmpty(this.e)) {
            this.e = "local_test";
        }
        return "local_test".equals(this.e);
    }

    public final void a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        this.f348a = jSONObject.optBoolean("is_new_user_mode", false);
        this.f349b = jSONObject.optBoolean("auto_mode", false);
        JSONObject jSONObject2 = new JSONObject(jSONObject.optString("debug_custom_param", ""));
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
            this.f350c.put(str2, jSONObject2.optString(str2));
        }
    }
}

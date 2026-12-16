package e.b.a.k;

import android.accounts.AccountManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NewUserModeManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {

    /* renamed from: d, reason: collision with root package name */
    public static volatile a f321d;
    public ConcurrentHashMap<String, String> a = new ConcurrentHashMap<>();
    public WeakReference<Context> b;

    /* renamed from: c, reason: collision with root package name */
    public volatile String f322c;

    public a(Context context) {
        String str;
        this.b = new WeakReference<>(context);
        if (c()) {
            SharedPreferences sharedPreferences = this.b.get().getSharedPreferences("debug_new_user_mode_sp", 0);
            String str2 = BuildConfig.FLAVOR;
            String string = sharedPreferences.getString("new_user_mode_json_str", BuildConfig.FLAVOR);
            if (TextUtils.isEmpty(string)) {
                Context context2 = this.b.get();
                try {
                    str = AccountManager.get(context2).getUserData(b.a(context2), "new_user_mode_account");
                } catch (Throwable th) {
                    th.printStackTrace();
                    str = BuildConfig.FLAVOR;
                }
                if (str != null && str.startsWith("newUserModeUtil:")) {
                    str2 = str.substring(16);
                }
            } else {
                str2 = string;
            }
            try {
                b(str2);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            SharedPreferences.Editor edit = this.b.get().getSharedPreferences("debug_new_user_mode_sp", 0).edit();
            edit.putString("new_user_mode_json_str", str2);
            edit.apply();
        }
    }

    public static a a(Context context) {
        if (f321d == null) {
            synchronized (a.class) {
                if (f321d == null) {
                    f321d = new a(context);
                }
            }
        }
        return f321d;
    }

    public final void b(String str) {
        JSONObject jSONObject = new JSONObject(str);
        jSONObject.optBoolean("is_new_user_mode", false);
        jSONObject.optBoolean("auto_mode", false);
        JSONObject jSONObject2 = new JSONObject(jSONObject.optString("debug_custom_param", BuildConfig.FLAVOR));
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            this.a.put(next, jSONObject2.optString(next));
        }
    }

    public final boolean c() {
        if (TextUtils.isEmpty(this.f322c)) {
            this.f322c = "local_test";
        }
        return "local_test".equals(this.f322c);
    }
}

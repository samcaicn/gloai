package glide.a0.a.z;

import android.content.SharedPreferences;
import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.log.ZeusLogger;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class o {
    public static volatile o b;
    public SharedPreferences a = Zeus.getAppApplication().getSharedPreferences("zeus_meta_data_sp", 0);

    public static o b() {
        if (b == null) {
            synchronized (o.class) {
                if (b == null) {
                    b = new o();
                }
            }
        }
        return b;
    }

    public final int a(String str) {
        int i2 = this.a.getInt("PLUGIN_API_VERSION_".concat(String.valueOf(str)), 0);
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils getPluginApiVersion pluginPKg = " + str + ", pluginApiVersion = " + i2);
        return i2;
    }

    public final void c(String str, int i2, String str2) {
        int h2 = h(str, i2, str2);
        SharedPreferences.Editor edit = this.a.edit();
        edit.putInt(str2 + "_failed_count_when_rm_entry_" + str + "_" + i2, h2 + 1);
        edit.apply();
    }

    public final void d(String str, int i2, boolean z) {
        SharedPreferences.Editor edit = this.a.edit();
        String str2 = "INSTALLED_" + str + "-" + i2;
        if (z) {
            edit.putBoolean(str2, true);
        } else {
            edit.remove(str2);
        }
        edit.apply();
    }

    public final void e(String str, String str2) {
        SharedPreferences.Editor edit = this.a.edit();
        edit.putString("LATEST_".concat(String.valueOf(str)), str2);
        edit.apply();
    }

    public final boolean f(String str, int i2) {
        return this.a.getBoolean(String.format(Locale.getDefault(), "INSTALLED_%s-%d", str, Integer.valueOf(i2)), false);
    }

    public final int g(String str, int i2) {
        return this.a.getInt("remove_entry_flag_" + str + "_" + i2, 0);
    }

    public final int h(String str, int i2, String str2) {
        return this.a.getInt(str2 + "_failed_count_when_rm_entry_" + str + "_" + i2, 0);
    }

    public final String i(String str) {
        String string = this.a.getString("HOST_IDENTITY_".concat(String.valueOf(str)), "");
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusSpUtils getHostIdentity pluginPKg = " + str + ", hostIdentity = " + string);
        return string;
    }

    public final void j(String str, int i2, boolean z) {
        SharedPreferences.Editor edit = this.a.edit();
        edit.putBoolean("dex_opt_state_" + str + "_" + i2, z);
        edit.apply();
    }

    public final List<Integer> k(String str) {
        ArrayList arrayList = new ArrayList();
        String str2 = "DISABLE_DOWNLOAD_" + str + "_";
        for (String str3 : this.a.getAll().keySet()) {
            if (str3.startsWith(str2)) {
                arrayList.add(Integer.valueOf(str3.replace(str2, "")));
            }
        }
        return arrayList;
    }

    public final void l(String str, int i2, boolean z) {
        SharedPreferences.Editor edit = this.a.edit();
        edit.putBoolean("dex_remove_state_" + str + "_" + i2, z);
        edit.apply();
    }

    public final void m(String str) {
        SharedPreferences.Editor edit = this.a.edit();
        edit.putString("zeus_did", str);
        edit.apply();
    }
}

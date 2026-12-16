package com.bytedance.ugc.glue;

import android.app.Application;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UGCSharePrefs {
    private static final String DEFAULT_NAME = "ugc_share_prefs";
    private final String name;
    private SharedPreferences prefs;

    private UGCSharePrefs(String str) {
        this.name = str;
    }

    public static UGCSharePrefs get() {
        return new UGCSharePrefs(DEFAULT_NAME);
    }

    public static UGCSharePrefs get(String str) {
        return new UGCSharePrefs(str);
    }

    private boolean init() {
        Application application;
        if (this.prefs == null && (application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            if (UGCTools.isEmpty(this.name)) {
                this.prefs = PreferenceManager.getDefaultSharedPreferences(application);
            } else {
                this.prefs = application.getSharedPreferences(this.name, 0);
            }
        }
        return this.prefs != null;
    }

    public int getInt(String str, int i) {
        return init() ? UGCTools.parseInt(this.prefs.getString(str, null), i) : i;
    }

    public boolean getBoolean(String str, boolean z) {
        return init() ? UGCTools.parseBoolean(this.prefs.getString(str, String.valueOf(z))) : z;
    }

    public String getString(String str, String str2) {
        return init() ? this.prefs.getString(str, str2) : str2;
    }

    public <T> void put(String str, T t) {
        if (init()) {
            if (t == null) {
                this.prefs.edit().putString(str, "").apply();
            } else {
                this.prefs.edit().putString(str, String.valueOf(t)).apply();
            }
        }
    }

    public boolean contains(String str) {
        return init() && this.prefs.contains(str);
    }

    public void remove(String str) {
        if (init()) {
            this.prefs.edit().remove(str).apply();
        }
    }

    public Set<? extends Map.Entry<String, ?>> getAll() {
        if (init()) {
            return this.prefs.getAll().entrySet();
        }
        return null;
    }
}

package com.bytedance.sdk.open.aweme.c.a_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {

    @SerializedName("open_is_processed")
    public boolean a = false;

    @SerializedName("open_time_points")
    private ArrayList<c> b = new ArrayList<>();

    @SerializedName("open_mob_params")
    private JSONObject c = new JSONObject();

    public static a a(String str) {
        try {
            return (a) ZeusTransformUtils.preCheckCast(com.bytedance.sdk.open.aweme.f.b_.a(str, a.class), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject a() {
        return this.c;
    }

    public void a(c cVar) {
        this.b.add(cVar);
        b.a(this, cVar);
    }

    public void a(String str, int i) {
        try {
            this.c.put(str, i);
        } catch (Exception unused) {
        }
    }

    public void a(String str, String str2) {
        try {
            this.c.put(str, str2);
        } catch (Exception unused) {
        }
    }

    public ArrayList<c> b() {
        return this.b;
    }

    public void b(String str) {
        a(new c(str, System.currentTimeMillis()));
    }

    public String c() {
        try {
            return com.bytedance.sdk.open.aweme.f.b_.a(this);
        } catch (Exception unused) {
            return "";
        }
    }
}

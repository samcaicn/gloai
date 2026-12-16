package com.bytedance.sdk.open.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {

    @SerializedName("open")
    public int a;

    @SerializedName("name")
    public String b;

    @SerializedName("signature")
    public String f;

    @SerializedName("support_name")
    public String c = "";

    @SerializedName("auto_priority")
    public int d = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;

    @SerializedName("package")
    public String e = "";

    @SerializedName("ability_list")
    public ArrayList<a> g = new ArrayList<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {

        @SerializedName("ability_name")
        public String c;

        @SerializedName("schema_prefix")
        public String d;

        @SerializedName("remote_activity")
        public String e;

        @SerializedName("open")
        public int a = 1;

        @SerializedName("ability")
        public int b = -1;

        @SerializedName("min_required_api")
        public int f = 1;
    }

    public a a(int i) {
        Iterator<a> it = this.g.iterator();
        while (it.hasNext()) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar.b == i) {
                return aVar;
            }
        }
        return null;
    }
}

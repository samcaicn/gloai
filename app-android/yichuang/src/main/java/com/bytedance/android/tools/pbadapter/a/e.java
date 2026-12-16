package com.bytedance.android.tools.pbadapter.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;

/* compiled from: ProtoGsonTypeDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    private static final Gson a = new Gson();
    private static final JsonParser b = new JsonParser();

    public static <T> T a(String str, Type type) {
        return (T) a.fromJson(str, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static JsonObject a(String str) {
        return b.parse(str).getAsJsonObject();
    }
}

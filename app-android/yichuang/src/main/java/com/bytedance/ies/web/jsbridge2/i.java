package com.bytedance.ies.web.jsbridge2;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DataConverterActual.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i {
    private final o a;
    private boolean b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i a(o oVar) {
        return new i((o) ZeusTransformUtils.wrapperContextForParams(oVar, o.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private i(o oVar) {
        this.a = (o) ZeusTransformUtils.wrapperContextForParams(oVar, o.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> T a(String str, Type type) throws JSONException {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a(str);
        if (type2.equals(JSONObject.class) || (ZeusTransformUtils.instanceOf(type2, Class.class) && JSONObject.class.isAssignableFrom((Class) ZeusTransformUtils.preCheckCast(type2, Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)))) {
            return (T) new JSONObject(str);
        }
        return (T) this.a.a(str, type2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> String a(T t) {
        String obj;
        if (t == null) {
            return "{}";
        }
        if (ZeusTransformUtils.instanceOf(t, JSONObject.class) || ZeusTransformUtils.instanceOf(t, JSONArray.class)) {
            obj = t.toString();
        } else {
            obj = this.a.a(t);
        }
        a(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        this.b = z;
    }

    private static void a(String str) {
        if (str.startsWith("{") && str.endsWith("}")) {
            return;
        }
        j.a(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n " + str));
    }
}

package com.bytedance.ugc.glue.settings;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ugc.glue.UGCTools;
import com.bytedance.ugc.glue.json.UGCJson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UGCSettingsItem<T> {
    private final T defaultValue;
    private final String key;
    private String lastString;
    private final Type type;
    private T value;

    public UGCSettingsItem(String str, T t) {
        this(str, t, t.getClass());
    }

    public UGCSettingsItem(String str, T t, Type type) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.key = str;
        this.defaultValue = t;
        this.type = type2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T parse(String str, Type type) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (UGCTools.isEmpty(str)) {
            return null;
        }
        if (type2 == String.class) {
            return str;
        }
        if (type2 == JSONObject.class) {
            return (T) UGCJson.jsonObject(str);
        }
        try {
            return (T) UGCJson.fromJson(str, type2);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getKey() {
        return this.key;
    }

    public T getValue() {
        String a = a.a(this.key);
        if (!UGCTools.equal(a, this.lastString)) {
            this.value = parse(a, this.type);
            this.lastString = a;
        }
        T t = this.value;
        return t == null ? this.defaultValue : t;
    }
}

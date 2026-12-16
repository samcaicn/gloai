package com.bytedance.ies.xbridge.model.a.defaultimpl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XKeyIterator;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import com.bytedance.ies.xbridge.utils.JsonUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DefaultXReadableMapImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0016\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/ies/xbridge/model/collections/defaultimpl/DefaultXReadableMapImpl;", "Lcom/bytedance/ies/xbridge/XReadableMap;", "origin", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "get", "Lcom/bytedance/ies/xbridge/XDynamic;", "name", "", "getArray", "Lcom/bytedance/ies/xbridge/XReadableArray;", "getBoolean", "", "getDouble", "", "getInt", "", "getMap", "getString", "getType", "Lcom/bytedance/ies/xbridge/XReadableType;", "hasKey", "isNull", "keyIterator", "Lcom/bytedance/ies/xbridge/XKeyIterator;", "toMap", "", "", "x-bridge-core-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.model.a.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DefaultXReadableMapImpl implements XReadableMap {
    private final JSONObject a;

    public DefaultXReadableMapImpl(JSONObject jSONObject) {
        l.d(jSONObject, "origin");
        this.a = jSONObject;
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public boolean a(String str) {
        l.d(str, "name");
        return this.a.has(str);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public boolean b(String str) {
        l.d(str, "name");
        return this.a.optBoolean(str);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public double c(String str) {
        l.d(str, "name");
        return this.a.optDouble(str);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public int d(String str) {
        l.d(str, "name");
        return this.a.optInt(str);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public String e(String str) {
        l.d(str, "name");
        String optString = this.a.optString(str);
        l.b(optString, "origin.optString(name)");
        return optString;
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public XReadableArray f(String str) {
        l.d(str, "name");
        Object optJSONArray = this.a.optJSONArray(str);
        if (optJSONArray == null) {
            optJSONArray = this.a.opt(str);
        }
        if (optJSONArray == null) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(optJSONArray, JSONArray.class)) {
            return (XReadableArray) ZeusTransformUtils.preCheckCast(new DefaultXReadableArrayImpl((JSONArray) ZeusTransformUtils.preCheckCast(optJSONArray, JSONArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), XReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (!ZeusTransformUtils.instanceOf(optJSONArray, List.class)) {
            return null;
        }
        JsonUtils jsonUtils = JsonUtils.a;
        if (optJSONArray != null) {
            return (XReadableArray) ZeusTransformUtils.preCheckCast(new DefaultXReadableArrayImpl(jsonUtils.a((List<? extends Object>) ZeusTransformUtils.preCheckCast(optJSONArray, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))), XReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        throw new u("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public XReadableMap g(String str) {
        l.d(str, "name");
        Object optJSONObject = this.a.optJSONObject(str);
        if (optJSONObject == null) {
            optJSONObject = this.a.opt(str);
        }
        if (optJSONObject == null) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(optJSONObject, JSONObject.class)) {
            return (XReadableMap) ZeusTransformUtils.preCheckCast(new DefaultXReadableMapImpl((JSONObject) ZeusTransformUtils.preCheckCast(optJSONObject, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (!ZeusTransformUtils.instanceOf(optJSONObject, Map.class)) {
            return null;
        }
        JsonUtils jsonUtils = JsonUtils.a;
        if (optJSONObject != null) {
            return (XReadableMap) ZeusTransformUtils.preCheckCast(new DefaultXReadableMapImpl(jsonUtils.a((Map<String, ? extends Object>) ZeusTransformUtils.preCheckCast(optJSONObject, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))), XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        throw new u("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public XDynamic h(String str) {
        l.d(str, "name");
        return (XDynamic) ZeusTransformUtils.preCheckCast(new DefaultDynamicImpl(this.a.opt(str)), XDynamic.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public XReadableType getType(String str) {
        l.d(str, "name");
        Object opt = this.a.opt(str);
        return (ZeusTransformUtils.instanceOf(opt, JSONArray.class) || ZeusTransformUtils.instanceOf(opt, List.class)) ? XReadableType.Array : ZeusTransformUtils.instanceOf(opt, Boolean.class) ? XReadableType.Boolean : (ZeusTransformUtils.instanceOf(opt, JSONObject.class) || ZeusTransformUtils.instanceOf(opt, Map.class)) ? XReadableType.Map : ZeusTransformUtils.instanceOf(opt, Integer.class) ? XReadableType.Int : ZeusTransformUtils.instanceOf(opt, Number.class) ? XReadableType.Number : ZeusTransformUtils.instanceOf(opt, String.class) ? XReadableType.String : XReadableType.Null;
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public XKeyIterator a() {
        Iterator<String> keys = this.a.keys();
        l.b(keys, "origin.keys()");
        return (XKeyIterator) ZeusTransformUtils.preCheckCast(new DefaultXKeyIteratorImpl(keys), XKeyIterator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public Map<String, Object> b() {
        return DefaultXReadableMapUtils.a.a(this.a);
    }
}

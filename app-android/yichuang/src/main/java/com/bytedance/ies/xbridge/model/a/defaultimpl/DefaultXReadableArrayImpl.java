package com.bytedance.ies.xbridge.model.a.defaultimpl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DefaultXReadableMapImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\u0010\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/ies/xbridge/model/collections/defaultimpl/DefaultXReadableArrayImpl;", "Lcom/bytedance/ies/xbridge/XReadableArray;", "origin", "Lorg/json/JSONArray;", "(Lorg/json/JSONArray;)V", "get", "Lcom/bytedance/ies/xbridge/XDynamic;", "index", "", "getArray", "getBoolean", "", "getDouble", "", "getInt", "getMap", "Lcom/bytedance/ies/xbridge/XReadableMap;", "getString", "", "getType", "Lcom/bytedance/ies/xbridge/XReadableType;", "isNull", "size", "toList", "", "", "x-bridge-core-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.model.a.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DefaultXReadableArrayImpl implements XReadableArray {
    private final JSONArray a;

    public DefaultXReadableArrayImpl(JSONArray jSONArray) {
        l.d(jSONArray, "origin");
        this.a = jSONArray;
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public int a() {
        return this.a.length();
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public boolean a(int i) {
        return this.a.optBoolean(i);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public double b(int i) {
        return this.a.optDouble(i);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public int c(int i) {
        return this.a.optInt(i);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public String d(int i) {
        String optString = this.a.optString(i);
        l.b(optString, "origin.optString(index)");
        return optString;
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public XReadableArray e(int i) {
        JSONArray optJSONArray = this.a.optJSONArray(i);
        if (optJSONArray == null) {
            return null;
        }
        return (XReadableArray) ZeusTransformUtils.preCheckCast(new DefaultXReadableArrayImpl(optJSONArray), XReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public XReadableMap f(int i) {
        JSONObject optJSONObject = this.a.optJSONObject(i);
        if (optJSONObject == null) {
            return null;
        }
        return (XReadableMap) ZeusTransformUtils.preCheckCast(new DefaultXReadableMapImpl(optJSONObject), XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public XReadableType getType(int i) {
        Object opt = this.a.opt(i);
        return ZeusTransformUtils.instanceOf(opt, JSONArray.class) ? XReadableType.Array : ZeusTransformUtils.instanceOf(opt, Boolean.class) ? XReadableType.Boolean : ZeusTransformUtils.instanceOf(opt, JSONObject.class) ? XReadableType.Map : ZeusTransformUtils.instanceOf(opt, Integer.class) ? XReadableType.Int : ZeusTransformUtils.instanceOf(opt, Number.class) ? XReadableType.Number : ZeusTransformUtils.instanceOf(opt, String.class) ? XReadableType.String : XReadableType.Null;
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public List<Object> b() {
        return DefaultXReadableMapUtils.a.a(this.a);
    }
}

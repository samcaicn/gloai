package com.bytedance.ies.xbridge.model.a.defaultimpl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DefaultXReadableMapImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/ies/xbridge/model/collections/defaultimpl/DefaultDynamicImpl;", "Lcom/bytedance/ies/xbridge/XDynamic;", "origin", "", "(Ljava/lang/Object;)V", "asArray", "Lcom/bytedance/ies/xbridge/XReadableArray;", "asBoolean", "", "asDouble", "", "asInt", "", "asMap", "Lcom/bytedance/ies/xbridge/XReadableMap;", "asString", "", "getType", "Lcom/bytedance/ies/xbridge/XReadableType;", "isNull", "recycle", "", "x-bridge-core-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.model.a.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DefaultDynamicImpl implements XDynamic {
    private final Object a;

    public DefaultDynamicImpl(Object obj) {
        this.a = obj;
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public XReadableType getType() {
        Object obj = this.a;
        return ZeusTransformUtils.instanceOf(obj, JSONArray.class) ? XReadableType.Array : ZeusTransformUtils.instanceOf(obj, Boolean.class) ? XReadableType.Boolean : ZeusTransformUtils.instanceOf(obj, JSONObject.class) ? XReadableType.Map : ZeusTransformUtils.instanceOf(obj, Integer.class) ? XReadableType.Int : ZeusTransformUtils.instanceOf(obj, Number.class) ? XReadableType.Number : ZeusTransformUtils.instanceOf(obj, String.class) ? XReadableType.String : XReadableType.Null;
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public double a() {
        Object obj = this.a;
        if (ZeusTransformUtils.instanceOf(obj, Double.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(this.a, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doubleValue();
        }
        if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(this.a, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        }
        if (ZeusTransformUtils.instanceOf(obj, Float.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(this.a, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
        }
        if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(this.a, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Dynamic is not Double"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public int b() {
        if (ZeusTransformUtils.instanceOf(this.a, Integer.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(this.a, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Dynamic is not Int"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public String c() {
        if (ZeusTransformUtils.instanceOf(this.a, String.class)) {
            return (String) ZeusTransformUtils.preCheckCast(this.a, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Dynamic is not String"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public XReadableMap d() {
        if (ZeusTransformUtils.instanceOf(this.a, JSONObject.class)) {
            return (XReadableMap) ZeusTransformUtils.preCheckCast(new DefaultXReadableMapImpl((JSONObject) ZeusTransformUtils.preCheckCast(this.a, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Dynamic is not JSONObject"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}

package com.bytedance.ies.xbridge.event;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.xbridge.XReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Js2NativeEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/bytedance/ies/xbridge/event/Js2NativeEvent;", "", "eventName", "", Api.COL_PARAM, "Lcom/bytedance/ies/xbridge/XReadableMap;", "(Ljava/lang/String;Lcom/bytedance/ies/xbridge/XReadableMap;)V", "getEventName", "()Ljava/lang/String;", "getParams", "()Lcom/bytedance/ies/xbridge/XReadableMap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "x-bridge-event_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.c.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class Js2NativeEvent {

    /* renamed from: a, reason: from toString */
    private final String eventName;

    /* renamed from: b, reason: from toString */
    private final XReadableMap params;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, Js2NativeEvent.class)) {
            return false;
        }
        Js2NativeEvent js2NativeEvent = (Js2NativeEvent) ZeusTransformUtils.preCheckCast(other, Js2NativeEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.eventName, js2NativeEvent.eventName) && l.a(this.params, js2NativeEvent.params);
    }

    public int hashCode() {
        String str = this.eventName;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        XReadableMap xReadableMap = this.params;
        return hashCode + (xReadableMap != null ? xReadableMap.hashCode() : 0);
    }

    public String toString() {
        return "Js2NativeEvent(eventName=" + this.eventName + ", params=" + this.params + ")";
    }

    public Js2NativeEvent(String str, XReadableMap xReadableMap) {
        XReadableMap xReadableMap2 = (XReadableMap) ZeusTransformUtils.wrapperContextForParams(xReadableMap, XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "eventName");
        this.eventName = str;
        this.params = xReadableMap2;
    }

    /* renamed from: a, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* renamed from: b, reason: from getter */
    public final XReadableMap getParams() {
        return this.params;
    }
}

package com.bytedance.android.live.browser.jsbridge.xbridge;

import com.bytedance.ies.xbridge.k;
import com.bytedance.ies.xbridge.n;
import com.bytedance.ies.xbridge.o;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: XCollections.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/xbridge/DynamicImpl;", "Lcom/bytedance/ies/xbridge/XDynamic;", "origin", "", "(Ljava/lang/Object;)V", "asArray", "Lcom/bytedance/ies/xbridge/XReadableArray;", "asBoolean", "", "asDouble", "", "asInt", "", "asMap", "Lcom/bytedance/ies/xbridge/XReadableMap;", "asString", "", "getType", "Lcom/bytedance/ies/xbridge/XReadableType;", "isNull", "recycle", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.j.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DynamicImpl implements k {

    /* renamed from: a, reason: collision with root package name */
    private final Object f2811a;

    public DynamicImpl(Object obj) {
        this.f2811a = obj;
    }

    public o getType() {
        Object obj = this.f2811a;
        return ZeusTransformUtils.instanceOf(obj, JSONArray.class) ? o.g : ZeusTransformUtils.instanceOf(obj, Boolean.class) ? o.b : ZeusTransformUtils.instanceOf(obj, JSONObject.class) ? o.f : ZeusTransformUtils.instanceOf(obj, Number.class) ? o.c : ZeusTransformUtils.instanceOf(obj, String.class) ? o.e : o.a;
    }

    public double a() {
        Object obj = this.f2811a;
        if (ZeusTransformUtils.instanceOf(obj, Double.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(this.f2811a, Number.class, "com.byted.broadcast.lite")).doubleValue();
        }
        if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(this.f2811a, Number.class, "com.byted.broadcast.lite")).intValue();
        }
        if (ZeusTransformUtils.instanceOf(obj, Float.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(this.f2811a, Number.class, "com.byted.broadcast.lite")).floatValue();
        }
        if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(this.f2811a, Number.class, "com.byted.broadcast.lite")).longValue();
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Dynamic is not Double"), Throwable.class, "com.byted.broadcast.lite"));
    }

    public int b() {
        if (ZeusTransformUtils.instanceOf(this.f2811a, Integer.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(this.f2811a, Number.class, "com.byted.broadcast.lite")).intValue();
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Dynamic is not Int"), Throwable.class, "com.byted.broadcast.lite"));
    }

    public String c() {
        if (ZeusTransformUtils.instanceOf(this.f2811a, String.class)) {
            return (String) ZeusTransformUtils.preCheckCast(this.f2811a, String.class, "com.byted.broadcast.lite");
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Dynamic is not String"), Throwable.class, "com.byted.broadcast.lite"));
    }

    public n d() {
        if (ZeusTransformUtils.instanceOf(this.f2811a, JSONObject.class)) {
            return (n) ZeusTransformUtils.preCheckCast(new ReadableMapImpl((JSONObject) ZeusTransformUtils.preCheckCast(this.f2811a, JSONObject.class, "com.byted.broadcast.lite")), n.class, "com.byted.broadcast.lite");
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Dynamic is not JSONObject"), Throwable.class, "com.byted.broadcast.lite"));
    }
}

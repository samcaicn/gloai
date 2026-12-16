package com.bytedance.android.live.browser.jsbridge.xbridge;

import com.bytedance.ies.xbridge.k;
import com.bytedance.ies.xbridge.m;
import com.bytedance.ies.xbridge.n;
import com.bytedance.ies.xbridge.o;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: XCollections.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0016\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/xbridge/ReadableMapImpl;", "Lcom/bytedance/ies/xbridge/XReadableMap;", "origin", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "get", "Lcom/bytedance/ies/xbridge/XDynamic;", "name", "", "getArray", "Lcom/bytedance/ies/xbridge/XReadableArray;", "getBoolean", "", "getDouble", "", "getInt", "", "getMap", "getString", "getType", "Lcom/bytedance/ies/xbridge/XReadableType;", "hasKey", "isNull", "keyIterator", "Lcom/bytedance/ies/xbridge/XKeyIterator;", "toMap", "", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.j.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ReadableMapImpl implements n {

    /* renamed from: a, reason: collision with root package name */
    private final JSONObject f2814a;

    public ReadableMapImpl(JSONObject jSONObject) {
        l.d(jSONObject, "origin");
        this.f2814a = jSONObject;
    }

    public boolean a(String str) {
        l.d(str, "name");
        return this.f2814a.has(str);
    }

    public boolean b(String str) {
        l.d(str, "name");
        return this.f2814a.optBoolean(str);
    }

    public double c(String str) {
        l.d(str, "name");
        return this.f2814a.optDouble(str);
    }

    public int d(String str) {
        l.d(str, "name");
        return this.f2814a.optInt(str);
    }

    public String e(String str) {
        l.d(str, "name");
        String optString = this.f2814a.optString(str);
        l.b(optString, "origin.optString(name)");
        return optString;
    }

    public m f(String str) {
        l.d(str, "name");
        JSONArray optJSONArray = this.f2814a.optJSONArray(str);
        if (optJSONArray == null) {
            return null;
        }
        return (m) ZeusTransformUtils.preCheckCast(new ReadableArrayImpl(optJSONArray), m.class, "com.byted.broadcast.lite");
    }

    public n g(String str) {
        l.d(str, "name");
        JSONObject optJSONObject = this.f2814a.optJSONObject(str);
        if (optJSONObject == null) {
            return null;
        }
        return (n) ZeusTransformUtils.preCheckCast(new ReadableMapImpl(optJSONObject), n.class, "com.byted.broadcast.lite");
    }

    public k h(String str) {
        l.d(str, "name");
        return (k) ZeusTransformUtils.preCheckCast(new DynamicImpl(this.f2814a.opt(str)), k.class, "com.byted.broadcast.lite");
    }

    public o getType(String str) {
        l.d(str, "name");
        Object opt = this.f2814a.opt(str);
        return ZeusTransformUtils.instanceOf(opt, JSONArray.class) ? o.g : ZeusTransformUtils.instanceOf(opt, Boolean.class) ? o.b : ZeusTransformUtils.instanceOf(opt, JSONObject.class) ? o.f : ZeusTransformUtils.instanceOf(opt, Integer.class) ? o.d : ZeusTransformUtils.instanceOf(opt, Number.class) ? o.c : ZeusTransformUtils.instanceOf(opt, String.class) ? o.e : o.a;
    }

    public com.bytedance.ies.xbridge.l a() {
        Iterator<String> keys = this.f2814a.keys();
        l.b(keys, "origin.keys()");
        return (com.bytedance.ies.xbridge.l) ZeusTransformUtils.preCheckCast(new KeyIteratorImpl(keys), com.bytedance.ies.xbridge.l.class, "com.byted.broadcast.lite");
    }

    public Map<String, Object> b() {
        return Utils.f2815a.a(this.f2814a);
    }
}

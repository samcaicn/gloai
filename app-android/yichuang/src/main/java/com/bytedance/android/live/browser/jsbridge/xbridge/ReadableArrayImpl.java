package com.bytedance.android.live.browser.jsbridge.xbridge;

import com.bytedance.ies.xbridge.m;
import com.bytedance.ies.xbridge.n;
import com.bytedance.ies.xbridge.o;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: XCollections.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\u0010\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/xbridge/ReadableArrayImpl;", "Lcom/bytedance/ies/xbridge/XReadableArray;", "origin", "Lorg/json/JSONArray;", "(Lorg/json/JSONArray;)V", "get", "Lcom/bytedance/ies/xbridge/XDynamic;", "index", "", "getArray", "getBoolean", "", "getDouble", "", "getInt", "getMap", "Lcom/bytedance/ies/xbridge/XReadableMap;", "getString", "", "getType", "Lcom/bytedance/ies/xbridge/XReadableType;", "isNull", "size", "toList", "", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.j.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ReadableArrayImpl implements m {

    /* renamed from: a, reason: collision with root package name */
    private final JSONArray f2813a;

    public ReadableArrayImpl(JSONArray jSONArray) {
        l.d(jSONArray, "origin");
        this.f2813a = jSONArray;
    }

    public int a() {
        return this.f2813a.length();
    }

    public boolean a(int i) {
        return this.f2813a.optBoolean(i);
    }

    public double b(int i) {
        return this.f2813a.optDouble(i);
    }

    public int c(int i) {
        return this.f2813a.optInt(i);
    }

    public String d(int i) {
        String optString = this.f2813a.optString(i);
        l.b(optString, "origin.optString(index)");
        return optString;
    }

    public m e(int i) {
        JSONArray optJSONArray = this.f2813a.optJSONArray(i);
        if (optJSONArray == null) {
            return null;
        }
        return (m) ZeusTransformUtils.preCheckCast(new ReadableArrayImpl(optJSONArray), m.class, "com.byted.broadcast.lite");
    }

    public n f(int i) {
        JSONObject optJSONObject = this.f2813a.optJSONObject(i);
        if (optJSONObject == null) {
            return null;
        }
        return (n) ZeusTransformUtils.preCheckCast(new ReadableMapImpl(optJSONObject), n.class, "com.byted.broadcast.lite");
    }

    public o getType(int i) {
        Object opt = this.f2813a.opt(i);
        return ZeusTransformUtils.instanceOf(opt, JSONArray.class) ? o.g : ZeusTransformUtils.instanceOf(opt, Boolean.class) ? o.b : ZeusTransformUtils.instanceOf(opt, JSONObject.class) ? o.f : ZeusTransformUtils.instanceOf(opt, Number.class) ? o.c : ZeusTransformUtils.instanceOf(opt, String.class) ? o.e : o.a;
    }

    public List<Object> b() {
        return Utils.f2815a.a(this.f2813a);
    }
}

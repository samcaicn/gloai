package com.bytedance.ies.xbridge.utils;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xbridge.XKeyIterator;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: XReadableJSONUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\u0005\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/ies/xbridge/utils/XReadableJSONUtils;", "", "()V", "jsonArrayToArray", "", "value", "Lorg/json/JSONArray;", "jsonObjectToMap", "", "", "Lorg/json/JSONObject;", "xReadableArrayToJSONArray", "Lcom/bytedance/ies/xbridge/XReadableArray;", "xReadableMapToJSONObject", "Lcom/bytedance/ies/xbridge/XReadableMap;", "x-bridge-core-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.f.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class XReadableJSONUtils {
    public static final XReadableJSONUtils a = new XReadableJSONUtils();

    private XReadableJSONUtils() {
    }

    public final JSONArray a(XReadableArray xReadableArray) {
        XReadableArray xReadableArray2 = (XReadableArray) ZeusTransformUtils.wrapperContextForParams(xReadableArray, XReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(xReadableArray2, "value");
        JSONArray jSONArray = new JSONArray();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(xReadableArray2.b(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            int i2 = i + 1;
            if (i < 0) {
                s.b();
            }
            switch (c.a[xReadableArray2.getType(i).ordinal()]) {
                case 1:
                    XReadableArray e = xReadableArray2.e(i);
                    if (e == null) {
                        break;
                    } else {
                        jSONArray.put(a.a(e));
                        break;
                    }
                case 2:
                    XReadableMap f = xReadableArray2.f(i);
                    if (f == null) {
                        break;
                    } else {
                        jSONArray.put(a.a(f));
                        break;
                    }
                case 3:
                    jSONArray.put(xReadableArray2.d(i));
                    break;
                case 4:
                    jSONArray.put(xReadableArray2.b(i));
                    break;
                case 5:
                    jSONArray.put(xReadableArray2.c(i));
                    break;
                case 6:
                    jSONArray.put(xReadableArray2.a(i));
                    break;
            }
            i = i2;
        }
        return jSONArray;
    }

    public final JSONObject a(XReadableMap xReadableMap) {
        XReadableMap xReadableMap2 = (XReadableMap) ZeusTransformUtils.wrapperContextForParams(xReadableMap, XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(xReadableMap2, "value");
        JSONObject jSONObject = new JSONObject();
        XKeyIterator a2 = xReadableMap2.a();
        while (a2.a()) {
            String b = a2.b();
            switch (c.b[xReadableMap2.getType(b).ordinal()]) {
                case 1:
                    XReadableArray f = xReadableMap2.f(b);
                    if (f == null) {
                        break;
                    } else {
                        jSONObject.put(b, a.a(f));
                        break;
                    }
                case 2:
                    XReadableMap g = xReadableMap2.g(b);
                    if (g == null) {
                        break;
                    } else {
                        jSONObject.put(b, a.a(g));
                        break;
                    }
                case 3:
                    jSONObject.put(b, xReadableMap2.e(b));
                    break;
                case 4:
                    jSONObject.put(b, xReadableMap2.b(b));
                    break;
                case 5:
                    jSONObject.put(b, xReadableMap2.d(b));
                    break;
                case 6:
                    jSONObject.put(b, xReadableMap2.c(b));
                    break;
            }
        }
        return jSONObject;
    }
}

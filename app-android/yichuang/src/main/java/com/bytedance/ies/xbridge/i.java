package com.bytedance.ies.xbridge;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: XCollections.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0000\u001a \u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u001a\u001c\u0010\u0006\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0007\u001a\u001c\u0010\b\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\t\u001a\u001c\u0010\n\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u000b\u001a \u0010\f\u001a\u0004\u0018\u00010\u0002*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u001a\u001c\u0010\r\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u001a\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u0001\u001a\u0016\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u0012*\u00020\u0002¨\u0006\u0013"}, d2 = {"optArray", "Lcom/bytedance/ies/xbridge/XReadableArray;", "Lcom/bytedance/ies/xbridge/XReadableMap;", "name", "", "defaultValue", "optBoolean", "", "optDouble", "", "optInt", "", "optMap", "optString", "toObjectList", "", "", "toObjectMap", "", "x-bridge-core-api_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class i {
    public static /* synthetic */ String a(XReadableMap xReadableMap, String str, String str2, int i, Object obj) {
        XReadableMap xReadableMap2 = (XReadableMap) ZeusTransformUtils.wrapperContextForParams(xReadableMap, XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 2) != 0) {
            str2 = "";
        }
        return a(xReadableMap2, str, str2);
    }

    public static final String a(XReadableMap xReadableMap, String str, String str2) {
        XReadableMap xReadableMap2 = (XReadableMap) ZeusTransformUtils.wrapperContextForParams(xReadableMap, XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(xReadableMap2, "$this$optString");
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(str2, "defaultValue");
        if (!xReadableMap2.a(str)) {
            return str2;
        }
        XDynamic h = xReadableMap2.h(str);
        return h.getType() == XReadableType.String ? h.c() : str2;
    }

    public static /* synthetic */ XReadableMap a(XReadableMap xReadableMap, String str, XReadableMap xReadableMap2, int i, Object obj) {
        XReadableMap xReadableMap3 = (XReadableMap) ZeusTransformUtils.wrapperContextForParams(xReadableMap, XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        XReadableMap xReadableMap4 = (XReadableMap) ZeusTransformUtils.wrapperContextForParams(xReadableMap2, XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 2) != 0) {
            xReadableMap4 = (XReadableMap) ZeusTransformUtils.preCheckCast((Object) null, XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return a(xReadableMap3, str, xReadableMap4);
    }

    public static final XReadableMap a(XReadableMap xReadableMap, String str, XReadableMap xReadableMap2) {
        XReadableMap xReadableMap3 = (XReadableMap) ZeusTransformUtils.wrapperContextForParams(xReadableMap, XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        XReadableMap xReadableMap4 = (XReadableMap) ZeusTransformUtils.wrapperContextForParams(xReadableMap2, XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(xReadableMap3, "$this$optMap");
        kotlin.jvm.internal.l.d(str, "name");
        if (!xReadableMap3.a(str)) {
            return xReadableMap4;
        }
        XDynamic h = xReadableMap3.h(str);
        return h.getType() == XReadableType.Map ? h.d() : xReadableMap4;
    }

    public static final List<Object> a(XReadableArray xReadableArray) {
        XReadableArray xReadableArray2 = (XReadableArray) ZeusTransformUtils.wrapperContextForParams(xReadableArray, XReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(xReadableArray2, "$this$toObjectList");
        List<Object> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int a = xReadableArray2.a();
        for (int i = 0; i < a; i++) {
            switch (j.a[xReadableArray2.getType(i).ordinal()]) {
                case 1:
                    list.add(xReadableArray2.d(i));
                    break;
                case 2:
                    list.add(Double.valueOf(xReadableArray2.b(i)));
                    break;
                case 3:
                    list.add(Boolean.valueOf(xReadableArray2.a(i)));
                    break;
                case 4:
                    list.add(Integer.valueOf(xReadableArray2.c(i)));
                    break;
                case 5:
                    XReadableMap f = xReadableArray2.f(i);
                    if (f != null) {
                        list.add(a(f));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    XReadableArray e = xReadableArray2.e(i);
                    if (e != null) {
                        list.add(a(e));
                        break;
                    } else {
                        break;
                    }
            }
        }
        return list;
    }

    public static final Map<String, Object> a(XReadableMap xReadableMap) {
        XReadableMap xReadableMap2 = (XReadableMap) ZeusTransformUtils.wrapperContextForParams(xReadableMap, XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(xReadableMap2, "$this$toObjectMap");
        Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        XKeyIterator a = xReadableMap2.a();
        while (a.a()) {
            String b = a.b();
            switch (j.b[xReadableMap2.getType(b).ordinal()]) {
                case 1:
                    map.put(b, xReadableMap2.e(b));
                    break;
                case 2:
                    map.put(b, Double.valueOf(xReadableMap2.c(b)));
                    break;
                case 3:
                    map.put(b, Boolean.valueOf(xReadableMap2.b(b)));
                    break;
                case 4:
                    map.put(b, Integer.valueOf(xReadableMap2.d(b)));
                    break;
                case 5:
                    XReadableMap g = xReadableMap2.g(b);
                    if (g == null) {
                        break;
                    } else {
                        map.put(b, a(g));
                        break;
                    }
                case 6:
                    XReadableArray f = xReadableMap2.f(b);
                    if (f == null) {
                        break;
                    } else {
                        map.put(b, a(f));
                        break;
                    }
            }
        }
        return map;
    }
}

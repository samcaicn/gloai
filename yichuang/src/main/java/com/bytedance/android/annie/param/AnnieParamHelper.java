package com.bytedance.android.annie.param;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: AnnieParamHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eJ*\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010J \u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001J,\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001cJ8\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00172\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010 R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006!"}, d2 = {"Lcom/bytedance/android/annie/param/AnnieParamHelper;", "", "()V", "COLOR_BLACK", "", "getCOLOR_BLACK", "()Ljava/lang/String;", "COLOR_WHITE", "getCOLOR_WHITE", "TAG", "getTAG", "assign", "", "block", "Lkotlin/Function0;", "compatibleColorParam", "", "uri", "Landroid/net/Uri;", "webBgColor", "bundleWebBgColor", "defaultValue", "convertParamsToMap", "", "param", "getSchemaParams", "schemaString", "excludeList", "", "wrapGlobalProps", "propsMap", "params", "Lcom/bytedance/android/annie/param/GlobalPropsParams;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.g.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieParamHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieParamHelper f1456a = new AnnieParamHelper();

    /* renamed from: b, reason: collision with root package name */
    private static final String f1457b = f1457b;

    /* renamed from: b, reason: collision with root package name */
    private static final String f1457b = f1457b;

    /* renamed from: c, reason: collision with root package name */
    private static final String f1458c = f1458c;

    /* renamed from: c, reason: collision with root package name */
    private static final String f1458c = f1458c;
    private static final String d = d;
    private static final String d = d;

    private AnnieParamHelper() {
    }

    public final Map<String, Object> a(Object obj) {
        if (obj == null || !ZeusTransformUtils.instanceOf(obj, GlobalPropsParams.class)) {
            return (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        }
        JsonElement jsonTree = new Gson().toJsonTree(obj);
        if (jsonTree != null) {
            return r.a((JsonObject) ZeusTransformUtils.preCheckCast(jsonTree, JsonObject.class, "com.byted.broadcast.lite"));
        }
        throw new u("null cannot be cast to non-null type com.google.gson.JsonObject");
    }

    public final Map<String, Object> a(Map<String, ? extends Object> map, GlobalPropsParams globalPropsParams) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if ((globalPropsParams != null ? globalPropsParams.a() : null) == null) {
            if ((globalPropsParams != null ? globalPropsParams.b() : null) == null) {
                return map2;
            }
        }
        Map<String, Object> map3 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        if (map2 != null) {
            map3.putAll(map2);
        }
        Map<String, Object> a2 = globalPropsParams.a();
        if (a2 != null) {
            map3.put("prefetch_data", a2);
        }
        Map<String, Object> b2 = globalPropsParams.b();
        if (b2 != null) {
            map3.put("storage_data", b2);
        }
        return map3;
    }
}

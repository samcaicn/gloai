package com.bytedance.android.annie.service.network;

import android.util.Log;
import com.bytedance.android.annie.depend.IHostNetworkDepend;
import com.bytedance.android.annie.util.ThreadUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.o;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: APIRequestUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014J6\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014J\u001c\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J(\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00152\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015J<\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u0013\u001a\u00020\u0014JL\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\"\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040 j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`!2\u0006\u0010\u001b\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u0013\u001a\u00020\u0014J,\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040 j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`!2\b\u0010$\u001a\u0004\u0018\u00010\u0010J8\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040 j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`!2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015J<\u0010%\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u0013\u001a\u00020\u0014J,\u0010&\u001a\u00020\u00042\"\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040 j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`!H\u0002J\u001a\u0010(\u001a\u00020\u00182\b\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J;\u0010+\u001a\u00020\u00142\b\u0010,\u001a\u0004\u0018\u00010\u00072\b\u0010-\u001a\u0004\u0018\u00010\u00042\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001cH\u0002¢\u0006\u0002\u00101JU\u00102\u001a\u00020\u00182\b\u00103\u001a\u0004\u0018\u00010\u00042\"\u00104\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040 j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`!2\b\u00105\u001a\u0004\u0018\u00010\u00072\u0006\u00100\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001cH\u0002¢\u0006\u0002\u00106J\u0084\u0001\u00107\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\"\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040 j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`!2\"\u00108\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002090 j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u000209`!2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u0013\u001a\u00020\u0014JL\u00107\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020<2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u0013\u001a\u00020\u0014JL\u00107\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020<2\u0006\u0010\u001b\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u0013\u001a\u00020\u0014JL\u00107\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020=2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u0013\u001a\u00020\u0014JL\u0010>\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020=2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u0013\u001a\u00020\u0014J\u0010\u0010?\u001a\u00020\u00042\b\u0010@\u001a\u0004\u0018\u00010\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u000b*\u0004\u0018\u00010\u00040\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/bytedance/android/annie/service/network/XBridgeAPIRequestUtils;", "", "()V", "CONTENT_TYPE", "", "CONTENT_TYPE_JSON", "ERROR_CODE_408", "", "REQUEST_ID_KEY", "REQUEST_TAG_FROM", "TAG", "kotlin.jvm.PlatformType", "X_TT_LOG_ID", "addParametersToUrl", "url", "params", "Lcom/bytedance/ies/xbridge/XReadableMap;", "type", "Lcom/bytedance/ies/xbridge/XBridgePlatformType;", "addCommonParams", "", "", "convertParamValueToString", "delete", "", "targetUrl", "headers", "callback", "Lcom/bytedance/android/annie/service/network/IResponseCallback;", "hostNetworkDepend", "Lcom/bytedance/android/annie/depend/IHostNetworkDepend;", "downloadFile", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Lcom/bytedance/android/annie/service/network/IStreamResponseCallback;", "filterHeaderEmptyValue", "header", "get", "getRequestLogId", "responseHeader", "handleConnection", "connection", "Lcom/bytedance/android/annie/service/network/AbsStringConnection;", "handleError", "errorCode", "errorMsg", "throwable", "", "clientCode", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Throwable;ILcom/bytedance/android/annie/service/network/IResponseCallback;)Z", "handleSuccess", "body", "respHeader", "respCode", "(Ljava/lang/String;Ljava/util/LinkedHashMap;Ljava/lang/Integer;ILcom/bytedance/android/annie/service/network/IResponseCallback;)V", "post", "postFilePart", "Ljava/io/File;", "contentType", "postData", "", "Lorg/json/JSONObject;", "put", "toStringOrJson", "data", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.network.q, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class XBridgeAPIRequestUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final XBridgeAPIRequestUtils f1851a = new XBridgeAPIRequestUtils();

    /* renamed from: b, reason: collision with root package name */
    private static String f1852b = XBridgeAPIRequestUtils.class.getSimpleName();

    private XBridgeAPIRequestUtils() {
    }

    public final String a(Object obj) {
        if (obj == null) {
            return "";
        }
        if (ZeusTransformUtils.instanceOf(obj, Map.class)) {
            String jSONObject = new JSONObject((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite")).toString();
            kotlin.jvm.internal.l.b(jSONObject, "JSONObject(data).toString()");
            return jSONObject;
        }
        if (!ZeusTransformUtils.instanceOf(obj, List.class)) {
            return obj.toString();
        }
        String jSONArray = new JSONArray((Collection) ZeusTransformUtils.preCheckCast(obj, Collection.class, "com.byted.broadcast.lite")).toString();
        kotlin.jvm.internal.l.b(jSONArray, "JSONArray(data).toString()");
        return jSONArray;
    }

    public final LinkedHashMap<String, String> a(Map<String, ? extends Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        if (map2 != null) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                String a2 = f1851a.a(entry.getValue());
                if (((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                    ((Map) ZeusTransformUtils.preCheckCast(linkedHashMap, Map.class, "com.byted.broadcast.lite")).put(entry.getKey(), a2);
                }
            }
        }
        return linkedHashMap;
    }

    public final String a(String str, Map<String, ? extends Object> map, com.bytedance.ies.xbridge.e eVar, boolean z) {
        String str2;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "url");
        kotlin.jvm.internal.l.d(eVar, "type");
        HttpUrlBuilder httpUrlBuilder = new HttpUrlBuilder(str);
        if (map2 != null) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                httpUrlBuilder.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), f1851a.a(entry.getValue()));
            }
        }
        if (z) {
            if (eVar == com.bytedance.ies.xbridge.e.b) {
                str2 = "h5";
            } else {
                str2 = eVar == com.bytedance.ies.xbridge.e.c ? "lynx" : "";
            }
            httpUrlBuilder.a("request_tag_from", str2);
        }
        Log.d(f1852b, "build url is " + httpUrlBuilder.a());
        return httpUrlBuilder.a();
    }

    public final void delete(String str, Map<String, String> map, IResponseCallback iResponseCallback, IHostNetworkDepend iHostNetworkDepend, boolean z) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        IResponseCallback iResponseCallback2 = (IResponseCallback) ZeusTransformUtils.wrapperContextForParams(iResponseCallback, IResponseCallback.class, "com.byted.broadcast.lite");
        IHostNetworkDepend iHostNetworkDepend2 = (IHostNetworkDepend) ZeusTransformUtils.wrapperContextForParams(iHostNetworkDepend, IHostNetworkDepend.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "targetUrl");
        kotlin.jvm.internal.l.d(map2, "headers");
        kotlin.jvm.internal.l.d(iResponseCallback2, "callback");
        kotlin.jvm.internal.l.d(iHostNetworkDepend2, "hostNetworkDepend");
        a(new HttpRequest(str).a((LinkedHashMap<String, String>) ZeusTransformUtils.preCheckCast(map2, LinkedHashMap.class, "com.byted.broadcast.lite")).a(z).a(iHostNetworkDepend2), iResponseCallback2);
    }

    public final void a(String str, LinkedHashMap<String, String> linkedHashMap, IStreamResponseCallback iStreamResponseCallback, IHostNetworkDepend iHostNetworkDepend, boolean z) {
        IStreamResponseCallback iStreamResponseCallback2 = (IStreamResponseCallback) ZeusTransformUtils.wrapperContextForParams(iStreamResponseCallback, IStreamResponseCallback.class, "com.byted.broadcast.lite");
        IHostNetworkDepend iHostNetworkDepend2 = (IHostNetworkDepend) ZeusTransformUtils.wrapperContextForParams(iHostNetworkDepend, IHostNetworkDepend.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "targetUrl");
        kotlin.jvm.internal.l.d(linkedHashMap, "headers");
        kotlin.jvm.internal.l.d(iStreamResponseCallback2, "callback");
        kotlin.jvm.internal.l.d(iHostNetworkDepend2, "hostNetworkDepend");
        iStreamResponseCallback2.a(new HttpRequest(str).a(linkedHashMap).a(z).b(iHostNetworkDepend2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(LinkedHashMap<String, String> linkedHashMap) {
        String str;
        return (!linkedHashMap.containsKey("x-tt-logid") || (str = (String) ZeusTransformUtils.preCheckCast(linkedHashMap.get("x-tt-logid"), String.class, "com.byted.broadcast.lite")) == null) ? "" : str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
    
        if ((((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, java.lang.CharSequence.class, "com.byted.broadcast.lite")).length() > 0) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(com.bytedance.android.annie.service.network.AbsStringConnection r10, com.bytedance.android.annie.service.network.IResponseCallback r11) {
        /*
            r9 = this;
            java.lang.Class<com.bytedance.android.annie.service.network.k> r0 = com.bytedance.android.annie.service.network.IResponseCallback.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r11, r0, r1)
            com.bytedance.android.annie.service.network.k r11 = (com.bytedance.android.annie.service.network.IResponseCallback) r11
            if (r10 != 0) goto L23
            java.lang.String r10 = com.bytedance.android.annie.service.network.XBridgeAPIRequestUtils.f1852b
            java.lang.String r0 = "connection is null"
            android.util.Log.d(r10, r0)
            r10 = -408(0xfffffffffffffe68, float:NaN)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)
            r5 = 0
            r6 = 0
            java.lang.String r4 = "connection failed"
            r2 = r9
            r7 = r11
            r2.a(r3, r4, r5, r6, r7)
            return
        L23:
            java.lang.String r0 = r10.a()
            r2 = 0
            r8 = 0
            if (r0 == 0) goto L3f
            java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L3b
            r1 = 1
            goto L3c
        L3b:
            r1 = 0
        L3c:
            if (r1 == 0) goto L3f
            goto L40
        L3f:
            r0 = r2
        L40:
            java.lang.Integer r1 = r10.f()
            if (r0 != 0) goto L82
            java.lang.String r2 = com.bytedance.android.annie.service.network.XBridgeAPIRequestUtils.f1852b
            java.lang.String r3 = "response body is null"
            android.util.Log.d(r2, r3)
            java.lang.Integer r3 = r10.c()
            java.lang.String r4 = r10.d()
            java.lang.Throwable r5 = r10.e()
            if (r1 == 0) goto L61
            int r2 = r1.intValue()
            r6 = r2
            goto L62
        L61:
            r6 = 0
        L62:
            r2 = r9
            r7 = r11
            boolean r2 = r2.a(r3, r4, r5, r6, r7)
            if (r2 != 0) goto L81
            java.util.LinkedHashMap r4 = r10.b()
            java.lang.Integer r5 = r10.c()
            if (r1 == 0) goto L7a
            int r10 = r1.intValue()
            r6 = r10
            goto L7b
        L7a:
            r6 = 0
        L7b:
            r2 = r9
            r3 = r0
            r7 = r11
            r2.a(r3, r4, r5, r6, r7)
        L81:
            return
        L82:
            java.lang.Integer r3 = r10.c()
            java.lang.String r4 = r10.d()
            java.lang.Throwable r5 = r10.e()
            if (r1 == 0) goto L96
            int r2 = r1.intValue()
            r6 = r2
            goto L97
        L96:
            r6 = 0
        L97:
            r2 = r9
            r7 = r11
            boolean r2 = r2.a(r3, r4, r5, r6, r7)
            if (r2 != 0) goto Lbd
            java.lang.String r2 = com.bytedance.android.annie.service.network.XBridgeAPIRequestUtils.f1852b
            java.lang.String r3 = "handle response body"
            android.util.Log.d(r2, r3)
            java.util.LinkedHashMap r4 = r10.b()
            java.lang.Integer r5 = r10.c()
            if (r1 == 0) goto Lb6
            int r10 = r1.intValue()
            r6 = r10
            goto Lb7
        Lb6:
            r6 = 0
        Lb7:
            r2 = r9
            r3 = r0
            r7 = r11
            r2.a(r3, r4, r5, r6, r7)
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.service.network.XBridgeAPIRequestUtils.a(com.bytedance.android.annie.service.network.b, com.bytedance.android.annie.service.network.k):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean a(java.lang.Integer r9, java.lang.String r10, java.lang.Throwable r11, int r12, com.bytedance.android.annie.service.network.IResponseCallback r13) {
        /*
            r8 = this;
            java.lang.Class<com.bytedance.android.annie.service.network.k> r0 = com.bytedance.android.annie.service.network.IResponseCallback.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r13 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r13, r0, r1)
            r3 = r13
            com.bytedance.android.annie.service.network.k r3 = (com.bytedance.android.annie.service.network.IResponseCallback) r3
            r13 = 0
            if (r11 != 0) goto L1e
            java.lang.Class<java.lang.CharSequence> r0 = java.lang.CharSequence.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r0, r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1d
            goto L1e
        L1d:
            return r13
        L1e:
            r0 = 1
            r2 = 0
            if (r10 == 0) goto L39
            java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r4, r1)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            int r4 = r4.length()
            if (r4 <= 0) goto L31
            r13 = 1
        L31:
            if (r13 == 0) goto L34
            goto L35
        L34:
            r10 = r2
        L35:
            if (r10 == 0) goto L39
            r2 = r10
            goto L3f
        L39:
            if (r11 == 0) goto L3f
            java.lang.String r2 = r11.getMessage()
        L3f:
            if (r2 == 0) goto L43
            r6 = r2
            goto L46
        L43:
            java.lang.String r10 = ""
            r6 = r10
        L46:
            android.os.Handler r10 = com.bytedance.android.annie.util.ThreadUtils.a()
            com.bytedance.android.annie.service.network.q$a r13 = new com.bytedance.android.annie.service.network.q$a
            r2 = r13
            r4 = r9
            r5 = r11
            r7 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            java.lang.Class<java.lang.Runnable> r9 = java.lang.Runnable.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r13, r9, r1)
            java.lang.Runnable r9 = (java.lang.Runnable) r9
            r10.post(r9)
            java.lang.String r9 = com.bytedance.android.annie.service.network.XBridgeAPIRequestUtils.f1852b
            java.lang.String r10 = "handle error finish"
            android.util.Log.d(r9, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.service.network.XBridgeAPIRequestUtils.a(java.lang.Integer, java.lang.String, java.lang.Throwable, int, com.bytedance.android.annie.service.network.k):boolean");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: APIRequestUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.network.q$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IResponseCallback f1853a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f1854b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Throwable f1855c;
        final /* synthetic */ String d;
        final /* synthetic */ int e;

        a(IResponseCallback iResponseCallback, Integer num, Throwable th, String str, int i) {
            this.f1853a = (IResponseCallback) ZeusTransformUtils.wrapperContextForParams(iResponseCallback, IResponseCallback.class, "com.byted.broadcast.lite");
            this.f1854b = num;
            this.f1855c = th;
            this.d = str;
            this.e = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                o.a aVar = kotlin.o.a;
                IResponseCallback iResponseCallback = this.f1853a;
                Integer num = this.f1854b;
                Throwable th = this.f1855c;
                if (th == null) {
                    th = new Throwable(this.d);
                }
                iResponseCallback.a(num, th, this.e);
                kotlin.o.f(ab.a);
            } catch (Throwable th2) {
                o.a aVar2 = kotlin.o.a;
                kotlin.o.f(kotlin.p.a(th2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: APIRequestUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.network.q$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f1856a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ LinkedHashMap f1857b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ IResponseCallback f1858c;
        final /* synthetic */ Integer d;
        final /* synthetic */ int e;

        b(String str, LinkedHashMap linkedHashMap, IResponseCallback iResponseCallback, Integer num, int i) {
            IResponseCallback iResponseCallback2 = (IResponseCallback) ZeusTransformUtils.wrapperContextForParams(iResponseCallback, IResponseCallback.class, "com.byted.broadcast.lite");
            this.f1856a = str;
            this.f1857b = linkedHashMap;
            this.f1858c = iResponseCallback2;
            this.d = num;
            this.e = i;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0077, code lost:
        
            if ((((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, java.lang.CharSequence.class, "com.byted.broadcast.lite")).length() > 0) != true) goto L15;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                r11 = this;
                java.lang.String r0 = "com.byted.broadcast.lite"
                kotlin.o$a r1 = kotlin.o.a     // Catch: java.lang.Throwable -> Lad
                java.lang.Class<java.lang.String> r1 = java.lang.String.class
                r2 = 0
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r1, r0)     // Catch: java.lang.Throwable -> Lad
                java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Lad
                java.lang.Class<java.lang.Throwable> r3 = java.lang.Throwable.class
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r0)     // Catch: java.lang.Throwable -> Lad
                java.lang.Throwable r3 = (java.lang.Throwable) r3     // Catch: java.lang.Throwable -> Lad
                java.lang.Class<java.lang.String> r4 = java.lang.String.class
                java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r0)     // Catch: java.lang.Throwable -> Lad
                java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> Lad
                org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L26
                java.lang.String r5 = r11.f1856a     // Catch: java.lang.Throwable -> L26
                r4.<init>(r5)     // Catch: java.lang.Throwable -> L26
            L24:
                r5 = r4
                goto L63
            L26:
                r1 = move-exception
                r3 = r1
                org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lad
                r1.<init>()     // Catch: java.lang.Throwable -> Lad
                java.lang.String r2 = "_Header_RequestID"
                com.bytedance.android.annie.service.network.q r4 = com.bytedance.android.annie.service.network.XBridgeAPIRequestUtils.f1851a     // Catch: java.lang.Throwable -> Lad
                java.util.LinkedHashMap r5 = r11.f1857b     // Catch: java.lang.Throwable -> Lad
                java.lang.String r4 = com.bytedance.android.annie.service.network.XBridgeAPIRequestUtils.a(r4, r5)     // Catch: java.lang.Throwable -> Lad
                org.json.JSONObject r4 = r1.put(r2, r4)     // Catch: java.lang.Throwable -> Lad
                java.lang.String r1 = "JSONObject().put(REQUEST…RequestLogId(respHeader))"
                kotlin.jvm.internal.l.b(r4, r1)     // Catch: java.lang.Throwable -> Lad
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lad
                r1.<init>()     // Catch: java.lang.Throwable -> Lad
                java.lang.Class r2 = r3.getClass()     // Catch: java.lang.Throwable -> Lad
                java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> Lad
                r1.append(r2)     // Catch: java.lang.Throwable -> Lad
                java.lang.String r2 = ":"
                r1.append(r2)     // Catch: java.lang.Throwable -> Lad
                java.lang.String r2 = r3.getMessage()     // Catch: java.lang.Throwable -> Lad
                r1.append(r2)     // Catch: java.lang.Throwable -> Lad
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lad
                java.lang.String r2 = r11.f1856a     // Catch: java.lang.Throwable -> Lad
                goto L24
            L63:
                if (r1 == 0) goto L79
                java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r4, r0)     // Catch: java.lang.Throwable -> Lad
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Throwable -> Lad
                int r0 = r0.length()     // Catch: java.lang.Throwable -> Lad
                r4 = 1
                if (r0 <= 0) goto L76
                r0 = 1
                goto L77
            L76:
                r0 = 0
            L77:
                if (r0 == r4) goto L8c
            L79:
                if (r3 != 0) goto L8c
                if (r2 == 0) goto L7e
                goto L8c
            L7e:
                com.bytedance.android.annie.service.network.k r0 = r11.f1858c     // Catch: java.lang.Throwable -> Lad
                java.util.LinkedHashMap r1 = r11.f1857b     // Catch: java.lang.Throwable -> Lad
                java.lang.Integer r2 = r11.d     // Catch: java.lang.Throwable -> Lad
                int r3 = r11.e     // Catch: java.lang.Throwable -> Lad
                r0.a(r5, r1, r2, r3)     // Catch: java.lang.Throwable -> Lad
                kotlin.ab r0 = kotlin.ab.a     // Catch: java.lang.Throwable -> Lad
                goto La8
            L8c:
                com.bytedance.android.annie.service.network.k r4 = r11.f1858c     // Catch: java.lang.Throwable -> Lad
                java.util.LinkedHashMap r6 = r11.f1857b     // Catch: java.lang.Throwable -> Lad
                if (r2 == 0) goto L93
                goto L95
            L93:
                java.lang.String r2 = ""
            L95:
                r7 = r2
                if (r3 == 0) goto L9a
            L98:
                r8 = r3
                goto La0
            L9a:
                java.lang.Throwable r3 = new java.lang.Throwable     // Catch: java.lang.Throwable -> Lad
                r3.<init>(r1)     // Catch: java.lang.Throwable -> Lad
                goto L98
            La0:
                java.lang.Integer r9 = r11.d     // Catch: java.lang.Throwable -> Lad
                int r10 = r11.e     // Catch: java.lang.Throwable -> Lad
                kotlin.ab r0 = r4.a(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Lad
            La8:
                java.lang.Object r0 = kotlin.o.f(r0)     // Catch: java.lang.Throwable -> Lad
                goto Lb8
            Lad:
                r0 = move-exception
                kotlin.o$a r1 = kotlin.o.a
                java.lang.Object r0 = kotlin.p.a(r0)
                java.lang.Object r0 = kotlin.o.f(r0)
            Lb8:
                java.lang.Throwable r5 = kotlin.o.c(r0)
                if (r5 != 0) goto Lbf
                goto Ld1
            Lbf:
                com.bytedance.android.annie.service.network.k r1 = r11.f1858c
                org.json.JSONObject r2 = new org.json.JSONObject
                r2.<init>()
                java.util.LinkedHashMap r3 = r11.f1857b
                java.lang.Integer r6 = r11.d
                int r7 = r11.e
                java.lang.String r4 = ""
                r1.a(r2, r3, r4, r5, r6, r7)
            Ld1:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.service.network.XBridgeAPIRequestUtils.b.run():void");
        }
    }

    private final void a(String str, LinkedHashMap<String, String> linkedHashMap, Integer num, int i, IResponseCallback iResponseCallback) {
        ThreadUtils.a().post((Runnable) ZeusTransformUtils.preCheckCast(new b(str, linkedHashMap, (IResponseCallback) ZeusTransformUtils.wrapperContextForParams(iResponseCallback, IResponseCallback.class, "com.byted.broadcast.lite"), num, i), Runnable.class, "com.byted.broadcast.lite"));
    }
}

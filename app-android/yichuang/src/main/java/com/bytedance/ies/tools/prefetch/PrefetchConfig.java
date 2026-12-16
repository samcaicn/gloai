package com.bytedance.ies.tools.prefetch;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.n;

/* compiled from: PrefetchConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004Bg\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\"\u0010\b\u001a\u001e\u0012\b\u0012\u00060\u0006j\u0002`\n\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0006j\u0002`\f0\u000b\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0016\u0010\u0011\u001a\u0012\u0012\b\u0012\u00060\u0006j\u0002`\u0012\u0012\u0004\u0012\u00020\u00130\t¢\u0006\u0002\u0010\u0014J0\u0010\u001f\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010!\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u0006J0\u0010#\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010!\u0018\u00010 2\u0006\u0010$\u001a\u00020%R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R0\u0010\b\u001a\u001e\u0012\b\u0012\u00060\u0006j\u0002`\n\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0006j\u0002`\f0\u000b\u0018\u00010\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u0011\u001a\u0012\u0012\b\u0012\u00060\u0006j\u0002`\u0012\u0012\u0004\u0012\u00020\u00130\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001b¨\u0006&"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/PrefetchConfig;", "", MetadataParser.ParserState.START_CONFIG, "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "project", "", "version", "occasion", "", "Lcom/bytedance/ies/tools/prefetch/OccasionName;", "", "Lcom/bytedance/ies/tools/prefetch/RuleName;", "normalRules", "Lcom/bytedance/ies/tools/prefetch/NormalRules;", "restfulRules", "Lcom/bytedance/ies/tools/prefetch/RestfulRules;", "prefetchApis", "Lcom/bytedance/ies/tools/prefetch/ApiName;", "Lcom/bytedance/ies/tools/prefetch/RequestConfig;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/bytedance/ies/tools/prefetch/NormalRules;Lcom/bytedance/ies/tools/prefetch/RestfulRules;Ljava/util/Map;)V", "getNormalRules$prefetch_release", "()Lcom/bytedance/ies/tools/prefetch/NormalRules;", "getOccasion$prefetch_release", "()Ljava/util/Map;", "getPrefetchApis$prefetch_release", "getProject", "()Ljava/lang/String;", "getRestfulRules$prefetch_release", "()Lcom/bytedance/ies/tools/prefetch/RestfulRules;", "getVersion", "getRequestConfigByOccasion", "Lkotlin/Pair;", "Ljava/util/SortedMap;", "name", "getRequestConfigByUri", "uriWrapper", "Lcom/bytedance/ies/tools/prefetch/UriWrapper;", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.u, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PrefetchConfig {
    private final String a;
    private final String b;
    private final Map<String, List<String>> c;
    private final NormalRules d;
    private final RestfulRules e;
    private final Map<String, RequestConfig> f;

    private PrefetchConfig(String str, String str2, Map<String, ? extends List<String>> map, NormalRules normalRules, RestfulRules restfulRules, Map<String, RequestConfig> map2) {
        Map<String, List<String>> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, RequestConfig> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = str;
        this.b = str2;
        this.c = map3;
        this.d = normalRules;
        this.e = restfulRules;
        this.f = map4;
    }

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PrefetchConfig(org.json.JSONObject r12) {
        /*
            r11 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.l.d(r12, r0)
            java.lang.String r0 = "project"
            java.lang.String r2 = r12.optString(r0)
            java.lang.String r0 = "config.optString(\"project\")"
            kotlin.jvm.internal.l.b(r2, r0)
            java.lang.String r0 = "version"
            java.lang.String r3 = r12.optString(r0)
            java.lang.String r0 = "config.optString(\"version\")"
            kotlin.jvm.internal.l.b(r3, r0)
            java.lang.String r0 = "occasions"
            org.json.JSONObject r0 = r12.optJSONObject(r0)
            r1 = 0
            if (r0 == 0) goto L2a
            java.util.Map r0 = com.bytedance.ies.tools.prefetch.ak.c(r0)
            r4 = r0
            goto L2b
        L2a:
            r4 = r1
        L2b:
            java.lang.String r0 = "rules"
            org.json.JSONObject r0 = r12.optJSONObject(r0)
            if (r0 == 0) goto L39
            com.bytedance.ies.c.a.r r5 = new com.bytedance.ies.c.a.r
            r5.<init>(r0)
            goto L3a
        L39:
            r5 = r1
        L3a:
            java.lang.String r0 = "restful_rules"
            org.json.JSONObject r0 = r12.optJSONObject(r0)
            if (r0 == 0) goto L47
            com.bytedance.ies.c.a.ae r1 = new com.bytedance.ies.c.a.ae
            r1.<init>(r0)
        L47:
            r6 = r1
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            java.lang.String r7 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r7)
            java.util.Map r0 = (java.util.Map) r0
            java.lang.String r1 = "prefetch_apis"
            org.json.JSONObject r12 = r12.optJSONObject(r1)
            if (r12 == 0) goto L94
            java.util.Iterator r1 = r12.keys()
            if (r1 == 0) goto L94
        L65:
            boolean r8 = r1.hasNext()
            if (r8 == 0) goto L94
            java.lang.Object r8 = r1.next()
            java.lang.Class<java.lang.String> r9 = java.lang.String.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r9, r7)
            java.lang.String r8 = (java.lang.String) r8
            org.json.JSONObject r9 = r12.optJSONObject(r8)
            if (r9 == 0) goto L65
            java.lang.String r10 = "apiName"
            kotlin.jvm.internal.l.b(r8, r10)
            com.bytedance.ies.c.a.ad r10 = new com.bytedance.ies.c.a.ad
            r10.<init>(r9)
            java.lang.Object r8 = r0.put(r8, r10)
            java.lang.Class<com.bytedance.ies.c.a.ad> r9 = com.bytedance.ies.tools.prefetch.RequestConfig.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r9, r7)
            com.bytedance.ies.c.a.ad r8 = (com.bytedance.ies.tools.prefetch.RequestConfig) r8
            goto L65
        L94:
            r1 = r11
            r7 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.tools.prefetch.PrefetchConfig.<init>(org.json.JSONObject):void");
    }

    public final n<List<RequestConfig>, SortedMap<String, String>> a(UriWrapper uriWrapper) {
        RestfulRules restfulRules;
        List list;
        n<List<String>, SortedMap<String, String>> a;
        List list2;
        l.d(uriWrapper, "uriWrapper");
        if (this.f.isEmpty()) {
            return null;
        }
        List list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        NormalRules normalRules = this.d;
        if (normalRules != null && (a = normalRules.a(null, uriWrapper)) != null && (list2 = (List) ZeusTransformUtils.preCheckCast(a.a(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it.hasNext()) {
                RequestConfig requestConfig = (RequestConfig) ZeusTransformUtils.preCheckCast(this.f.get((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), RequestConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (requestConfig != null) {
                    list3.add(requestConfig);
                }
            }
        }
        if (list3.isEmpty() && (restfulRules = this.e) != null) {
            n<List<String>, SortedMap<String, String>> a2 = restfulRules.a((String) null, uriWrapper);
            if (a2 != null && (list = (List) ZeusTransformUtils.preCheckCast(a2.a(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                while (it2.hasNext()) {
                    RequestConfig requestConfig2 = (RequestConfig) ZeusTransformUtils.preCheckCast(this.f.get((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), RequestConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (requestConfig2 != null) {
                        list3.add(requestConfig2);
                    }
                }
            }
            return new n<>(list3, a2 != null ? (SortedMap) ZeusTransformUtils.preCheckCast(a2.b(), SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null);
        }
        return new n<>(list3, (Object) null);
    }
}

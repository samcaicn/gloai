package com.bytedance.ies.tools.prefetch;

import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.e.k;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.u;

/* compiled from: PrefetchConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001f\b\u0002\u0012\u0016\u0010\u0005\u001a\u0012\u0012\b\u0012\u00060\u0007j\u0002`\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0002\u0010\nJ@\u0010\u000b\u001a(\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0007j\u0002`\u000e0\r\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J&\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0002R\u001e\u0010\u0005\u001a\u0012\u0012\b\u0012\u00060\u0007j\u0002`\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/RestfulRules;", "Lcom/bytedance/ies/tools/prefetch/IRules;", "jsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "rules", "", "", "Lcom/bytedance/ies/tools/prefetch/RestfulPath;", "Lcom/bytedance/ies/tools/prefetch/Rule;", "(Ljava/util/Map;)V", "getApiListWithPathParam", "Lkotlin/Pair;", "", "Lcom/bytedance/ies/tools/prefetch/ApiName;", "Ljava/util/SortedMap;", "occasion", "uriWrapper", "Lcom/bytedance/ies/tools/prefetch/UriWrapper;", "matchPath", "real", "rule", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.ae, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RestfulRules {
    private final Map<String, Rule> a;

    private RestfulRules(Map<String, ? extends Rule> map) {
        this.a = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RestfulRules(org.json.JSONObject r8) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r0 = "jsonObject"
            kotlin.jvm.internal.l.d(r8, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            java.util.Map r0 = (java.util.Map) r0
            java.util.Iterator r1 = r8.keys()
            java.lang.String r3 = "jsonObject.keys()"
            kotlin.jvm.internal.l.b(r1, r3)
        L1d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L46
            java.lang.Object r3 = r1.next()
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "it"
            kotlin.jvm.internal.l.b(r3, r4)
            com.bytedance.ies.c.a.af r4 = new com.bytedance.ies.c.a.af
            org.json.JSONObject r5 = r8.getJSONObject(r3)
            java.lang.String r6 = "jsonObject.getJSONObject(it)"
            kotlin.jvm.internal.l.b(r5, r6)
            r4.<init>(r3, r5)
            r0.put(r3, r4)
            goto L1d
        L46:
            r7.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.tools.prefetch.RestfulRules.<init>(org.json.JSONObject):void");
    }

    public n<List<String>, SortedMap<String, String>> a(String str, UriWrapper uriWrapper) {
        l.d(uriWrapper, "uriWrapper");
        Uri a = uriWrapper.a();
        String f = uriWrapper.getF();
        String path = a.getPath();
        if (path == null) {
            return null;
        }
        Iterator<Map.Entry<String, Rule>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            SortedMap<String, String> a2 = a(path, (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (a2 != null) {
                LogUtil.a.b("[scheme:" + f + "] match_result_rule:" + ((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                List<String> a3 = ((Rule) ZeusTransformUtils.preCheckCast(entry.getValue(), Rule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str, uriWrapper);
                if (a3 != null) {
                    return new n<>(a3, a2);
                }
            }
        }
        return null;
    }

    private final SortedMap<String, String> a(String str, String str2) {
        List c = new k("/").c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
        List c2 = new k("/").c((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
        if (c.size() != c2.size()) {
            return null;
        }
        TreeMap<String, String> a = ak.a();
        int size = ((Collection) ZeusTransformUtils.preCheckCast(c, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).size();
        for (int i = 0; i < size; i++) {
            String str3 = (String) ZeusTransformUtils.preCheckCast(c2.get(i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (kotlin.e.n.b(str3, ":", false, 2, (Object) null)) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(a, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (str3 == null) {
                    throw new u("null cannot be cast to non-null type java.lang.String");
                }
                String substring = str3.substring(1);
                l.b(substring, "(this as java.lang.String).substring(startIndex)");
                map.put(substring, c.get(i));
            } else if (!l.a((String) ZeusTransformUtils.preCheckCast(c.get(i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str3)) {
                return null;
            }
        }
        return (SortedMap) ZeusTransformUtils.preCheckCast(a, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}

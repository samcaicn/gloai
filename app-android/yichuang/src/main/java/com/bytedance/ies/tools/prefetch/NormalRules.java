package com.bytedance.ies.tools.prefetch;

import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.n;

/* compiled from: PrefetchConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001f\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006¢\u0006\u0002\u0010\nJ@\u0010\r\u001a(\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0007j\u0002`\u000f0\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0010\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R&\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/NormalRules;", "Lcom/bytedance/ies/tools/prefetch/IRules;", "rulesObj", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "rules", "", "", "", "Lcom/bytedance/ies/tools/prefetch/Rule;", "(Ljava/util/Map;)V", "getRules$prefetch_release", "()Ljava/util/Map;", "getApiListWithPathParam", "Lkotlin/Pair;", "Lcom/bytedance/ies/tools/prefetch/ApiName;", "Ljava/util/SortedMap;", "occasion", "uriWrapper", "Lcom/bytedance/ies/tools/prefetch/UriWrapper;", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.r, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class NormalRules {
    private final Map<String, List<Rule>> a;

    public NormalRules(Map<String, ? extends List<? extends Rule>> map) {
        Map<String, List<Rule>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(map2, "rules");
        this.a = map2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NormalRules(org.json.JSONObject r11) {
        /*
            r10 = this;
            java.lang.String r0 = "rulesObj"
            kotlin.jvm.internal.l.d(r11, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            java.util.Map r0 = (java.util.Map) r0
            java.util.Iterator r1 = r11.keys()
            java.lang.String r3 = "rulesObj.keys()"
            kotlin.jvm.internal.l.b(r1, r3)
        L1d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L9f
            java.lang.Object r3 = r1.next()
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r11.opt(r3)
            java.lang.Class<org.json.JSONObject> r5 = org.json.JSONObject.class
            boolean r5 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r4, r5)
            r6 = 0
            java.lang.String r7 = "key"
            if (r5 == 0) goto L5b
            kotlin.jvm.internal.l.b(r3, r7)
            r5 = 1
            com.bytedance.ies.c.a.af[] r5 = new com.bytedance.ies.tools.prefetch.Rule[r5]
            com.bytedance.ies.c.a.af r7 = new com.bytedance.ies.c.a.af
            java.lang.Class<org.json.JSONObject> r8 = org.json.JSONObject.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r8, r2)
            org.json.JSONObject r4 = (org.json.JSONObject) r4
            r7.<init>(r3, r4)
            r5[r6] = r7
            java.util.List r4 = kotlin.collections.s.c(r5)
            r0.put(r3, r4)
            goto L1d
        L5b:
            java.lang.Class<org.json.JSONArray> r5 = org.json.JSONArray.class
            boolean r5 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r4, r5)
            if (r5 == 0) goto L1d
            kotlin.jvm.internal.l.b(r3, r7)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.Class<java.util.List> r7 = java.util.List.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r7, r2)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<org.json.JSONArray> r7 = org.json.JSONArray.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r7, r2)
            org.json.JSONArray r7 = (org.json.JSONArray) r7
            int r7 = r7.length()
        L7f:
            if (r6 >= r7) goto L9a
            java.lang.Class<org.json.JSONArray> r8 = org.json.JSONArray.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r8, r2)
            org.json.JSONArray r8 = (org.json.JSONArray) r8
            org.json.JSONObject r8 = r8.optJSONObject(r6)
            if (r8 == 0) goto L97
            com.bytedance.ies.c.a.af r9 = new com.bytedance.ies.c.a.af
            r9.<init>(r3, r8)
            r5.add(r9)
        L97:
            int r6 = r6 + 1
            goto L7f
        L9a:
            r0.put(r3, r5)
            goto L1d
        L9f:
            r10.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.tools.prefetch.NormalRules.<init>(org.json.JSONObject):void");
    }

    public n<List<String>, SortedMap<String, String>> a(String str, UriWrapper uriWrapper) {
        String str2;
        List list;
        List list2;
        l.d(uriWrapper, "uriWrapper");
        String f = uriWrapper.getF();
        if (this.a.containsKey(f)) {
            list = (List) ZeusTransformUtils.preCheckCast(this.a.get(f), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            Uri a = uriWrapper.a();
            String path = a.getPath();
            if (path == null || (list2 = (List) ZeusTransformUtils.preCheckCast(this.a.get(path), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                String path2 = a.getPath();
                if (path2 == null) {
                    path2 = "";
                }
                if (kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(path2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), '/', false, 2, (Object) null)) {
                    str2 = kotlin.e.n.c(path2, '/', (String) null, 2, (Object) null);
                } else {
                    str2 = path2 + '/';
                }
                list = (List) ZeusTransformUtils.preCheckCast(this.a.get(str2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } else {
                list = list2;
            }
        }
        if (list != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it.hasNext()) {
                List<String> a2 = ((Rule) ZeusTransformUtils.preCheckCast(it.next(), Rule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str, uriWrapper);
                if (a2 != null) {
                    return new n<>(a2, (Object) null);
                }
            }
        }
        return null;
    }
}

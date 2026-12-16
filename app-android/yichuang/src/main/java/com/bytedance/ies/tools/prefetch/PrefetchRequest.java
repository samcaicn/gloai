package com.bytedance.ies.tools.prefetch;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.c.h;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import org.json.JSONObject;

/* compiled from: PrefetchRequest.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0019\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004Bg\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0010By\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0011\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0012J\u0013\u0010-\u001a\u00020\f2\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0006\u0010/\u001a\u00020\u0003J\b\u00100\u001a\u00020\u0006H\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u001b\u0010\u0002\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b\"\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u001b\u0010)\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u001c\u001a\u0004\b*\u0010%R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%¨\u00061"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/PrefetchRequest;", "", "jsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "url", "", "method", "headerMap", "paramMap", "dataMap", "needCommonParams", "", "extras", "", "ignoreHeaders", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;ZLjava/util/Map;Ljava/lang/Boolean;)V", "Ljava/util/SortedMap;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/SortedMap;Ljava/util/SortedMap;Lorg/json/JSONObject;ZLjava/util/Map;Ljava/lang/Boolean;)V", "getDataMap", "()Lorg/json/JSONObject;", "getExtras", "()Ljava/util/Map;", "hashCode", "", "getHashCode", "()I", "hashCode$delegate", "Lkotlin/Lazy;", "getHeaderMap", "()Ljava/util/SortedMap;", "getIgnoreHeaders", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getJsonObject", "jsonObject$delegate", "getMethod", "()Ljava/lang/String;", "getNeedCommonParams", "()Z", "getParamMap", "str", "getStr", "str$delegate", "getUrl", "equals", "other", "toJSONObject", "toString", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.z, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PrefetchRequest {
    static final /* synthetic */ h[] a = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(PrefetchRequest.class), "str", "getStr()Ljava/lang/String;")), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(PrefetchRequest.class), "jsonObject", "getJsonObject()Lorg/json/JSONObject;")), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(PrefetchRequest.class), "hashCode", "getHashCode()I")), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)};
    private final g b;
    private final g c;
    private final g d;
    private final String e;
    private final String f;
    private final SortedMap<String, String> g;
    private final SortedMap<String, Object> h;
    private final JSONObject i;
    private final boolean j;
    private final Map<String, String> k;
    private final Boolean l;

    private final String j() {
        g gVar = this.b;
        h hVar = a[0];
        return (String) ZeusTransformUtils.preCheckCast(gVar.a(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final JSONObject k() {
        g gVar = this.c;
        h hVar = a[1];
        return (JSONObject) ZeusTransformUtils.preCheckCast(gVar.a(), JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final int l() {
        g gVar = this.d;
        h hVar = a[2];
        return ((Number) ZeusTransformUtils.preCheckCast(gVar.a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    /* compiled from: PrefetchRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.z$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function0<Integer> {
        a() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Integer.valueOf(a());
        }

        public final int a() {
            int hashCode = ((PrefetchRequest.this.getE().hashCode() * 31) + PrefetchRequest.this.getF().hashCode()) * 31;
            SortedMap<String, String> d = PrefetchRequest.this.d();
            int hashCode2 = (hashCode + (d != null ? d.hashCode() : 0)) * 31;
            SortedMap<String, Object> e = PrefetchRequest.this.e();
            int hashCode3 = (hashCode2 + (e != null ? e.hashCode() : 0)) * 31;
            JSONObject i = PrefetchRequest.this.getI();
            int hashCode4 = (((hashCode3 + (i != null ? i.hashCode() : 0)) * 31) + Boolean.valueOf(PrefetchRequest.this.getJ()).hashCode()) * 31;
            Map<String, String> h = PrefetchRequest.this.h();
            int hashCode5 = (hashCode4 + (h != null ? h.hashCode() : 0)) * 31;
            Boolean l = PrefetchRequest.this.getL();
            return hashCode5 + (l != null ? l.hashCode() : 0);
        }
    }

    public PrefetchRequest(String str, String str2, SortedMap<String, String> sortedMap, SortedMap<String, Object> sortedMap2, JSONObject jSONObject, boolean z, Map<String, String> map, Boolean bool) {
        SortedMap<String, String> sortedMap3 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SortedMap<String, Object> sortedMap4 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap2, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "url");
        l.d(str2, "method");
        this.e = str;
        this.f = str2;
        this.g = sortedMap3;
        this.h = sortedMap4;
        this.i = jSONObject;
        this.j = z;
        this.k = map2;
        this.l = bool;
        this.b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: b, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* renamed from: c, reason: from getter */
    public final String getF() {
        return this.f;
    }

    public final SortedMap<String, String> d() {
        return this.g;
    }

    public final SortedMap<String, Object> e() {
        return this.h;
    }

    /* renamed from: f, reason: from getter */
    public final JSONObject getI() {
        return this.i;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getJ() {
        return this.j;
    }

    public final Map<String, String> h() {
        return this.k;
    }

    /* renamed from: i, reason: from getter */
    public final Boolean getL() {
        return this.l;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PrefetchRequest(org.json.JSONObject r11) {
        /*
            r10 = this;
            java.lang.String r0 = "jsonObject"
            kotlin.jvm.internal.l.d(r11, r0)
            java.lang.String r0 = "url"
            java.lang.String r2 = r11.optString(r0)
            java.lang.String r0 = "jsonObject.optString(\"url\")"
            kotlin.jvm.internal.l.b(r2, r0)
            java.lang.String r0 = "method"
            java.lang.String r1 = "get"
            java.lang.String r3 = r11.optString(r0, r1)
            java.lang.String r0 = "jsonObject.optString(\"method\", \"get\")"
            kotlin.jvm.internal.l.b(r3, r0)
            java.lang.String r0 = "headers"
            org.json.JSONObject r0 = r11.optJSONObject(r0)
            r1 = 0
            if (r0 == 0) goto L2c
            java.util.SortedMap r0 = com.bytedance.ies.tools.prefetch.ak.a(r0)
            r4 = r0
            goto L2d
        L2c:
            r4 = r1
        L2d:
            java.lang.String r0 = "params"
            org.json.JSONObject r0 = r11.optJSONObject(r0)
            if (r0 == 0) goto L3b
            java.util.SortedMap r0 = com.bytedance.ies.tools.prefetch.ak.b(r0)
            r5 = r0
            goto L3c
        L3b:
            r5 = r1
        L3c:
            java.lang.String r0 = "data"
            org.json.JSONObject r6 = r11.optJSONObject(r0)
            java.lang.String r0 = "needCommonParams"
            r7 = 0
            boolean r0 = r11.optBoolean(r0, r7)
            java.lang.String r8 = "extras"
            org.json.JSONObject r8 = r11.optJSONObject(r8)
            if (r8 == 0) goto L55
            java.util.SortedMap r1 = com.bytedance.ies.tools.prefetch.ak.a(r8)
        L55:
            java.lang.Class<java.util.Map> r8 = java.util.Map.class
            java.lang.String r9 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r8, r9)
            r8 = r1
            java.util.Map r8 = (java.util.Map) r8
            java.lang.String r1 = "ignore_headers"
            boolean r11 = r11.optBoolean(r1, r7)
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r11)
            r1 = r10
            r7 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.tools.prefetch.PrefetchRequest.<init>(org.json.JSONObject):void");
    }

    /* compiled from: PrefetchRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.z$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends m implements Function0<String> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            Object obj;
            SortedMap<String, String> d;
            StringBuilder sb = new StringBuilder();
            sb.append(ak.a(PrefetchRequest.this.getE(), (Map) ZeusTransformUtils.preCheckCast(PrefetchRequest.this.e(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            sb.append(',');
            JSONObject i = PrefetchRequest.this.getI();
            Object obj2 = "{}";
            if (i == null || (obj = ak.e(i)) == null) {
                obj = "{}";
            }
            sb.append(obj);
            sb.append(',');
            if (!l.a(PrefetchRequest.this.getL(), true) && (d = PrefetchRequest.this.d()) != null) {
                obj2 = d;
            }
            sb.append(obj2);
            sb.append(',');
            sb.append(PrefetchRequest.this.getJ());
            return sb.toString();
        }
    }

    /* compiled from: PrefetchRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.z$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function0<JSONObject> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JSONObject invoke() {
            JSONObject put = new JSONObject().put("url", PrefetchRequest.this.getE()).put("method", PrefetchRequest.this.getF());
            SortedMap<String, String> d = PrefetchRequest.this.d();
            JSONObject put2 = put.put("headers", d != null ? ak.a((Map<String, ? extends Object>) ZeusTransformUtils.preCheckCast(d, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) : null);
            SortedMap<String, Object> e = PrefetchRequest.this.e();
            JSONObject put3 = put2.put(Api.COL_PARAM, e != null ? ak.a((Map<String, ? extends Object>) ZeusTransformUtils.preCheckCast(e, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) : null).put("data", PrefetchRequest.this.getI()).put("needCommonParams", PrefetchRequest.this.getJ());
            Map<String, String> h = PrefetchRequest.this.h();
            return put3.put("extras", h != null ? ak.a(h) : null);
        }
    }

    public final JSONObject a() {
        return k();
    }

    public boolean equals(Object other) {
        return ZeusTransformUtils.instanceOf(other, PrefetchRequest.class) && l.a(this.e, ((PrefetchRequest) ZeusTransformUtils.preCheckCast(other, PrefetchRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e) && l.a(this.f, ((PrefetchRequest) ZeusTransformUtils.preCheckCast(other, PrefetchRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f) && l.a(this.g, ((PrefetchRequest) ZeusTransformUtils.preCheckCast(other, PrefetchRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g) && l.a(this.h, ((PrefetchRequest) ZeusTransformUtils.preCheckCast(other, PrefetchRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h) && l.a(this.i, ((PrefetchRequest) ZeusTransformUtils.preCheckCast(other, PrefetchRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).i) && this.j == ((PrefetchRequest) ZeusTransformUtils.preCheckCast(other, PrefetchRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j && l.a(this.k, ((PrefetchRequest) ZeusTransformUtils.preCheckCast(other, PrefetchRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).k) && l.a(this.l, ((PrefetchRequest) ZeusTransformUtils.preCheckCast(other, PrefetchRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).l);
    }

    public int hashCode() {
        return l();
    }

    public String toString() {
        return j();
    }
}

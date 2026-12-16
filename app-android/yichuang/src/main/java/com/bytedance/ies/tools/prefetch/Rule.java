package com.bytedance.ies.tools.prefetch;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.c.h;
import kotlin.collections.s;
import kotlin.e.k;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;

/* compiled from: PrefetchConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0010\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006BG\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\u0002\u0010\rJ \u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u00032\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0003H\u0002J\u0010\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0003H\u0002J\u001c\u0010(\u001a\u00020$2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030*H\u0002J\u001a\u0010+\u001a\u00020,2\b\u0010 \u001a\u0004\u0018\u00010\u00032\u0006\u0010!\u001a\u00020\"H\u0002R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u001b\u0010\u0017\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000f¨\u0006-"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/Rule;", "", "ruleName", "", "jsonObject", "Lorg/json/JSONObject;", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "hostReg", "hashReg", "query", "", "prefetchApis", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "getHashReg", "()Ljava/lang/String;", "hashRegMatcher", "Lkotlin/text/Regex;", "getHashRegMatcher", "()Lkotlin/text/Regex;", "hashRegMatcher$delegate", "Lkotlin/Lazy;", "getHostReg", "hostRegMatcher", "getHostRegMatcher", "hostRegMatcher$delegate", "getPrefetchApis", "()Ljava/util/List;", "getQuery", "()Ljava/util/Map;", "getRuleName", "getMatchApisName", "logKey", "uriWrapper", "Lcom/bytedance/ies/tools/prefetch/UriWrapper;", "matchHash", "", "hash", "matchHost", "host", "matchQuery", "queryOnUri", "Ljava/util/SortedMap;", "printLog", "", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.af, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Rule {
    static final /* synthetic */ h[] a = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(Rule.class), "hostRegMatcher", "getHostRegMatcher()Lkotlin/text/Regex;")), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(Rule.class), "hashRegMatcher", "getHashRegMatcher()Lkotlin/text/Regex;")), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)};
    private final g b;
    private final g c;
    private final String d;
    private final String e;
    private final String f;
    private final Map<String, String> g;
    private final List<String> h;

    private final k c() {
        g gVar = this.b;
        h hVar = a[0];
        return (k) ZeusTransformUtils.preCheckCast(gVar.a(), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final k d() {
        g gVar = this.c;
        h hVar = a[1];
        return (k) ZeusTransformUtils.preCheckCast(gVar.a(), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrefetchConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "item", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.af$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends m implements Function1<String, String> {
        public static final c a = new c();

        c() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final String a(String str) {
            l.d(str, "item");
            Locale locale = Locale.ROOT;
            l.b(locale, "Locale.ROOT");
            String lowerCase = str.toLowerCase(locale);
            l.b(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            return lowerCase;
        }
    }

    private Rule(String str, String str2, String str3, Map<String, String> map, List<String> list) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = map2;
        this.h = list2;
        this.b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: a, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* renamed from: b, reason: from getter */
    public final String getF() {
        return this.f;
    }

    /* compiled from: PrefetchConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lkotlin/text/Regex;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.af$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function0<k> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final k invoke() {
            String e = Rule.this.getE();
            if (e == null) {
                e = ".*?";
            }
            return new k(e);
        }
    }

    /* compiled from: PrefetchConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lkotlin/text/Regex;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.af$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function0<k> {
        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final k invoke() {
            String f = Rule.this.getF();
            if (f == null) {
                f = ".*?";
            }
            return new k(f);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Rule(java.lang.String r9, org.json.JSONObject r10) {
        /*
            r8 = this;
            java.lang.String r0 = "ruleName"
            kotlin.jvm.internal.l.d(r9, r0)
            java.lang.String r0 = "jsonObject"
            kotlin.jvm.internal.l.d(r10, r0)
            java.lang.String r0 = "host"
            r1 = 0
            java.lang.String r4 = r10.optString(r0, r1)
            java.lang.String r0 = "hash"
            java.lang.String r5 = r10.optString(r0, r1)
            java.lang.String r0 = "query"
            org.json.JSONArray r0 = r10.optJSONArray(r0)
            if (r0 == 0) goto L23
            java.util.Map r1 = com.bytedance.ies.tools.prefetch.ak.b(r0)
        L23:
            r6 = r1
            java.lang.String r0 = "prefetch_apis"
            org.json.JSONArray r10 = r10.getJSONArray(r0)
            java.util.List r7 = com.bytedance.ies.tools.prefetch.ak.a(r10)
            r2 = r8
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.tools.prefetch.Rule.<init>(java.lang.String, org.json.JSONObject):void");
    }

    public final List<String> a(String str, UriWrapper uriWrapper) {
        l.d(uriWrapper, "uriWrapper");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.e, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.f, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && this.g == null) {
            b(str, uriWrapper);
            return this.h;
        }
        if (!a(uriWrapper.b()) || !b(uriWrapper.d()) || !a(uriWrapper.c())) {
            return null;
        }
        b(str, uriWrapper);
        return this.h;
    }

    private final void b(String str, UriWrapper uriWrapper) {
        String a2 = s.a((Iterable) ZeusTransformUtils.preCheckCast(this.h, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) ZeusTransformUtils.preCheckCast(c.a, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 31, (Object) null);
        if (str != null) {
            LogUtil.a.b("[occasion:" + str + "] matchRule:" + this.d + " matchApis:" + a2);
            return;
        }
        LogUtil.a.b("[scheme:" + uriWrapper.getF() + "] matchRule:" + this.d + " matchApis:" + a2);
    }

    private final boolean a(String str) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.e, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return true;
        }
        return c().a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final boolean b(String str) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.f, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return true;
        }
        return d().a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final boolean a(SortedMap<String, String> sortedMap) {
        SortedMap sortedMap2 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.g == null) {
            return true;
        }
        if (sortedMap2.size() < this.g.size()) {
            return false;
        }
        Iterator<Map.Entry<String, String>> it = this.g.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (sortedMap2.containsKey(entry.getKey())) {
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0)) {
                    k kVar = new k(str);
                    String str2 = (String) ZeusTransformUtils.preCheckCast(sortedMap2.get(entry.getKey()), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (!kVar.a((CharSequence) (str2 != null ? ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : ZeusTransformUtils.preCheckCast("", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)))) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}

package com.bytedance.ies.tools.prefetch;

import android.net.Uri;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.c.h;
import kotlin.e.n;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.u;

/* compiled from: UriWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001b\u0010\u0005\u001a\u00020\u00038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R'\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/UriWrapper;", "", "url", "", "(Ljava/lang/String;)V", "hash", "getHash", "()Ljava/lang/String;", "hash$delegate", "Lkotlin/Lazy;", "host", "getHost", "host$delegate", "queryMap", "Ljava/util/SortedMap;", "getQueryMap", "()Ljava/util/SortedMap;", "queryMap$delegate", AppConstants.BUNDLE_URI, "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "uri$delegate", "getUrl", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.aj, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class UriWrapper {
    static final /* synthetic */ h[] a = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(UriWrapper.class), AppConstants.BUNDLE_URI, "getUri()Landroid/net/Uri;")), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(UriWrapper.class), "host", "getHost()Ljava/lang/String;")), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(UriWrapper.class), "queryMap", "getQueryMap()Ljava/util/SortedMap;")), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(UriWrapper.class), "hash", "getHash()Ljava/lang/String;")), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)};
    private final g b;
    private final g c;
    private final g d;
    private final g e;
    private final String f;

    public final Uri a() {
        g gVar = this.b;
        h hVar = a[0];
        return (Uri) ZeusTransformUtils.preCheckCast(gVar.a(), Uri.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final String b() {
        g gVar = this.c;
        h hVar = a[1];
        return (String) ZeusTransformUtils.preCheckCast(gVar.a(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final SortedMap<String, String> c() {
        g gVar = this.d;
        h hVar = a[2];
        return (SortedMap) ZeusTransformUtils.preCheckCast(gVar.a(), SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final String d() {
        g gVar = this.e;
        h hVar = a[3];
        return (String) ZeusTransformUtils.preCheckCast(gVar.a(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public UriWrapper(String str) {
        l.d(str, "url");
        this.f = str;
        this.b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new d(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: e, reason: from getter */
    public final String getF() {
        return this.f;
    }

    /* compiled from: UriWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.aj$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d extends m implements Function0<Uri> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Uri invoke() {
            return Uri.parse(UriWrapper.this.getF());
        }
    }

    /* compiled from: UriWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.aj$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function0<String> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            String host = UriWrapper.this.a().getHost();
            return host != null ? host : "";
        }
    }

    /* compiled from: UriWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/util/SortedMap;", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.aj$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends m implements Function0<SortedMap<String, String>> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SortedMap<String, String> invoke() {
            return ak.a(UriWrapper.this.a());
        }
    }

    /* compiled from: UriWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.aj$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function0<String> {
        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            String fragment = UriWrapper.this.a().getFragment();
            if (fragment == null) {
                fragment = "";
            }
            if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(fragment, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast("?", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, 2, (Object) null)) {
                List b = n.b((CharSequence) ZeusTransformUtils.preCheckCast(fragment, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new String[]{"?"}, false, 0, 6, (Object) null);
                String str = (String) ZeusTransformUtils.preCheckCast(b.get(1), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new String[]{"&"}, false, 0, 6, (Object) null), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                    while (it.hasNext()) {
                        String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        int a = n.a((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "=", 0, false, 6, (Object) null);
                        if (a > 0) {
                            Map map = (Map) ZeusTransformUtils.preCheckCast(UriWrapper.this.c(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (str2 == null) {
                                throw new u("null cannot be cast to non-null type java.lang.String");
                            }
                            String substring = str2.substring(0, a);
                            l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            String decode = URLDecoder.decode(substring, "UTF-8");
                            int i = a + 1;
                            if (str2 != null) {
                                String substring2 = str2.substring(i);
                                l.b(substring2, "(this as java.lang.String).substring(startIndex)");
                                map.put(decode, URLDecoder.decode(substring2, "UTF-8"));
                            } else {
                                throw new u("null cannot be cast to non-null type java.lang.String");
                            }
                        }
                    }
                }
                return '#' + ((String) ZeusTransformUtils.preCheckCast(b.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return '#' + fragment;
        }
    }
}

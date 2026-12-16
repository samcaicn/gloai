package com.bytedance.android.annie.bridge;

import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: CachedMethodsManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0002\u0010\nJ\u001d\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0003JS\u0010\u0012\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR%\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/annie/bridge/Methods;", "", "stateless", "", "", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "stateful", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "legacy", "Lcom/bytedance/ies/web/jsbridge/IJavaMethod;", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getLegacy", "()Ljava/util/Map;", "getStateful", "getStateless", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.m, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class Methods {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> stateless;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final Map<String, e.b> stateful;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final Map<String, com.bytedance.ies.web.a.d> legacy;

    public Methods() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, Methods.class)) {
            return false;
        }
        Methods methods = (Methods) ZeusTransformUtils.preCheckCast(other, Methods.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.stateless, methods.stateless) && kotlin.jvm.internal.l.a(this.stateful, methods.stateful) && kotlin.jvm.internal.l.a(this.legacy, methods.legacy);
    }

    public int hashCode() {
        Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> map = this.stateless;
        int hashCode = (map != null ? map.hashCode() : 0) * 31;
        Map<String, e.b> map2 = this.stateful;
        int hashCode2 = (hashCode + (map2 != null ? map2.hashCode() : 0)) * 31;
        Map<String, com.bytedance.ies.web.a.d> map3 = this.legacy;
        return hashCode2 + (map3 != null ? map3.hashCode() : 0);
    }

    public String toString() {
        return "Methods(stateless=" + this.stateless + ", stateful=" + this.stateful + ", legacy=" + this.legacy + ")";
    }

    public Methods(Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> map, Map<String, e.b> map2, Map<String, com.bytedance.ies.web.a.d> map3) {
        Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map<String, e.b> map5 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        Map<String, com.bytedance.ies.web.a.d> map6 = (Map) ZeusTransformUtils.wrapperContextForParams(map3, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(map4, "stateless");
        kotlin.jvm.internal.l.d(map5, "stateful");
        kotlin.jvm.internal.l.d(map6, "legacy");
        this.stateless = map4;
        this.stateful = map5;
        this.legacy = map6;
    }

    public /* synthetic */ Methods(Map map, Map map2, Map map3, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite") : (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (i & 2) != 0 ? (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite") : (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite"), (i & 4) != 0 ? (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite") : (Map) ZeusTransformUtils.wrapperContextForParams(map3, Map.class, "com.byted.broadcast.lite"));
    }

    public final Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> a() {
        return this.stateless;
    }

    public final Map<String, e.b> b() {
        return this.stateful;
    }

    public final Map<String, com.bytedance.ies.web.a.d> c() {
        return this.legacy;
    }
}

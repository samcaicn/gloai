package com.ss.ugc.effectplatform.bridge.network;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: INetworkClient.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fR\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/ss/ugc/effectplatform/bridge/network/NetRequest;", "", "url", "", "method", "Lcom/ss/ugc/effectplatform/bridge/network/HTTPMethod;", "headers", "", "bodyParams", "contentType", "useCommParam", "", "(Ljava/lang/String;Lcom/ss/ugc/effectplatform/bridge/network/HTTPMethod;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Z)V", "getBodyParams", "()Ljava/util/Map;", "getContentType", "()Ljava/lang/String;", "getHeaders", "getMethod", "()Lcom/ss/ugc/effectplatform/bridge/network/HTTPMethod;", "getUrl", "getUseCommParam", "()Z", "effect_bridge_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.a.c.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class NetRequest {
    private final String a;
    private final HTTPMethod b;
    private final Map<String, String> c;

    /* renamed from: d, reason: collision with root package name */
    private final Map<String, Object> f1078d;

    /* renamed from: e, reason: collision with root package name */
    private final String f1079e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f1080f;

    public NetRequest(String url, HTTPMethod method, Map<String, String> map, Map<String, ? extends Object> map2, String contentType, boolean z) {
        Map<String, String> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map<String, Object> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        l.d(url, "url");
        l.d(method, "method");
        l.d(contentType, "contentType");
        this.a = url;
        this.b = method;
        this.c = map3;
        this.f1078d = map4;
        this.f1079e = contentType;
        this.f1080f = z;
    }

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }

    public /* synthetic */ NetRequest(String str, HTTPMethod hTTPMethod, Map map, Map map2, String str2, boolean z, int i, g gVar) {
        this(str, (i & 2) != 0 ? HTTPMethod.GET : hTTPMethod, (i & 4) != 0 ? (Map) ZeusTransformUtils.preCheckCast(null, Map.class, "com.byted.broadcast.lite") : (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (i & 8) != 0 ? (Map) ZeusTransformUtils.preCheckCast(null, Map.class, "com.byted.broadcast.lite") : (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite"), (i & 16) != 0 ? "application/x-www-form-urlencoded" : str2, (i & 32) != 0 ? true : z);
    }

    /* renamed from: b, reason: from getter */
    public final HTTPMethod getB() {
        return this.b;
    }

    public final Map<String, String> c() {
        return this.c;
    }

    public final Map<String, Object> d() {
        return this.f1078d;
    }

    /* renamed from: e, reason: from getter */
    public final String getF1079e() {
        return this.f1079e;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getF1080f() {
        return this.f1080f;
    }
}

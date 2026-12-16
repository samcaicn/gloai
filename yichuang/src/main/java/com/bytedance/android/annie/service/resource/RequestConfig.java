package com.bytedance.android.annie.service.resource;

import com.bytedance.android.annie.api.resource.AnnieResType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: RequestConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0007HÖ\u0001R'\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006!"}, d2 = {"Lcom/bytedance/android/annie/service/resource/RequestConfig;", "", "resType", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "(Lcom/bytedance/android/annie/api/resource/AnnieResType;)V", "customParams", "", "", "getCustomParams", "()Ljava/util/Map;", "customParams$delegate", "Lkotlin/Lazy;", "disableCdn", "", "getDisableCdn", "()Z", "setDisableCdn", "(Z)V", "disableOffline", "getDisableOffline", "setDisableOffline", "enableMemoryCache", "getEnableMemoryCache", "setEnableMemoryCache", "getResType", "()Lcom/bytedance/android/annie/api/resource/AnnieResType;", "component1", "copy", "equals", "other", "hashCode", "", "toString", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.o.f, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class RequestConfig {

    /* renamed from: a, reason: collision with root package name */
    private boolean f1869a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1870b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1871c;
    private final g d;

    /* renamed from: e, reason: from toString */
    private final AnnieResType resType;

    public final Map<String, Object> d() {
        return (Map) ZeusTransformUtils.preCheckCast(this.d.a(), Map.class, "com.byted.broadcast.lite");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, RequestConfig.class)) {
            return l.a(this.resType, ((RequestConfig) ZeusTransformUtils.preCheckCast(other, RequestConfig.class, "com.byted.broadcast.lite")).resType);
        }
        return false;
    }

    public int hashCode() {
        AnnieResType annieResType = this.resType;
        if (annieResType != null) {
            return annieResType.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "RequestConfig(resType=" + this.resType + ")";
    }

    public RequestConfig(AnnieResType annieResType) {
        l.d(annieResType, "resType");
        this.resType = annieResType;
        this.d = h.a((Function0) ZeusTransformUtils.preCheckCast(a.f1872a, Function0.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: e, reason: from getter */
    public final AnnieResType getResType() {
        return this.resType;
    }

    public final void a(boolean z) {
        this.f1869a = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getF1869a() {
        return this.f1869a;
    }

    public final void b(boolean z) {
        this.f1870b = z;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getF1870b() {
        return this.f1870b;
    }

    /* compiled from: RequestConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.o.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<Map<String, Object>> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1872a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, Object> invoke() {
            return (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        }
    }

    public final void c(boolean z) {
        this.f1871c = z;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getF1871c() {
        return this.f1871c;
    }
}

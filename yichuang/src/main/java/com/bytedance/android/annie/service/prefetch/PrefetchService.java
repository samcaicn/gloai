package com.bytedance.android.annie.service.prefetch;

import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PrefetchService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0096\u0001J\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0096\u0001J\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\nH\u0096\u0001J\u0011\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0096\u0001J\u0011\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0096\u0001¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/PrefetchService;", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchService;", "()V", "bindComponent", "", "hybridComponent", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "getCacheJsonByScheme", "Lorg/json/JSONObject;", "url", "", "getChannelFrom", "init", "config", "Lcom/bytedance/android/annie/service/prefetch/PrefetchConfig;", "prefetch", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.l.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PrefetchService implements IPrefetchService {

    /* renamed from: a, reason: collision with root package name */
    public static final PrefetchService f1797a = new PrefetchService();

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ IPrefetchService f1798b = (IPrefetchService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IPrefetchService.class), IPrefetchService.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.annie.service.prefetch.IPrefetchService
    public void a(IHybridComponent iHybridComponent) {
        IHybridComponent iHybridComponent2 = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        l.d(iHybridComponent2, "hybridComponent");
        this.f1798b.a(iHybridComponent2);
    }

    @Override // com.bytedance.android.annie.service.prefetch.IPrefetchService
    public void a(PrefetchConfig prefetchConfig) {
        l.d(prefetchConfig, "config");
        this.f1798b.a(prefetchConfig);
    }

    @Override // com.bytedance.android.annie.service.prefetch.IPrefetchService
    public void a(String str) {
        l.d(str, "url");
        this.f1798b.a(str);
    }

    private PrefetchService() {
    }
}

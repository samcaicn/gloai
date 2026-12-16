package com.bytedance.android.annie.service.prefetch;

import com.bytedance.android.annie.api.card.IHybridComponent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DefaultPrefetchService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/DefaultPrefetchService;", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchService;", "()V", "processor", "Lcom/bytedance/android/annie/service/prefetch/AnniePrefetchProcessor;", "bindComponent", "", "hybridComponent", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "getCacheJsonByScheme", "Lorg/json/JSONObject;", "url", "", "getChannelFrom", "init", "config", "Lcom/bytedance/android/annie/service/prefetch/PrefetchConfig;", "prefetch", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.l.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultPrefetchService implements IPrefetchService {

    /* renamed from: a, reason: collision with root package name */
    private final AnniePrefetchProcessor f1766a = new AnniePrefetchProcessor();

    @Override // com.bytedance.android.annie.service.prefetch.IPrefetchService
    public void a(PrefetchConfig prefetchConfig) {
        l.d(prefetchConfig, "config");
        this.f1766a.a(prefetchConfig);
    }

    @Override // com.bytedance.android.annie.service.prefetch.IPrefetchService
    public void a(String str) {
        l.d(str, "url");
        this.f1766a.a(str);
    }

    @Override // com.bytedance.android.annie.service.prefetch.IPrefetchService
    public void a(IHybridComponent iHybridComponent) {
        IHybridComponent iHybridComponent2 = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        l.d(iHybridComponent2, "hybridComponent");
        this.f1766a.a(iHybridComponent2);
    }
}

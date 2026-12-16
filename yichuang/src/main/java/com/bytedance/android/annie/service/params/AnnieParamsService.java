package com.bytedance.android.annie.service.params;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnnieParamsService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/service/params/AnnieParamsService;", "Lcom/bytedance/android/annie/service/params/IAnnieParamsService;", "()V", "urlParamsProviders", "", "Lcom/bytedance/android/annie/service/params/UrlParamsProvider;", "getUrlParamsProviders", "()Ljava/util/Collection;", "addUrlParamProvider", "", "provider", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.j.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieParamsService implements IAnnieParamsService {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieParamsService f1730a = new AnnieParamsService();

    /* renamed from: b, reason: collision with root package name */
    private static final Collection<UrlParamsProvider> f1731b = (Collection) ZeusTransformUtils.preCheckCast(new CopyOnWriteArrayList(), Collection.class, "com.byted.broadcast.lite");

    private AnnieParamsService() {
    }

    public final Collection<UrlParamsProvider> a() {
        return f1731b;
    }

    @Override // com.bytedance.android.annie.service.params.IAnnieParamsService
    public void a(UrlParamsProvider urlParamsProvider) {
        UrlParamsProvider urlParamsProvider2 = (UrlParamsProvider) ZeusTransformUtils.wrapperContextForParams(urlParamsProvider, UrlParamsProvider.class, "com.byted.broadcast.lite");
        l.d(urlParamsProvider2, "provider");
        f1731b.add(urlParamsProvider2);
    }
}

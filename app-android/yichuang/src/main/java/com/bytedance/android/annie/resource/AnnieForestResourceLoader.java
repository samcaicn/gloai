package com.bytedance.android.annie.resource;

import com.bytedance.android.annie.service.resource.IResourceLoaderService;
import com.bytedance.android.annie.service.resource.RequestConfig;
import com.bytedance.android.annie.service.resource.RequestTask;
import com.bytedance.android.annie.service.resource.Response;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: AnnieResourceLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J=\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fH\u0016J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/annie/resource/AnnieForestResourceLoader;", "Lcom/bytedance/android/annie/service/resource/IResourceLoaderService;", "()V", "isCDNMultiVersionResource", "", "url", "", "loadAsync", "Lcom/bytedance/android/annie/service/resource/RequestTask;", "requestConfig", "Lcom/bytedance/android/annie/service/resource/RequestConfig;", "resolve", "Lkotlin/Function1;", "Lcom/bytedance/android/annie/service/resource/Response;", "Lkotlin/ParameterName;", "name", "response", "", "loadSync", "annie-forest_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.h.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieForestResourceLoader implements IResourceLoaderService {
    @Override // com.bytedance.android.annie.service.resource.IResourceLoaderService
    public RequestTask a(String str, RequestConfig requestConfig) {
        l.d(str, "url");
        l.d(requestConfig, "requestConfig");
        return (RequestTask) ZeusTransformUtils.preCheckCast(new RequestTaskAdapter(str, requestConfig, null, 4, null), RequestTask.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.service.resource.IResourceLoaderService
    public RequestTask a(String str, RequestConfig requestConfig, Function1<? super Response, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(requestConfig, "requestConfig");
        l.d(function12, "resolve");
        return (RequestTask) ZeusTransformUtils.preCheckCast(new RequestTaskAdapter(str, requestConfig, function12), RequestTask.class, "com.byted.broadcast.lite");
    }
}

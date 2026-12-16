package com.bytedance.android.annie.service.resource;

import com.bytedance.android.annie.service.IAnnieService;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;

/* compiled from: IResourceLoaderService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J=\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000bH&J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/annie/service/resource/IResourceLoaderService;", "Lcom/bytedance/android/annie/service/IAnnieService;", "isCDNMultiVersionResource", "", "url", "", "loadAsync", "Lcom/bytedance/android/annie/service/resource/RequestTask;", "requestConfig", "Lcom/bytedance/android/annie/service/resource/RequestConfig;", "resolve", "Lkotlin/Function1;", "Lcom/bytedance/android/annie/service/resource/Response;", "Lkotlin/ParameterName;", "name", "response", "", "loadSync", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.o.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IResourceLoaderService extends IAnnieService {
    RequestTask a(String str, RequestConfig requestConfig);

    RequestTask a(String str, RequestConfig requestConfig, Function1<? super Response, ab> function1);
}

package com.bytedance.android.annie.api.d.subscribe;

import com.bytedance.android.annie.api.d.subscribe.IDataProvider;
import com.google.gson.JsonElement;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.n;

/* compiled from: IDataSubscribe.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J\"\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00042\u0006\u0010\b\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/api/data/subscribe/IDataObservableProvider;", "T", "Lcom/bytedance/android/annie/api/data/subscribe/IDataProvider;", "observeWithKey", "Lkotlin/Pair;", "", "Lio/reactivex/Observable;", "Lcom/google/gson/JsonElement;", "path", "onRelease", "", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a.d.a_.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IDataObservableProvider<T> extends IDataProvider<T> {

    /* compiled from: IDataSubscribe.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.a.d.a_.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        public static <T> char a(IDataObservableProvider<T> iDataObservableProvider) {
            return IDataProvider.b.a((IDataProvider) ZeusTransformUtils.preCheckCast((IDataObservableProvider) ZeusTransformUtils.wrapperContextForParams(iDataObservableProvider, IDataObservableProvider.class, "com.byted.broadcast.lite"), IDataProvider.class, "com.byted.broadcast.lite"));
        }

        public static <T> JsonElement a(IDataObservableProvider<T> iDataObservableProvider, String str) {
            IDataObservableProvider iDataObservableProvider2 = (IDataObservableProvider) ZeusTransformUtils.wrapperContextForParams(iDataObservableProvider, IDataObservableProvider.class, "com.byted.broadcast.lite");
            l.d(str, "key");
            return IDataProvider.b.a((IDataProvider) ZeusTransformUtils.preCheckCast(iDataObservableProvider2, IDataProvider.class, "com.byted.broadcast.lite"), str);
        }

        public static <T> JsonElement a(IDataObservableProvider<T> iDataObservableProvider, String str, JsonElement jsonElement) {
            IDataObservableProvider iDataObservableProvider2 = (IDataObservableProvider) ZeusTransformUtils.wrapperContextForParams(iDataObservableProvider, IDataObservableProvider.class, "com.byted.broadcast.lite");
            l.d(str, "keyParam");
            l.d(jsonElement, "element");
            return IDataProvider.b.a((IDataProvider) ZeusTransformUtils.preCheckCast(iDataObservableProvider2, IDataProvider.class, "com.byted.broadcast.lite"), str, jsonElement);
        }

        public static <T> JsonElement a(IDataObservableProvider<T> iDataObservableProvider, List<String> list, JsonElement jsonElement) {
            IDataObservableProvider iDataObservableProvider2 = (IDataObservableProvider) ZeusTransformUtils.wrapperContextForParams(iDataObservableProvider, IDataObservableProvider.class, "com.byted.broadcast.lite");
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "paths");
            l.d(jsonElement, "element");
            return IDataProvider.b.a((IDataProvider) ZeusTransformUtils.preCheckCast(iDataObservableProvider2, IDataProvider.class, "com.byted.broadcast.lite"), (List<String>) list2, jsonElement);
        }

        public static <T> IDataProvider<T> b(IDataObservableProvider<T> iDataObservableProvider) {
            return IDataProvider.b.b((IDataProvider) ZeusTransformUtils.preCheckCast((IDataObservableProvider) ZeusTransformUtils.wrapperContextForParams(iDataObservableProvider, IDataObservableProvider.class, "com.byted.broadcast.lite"), IDataProvider.class, "com.byted.broadcast.lite"));
        }
    }

    n<String, Observable<JsonElement>> a(String str);

    void e();
}

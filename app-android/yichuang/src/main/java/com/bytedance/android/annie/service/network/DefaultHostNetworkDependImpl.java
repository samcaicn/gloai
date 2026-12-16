package com.bytedance.android.annie.service.network;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.depend.IHostNetworkDepend;
import com.bytedance.android.annie.depend.IRetrofit;
import com.bytedance.retrofit2.Retrofit;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: DefaultHostNetworkDependImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/service/network/DefaultHostNetworkDependImpl;", "Lcom/bytedance/android/annie/depend/IHostNetworkDepend;", "()V", "createRetrofit", "Lcom/bytedance/android/annie/depend/IRetrofit;", "baseUrl", "", "isUseOkHttp", "", "DefaultRetrofitImpl", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.network.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultHostNetworkDependImpl implements IHostNetworkDepend {
    @Override // com.bytedance.android.annie.depend.IHostNetworkDepend
    public Map<String, Object> getAPIParams() {
        return IHostNetworkDepend.a.a(this);
    }

    @Override // com.bytedance.android.annie.depend.IHostNetworkDepend
    public IRetrofit createRetrofit(String baseUrl, boolean isUseOkHttp) {
        kotlin.jvm.internal.l.d(baseUrl, "baseUrl");
        return (IRetrofit) ZeusTransformUtils.preCheckCast(new a(this, RetrofitFactory.f1849a.a(baseUrl, isUseOkHttp)), IRetrofit.class, "com.byted.broadcast.lite");
    }

    /* compiled from: DefaultHostNetworkDependImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J!\u0010\u0005\u001a\u0002H\u0006\"\u0004\b\u0000\u0010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00060\bH\u0016¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/service/network/DefaultHostNetworkDependImpl$DefaultRetrofitImpl;", "Lcom/bytedance/android/annie/depend/IRetrofit;", "retrofit", "Lcom/bytedance/retrofit2/Retrofit;", "(Lcom/bytedance/android/annie/service/network/DefaultHostNetworkDependImpl;Lcom/bytedance/retrofit2/Retrofit;)V", "create", "T", NotificationCompat.CATEGORY_SERVICE, "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.network.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private final class a implements IRetrofit {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ DefaultHostNetworkDependImpl f1838a;

        /* renamed from: b, reason: collision with root package name */
        private final Retrofit f1839b;

        public a(DefaultHostNetworkDependImpl defaultHostNetworkDependImpl, Retrofit retrofit) {
            kotlin.jvm.internal.l.d(retrofit, "retrofit");
            this.f1838a = defaultHostNetworkDependImpl;
            this.f1839b = retrofit;
        }

        @Override // com.bytedance.android.annie.depend.IRetrofit
        public <T> T create(Class<T> service) {
            kotlin.jvm.internal.l.d(service, NotificationCompat.CATEGORY_SERVICE);
            return (T) this.f1839b.create(service);
        }
    }
}

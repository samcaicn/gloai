package com.bytedance.android.annie.service.network;

import com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.rxjava2.adapter.RxJava2CallAdapterFactory;
import com.bytedance.ttnet.retrofit.SsInterceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* compiled from: RetrofitFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/service/network/RetrofitFactory;", "", "()V", "createRetrofit", "Lcom/bytedance/retrofit2/Retrofit;", "baseUrl", "", "isUseOkHttp", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.network.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class RetrofitFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final RetrofitFactory f1849a = new RetrofitFactory();

    private RetrofitFactory() {
    }

    public static /* synthetic */ Retrofit a(RetrofitFactory retrofitFactory, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return retrofitFactory.a(str, z);
    }

    public final Retrofit a(String str, boolean z) {
        kotlin.jvm.internal.l.d(str, "baseUrl");
        Retrofit build = new Retrofit.Builder().setEndpoint(str).addConverterFactory((Converter.Factory) ZeusTransformUtils.preCheckCast(GsonConverterFactory.create(), Converter.Factory.class, "com.byted.broadcast.lite")).addCallAdapterFactory((CallAdapter.Factory) ZeusTransformUtils.preCheckCast(RxJava2CallAdapterFactory.create(), CallAdapter.Factory.class, "com.byted.broadcast.lite")).httpExecutor((Executor) ZeusTransformUtils.preCheckCast(new SsHttpExecutor(), Executor.class, "com.byted.broadcast.lite")).addInterceptor((Interceptor) ZeusTransformUtils.preCheckCast(new SsInterceptor(), Interceptor.class, "com.byted.broadcast.lite")).client((Client.Provider) ZeusTransformUtils.preCheckCast(new TTNetClient(), Client.Provider.class, "com.byted.broadcast.lite")).build();
        kotlin.jvm.internal.l.b(build, "Retrofit.Builder()\n     …\n                .build()");
        return build;
    }
}

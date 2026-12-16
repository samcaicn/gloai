package com.bytedance.android.live.saas.middleware.network;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.Retrofit;
import kotlin.Metadata;

/* compiled from: IRetrofitProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/network/IRetrofitProvider;", "", "getRetrofit", "Lcom/bytedance/retrofit2/Retrofit;", "baseUrl", "", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IRetrofitProvider {
    Retrofit getRetrofit(String baseUrl);
}

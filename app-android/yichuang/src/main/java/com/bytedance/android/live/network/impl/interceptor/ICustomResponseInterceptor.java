package com.bytedance.android.live.network.impl.interceptor;

import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.client.Request;
import kotlin.Metadata;

/* compiled from: ICustomResponseInterceptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH&¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/network/impl/interceptor/ICustomResponseInterceptor;", "", "intercept", "", "request", "Lcom/bytedance/retrofit2/client/Request;", "statusCode", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "requestPage", "", "error", "Lcom/bytedance/android/live/network/response/RequestError;", "livecore_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.network.impl.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ICustomResponseInterceptor {
    boolean a(Request request, int i, d<?> dVar, String str, RequestError requestError);
}

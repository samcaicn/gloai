package com.bytedance.android.live.network.impl.interceptor;

import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.client.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveRechargeInterceptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/network/impl/interceptor/LiveRechargeInterceptor;", "Lcom/bytedance/android/live/network/impl/interceptor/ICustomResponseInterceptor;", "()V", "ENTER_FROM_EXCHANGE_FACE", "", "ENTER_FROM_TWO_ELEMENTS", "intercept", "", "request", "Lcom/bytedance/retrofit2/client/Request;", "statusCode", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "requestPage", "error", "Lcom/bytedance/android/live/network/response/RequestError;", "livecore_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.network.impl.b.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveRechargeInterceptor implements ICustomResponseInterceptor {
    public static final LiveRechargeInterceptor a = new LiveRechargeInterceptor();

    @Override // com.bytedance.android.live.network.impl.interceptor.ICustomResponseInterceptor
    public boolean a(Request request, int i, d<?> dVar, String str, RequestError requestError) {
        l.d(dVar, "response");
        l.d(str, "requestPage");
        return i == 4005178 || i == 4005177;
    }

    private LiveRechargeInterceptor() {
    }
}

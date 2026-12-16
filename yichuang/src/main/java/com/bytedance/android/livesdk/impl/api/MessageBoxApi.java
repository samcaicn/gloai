package com.bytedance.android.livesdk.impl.api;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import kotlin.Metadata;

/* compiled from: MessageBoxApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/impl/api/MessageBoxApi;", "", "getMessageCount", "Lio/reactivex/Observable;", "Lcom/bytedance/android/livesdk/impl/api/NoticeCountResponse;", "isNewNotice", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface MessageBoxApi {
    @GET("/webcast/openapi/notice/count/")
    Observable<NoticeCountResponse> getMessageCount(@Query("is_new_notice") int isNewNotice);

    /* compiled from: MessageBoxApi.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public static /* synthetic */ Observable a(MessageBoxApi messageBoxApi, int i, int i2, Object obj) {
            MessageBoxApi messageBoxApi2 = (MessageBoxApi) ZeusTransformUtils.wrapperContextForParams(messageBoxApi, MessageBoxApi.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMessageCount");
            }
            if ((i2 & 1) != 0) {
                i = 1;
            }
            return messageBoxApi2.getMessageCount(i);
        }
    }
}

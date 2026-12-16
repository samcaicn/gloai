package com.bytedance.android.livesdk.chatroom.viewmodule.digg;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlin.ab;

/* compiled from: DiggApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH'J\u001e\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H'¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggApi;", "", "digg", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "", "roomId", "", "count", "", "getIcons", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggIconResult;", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface DiggApi {
    @FormUrlEncoded
    @POST("/webcast/openapi/room/like/")
    Observable<com.bytedance.android.live.network.response.d<ab>> digg(@Field("room_id") long roomId, @Field("count") int count);

    @GET("/webcast/openapi/room/like/icon/")
    Observable<com.bytedance.android.live.network.response.d<DiggIconResult>> getIcons(@Query("room_id") long roomId);
}

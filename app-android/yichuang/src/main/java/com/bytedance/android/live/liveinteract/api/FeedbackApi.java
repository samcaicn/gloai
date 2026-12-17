package com.bytedance.android.live.liveinteract.api;

import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;

/* compiled from: FeedbackApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0014\b\u0001\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H'J<\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00040\u00032\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\bH'¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/liveinteract/api/FeedbackApi;", "", "feedback", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "", "map", "", "", "getFeedbackType", "Lcom/bytedance/android/livesdk/rank/model/TalkRoomFeedbackIssues;", "roomId", "", "channelId", "scene", "", "thirdPartyScene", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface FeedbackApi {
    @FormUrlEncoded
    @POST("/webcast/openapi/linkmic_audience/feedback/")
    Observable<com.bytedance.android.live.network.response.d<ab>> feedback(@FieldMap Map<String, Object> map);

    @GET("/webcast/openapi/linkmic_audience/get_feedback_type/")
    Observable<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.TalkRoomFeedbackIssues>> getFeedbackType(@Query("room_id") long roomId, @Query("channel_id") long channelId, @Query("scene") int scene, @Query("third_party_scene") String thirdPartyScene);
}

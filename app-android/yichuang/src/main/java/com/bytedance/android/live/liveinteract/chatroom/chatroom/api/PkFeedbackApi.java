package com.bytedance.android.live.liveinteract.chatroom.chatroom.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.rank.model.PkFeedbackIssues;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface PkFeedbackApi {
    @GET("/webcast/openapi/linkmic/battle/feedback/")
    Observable<d<Void>> feedback(@QueryMap Map<String, Object> map);

    @GET("/webcast/openapi/linkmic/battle/feedback_issues/")
    Observable<d<f>> getFeedbackIssues(@Query("scene") String str, @Query("room_id") long j, @Query("channel_id") long j2, @Query("anchor_id") String str2);
}

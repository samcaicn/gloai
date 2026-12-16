package com.bytedance.android.live.liveinteract.plantform.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeApplyResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeReplyResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface LinkCameraApi {
    @GET("/webcast/openapi/linkmic_audience/update_link_type/apply/")
    Single<d<UpdateLinkTypeApplyResponse>> updateLinkTypeApply(@Query("room_id") long j, @Query("to_user_open_id") String str, @Query("link_type") int i, @Query("is_chorus") boolean z);

    @GET("/webcast/openapi/linkmic_audience/update_link_type/reply/")
    Single<d<UpdateLinkTypeReplyResponse>> updateLinkTypeReply(@Query("room_id") long j, @Query("to_user_open_id") String str, @Query("reply_type") int i);
}

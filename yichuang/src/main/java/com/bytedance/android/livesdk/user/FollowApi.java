package com.bytedance.android.livesdk.user;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface FollowApi {
    @FormUrlEncoded
    @POST("/webcast/openapi/user/relation/update/")
    Observable<com.bytedance.android.live.network.response.d<c>> relationUpdate(@Field("user_open_id") String str, @Field("user_union_id") String str2, @Field("current_room_id") long j, @Field("follow_type") int i, @Field("sync_to_host") int i2);
}

package com.bytedance.android.livesdk.chatroom.api;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.network.response.b;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface FetchRoomApi {
    @GET("/webcast/openapi/user/")
    Single<b<User, User.b>> queryUser(@Query("user_open_id") String str, @Query("user_union_id") String str2);
}

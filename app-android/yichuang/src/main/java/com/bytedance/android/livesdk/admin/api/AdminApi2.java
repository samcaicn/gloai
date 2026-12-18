package com.bytedance.android.livesdk.admin.api;

import com.bytedance.android.live.network.response.a_;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.admin.b.b;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface AdminApi2 {
    @GET("/webcast/openapi/user/admin/list/")
    Observable<a<b, com.bytedance.android.livesdk.admin.b.a>> fetchAdministrators(@Query("anchor_open_id") String str, @Query("anchor_union_id") String str2, @Query("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/openapi/user/admin/update/")
    Observable<d<Object>> updateAdmin(@Field("update_type") int i, @Field("to_user_open_id") String str, @Field("to_user_union_id") String str2, @Field("anchor_open_id") String str3, @Field("anchor_union_id") String str4, @Field("current_room_id") long j);
}

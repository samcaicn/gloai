package com.bytedance.android.livesdk.gift.platform.core.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.core.model.g;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface PropApi {
    @POST("/webcast/openapi/props/mine/")
    Observable<d<g>> getPropList(@Query("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/openapi/props/consume/")
    Observable<d<j>> sendProp(@Field("prop_def_id") long j, @Query("room_id") long j2, @Field("count") int i, @Field("to_user_id") String str, @Field("send_type") int i2, @Field("send_scene") int i3, @Field("is_aweme_free_gift") int i4);
}

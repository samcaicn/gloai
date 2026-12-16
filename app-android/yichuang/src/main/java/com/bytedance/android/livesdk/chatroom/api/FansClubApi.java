package com.bytedance.android.livesdk.chatroom.api;

import com.bytedance.android.live.base.model.feed.a;
import com.bytedance.android.live.network.response.b;
import com.bytedance.android.live.network.response.d;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface FansClubApi {
    @FormUrlEncoded
    @POST("/live/fansclub/auto_renewal/{anchor_id}/edit/")
    Observable<d<Object>> editAutoLight(@Path("anchor_id") String str, @Field("open") int i);

    @GET("/live/fansclub/auto_renewal/list/")
    Observable<b<Object, a>> getAutoLightList(@Query("offset") int i, @Query("count") int i2);

    @FormUrlEncoded
    @POST("/live/fansclub/prefer/set/")
    Observable<d<Object>> setPreferFansClub(@Field("anchor_id") String str);
}

package com.bytedance.android.livesdk.broadcast.api;

import com.bytedance.android.live.broadcast.api.model.f;
import com.bytedance.android.live.broadcast.api.model.r;
import com.bytedance.android.live.network.response.d;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface GamePromoteRetrofitApi {
    @GET("/webcast/openapi/lightweight_room/gamecp/promote/check_promote_permission_for_sdk/")
    Observable<d<f>> checkGamePromotePermission(@Query("game_id") String str, @Query("app_id") String str2, @Query("author_id") String str3, @Query("scene") String str4);

    @FormUrlEncoded
    @POST("/webcast/openapi/lightweight_room/gamecp/promote/start_promotion/")
    Observable<d<r>> startGamePromotion(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST("/webcast/openapi/lightweight_room/gamecp/promote/stop_promotion/")
    Observable<d<Object>> stopGamePromotion(@FieldMap HashMap<String, String> hashMap);
}

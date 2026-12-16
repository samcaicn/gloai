package com.bytedance.android.livesdk.live.api;

import com.bytedance.android.live.network.response.c;
import com.bytedance.android.livesdk.live.model.h;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface SaasRoomStatApi {
    @FormUrlEncoded
    @POST("/webcast/openapi/distribution/check_user_live_status/")
    Observable<c<h>> checkRoomLive(@Field("open_user_ids") String str, @Field("distribution_scenes") String str2, @Field("relative_logids") String str3, @Field("is_living") String str4);
}

package com.bytedance.android.livesdk.gift.doodle.api;

import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface DoodleGiftApi {
    @FormUrlEncoded
    @PbRequest(PbRequest.SwitchType.GIFT)
    @POST("/webcast/openapi/gift/send/")
    Observable<d<j>> sendDoodleGift(@Field("gift_id") long j, @Query("room_id") long j2, @Field("compose") String str, @Field("to_open_id") String str2, @Field("send_scene") int i, @Field("to_room_id") long j3);
}

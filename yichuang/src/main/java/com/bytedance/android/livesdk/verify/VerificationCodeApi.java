package com.bytedance.android.livesdk.verify;

import com.bytedance.android.live.network.response.d;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface VerificationCodeApi {
    @FormUrlEncoded
    @POST("/webcast/room/identify_status/")
    Observable<d<Void>> reportVerificationResult(@Field("id") long j, @Field("msg_id") long j2, @Field("status") int i);

    @FormUrlEncoded
    @POST("/webcast/room/identify_code/")
    Observable<d<a>> requestVerificationCode(@Field("anchor_id") String str, @Field("sec_anchor_id") String str2, @Field("room_id") long j);
}

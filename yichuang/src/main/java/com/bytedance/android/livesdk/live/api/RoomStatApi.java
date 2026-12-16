package com.bytedance.android.livesdk.live.api;

import com.bytedance.android.live.network.response.c;
import com.bytedance.android.livesdk.live.model.e;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface RoomStatApi {
    @FormUrlEncoded
    @POST("/webcast/openapi/room/check_alive/")
    Observable<c<e>> checkRoom(@Field("room_ids") String str);
}

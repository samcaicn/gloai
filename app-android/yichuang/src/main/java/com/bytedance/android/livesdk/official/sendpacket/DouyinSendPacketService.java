package com.bytedance.android.livesdk.official.sendpacket;

import com.bytedance.android.live.network.response.d;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface DouyinSendPacketService {
    @POST("/webcast/activity_api/query_rp_delay_time/")
    Observable<d<a>> queryRedPacket(@Query("room_id") long j, @Query("activity_id") String str);

    @POST
    Observable<d<b>> queryTaskStatus(@Url String str, @Query("room_id") long j);

    @POST("/webcast/activity_api/query_rp_delay_time/")
    Observable<d<a>> queryWelfareRedPacket(@Query("room_id") long j, @Query("activity_id") String str);
}

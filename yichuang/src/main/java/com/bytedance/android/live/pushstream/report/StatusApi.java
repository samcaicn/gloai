package com.bytedance.android.live.pushstream.report;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface StatusApi {
    @GET("/webcast/openapi/room/ping/anchor/")
    Observable<com.bytedance.android.live.network.response.d<Void>> sendStatus(@Query("room_id") long j, @Query("status") int i, @Query("stream_id") long j2, @Query("reason_no") int i2, @Query("source") String str);
}

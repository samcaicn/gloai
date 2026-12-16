package com.bytedance.android.live.liveinteract.chatroom.chatroom.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface LogReportApi {
    @POST("/webcast/stats/")
    Observable<d<Object>> logReport(@Query("ssmix") String str, @Body Object obj);
}

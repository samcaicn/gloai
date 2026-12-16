package com.bytedance.android.livesdk.chatroom.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Path;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface RechargeGuideApi {
    @GET("/live/room/{room_id}/notify_first_charge/")
    Observable<d<Object>> notifyAnchor(@Path("room_id") long j);
}

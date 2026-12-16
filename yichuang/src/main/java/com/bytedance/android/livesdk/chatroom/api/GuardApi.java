package com.bytedance.android.livesdk.chatroom.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.model.a;
import com.bytedance.android.livesdk.chatroom.model.e;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface GuardApi {
    @GET("/hotsoon/ward/{anchor_id}/rank/")
    Observable<d<a>> getAnchorGuardInfo(@Path("anchor_id") String str, @Query("offset") long j, @Query("count") long j2);

    @GET("/hotsoon/ward/{anchor_id}/")
    Observable<d<e>> getAudienceGuardInfo(@Path("anchor_id") String str);
}

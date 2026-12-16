package com.bytedance.android.livesdk.chatroom.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface AssetAuthorizeApi {
    @POST("/hotsoon/misc/authorize_assets")
    Observable<d<Object>> agreeAuthorize(@Query("authorize") int i);

    @GET("/hotsoon/misc/assets_authorize_tips")
    Observable<d<Object>> isShowAuthorizeTips();
}

package com.bytedance.android.live.emoji.online;

import com.bytedance.android.live.emoji.online.model.OnlineSmallEmojiResponse;
import com.bytedance.retrofit2.http.GET;
import io.reactivex.Single;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface OnlineEmojiApi {
    @GET("/webcast/openapi/resources/emoji/")
    Single<com.bytedance.android.live.network.response.d<OnlineSmallEmojiResponse>> getSmallEmojiResources();
}

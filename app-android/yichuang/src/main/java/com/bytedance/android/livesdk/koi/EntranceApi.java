package com.bytedance.android.livesdk.koi;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface EntranceApi {
    @GET
    Observable<com.bytedance.android.live.network.response.b<b, Extra>> getKoiEntranceStatus(@Url String str, @Query("room_id") String str2);
}

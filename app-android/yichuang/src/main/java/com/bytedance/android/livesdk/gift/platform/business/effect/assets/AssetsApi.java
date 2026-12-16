package com.bytedance.android.livesdk.gift.platform.business.effect.assets;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface AssetsApi {
    @GET("/webcast/openapi/assets/{panel}/")
    Observable<com.bytedance.android.live.network.response.d<b>> getAssets(@Path("panel") String str, @Query("download_assets_from") int i);
}

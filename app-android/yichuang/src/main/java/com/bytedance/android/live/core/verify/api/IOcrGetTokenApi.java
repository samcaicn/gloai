package com.bytedance.android.live.core.verify.api;

import com.bytedance.android.live.core.verify.responbean.CertificationAuthData;
import com.bytedance.android.live.network.response.d;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IOcrGetTokenApi {
    @GET("/webcast/openapi/certification/auth/")
    Observable<d<CertificationAuthData>> getCertificationEntrance(@Query("open_app_id") int i, @Query("third_user_id") String str, @Query("open_cert_token") String str2, @Query("enter_from") String str3, @Query("byte_scene") String str4, @Query("cert_id") String str5, @Query("real_name") String str6, @Query("skip_record_verify") boolean z);
}

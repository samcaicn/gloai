package com.bytedance.android.live.browser.api;

import com.bytedance.android.live.base.model.user.j;
import com.bytedance.android.live.network.response.d;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Single;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface UploadApi {
    @POST("/webcast/certification/submit_cert_data/")
    Single<d<j>> upload(@Body TypedOutput typedOutput);
}

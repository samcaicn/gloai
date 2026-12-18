package com.bytedance.android.livesdk.feed.tab.api;

import com.bytedance.android.live.network.response.a_;
import com.bytedance.android.livesdk.feed.k_.f;
import com.bytedance.android.livesdk.feed.k_.g;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface FeedTabApi {
    @GET("/webcast/openapi/setting/tab/")
    Observable<a<f, g>> queryTab(@Query("show_location") int i);
}

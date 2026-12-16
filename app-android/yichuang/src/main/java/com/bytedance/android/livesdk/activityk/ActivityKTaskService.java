package com.bytedance.android.livesdk.activityk;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.activityk.model.ActivityKTaskCompleteResult;
import com.bytedance.android.livesdk.activityk.model.ActivityKTaskResult;
import com.bytedance.android.livesdk.activityk.model.ActivityKTaskStateResult;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ActivityKTaskService {
    @POST
    Observable<ActivityKTaskCompleteResult> fetchTaskComplete(@Url String str);

    @GET("/webcast/dtask/luckcat/timing/")
    Observable<d<ActivityKTaskResult>> fetchTaskInfo(@Query("source") String str);

    @GET
    Observable<ActivityKTaskStateResult> fetchTaskState(@Url String str);

    @POST("/webcast/dtask/luckcat/timing/shark/")
    Observable<d<Object>> postShark(@Query("target") String str);
}

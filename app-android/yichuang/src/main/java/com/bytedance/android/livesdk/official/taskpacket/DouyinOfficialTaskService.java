package com.bytedance.android.livesdk.official.taskpacket;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.message.model.df;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface DouyinOfficialTaskService {
    @POST
    Observable<d<df>> queryTaskStatus(@Url String str, @Query("only_task") boolean z, @Query("anchor_id") String str2);
}

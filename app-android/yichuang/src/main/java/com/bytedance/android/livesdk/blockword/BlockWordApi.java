package com.bytedance.android.livesdk.blockword;

import com.bytedance.android.live.network.response.b;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Metadata;

/* compiled from: BlockWordApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\t\u001a\u00020\nH'J4\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\f\u001a\u00020\r2\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\t\u001a\u00020\nH'J0\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f0\u00032\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\t\u001a\u00020\nH'¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/blockword/BlockWordApi;", "", "addBlockWord", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/blockword/model/BlockWordAddResponse;", "wordStr", "", "openId", "roomId", "", "deleteBlockWord", "id", "", "getBlockWord", "Lcom/bytedance/android/live/network/response/BaseResponse;", "Lcom/bytedance/android/livesdk/blockword/model/BlockWordGetResponse;", "Lcom/bytedance/android/livesdk/blockword/model/BlockWordListExtra;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface BlockWordApi {
    @GET("/webcast/openapi/room/add_sensitive_word/")
    Observable<d<Object>> addBlockWord(@Query("word") String wordStr, @Query("anchor_open_id") String openId, @Query("room_id") long roomId);

    @GET("/webcast/openapi/room/del_sensitive_word/")
    Observable<d<Object>> deleteBlockWord(@Query("word_id") int id, @Query("anchor_open_id") String openId, @Query("room_id") long roomId);

    @GET("/webcast/openapi/room/get_sensitive_word/")
    Observable<b<Object, Object>> getBlockWord(@Query("anchor_open_id") String openId, @Query("room_id") long roomId);
}

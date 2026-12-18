package com.bytedance.android.livesdk.kickout.api;

import com.bytedance.android.live.network.response.b;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.kickout.b_.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Metadata;

/* compiled from: BannedApiV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\tH'J8\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\tH'J8\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\tH'J4\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0011\u001a\u00020\u00122\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0012H'J4\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0011\u001a\u00020\u00122\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0012H'¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/kickout/api/BannedApiV2;", "", "getBannedTalkList", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/BaseResponse;", "Lcom/bytedance/android/livesdk/kickout/model/BannedUserListExtra;", "roomId", "", "count", "", "offset", "getBannedTalkList2", "Lcom/bytedance/android/livesdk/kickout/model/BannedTalkListExtra;", "getKickedOutList", "kickOut", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "uid", "", "unionUid", "unKickOut", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface BannedApiV2 {
    @GET("/webcast/openapi/room/silence/list/")
    Observable<b<Object, a>> getBannedTalkList(@Query("room_id") long roomId, @Query("count") int count, @Query("offset") int offset);

    @GET("/webcast/openapi/room/silence/list/")
    Observable<b<Object, Object>> getBannedTalkList2(@Query("room_id") long roomId, @Query("count") int count, @Query("offset") int offset);

    @GET("/webcast/openapi/room/kick/list/")
    Observable<b<Object, a>> getKickedOutList(@Query("room_id") long roomId, @Query("count") int count, @Query("offset") int offset);

    @GET("/webcast/openapi/room/kick/user/")
    Observable<d<Void>> kickOut(@Query("room_id") long roomId, @Query("kick_open_id") String uid, @Query("kick_union_id") String unionUid);

    @GET("/webcast/openapi/room/unkick/user/")
    Observable<d<Void>> unKickOut(@Query("room_id") long roomId, @Query("kick_open_id") String uid, @Query("kick_union_id") String unionUid);
}

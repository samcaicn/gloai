package com.bytedance.android.livesdk.broadcast.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livesdk.broadcast.lottery.model.GetLotteryResult;
import com.bytedance.android.livesdk.broadcast.lottery.model.GetLotteryUserResult;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryConfigResult;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryInfoResult;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Metadata;

/* compiled from: LotteryRetrofitApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001Jp\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\u00072\b\b\u0001\u0010\f\u001a\u00020\u00072\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H'J \u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00040\u00032\b\b\u0001\u0010\b\u001a\u00020\u0007H'J*\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00040\u00032\b\b\u0001\u0010\u0016\u001a\u00020\u00112\b\b\u0001\u0010\u0017\u001a\u00020\u0011H'J*\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u00032\b\b\u0001\u0010\u0019\u001a\u00020\u00072\b\b\u0001\u0010\u001a\u001a\u00020\u0011H'J*\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00040\u00032\b\b\u0001\u0010\u0019\u001a\u00020\u00072\b\b\u0001\u0010\u001d\u001a\u00020\u0011H'¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/api/LotteryRetrofitApi;", "", "createLottery", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/GetLotteryResult;", "ownerType", "", "roomId", "prizeType", "prizeCount", "luckyCount", "countDown", IHostShare.ShareType.COMMAND, "", "conditions", "minFansLevel", "", "fetchLotteryConfig", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryConfigResult;", "fetchLotteryHistory", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfoResult;", "count", "offset", "fetchLotteryInfo", "lotteryId", "queryFrom", "fetchLotteryUserInfo", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/GetLotteryUserResult;", "scene", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface LotteryRetrofitApi {
    @POST("/webcast/lottery/melon/create_lottery/")
    Observable<d<GetLotteryResult>> createLottery(@Query("owner_type") long ownerType, @Query("room_id") long roomId, @Query("prize_type") long prizeType, @Query("prize_count") long prizeCount, @Query("lucky_count") long luckyCount, @Query("count_down") long countDown, @Query("command") String command, @Query("conditions") String conditions, @Query("min_fans_level") int minFansLevel);

    @GET("/webcast/lottery/melon/lottery_config/")
    Observable<d<LotteryConfigResult>> fetchLotteryConfig(@Query("room_id") long roomId);

    @GET("/webcast/lottery/melon/lottery_history/")
    Observable<d<LotteryInfoResult>> fetchLotteryHistory(@Query("count") int count, @Query("offset") int offset);

    @GET("/webcast/lottery/melon/lottery_info/")
    Observable<d<GetLotteryResult>> fetchLotteryInfo(@Query("lottery_id") long lotteryId, @Query("query_from") int queryFrom);

    @GET("/webcast/lottery/melon/check_user_right/")
    Observable<d<GetLotteryUserResult>> fetchLotteryUserInfo(@Query("lottery_id") long lotteryId, @Query("scene") int scene);
}

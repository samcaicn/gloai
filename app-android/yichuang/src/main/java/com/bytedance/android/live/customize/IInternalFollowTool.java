package com.bytedance.android.live.customize;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.j;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: IInternalFollowTool.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0004H&J4\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH&J4\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\rH&J\u001c\u0010\u0012\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H&J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0016H&J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0007H&¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/live/customize/IInternalFollowTool;", "Lcom/bytedance/android/live/base/IService;", "getUnFollowDialogText", "Lio/reactivex/Observable;", "", "openUserId", "makeFollowByRoom", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "context", "Landroid/content/Context;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "paramBuilder", "Lkotlin/Function1;", "", "Lcom/bytedance/android/livesdk/user/FollowParams;", "makeUnFollowByRoom", "Lcom/bytedance/android/livesdk/user/UnFollowParams;", "shouldTreatAsFollowed", "followPair", "showFollowSyncDialog", "logExtra", "", "showToastWithFollowStateSyncCheck", "", "liveroom-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IInternalFollowTool extends IService {
    Observable<String> getUnFollowDialogText(String openUserId);

    Observable<FollowPair> makeFollowByRoom(Context context, Room room, Function1<? super Boolean, ? extends b> paramBuilder);

    Observable<FollowPair> makeUnFollowByRoom(Context context, Room room, Function1<? super Boolean, ? extends j> paramBuilder);

    boolean shouldTreatAsFollowed(Room room, FollowPair followPair);

    Observable<Boolean> showFollowSyncDialog(Context context, Map<String, String> logExtra);

    void showToastWithFollowStateSyncCheck(Context context, Room room, FollowPair followPair);
}

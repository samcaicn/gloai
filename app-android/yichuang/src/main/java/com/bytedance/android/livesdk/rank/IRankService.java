package com.bytedance.android.livesdk.rank;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.live.datacontext.DataContext;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IRankService extends IService {
    public static final String KEY_RANK_ENTRANCE_DISPLAY_KTV = "key_rank_entrance_display_ktv";
    public static final int WIDGET_LANDSCAPE_RANK_INFO = 5;
    public static final int WIDGET_TYPE_HOUR_RANK = 0;
    public static final int WIDGET_TYPE_HOUR_RANK_NEW_STYLE = 3;
    public static final int WIDGET_TYPE_VERTICAL_RANK = 8;
    public static final int WIDGET_TYPE_WATCH_USER_RANK = 1;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface WidgetType {
    }

    DialogFragment getLinkerRankDialog(Activity activity, com.bytedance.ies.sdk.widgets.a aVar, com.bytedance.android.livesdk.rank.model.e eVar, User user);

    DialogFragment getLynxRankDialog(com.bytedance.ies.sdk.widgets.a aVar, int i, Room room, long j, Function1<Integer, Void> function1);

    com.bytedance.android.livesdk.LiveDialogFragment getLynxUserRankDialog(int i, Room room, String str, long j, Function1<Integer, Void> function1);

    b getRankMonitor();

    Class<? extends LiveRecyclableWidget> getRankWidget(int i, com.bytedance.ies.sdk.widgets.a aVar);

    com.bytedance.android.livesdk.chatroom.presenter.n<e> getWatchUserPresenter();

    void jump2Room(Activity activity, com.bytedance.ies.sdk.widgets.a aVar, String str, String str2, String str3, long[] jArr, long j, int i, c cVar);

    IRankContext provideRankContext(DataContext dataContext);

    void showAnnieHourRankDialog(Context context, com.bytedance.ies.sdk.widgets.a aVar, int i, Room room, boolean z, boolean z2, long j, Map<String, Object> map, Function1<Integer, Void> function1);

    void showAnnieRankDialog(Context context, String str, int i, Room room, String str2, long j, Function1<Integer, Void> function1, DialogInterface.OnDismissListener onDismissListener, boolean z);
}

package com.bytedance.android.openbroadcast.wrapper;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.android.live.base.api.IBroadcastLocationViewWrapper;
import com.bytedance.android.live.base.api.ILiveOuterBroadcastViewWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.CamTypeWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.EndLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.LiveAngleWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.RoomStatusRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.SendStatusRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.StartLiveRespWrapper;
import com.bytedance.geckox.Constants;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: IBroadcastApiWrapper.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 -2\u00020\u0001:\u0001-J.\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&J\u001a\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&J\b\u0010\u001a\u001a\u00020\rH&J\u0017\u0010\u001b\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J$\u0010\u001f\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020!H&J,\u0010\"\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020#H'J,\u0010$\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020%H'JD\u0010$\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010'2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020%H'J\u0012\u0010(\u001a\u0004\u0018\u00010 2\u0006\u0010)\u001a\u00020\u001dH&J\u0018\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020!H&J\u0018\u0010*\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020%H'J0\u0010*\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010'2\u0006\u0010\n\u001a\u00020%H'J\u0014\u0010+\u001a\u0004\u0018\u00010,2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&¨\u0006."}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastApiWrapper;", "", "createBroadcastView", "Lcom/bytedance/android/live/base/api/ILiveOuterBroadcastViewWrapper;", "activity", "Landroid/app/Activity;", "liveAngle", "Lcom/bytedance/android/openbroadcast/wrapper/model/LiveAngleWrapper;", "camType", "Lcom/bytedance/android/openbroadcast/wrapper/model/CamTypeWrapper;", "broadcastCallback", "Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastViewCallbackWrapper;", "exitBroadcastView", "", "getBroadcastLocationView", "Lcom/bytedance/android/live/base/api/IBroadcastLocationViewWrapper;", "getRoomStatus", "Lcom/bytedance/android/openbroadcast/wrapper/model/RoomStatusRespWrapper;", "openRoomId", "", "initBroadcastLocationView", "bundle", "Landroid/os/Bundle;", "pauseBroadcast", "Lcom/bytedance/android/openbroadcast/wrapper/model/SendStatusRespWrapper;", "resumeBroadcast", "showBroadcastView", "showBroadcastViewBg", "show", "", "(Ljava/lang/Boolean;)V", "startBroadcast", "Lcom/bytedance/android/openbroadcast/wrapper/model/StartLiveRespWrapper;", "Lcom/bytedance/android/openbroadcast/wrapper/OnBroadcastCallbackWrapper;", "startBroadcastPage", "Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastRoomCallbackWrapper;", "startBroadcastWithDialog", "Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastDialogCallbackWrapper;", "hostConfigInfo", "", "startGameBroadcast", "liveAgreement", "startGameBroadcastWithDialog", "turnOffBroadcast", "Lcom/bytedance/android/openbroadcast/wrapper/model/EndLiveRespWrapper;", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IBroadcastApiWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.IBroadcastApi";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    ILiveOuterBroadcastViewWrapper createBroadcastView(Activity activity, LiveAngleWrapper liveAngle, CamTypeWrapper camType, IBroadcastViewCallbackWrapper broadcastCallback);

    void exitBroadcastView();

    IBroadcastLocationViewWrapper getBroadcastLocationView();

    RoomStatusRespWrapper getRoomStatus(String openRoomId);

    void initBroadcastLocationView(Activity activity, Bundle bundle);

    SendStatusRespWrapper pauseBroadcast(String openRoomId);

    SendStatusRespWrapper resumeBroadcast(String openRoomId);

    void showBroadcastView();

    void showBroadcastViewBg(Boolean show);

    StartLiveRespWrapper startBroadcast(LiveAngleWrapper liveAngle, CamTypeWrapper camType);

    void startBroadcast(LiveAngleWrapper liveAngle, CamTypeWrapper camType, OnBroadcastCallbackWrapper broadcastCallback);

    void startBroadcastPage(Activity activity, LiveAngleWrapper liveAngle, CamTypeWrapper camType, IBroadcastRoomCallbackWrapper broadcastCallback);

    void startBroadcastWithDialog(Activity activity, LiveAngleWrapper liveAngle, CamTypeWrapper camType, IBroadcastDialogCallbackWrapper broadcastCallback);

    void startBroadcastWithDialog(Activity activity, Map<String, String> hostConfigInfo, LiveAngleWrapper liveAngle, CamTypeWrapper camType, IBroadcastDialogCallbackWrapper broadcastCallback);

    StartLiveRespWrapper startGameBroadcast(boolean liveAgreement);

    void startGameBroadcast(boolean liveAgreement, OnBroadcastCallbackWrapper broadcastCallback);

    void startGameBroadcastWithDialog(Activity activity, IBroadcastDialogCallbackWrapper broadcastCallback);

    void startGameBroadcastWithDialog(Activity activity, Map<String, String> hostConfigInfo, IBroadcastDialogCallbackWrapper broadcastCallback);

    EndLiveRespWrapper turnOffBroadcast(String openRoomId);

    /* compiled from: IBroadcastApiWrapper.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastApiWrapper$Companion;", "", "()V", "BASE_CLASS_NAME", "", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.IBroadcastApi";

        private Companion() {
        }
    }
}

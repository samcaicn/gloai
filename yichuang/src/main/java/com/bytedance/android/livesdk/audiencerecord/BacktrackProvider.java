package com.bytedance.android.livesdk.audiencerecord;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.di.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: BacktrackProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007R*\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@GX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/audiencerecord/BacktrackProvider;", "", "()V", "<set-?>", "Lcom/bytedance/android/livesdk/audiencerecord/BacktrackModuleFactory;", "factory", "getFactory", "()Lcom/bytedance/android/livesdk/audiencerecord/BacktrackModuleFactory;", "setFactory", "(Lcom/bytedance/android/livesdk/audiencerecord/BacktrackModuleFactory;)V", "createBacktrackService", "Lcom/bytedance/android/livesdk/audiencerecord/ILiveBacktrackService;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getAudienceRecordToolbarBehavior", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "activity", "Landroidx/fragment/app/FragmentActivity;", "isPortrait", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.LiveAccessibilityHelper.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BacktrackProvider {
    public static final BacktrackProvider a;
    private static BacktrackModuleFactory b;

    static {
        BacktrackProvider backtrackProvider = new BacktrackProvider();
        a = backtrackProvider;
        b.a().a(backtrackProvider);
    }

    private BacktrackProvider() {
    }

    public final BacktrackModuleFactory a() {
        return b;
    }

    @Inject
    public final void a(BacktrackModuleFactory backtrackModuleFactory) {
        b = (BacktrackModuleFactory) ZeusTransformUtils.wrapperContextForParams(backtrackModuleFactory, BacktrackModuleFactory.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final ILiveBacktrackService a(a aVar, Room room) {
        l.d(aVar, "dataCenter");
        l.d(room, "room");
        BacktrackModuleFactory backtrackModuleFactory = b;
        if (backtrackModuleFactory != null) {
            return backtrackModuleFactory.a(aVar, room);
        }
        return null;
    }

    @JvmStatic
    public static final n.b a(FragmentActivity fragmentActivity, boolean z) {
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        l.d(fragmentActivity2, "activity");
        BacktrackModuleFactory backtrackModuleFactory = b;
        if (backtrackModuleFactory != null) {
            return backtrackModuleFactory.a(fragmentActivity2, z);
        }
        return null;
    }
}

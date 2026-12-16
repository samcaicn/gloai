package com.bytedance.android.livesdk.player.room;

import android.content.Context;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: IRoomPlayer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bJ\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\n\u0010\u0014\u001a\u0004\u0018\u00010\rH&J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&J\u001a\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u0007H&J\b\u0010\n\u001a\u00020\u000bH&¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/player/room/IRoomPlayer;", "", "bindActivityContext", "", "context", "Landroid/content/Context;", "canRemoveFromClientPool", "", "createLivePlayerView", "Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "roomId", "", "createPlayer", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "curBindActivityContext", "getLivePlayerView", "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerView;", "init", Api.COL_PARAM, "Lcom/bytedance/android/livesdk/player/room/IRoomPlayer$InitParams;", "player", "playerConfig", "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;", "resetPlayer", "release", "isEndRoom", "Companion", "InitParams", "live-player-business_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IRoomPlayer {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;
    public static final String TAG_LIFE_CYCLE = "ttlive_logger_player_lifecycle";

    void bindActivityContext(Context context);

    boolean canRemoveFromClientPool(Context context);

    AbsLivePlayerView createLivePlayerView(Context context, long roomId);

    ILivePlayerClient createPlayer();

    Context curBindActivityContext();

    LivePlayerView getLivePlayerView();

    void init(InitParams params);

    ILivePlayerClient player();

    LivePlayerConfig playerConfig();

    void resetPlayer(boolean release, boolean isEndRoom);

    long roomId();

    /* compiled from: IRoomPlayer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/player/room/IRoomPlayer$InitParams;", "", "context", "Landroid/content/Context;", "smoothEnter", "", "reqSmoothLeave", "(Landroid/content/Context;ZZ)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getReqSmoothLeave", "()Z", "setReqSmoothLeave", "(Z)V", "getSmoothEnter", "setSmoothEnter", "live-player-business_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class InitParams {
        private Context context;
        private boolean reqSmoothLeave;
        private boolean smoothEnter;

        public InitParams() {
            this(null, false, false, 7, null);
        }

        public InitParams(Context context, boolean z, boolean z2) {
            this.context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.smoothEnter = z;
            this.reqSmoothLeave = z2;
        }

        public /* synthetic */ InitParams(Context context, boolean z, boolean z2, int i, g gVar) {
            this((i & 1) != 0 ? (Context) ZeusTransformUtils.preCheckCast((Object) null, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
        }

        public final Context getContext() {
            return this.context;
        }

        public final boolean getReqSmoothLeave() {
            return this.reqSmoothLeave;
        }

        public final boolean getSmoothEnter() {
            return this.smoothEnter;
        }

        public final void setContext(Context context) {
            this.context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final void setReqSmoothLeave(boolean z) {
            this.reqSmoothLeave = z;
        }

        public final void setSmoothEnter(boolean z) {
            this.smoothEnter = z;
        }
    }

    /* compiled from: IRoomPlayer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/room/IRoomPlayer$Companion;", "", "()V", "TAG_LIFE_CYCLE", "", "live-player-business_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.room.IRoomPlayer$a, reason: from kotlin metadata */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }
    }
}

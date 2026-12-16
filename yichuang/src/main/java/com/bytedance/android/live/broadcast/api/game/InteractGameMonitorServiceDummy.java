package com.bytedance.android.live.broadcast.api.game;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameMonitorService;
import com.bytedance.android.live.broadcast.api.model.InteractItem;
import com.bytedance.android.live.m.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: InteractGameMonitorServiceDummy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J*\u0010\u000e\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0004H\u0016J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001a\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u0015\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0018\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0010H\u0016J\"\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u0010H\u0016J\u001a\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\"\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001f\u001a\u00020\u0004H\u0016J\u001a\u0010 \u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\"\u0010!\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\"\u001a\u00020#H\u0016J\u001a\u0010$\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\"\u0010%\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001f\u001a\u00020\u0004H\u0016J*\u0010&\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H\u0016J\"\u0010(\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010'\u001a\u00020\u0004H\u0016J\"\u0010)\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\"\u0010,\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\"\u0010-\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\"\u0010.\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\"\u0010/\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J \u00100\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u00101\u001a\u00020#H\u0016J\b\u00102\u001a\u00020\u0006H\u0016¨\u00063"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/game/InteractGameMonitorServiceDummy;", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/IInteractGameMonitorService;", "()V", "generateCurrentGameIdentifier", "", "logEffectGameEnd", "", NotificationCompat.CATEGORY_STATUS, "", "gameItem", "Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "logEffectGameGuideVideoClick", "logEffectGameGuideVideoShow", "logEffectGameMusicShow", "logEffectGameResourceLoadError", "startLoadTime", "", "errorCode", "errorMsg", "logEffectGameResourceLoadSuccess", "logEffectGameSelectMusic", "logEffectGameStart", "logFetchInteractItemList", "duration", "logFetchInteractItemListError", "throwable", "", "logGameCountDown", "logGameIntroClick", "logGameIntroShow", "logGameInviteResult", "failedCode", "logGameStartupResult", "logGameStop", "isCutShort", "", "logInteractGameItemClick", "logInteractGamePreCheck", "logSendGameInviteError", "entrance", "logSendGameInviteSuccess", "logWMiniGameFirstFrameReady", "extra", "Lorg/json/JSONObject;", "logWMiniGameInternalExit", "logWMiniGameLiveCoreStartGame", "logWMiniGameNetworkRequest", "logWMiniGamePackageDownloadResult", "logWMiniGamePluginDownload", "isSilentInstall", "recordGameStartTime", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractGameMonitorServiceDummy implements IInteractGameMonitorService {
    public String generateCurrentGameIdentifier() {
        return "";
    }

    public void logEffectGameEnd(int i, InteractItem interactItem) {
    }

    public void logEffectGameGuideVideoClick(int i, InteractItem interactItem) {
    }

    public void logEffectGameGuideVideoShow(int i, InteractItem interactItem) {
    }

    public void logEffectGameMusicShow(int i, InteractItem interactItem) {
    }

    public void logEffectGameResourceLoadError(InteractItem interactItem, long j, int i, String str) {
        l.d(str, "errorMsg");
    }

    public void logEffectGameResourceLoadSuccess(InteractItem interactItem, long j) {
    }

    public void logEffectGameSelectMusic(int i, InteractItem interactItem) {
    }

    public void logEffectGameStart(InteractItem interactItem) {
    }

    public void logFetchInteractItemList(int status, long duration) {
    }

    public void logFetchInteractItemListError(int status, Throwable throwable, long duration) {
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameMonitorService
    public void logGameCountDown(int i, InteractItem interactItem) {
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameMonitorService
    public void logGameIntroClick(int i, InteractItem interactItem) {
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameMonitorService
    public void logGameIntroShow(int i, InteractItem interactItem) {
    }

    public void logGameInviteResult(int i, InteractItem interactItem, String str) {
        l.d(str, "failedCode");
    }

    public void logGameStartupResult(int i, InteractItem interactItem) {
    }

    public void logGameStop(int i, InteractItem interactItem, boolean z) {
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameMonitorService
    public void logInteractGameItemClick(int i, InteractItem interactItem) {
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameMonitorService
    public void logInteractGamePreCheck(int i, InteractItem interactItem, String str) {
        l.d(str, "failedCode");
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameMonitorService
    public void logSendGameInviteError(int i, InteractItem interactItem, String str, String str2) {
        l.d(str, "entrance");
        l.d(str2, "failedCode");
    }

    public void logSendGameInviteSuccess(int i, InteractItem interactItem, String str) {
        l.d(str, "entrance");
    }

    public void logWMiniGameFirstFrameReady(int status, long duration, JSONObject extra) {
    }

    public void logWMiniGameInternalExit(int status, long duration, JSONObject extra) {
    }

    public void logWMiniGameLiveCoreStartGame(int status, long duration, JSONObject extra) {
    }

    public void logWMiniGameNetworkRequest(int status, long duration, JSONObject extra) {
    }

    public void logWMiniGamePackageDownloadResult(int status, long duration, JSONObject extra) {
    }

    public void logWMiniGamePluginDownload(int status, long startLoadTime, boolean isSilentInstall) {
    }

    public void recordGameStartTime() {
    }

    public InteractGameMonitorServiceDummy() {
        e.a(IInteractGameMonitorService.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }
}

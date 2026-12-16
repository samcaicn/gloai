package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Deprecated;
import kotlin.Metadata;

/* compiled from: PlayerClientScene.kt */
@Deprecated(message = "向前兼容暴露, 后续使用 LivePlayerScene")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/PlayerClientScene;", "", "scene", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getScene", "()Ljava/lang/String;", "PREVIEW", "REWARD_AD_PREVIEW", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum PlayerClientScene {
    PREVIEW("preview"),
    REWARD_AD_PREVIEW("reward_ad_preview");

    private final String scene;

    public static PlayerClientScene valueOf(String str) {
        return (PlayerClientScene) ZeusTransformUtils.preCheckCast(Enum.valueOf(PlayerClientScene.class, str), PlayerClientScene.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    PlayerClientScene(String str) {
        this.scene = str;
    }

    public final String getScene() {
        return this.scene;
    }
}

package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: PlayWindowType.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/PlayWindowType;", "", IHostAction.BUNDLE_TITLE, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "TEAM_PLAY", "INTERACTION_PLAY", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum PlayWindowType {
    TEAM_PLAY("一键上车"),
    INTERACTION_PLAY("互动指令");

    private final String d;

    public static PlayWindowType valueOf(String str) {
        return (PlayWindowType) ZeusTransformUtils.preCheckCast(Enum.valueOf(PlayWindowType.class, str), PlayWindowType.class, "com.byted.broadcast.lite");
    }

    PlayWindowType(String str) {
        this.d = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getD() {
        return this.d;
    }
}

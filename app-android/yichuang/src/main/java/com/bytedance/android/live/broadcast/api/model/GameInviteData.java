package com.bytedance.android.live.broadcast.api.model;

import com.bytedance.android.live.broadcast.api.game.interactgame.GameInviteInfo;
import kotlin.Metadata;

/* compiled from: InteractGameClickData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/model/GameInviteData;", "", "isMeSend", "", "sendUid", "", "receiveUid", "inviteInfo", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteInfo;", "(ZLjava/lang/String;Ljava/lang/String;Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteInfo;)V", "getInviteInfo", "()Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteInfo;", "()Z", "getReceiveUid", "()Ljava/lang/String;", "getSendUid", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.model.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GameInviteData {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f2346a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2347b;

    /* renamed from: c, reason: collision with root package name */
    private final String f2348c;
    private final GameInviteInfo d;

    public GameInviteData(boolean z, String str, String str2, GameInviteInfo gameInviteInfo) {
        kotlin.jvm.internal.l.d(str, "sendUid");
        kotlin.jvm.internal.l.d(str2, "receiveUid");
        kotlin.jvm.internal.l.d(gameInviteInfo, "inviteInfo");
        this.f2346a = z;
        this.f2347b = str;
        this.f2348c = str2;
        this.d = gameInviteInfo;
    }
}

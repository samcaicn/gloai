package com.bytedance.android.live.broadcast.api.model;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: InteractGameClickData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/model/InteractGameClickData;", "", "game", "Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "inviteData", "Lcom/bytedance/android/live/broadcast/api/model/GameInviteData;", "(Lcom/bytedance/android/live/broadcast/api/model/InteractItem;Lcom/bytedance/android/live/broadcast/api/model/GameInviteData;)V", "getGame", "()Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "getInviteData", "()Lcom/bytedance/android/live/broadcast/api/model/GameInviteData;", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.model.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractGameClickData {

    /* renamed from: a, reason: collision with root package name */
    private final InteractItem f2354a;

    /* renamed from: b, reason: collision with root package name */
    private final GameInviteData f2355b;

    public InteractGameClickData(InteractItem interactItem, GameInviteData gameInviteData) {
        kotlin.jvm.internal.l.d(interactItem, "game");
        this.f2354a = interactItem;
        this.f2355b = gameInviteData;
    }

    public /* synthetic */ InteractGameClickData(InteractItem interactItem, GameInviteData gameInviteData, int i, kotlin.jvm.internal.g gVar) {
        this(interactItem, (i & 2) != 0 ? (GameInviteData) ZeusTransformUtils.preCheckCast((Object) null, GameInviteData.class, "com.byted.broadcast.lite") : gameInviteData);
    }
}

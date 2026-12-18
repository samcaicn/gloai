package com.bytedance.android.livesdk.chatroom.game;

import android.os.Bundle;
import android.view.View;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ew;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdkapi.depend.model.live.GameExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.GameKind;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.ugc.live.b.a.a_.b;
import com.ss.ugc.live.b.a.c_.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GameInteractionDelegate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/game/GameAudienceInteractionDelegate;", "Lcom/bytedance/android/livesdk/chatroom/game/GameAbsInteractionDelegate;", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "fragmentCallback", "Lcom/bytedance/android/livesdk/chatroom/game/FragmentDelegateCallback;", "(Lcom/bytedance/android/livesdk/chatroom/RoomContext;Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/livesdk/chatroom/game/FragmentDelegateCallback;)V", "isPortraitView", "", "()Z", "prepareWidgets", "", "rootView", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.e.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class GameAudienceInteractionDelegate extends GameAbsInteractionDelegate {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GameAudienceInteractionDelegate(com.bytedance.android.livesdk.chatroom.RoomContext r3, com.bytedance.ies.sdk.widgets.a r4, com.bytedance.android.livesdk.chatroom.game.FragmentDelegateCallback r5) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdk.chatroom.e.a> r0 = com.bytedance.android.livesdk.chatroom.game.FragmentDelegateCallback.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.bytedance.android.livesdk.chatroom.e.a r5 = (com.bytedance.android.livesdk.chatroom.game.FragmentDelegateCallback) r5
            java.lang.String r0 = "roomContext"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "fragmentCallback"
            kotlin.jvm.internal.l.d(r5, r0)
            r2.<init>(r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.game.GameAudienceInteractionDelegate.<init>(com.bytedance.android.livesdk.chatroom.RoomContext, com.bytedance.ies.sdk.widgets.a, com.bytedance.android.livesdk.chatroom.e.a):void");
    }

    @Override // com.bytedance.android.livesdk.chatroom.game.GameAbsInteractionDelegate
    public void a(View view, Bundle bundle) {
        l.d(view, "rootView");
        super.a(view, bundle);
        Room room = (Room) ZeusTransformUtils.preCheckCast(getG().a().a(), Room.class, "com.byted.broadcast.lite");
        GameExtraInfo gameExtraInfo = room.gameExtraInfo;
        if (gameExtraInfo != null) {
            if (!(gameExtraInfo.gameKind == GameKind.WGAMEX.type)) {
                gameExtraInfo = null;
            }
            if (gameExtraInfo != null) {
                d a = ba.a();
                if (a != null) {
                    a.a((b) ZeusTransformUtils.preCheckCast(ew.a(gameExtraInfo), b.class, "com.byted.broadcast.lite"), true);
                }
                room.gameExtraInfo = (GameExtraInfo) ZeusTransformUtils.preCheckCast((Object) null, GameExtraInfo.class, "com.byted.broadcast.lite");
            }
        }
    }
}

package com.bytedance.android.livesdk.chatroom.barrage;

import android.view.View;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.barrage.ViewWrapperBarrage;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LandscapeBarrageFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/barrage/GiftDanmakuBarrage;", "Lcom/ss/ugc/live/barrage/barrage/ViewWrapperBarrage;", "Lcom/bytedance/android/livesdk/chatroom/barrage/IGiftBarrage;", "view", "Landroid/view/View;", "config", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;", "(Landroid/view/View;Lcom/ss/ugc/live/barrage/barrage/AbsBarrage$Config;)V", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.barrage.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftDanmakuBarrage extends g implements IGiftBarrage {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftDanmakuBarrage(View view, a.b bVar) {
        super(view, bVar);
        l.d(view, "view");
        l.d(bVar, "config");
    }
}

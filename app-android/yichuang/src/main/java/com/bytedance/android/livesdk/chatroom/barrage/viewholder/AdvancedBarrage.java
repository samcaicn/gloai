package com.bytedance.android.livesdk.chatroom.barrage.viewholder;

import android.view.View;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.setting.PrivilegeDanmakuSettingConfig;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.barrage.MultilineBarrage;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: AdvancedBarrageViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\u0007H\u0016¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/barrage/viewholder/AdvancedBarrage;", "Lcom/ss/ugc/live/barrage/barrage/MultilineBarrage;", "mView", "Lcom/ss/ugc/live/barrage/view/BarrageLayout;", "itemView", "Landroid/view/View;", "isPortrait", "", "danmakuSettingConfig", "Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig;", "(Lcom/ss/ugc/live/barrage/view/BarrageLayout;Landroid/view/View;ZLcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig;)V", "isMultiline", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.barrage.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AdvancedBarrage extends d {
    public boolean a() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedBarrage(BarrageLayout barrageLayout, View view, boolean z, PrivilegeDanmakuSettingConfig privilegeDanmakuSettingConfig) {
        super(view, z ? privilegeDanmakuSettingConfig.getJ() : privilegeDanmakuSettingConfig.getI(), barrageLayout.getWidth(), privilegeDanmakuSettingConfig.getE(), (a.b) null, 16, (g) null);
        l.d(barrageLayout, "mView");
        l.d(view, "itemView");
        l.d(privilegeDanmakuSettingConfig, "danmakuSettingConfig");
    }
}

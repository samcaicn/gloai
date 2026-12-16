package com.bytedance.android.livesdk.barrage;

import android.view.MotionEvent;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.barrage.AvatarAnimationController;
import com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController;
import com.bytedance.android.livesdk.barrage.HeartAnimationController;
import com.bytedance.android.livesdk.barrage.ThankAnimationController;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.Metadata;

/* compiled from: IBarrageService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH&J\u001a\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u000f0\u000e\"\b\b\u0000\u0010\u000f*\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u001aH&J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u001dH&J\b\u0010\u001e\u001a\u00020\u001fH&J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H&J\b\u0010&\u001a\u00020'H&J\b\u0010(\u001a\u00020\u001fH&J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0003H&J\u0010\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020.H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006/"}, d2 = {"Lcom/bytedance/android/livesdk/barrage/IBarrageService;", "Lcom/bytedance/android/live/base/IService;", "diggCount", "", "getDiggCount", "()I", "digging", "", "getDigging", "()Z", "onDiggTap", "event", "Landroid/view/MotionEvent;", "provideDigg2Widget", "Ljava/lang/Class;", "T", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "provideDiggAvatarAnimationController", "Lcom/bytedance/android/livesdk/barrage/AvatarAnimationController;", "initializer", "Lcom/bytedance/android/livesdk/barrage/AvatarAnimationController$Initializer;", "provideDiggCountFlipperLayoutController", "Lcom/bytedance/android/livesdk/barrage/DiggCountFlipperLayoutController;", "Lcom/bytedance/android/livesdk/barrage/DiggCountFlipperLayoutController$Initializer;", "provideDiggHeartAnimationController", "Lcom/bytedance/android/livesdk/barrage/HeartAnimationController;", "Lcom/bytedance/android/livesdk/barrage/HeartAnimationController$Initializer;", "provideDiggThankAnimationController", "Lcom/bytedance/android/livesdk/barrage/ThankAnimationController;", "Lcom/bytedance/android/livesdk/barrage/ThankAnimationController$Initializer;", "provideLandscapeGiftBarrageWidget", "Lcom/bytedance/ies/sdk/widgets/Widget;", "provideNewBarrageSettingDialog", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "listener", "Lcom/bytedance/android/livesdk/official/OfficialBarrageSettingListener;", "provideNewBarrageWidget", "Lcom/bytedance/android/livesdk/barrage/IBarrageWidget;", "provideNewOBSBarrageWidget", "setInteractionVisibility", "", "visibility", "shouldShowLikeTextMessage", "diggMessage", "Lcom/bytedance/android/livesdk/message/model/DiggMessage;", "livebarrage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.barrage.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IBarrageService extends IService {
    boolean getDigging();

    boolean onDiggTap(MotionEvent event);

    <T extends LiveRecyclableWidget> Class<? extends T> provideDigg2Widget();

    AvatarAnimationController provideDiggAvatarAnimationController(AvatarAnimationController.a aVar);

    DiggCountFlipperLayoutController provideDiggCountFlipperLayoutController(DiggCountFlipperLayoutController.a aVar);

    HeartAnimationController provideDiggHeartAnimationController(HeartAnimationController.a aVar);

    ThankAnimationController provideDiggThankAnimationController(ThankAnimationController.a aVar);

    Widget provideLandscapeGiftBarrageWidget();

    IBarrageWidget provideNewBarrageWidget();

    void setInteractionVisibility(int visibility);
}

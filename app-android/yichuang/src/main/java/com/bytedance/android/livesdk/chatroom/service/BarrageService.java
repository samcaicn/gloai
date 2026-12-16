package com.bytedance.android.livesdk.chatroom.service;

import android.app.Dialog;
import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.barrage.AvatarAnimationController;
import com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController;
import com.bytedance.android.livesdk.barrage.HeartAnimationController;
import com.bytedance.android.livesdk.barrage.IBarrageService;
import com.bytedance.android.livesdk.barrage.IBarrageWidget;
import com.bytedance.android.livesdk.barrage.ThankAnimationController;
import com.bytedance.android.livesdk.chatroom.viewmodule.BarrageWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.LandscapeDanmakuBarrageWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.DiggWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.AvatarAnimationControllerImpl;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.DiggCountFlipperLayoutControllerImpl;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.HeartAnimationControllerImpl;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.ThankAnimationControllerImpl;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ae;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BarrageService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00100\u000f\"\b\b\u0000\u0010\u0010*\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\u0018\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020 H\u0016J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0004H\u0016J\u0010\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020/H\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u00060"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/service/BarrageService;", "Lcom/bytedance/android/livesdk/barrage/IBarrageService;", "()V", "diggCount", "", "getDiggCount", "()I", "digging", "", "getDigging", "()Z", "onDiggTap", "event", "Landroid/view/MotionEvent;", "provideDigg2Widget", "Ljava/lang/Class;", "T", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "provideDiggAvatarAnimationController", "Lcom/bytedance/android/livesdk/barrage/AvatarAnimationController;", "initializer", "Lcom/bytedance/android/livesdk/barrage/AvatarAnimationController$Initializer;", "provideDiggCountFlipperLayoutController", "Lcom/bytedance/android/livesdk/barrage/DiggCountFlipperLayoutController;", "Lcom/bytedance/android/livesdk/barrage/DiggCountFlipperLayoutController$Initializer;", "provideDiggHeartAnimationController", "Lcom/bytedance/android/livesdk/barrage/HeartAnimationController;", "Lcom/bytedance/android/livesdk/barrage/HeartAnimationController$Initializer;", "provideDiggThankAnimationController", "Lcom/bytedance/android/livesdk/barrage/ThankAnimationController;", "Lcom/bytedance/android/livesdk/barrage/ThankAnimationController$Initializer;", "provideLandscapeGiftBarrageWidget", "Lcom/bytedance/ies/sdk/widgets/Widget;", "provideNewBarrageSettingDialog", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "listener", "Lcom/bytedance/android/livesdk/official/OfficialBarrageSettingListener;", "provideNewBarrageWidget", "Lcom/bytedance/android/livesdk/barrage/IBarrageWidget;", "provideNewOBSBarrageWidget", "setInteractionVisibility", "", "visibility", "shouldShowLikeTextMessage", "diggMessage", "Lcom/bytedance/android/livesdk/message/model/DiggMessage;", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BarrageService implements IBarrageService {
    public BarrageService() {
        e.a((Class<IService>) IBarrageService.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.barrage.IBarrageService
    public boolean getDigging() {
        DiggWidget a = BarrageInternalService.a.a();
        if (a != null) {
            return a.b();
        }
        return false;
    }

    public int getDiggCount() {
        DiggWidget a = BarrageInternalService.a.a();
        if (a != null) {
            return a.getW();
        }
        return 0;
    }

    public Widget provideNewOBSBarrageWidget() {
        return (Widget) ZeusTransformUtils.preCheckCast(new LandscapeDanmakuBarrageWidget(), Widget.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.barrage.IBarrageService
    public IBarrageWidget provideNewBarrageWidget() {
        return (IBarrageWidget) ZeusTransformUtils.preCheckCast(new BarrageWidget(), IBarrageWidget.class, "com.byted.broadcast.lite");
    }

    public Dialog provideNewBarrageSettingDialog(Context context, com.bytedance.android.livesdk.official.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.official.a aVar2 = (com.bytedance.android.livesdk.official.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.official.a.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(aVar2, "listener");
        return (Dialog) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.barrage.a(context2, aVar2), Dialog.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.barrage.IBarrageService
    public Widget provideLandscapeGiftBarrageWidget() {
        return (Widget) ZeusTransformUtils.preCheckCast(new LandscapeDanmakuBarrageWidget(), Widget.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.barrage.IBarrageService
    public <T extends LiveRecyclableWidget> Class<T> provideDigg2Widget() {
        return DiggWidget.class;
    }

    @Override // com.bytedance.android.livesdk.barrage.IBarrageService
    public boolean onDiggTap(MotionEvent event) {
        l.d(event, "event");
        return BarrageInternalService.a.a(event);
    }

    @Override // com.bytedance.android.livesdk.barrage.IBarrageService
    public void setInteractionVisibility(int visibility) {
        DiggWidget a = BarrageInternalService.a.a();
        if (a != null) {
            a.a(visibility);
        }
    }

    @Override // com.bytedance.android.livesdk.barrage.IBarrageService
    public AvatarAnimationController provideDiggAvatarAnimationController(AvatarAnimationController.a aVar) {
        AvatarAnimationController.a aVar2 = (AvatarAnimationController.a) ZeusTransformUtils.wrapperContextForParams(aVar, AvatarAnimationController.a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "initializer");
        return (AvatarAnimationController) ZeusTransformUtils.preCheckCast(new AvatarAnimationControllerImpl(aVar2), AvatarAnimationController.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.barrage.IBarrageService
    public HeartAnimationController provideDiggHeartAnimationController(HeartAnimationController.a aVar) {
        HeartAnimationController.a aVar2 = (HeartAnimationController.a) ZeusTransformUtils.wrapperContextForParams(aVar, HeartAnimationController.a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "initializer");
        return (HeartAnimationController) ZeusTransformUtils.preCheckCast(new HeartAnimationControllerImpl(aVar2), HeartAnimationController.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.barrage.IBarrageService
    public ThankAnimationController provideDiggThankAnimationController(ThankAnimationController.a aVar) {
        ThankAnimationController.a aVar2 = (ThankAnimationController.a) ZeusTransformUtils.wrapperContextForParams(aVar, ThankAnimationController.a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "initializer");
        return (ThankAnimationController) ZeusTransformUtils.preCheckCast(new ThankAnimationControllerImpl(aVar2), ThankAnimationController.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.barrage.IBarrageService
    public DiggCountFlipperLayoutController provideDiggCountFlipperLayoutController(DiggCountFlipperLayoutController.a aVar) {
        DiggCountFlipperLayoutController.a aVar2 = (DiggCountFlipperLayoutController.a) ZeusTransformUtils.wrapperContextForParams(aVar, DiggCountFlipperLayoutController.a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "initializer");
        return (DiggCountFlipperLayoutController) ZeusTransformUtils.preCheckCast(new DiggCountFlipperLayoutControllerImpl(aVar2), DiggCountFlipperLayoutController.class, "com.byted.broadcast.lite");
    }

    public boolean shouldShowLikeTextMessage(ae aeVar) {
        l.d(aeVar, "diggMessage");
        DiggWidget a = BarrageInternalService.a.a();
        if (a != null) {
            return a.a(aeVar);
        }
        return false;
    }
}

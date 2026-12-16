package com.bytedance.android.livesdk.chatroom.service;

import android.view.MotionEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.DiggWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.AvatarAnimationControllerImpl;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.DiggCountFlipperLayoutControllerImpl;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.HeartAnimationControllerImpl;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.ThankAnimationControllerImpl;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BarrageInternalService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/service/BarrageInternalService;", "", "()V", "avatarAnimationController", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/AvatarAnimationControllerImpl;", "getAvatarAnimationController", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/AvatarAnimationControllerImpl;", "setAvatarAnimationController", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/AvatarAnimationControllerImpl;)V", "diggCountFlipperLayoutController", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/DiggCountFlipperLayoutControllerImpl;", "getDiggCountFlipperLayoutController", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/DiggCountFlipperLayoutControllerImpl;", "setDiggCountFlipperLayoutController", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/DiggCountFlipperLayoutControllerImpl;)V", "diggWidget", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget;", "getDiggWidget", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget;", "setDiggWidget", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget;)V", "heartAnimationController", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl;", "getHeartAnimationController", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl;", "setHeartAnimationController", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl;)V", "thankAnimationController", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl;", "getThankAnimationController", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl;", "setThankAnimationController", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl;)V", "onDiggTap", "", "event", "Landroid/view/MotionEvent;", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.service.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BarrageInternalService {
    public static final BarrageInternalService a = new BarrageInternalService();
    private static DiggWidget b;
    private static AvatarAnimationControllerImpl c;
    private static HeartAnimationControllerImpl d;
    private static ThankAnimationControllerImpl e;
    private static DiggCountFlipperLayoutControllerImpl f;

    private BarrageInternalService() {
    }

    public final DiggWidget a() {
        return b;
    }

    public final void a(DiggWidget diggWidget) {
        b = diggWidget;
    }

    public final void a(AvatarAnimationControllerImpl avatarAnimationControllerImpl) {
        c = avatarAnimationControllerImpl;
    }

    public final AvatarAnimationControllerImpl b() {
        return c;
    }

    public final void a(HeartAnimationControllerImpl heartAnimationControllerImpl) {
        d = heartAnimationControllerImpl;
    }

    public final HeartAnimationControllerImpl c() {
        return d;
    }

    public final void a(ThankAnimationControllerImpl thankAnimationControllerImpl) {
        e = thankAnimationControllerImpl;
    }

    public final ThankAnimationControllerImpl d() {
        return e;
    }

    public final void a(DiggCountFlipperLayoutControllerImpl diggCountFlipperLayoutControllerImpl) {
        f = diggCountFlipperLayoutControllerImpl;
    }

    public final DiggCountFlipperLayoutControllerImpl e() {
        return f;
    }

    public final boolean a(MotionEvent motionEvent) {
        l.d(motionEvent, "event");
        DiggWidget diggWidget = b;
        if (diggWidget != null) {
            return diggWidget.a(motionEvent);
        }
        return false;
    }
}

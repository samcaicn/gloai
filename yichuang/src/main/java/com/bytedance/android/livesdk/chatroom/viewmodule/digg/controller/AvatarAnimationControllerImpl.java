package com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.barrage.AvatarAnimationController;
import com.bytedance.android.livesdk.chatroom.service.BarrageInternalService;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.DiggWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.AvatarScaleView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: AvatarAnimationControllerImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 !2\u00020\u0001:\u0001!B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\bJ\u0006\u0010\u0016\u001a\u00020\nJ\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0013H\u0016J\u0006\u0010\u001b\u001a\u00020\u0013J \u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\bH\u0016J\b\u0010 \u001a\u00020\u0013H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/AvatarAnimationControllerImpl;", "Lcom/bytedance/android/livesdk/barrage/AvatarAnimationController;", "initializer", "Lcom/bytedance/android/livesdk/barrage/AvatarAnimationController$Initializer;", "(Lcom/bytedance/android/livesdk/barrage/AvatarAnimationController$Initializer;)V", "anchorAvatarBitmap", "Landroid/graphics/Bitmap;", "anchorAvatarHeight", "", "anchorAvatarPositionOnScreen", "Landroid/graphics/PointF;", "anchorAvatarWidth", "avatarScaleView", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/AvatarScaleView;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "heartFlowLottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "animateAvatarScale", "", "animateHeartLottie", "count", "getAvatarPoint", "init", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "load", "resetStatesToNormal", "setAnchorAvatarPositionOnScreen", "point", "width", "height", "unload", "Companion", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AvatarAnimationControllerImpl extends AvatarAnimationController {

    @Deprecated
    public static final a a = new a(null);
    private static final int i = an.a(48.0f);
    private final CompositeDisposable b;
    private AvatarScaleView c;
    private LottieAnimationView d;
    private Bitmap e;
    private PointF f;
    private int g;
    private int h;

    /* compiled from: AvatarAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Bitmap> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
        }

        public final void a(Bitmap bitmap) {
            AvatarAnimationControllerImpl avatarAnimationControllerImpl = AvatarAnimationControllerImpl.this;
            DiggWidget.a aVar = DiggWidget.a;
            l.b(bitmap, "it");
            avatarAnimationControllerImpl.e = DiggWidget.a.a(aVar, bitmap, 0, false, 6, null);
        }
    }

    /* compiled from: AvatarAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        public static final c a = new c();

        c() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AvatarAnimationControllerImpl(com.bytedance.android.livesdk.barrage.AvatarAnimationController.a r3) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdk.barrage.a$a> r0 = com.bytedance.android.livesdk.barrage.AvatarAnimationController.a.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.livesdk.barrage.a$a r3 = (com.bytedance.android.livesdk.barrage.AvatarAnimationController.a) r3
            java.lang.String r0 = "initializer"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.b = r3
            android.graphics.PointF r3 = new android.graphics.PointF
            r3.<init>()
            r2.f = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.AvatarAnimationControllerImpl.<init>(com.bytedance.android.livesdk.barrage.a$a):void");
    }

    @Override // com.bytedance.android.livesdk.barrage.AvatarAnimationController
    public void a(PointF pointF, int i2, int i3) {
        l.d(pointF, "point");
        this.f = pointF;
        this.g = i2;
        this.h = i3;
    }

    @Override // com.bytedance.android.livesdk.barrage.BaseController
    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(aVar, "dataCenter");
        FrameLayout provideContainer = getA().provideContainer();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(provideContainer.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "context");
        AvatarScaleView avatarScaleView = new AvatarScaleView(context);
        View view = (View) ZeusTransformUtils.preCheckCast(avatarScaleView, View.class, "com.byted.broadcast.lite");
        int i2 = i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i2);
        layoutParams.gravity = 17;
        provideContainer.addView(view, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        this.c = avatarScaleView;
        LottieAnimationView lottieAnimationView = new LottieAnimationView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(provideContainer.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        lottieAnimationView.setAnimation("digg_heart/data.json");
        lottieAnimationView.setImageAssetsFolder("digg_heart/images");
        provideContainer.addView((View) ZeusTransformUtils.preCheckCast(lottieAnimationView, View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        this.d = lottieAnimationView;
    }

    @Override // com.bytedance.android.livesdk.barrage.BaseController
    public void b() {
        User owner;
        ImageModel avatarThumb;
        Observable<Bitmap> a2;
        Observable observeOn;
        Disposable subscribe;
        BarrageInternalService.a.a((AvatarAnimationControllerImpl) ZeusTransformUtils.preCheckCast(this, AvatarAnimationControllerImpl.class, "com.byted.broadcast.lite"));
        IService a3 = e.a(m.class);
        l.b(a3, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a3, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom == null || (owner = currentRoom.getOwner()) == null || (avatarThumb = owner.getAvatarThumb()) == null || (a2 = com.bytedance.android.livesdk.chatroom.utils.l.a(avatarThumb)) == null || (observeOn = a2.observeOn(AndroidSchedulers.mainThread())) == null || (subscribe = observeOn.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite"))) == null) {
            return;
        }
        this.b.add(subscribe);
    }

    @Override // com.bytedance.android.livesdk.barrage.BaseController
    public void c() {
        BarrageInternalService.a.a((AvatarAnimationControllerImpl) ZeusTransformUtils.preCheckCast((Object) null, AvatarAnimationControllerImpl.class, "com.byted.broadcast.lite"));
        f();
        this.b.clear();
    }

    public final void e() {
        Bitmap bitmap = this.e;
        if (bitmap != null) {
            AvatarScaleView avatarScaleView = this.c;
            if (avatarScaleView == null) {
                l.c("avatarScaleView");
            }
            avatarScaleView.setVisibility(0);
            avatarScaleView.a(bitmap);
        }
    }

    public final void a(int i2) {
        AvatarScaleView avatarScaleView = this.c;
        if (avatarScaleView == null) {
            l.c("avatarScaleView");
        }
        if (avatarScaleView.getG()) {
            return;
        }
        LottieAnimationView lottieAnimationView = this.d;
        if (lottieAnimationView == null) {
            l.c("heartFlowLottieView");
        }
        if (lottieAnimationView.isAnimating()) {
            return;
        }
        e();
        LottieAnimationView lottieAnimationView2 = this.d;
        if (lottieAnimationView2 == null) {
            l.c("heartFlowLottieView");
        }
        lottieAnimationView2.setVisibility(0);
        lottieAnimationView2.playAnimation();
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("bonus_type", "small");
        h.a().a("livesdk_like_bonus_effect_show", map, new Object[]{Room.class, s.class});
    }

    public final void f() {
        AvatarScaleView avatarScaleView = this.c;
        if (avatarScaleView == null) {
            l.c("avatarScaleView");
        }
        avatarScaleView.setVisibility(8);
        avatarScaleView.a();
        LottieAnimationView lottieAnimationView = this.d;
        if (lottieAnimationView == null) {
            l.c("heartFlowLottieView");
        }
        lottieAnimationView.setVisibility(8);
        lottieAnimationView.cancelAnimation();
    }

    public final PointF g() {
        PointF pointF = this.f;
        return new PointF(pointF.x + (this.g / 2), pointF.y);
    }

    /* compiled from: AvatarAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/AvatarAnimationControllerImpl$Companion;", "", "()V", "AVATAR_SCALE_VIEW_SIZE", "", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}

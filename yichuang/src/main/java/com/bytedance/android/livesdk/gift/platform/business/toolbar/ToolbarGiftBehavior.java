package com.bytedance.android.livesdk.gift.platform.business.toolbar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.bg;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IAnimatedButtonController;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconGrayCommand;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.view.IWebpAnimationView;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: ToolbarGiftBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020*H\u0002J\u0018\u0010+\u001a\n -*\u0004\u0018\u00010,0,2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0018\u0010.\u001a\n -*\u0004\u0018\u00010,0,2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0018\u0010/\u001a\n -*\u0004\u0018\u00010,0,2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u00100\u001a\u00020*2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0012\u00101\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\u0012\u00102\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\u001a\u00103\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J \u00104\u001a\u00020*2\u0016\u00105\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u000106H\u0002J0\u00107\u001a\u00020*2\u0016\u00105\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u0001062\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u0018H\u0002J\u0012\u0010;\u001a\u00020*2\b\u0010<\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010=\u001a\u00020*2\b\u0010>\u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010?\u001a\u00020*2\u0006\u0010'\u001a\u00020@H\u0016J\u0018\u0010A\u001a\u00020*2\u0006\u0010%\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010B\u001a\u00020*2\u0006\u0010%\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010C\u001a\u00020*2\u0006\u0010D\u001a\u00020$H\u0016J\b\u0010E\u001a\u00020*H\u0002J\u0010\u0010F\u001a\u00020*2\u0006\u0010G\u001a\u00020,H\u0016J\u001a\u0010H\u001a\u00020\u00122\b\u0010I\u001a\u0004\u0018\u00010J2\u0006\u0010K\u001a\u000209H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0007R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/toolbar/ToolbarGiftBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "Lcom/bytedance/android/livesdkapi/view/IWebpAnimationView;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "animatedIcon", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getContext", "()Landroid/content/Context;", "setContext", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "dataContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "gray", "", "hideAnimation", "isAnchor", "isBubbleAndIcon", "isUseGiftAnimationNewControl", "mBubbleScheme", "", "popup", "Lcom/bytedance/android/livesdk/popup/LiveBasePopup;", "popupDisposable", "Lio/reactivex/disposables/Disposable;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "staticAnimatedIcon", "staticIcon", "Landroid/view/View;", "staticIconBg", "toolbarGiftIconAnimation", "Lcom/bytedance/android/live/base/model/ImageModel;", "view", "blockGradeBufferPop", IHostShare.ShareType.COMMAND, "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/command/IconBubbleCommand;", "dismissPopup", "", "getGiftButtonDisableIcon", "Landroid/graphics/drawable/Drawable;", "kotlin.jvm.PlatformType", "getGiftButtonIconD3", "getGiftButtonSelectorIcon", "handleGray", "isBroadcastAudio", "isBroadcastVideo", "isUseToolbarAnimation", "logBubbleShow", "extra", "", "logToolbarBubble", "messageType", "", "action", "onChanged", "kvData", "onClick", v.a, "onCommand", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/AbsToolbarCommand;", "onLoad", "onUnload", "playAnimationOnce", "imageModel", "sendGiftFromToolbar", "setStaticImage", "drawable", "showPopup", "message", "Lcom/bytedance/android/livesdk/message/model/ToolbarItemMessage;", "resId", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.d.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarGiftBehavior implements Observer<com.bytedance.ies.sdk.widgets.d>, n.b, IWebpAnimationView {
    private com.bytedance.android.livesdk.popup.b<?> a;
    private Disposable b;
    private View c;
    private View d;
    private HSImageView e;
    private HSImageView f;
    private View g;
    private com.bytedance.ies.sdk.widgets.a h;
    private boolean i;
    private RoomContext j;
    private boolean k;
    private Room l;
    private boolean m;
    private ImageModel n;
    private boolean o;
    private String p = "";
    private boolean q;
    private Context r;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarGiftBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IAnimatedButtonController;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.d.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends m implements Function0<IAnimatedButtonController> {
        final /* synthetic */ boolean b;
        final /* synthetic */ Integer c;
        final /* synthetic */ RoomContext d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z, Integer num, RoomContext roomContext) {
            super(0);
            this.b = z;
            this.c = num;
            this.d = roomContext;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ToolbarGiftBehavior.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IAnimatedButtonController;", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.d.b$b$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function2<IAnimatedButtonController, Boolean, ab> {
            final /* synthetic */ b a;
            final /* synthetic */ IAnimatedButtonController b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(b bVar, IAnimatedButtonController iAnimatedButtonController) {
                super(2);
                IAnimatedButtonController iAnimatedButtonController2 = (IAnimatedButtonController) ZeusTransformUtils.wrapperContextForParams(iAnimatedButtonController, IAnimatedButtonController.class, "com.byted.broadcast.lite");
                this.a = bVar;
                this.b = iAnimatedButtonController2;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((IAnimatedButtonController) ZeusTransformUtils.preCheckCast(obj, IAnimatedButtonController.class, "com.byted.broadcast.lite"), ((Boolean) ZeusTransformUtils.preCheckCast(obj2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                return ab.a;
            }

            public final void a(IAnimatedButtonController iAnimatedButtonController, boolean z) {
                ImageModel imageModel;
                ImageModel imageModel2;
                boolean b;
                l.d((IAnimatedButtonController) ZeusTransformUtils.wrapperContextForParams(iAnimatedButtonController, IAnimatedButtonController.class, "com.byted.broadcast.lite"), "$receiver");
                IAnimatedButtonController iAnimatedButtonController2 = this.b;
                if (ToolbarGiftBehavior.this.a(ToolbarGiftBehavior.this.l, this.a.d) && (imageModel2 = ToolbarGiftBehavior.this.n) != null) {
                    b = com.bytedance.android.livesdk.gift.platform.business.toolbar.c.b(imageModel2);
                    if (b) {
                        imageModel = ToolbarGiftBehavior.this.n;
                        iAnimatedButtonController2.a(imageModel);
                    }
                }
                imageModel = null;
                iAnimatedButtonController2.a(imageModel);
            }
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IAnimatedButtonController invoke() {
            IService a = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
            l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
            IAnimatedButtonController animatedButtonController = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getAnimatedButtonController();
            animatedButtonController.a("gift");
            Room room = ToolbarGiftBehavior.this.l;
            Drawable drawable = null;
            if (room != null && room.isD3Room() && this.b) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ToolbarGiftBehavior.this.getR(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (context != null) {
                    drawable = ToolbarGiftBehavior.a(ToolbarGiftBehavior.this, context);
                }
            } else if (this.b) {
                Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ToolbarGiftBehavior.this.getR(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (context2 != null) {
                    drawable = ToolbarGiftBehavior.b(ToolbarGiftBehavior.this, context2);
                }
            } else {
                Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ToolbarGiftBehavior.this.getR(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (context3 != null) {
                    drawable = ToolbarGiftBehavior.c(ToolbarGiftBehavior.this, context3);
                }
            }
            animatedButtonController.a(drawable);
            Integer num = this.c;
            if (num != null && num.intValue() == 2 && this.b) {
                animatedButtonController.a((Function2<? super IAnimatedButtonController, ? super Boolean, ab>) ZeusTransformUtils.preCheckCast(new AnonymousClass1(this, animatedButtonController), Function2.class, "com.byted.broadcast.lite"));
            }
            Room room2 = ToolbarGiftBehavior.this.l;
            animatedButtonController.a(room2 != null ? room2.getId() : 0L);
            return animatedButtonController;
        }
    }

    /* compiled from: ToolbarGiftBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/livesdk/gift/platform/business/toolbar/ToolbarGiftBehavior$onCommand$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.d.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<ab> {
        final /* synthetic */ com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
            super(0);
            this.b = aVar;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            ToolbarGiftBehavior.this.onClick(null);
        }
    }

    /* compiled from: ToolbarGiftBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IAnimatedButtonController;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.d.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function1<IAnimatedButtonController, ab> {
        c() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((IAnimatedButtonController) ZeusTransformUtils.preCheckCast(obj, IAnimatedButtonController.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(IAnimatedButtonController iAnimatedButtonController) {
            IAnimatedButtonController iAnimatedButtonController2 = (IAnimatedButtonController) ZeusTransformUtils.wrapperContextForParams(iAnimatedButtonController, IAnimatedButtonController.class, "com.byted.broadcast.lite");
            l.d(iAnimatedButtonController2, "it");
            iAnimatedButtonController2.a((IWebpAnimationView) ZeusTransformUtils.preCheckCast(ToolbarGiftBehavior.this, IWebpAnimationView.class, "com.byted.broadcast.lite"));
            if (ToolbarGiftBehavior.this.q) {
                return;
            }
            iAnimatedButtonController2.f();
        }
    }

    /* compiled from: ToolbarGiftBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.d.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function0<ab> {
        final /* synthetic */ View a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(View view) {
            super(0);
            this.a = view;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            View view = this.a;
            if (view != null) {
                view.setVisibility(4);
            }
        }
    }

    /* compiled from: ToolbarGiftBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.d.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends m implements Function0<ab> {
        final /* synthetic */ View b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(View view) {
            super(0);
            this.b = view;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            View view = this.b;
            if (view != null) {
                view.setVisibility(0);
            }
            HSImageView hSImageView = ToolbarGiftBehavior.this.e;
            if (hSImageView != null) {
                hSImageView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast((Object) null, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public ToolbarGiftBehavior(Context context) {
        this.r = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ Drawable a(ToolbarGiftBehavior toolbarGiftBehavior, Context context) {
        return toolbarGiftBehavior.c((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ Drawable b(ToolbarGiftBehavior toolbarGiftBehavior, Context context) {
        return toolbarGiftBehavior.b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ Drawable c(ToolbarGiftBehavior toolbarGiftBehavior, Context context) {
        return toolbarGiftBehavior.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getR() {
        return this.r;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x029d  */
    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.view.View r13, com.bytedance.ies.sdk.widgets.a r14) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.toolbar.ToolbarGiftBehavior.a(android.view.View, com.bytedance.ies.sdk.widgets.a):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(Room room, RoomContext roomContext) {
        return (room == null || room.isMediaRoom() || ((Boolean) ZeusTransformUtils.preCheckCast(roomContext.e().a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || room.getStreamType() == LiveMode.AUDIO) ? false : true;
    }

    private final Drawable a(Context context) {
        return ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_toolbar_disable_gift_static, "drawable", "ttlive_ic_toolbar_disable_gift_static"));
    }

    private final Drawable b(Context context) {
        return ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_gift, "drawable", "ttlive_selector_action_btn_gift"));
    }

    private final Drawable c(Context context) {
        return ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_action_btn_gift_d3, "drawable", "ttlive_action_btn_gift_d3"));
    }

    private final void a() {
        com.bytedance.android.livesdk.popup.b<?> bVar;
        com.bytedance.android.livesdk.popup.b<?> bVar2 = this.a;
        if (bVar2 == null || bVar2 == null || !bVar2.i() || (bVar = this.a) == null) {
            return;
        }
        bVar.j();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        com.bytedance.android.livesdk.popup.b<?> bVar;
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        this.k = false;
        Disposable disposable = this.b;
        if (disposable != null) {
            if (!(!disposable.isDisposed())) {
                disposable = null;
            }
            if (disposable != null) {
                disposable.dispose();
            }
        }
        this.r = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast((Object) null, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        Disposable disposable2 = this.b;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.h = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.popup.b<?> bVar2 = this.a;
        if (bVar2 == null || !bVar2.i() || (bVar = this.a) == null) {
            return;
        }
        bVar.j();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        r<IAnimatedButtonController> q;
        IAnimatedButtonController iAnimatedButtonController;
        RoomAuthStatus roomAuthStatus;
        RoomAuthStatus.OffReason offReason;
        RoomAuthStatus.OffReason offReason2;
        com.bytedance.ies.sdk.widgets.a aVar = this.h;
        String str = null;
        Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        if (room != null && (roomAuthStatus = room.getRoomAuthStatus()) != null && !roomAuthStatus.enableGift) {
            RoomAuthStatus roomAuthStatus2 = room.getRoomAuthStatus();
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast((roomAuthStatus2 == null || (offReason2 = roomAuthStatus2.offReason) == null) ? null : offReason2.gift, CharSequence.class, "com.byted.broadcast.lite"))) {
                RoomAuthStatus roomAuthStatus3 = room.getRoomAuthStatus();
                if (roomAuthStatus3 != null && (offReason = roomAuthStatus3.offReason) != null) {
                    str = offReason.gift;
                }
                au.a(str);
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_disable_send_gift, "string", "ttlive_disable_send_gift"));
            }
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_sale", room.hasCommerceGoods ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", ar.a.a(room.getStreamType()));
            h.a().a("close_gift_toast_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
            return;
        }
        if (a(this.h) || b(this.h)) {
            h.a().a("livesdk_anchor_gift_click", new Object[]{Room.class});
        }
        b();
        RoomContext roomContext = this.j;
        if (roomContext == null || (q = roomContext.q()) == null || (iAnimatedButtonController = (IAnimatedButtonController) ZeusTransformUtils.preCheckCast(q.c(), IAnimatedButtonController.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        iAnimatedButtonController.g();
    }

    private final void b() {
        com.bytedance.android.livesdk.popup.b<?> bVar;
        Bundle bundle = new Bundle();
        bundle.putString("type", "bottom_tab");
        if (this.o) {
            com.bytedance.android.livesdk.schema.interfaces.b bVar2 = (com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite");
            if (bVar2 != null) {
                bVar2.handle(this.r, this.p);
            }
            this.o = false;
            this.p = "";
        } else {
            com.bytedance.android.livesdk.ak.a.a().a(new bg(bundle, 0));
        }
        com.bytedance.android.livesdk.popup.b<?> bVar3 = this.a;
        if (bVar3 == null || !bVar3.i() || (bVar = this.a) == null) {
            return;
        }
        bVar.j();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        r<IToolbarBubbleManager<IconBubbleCommand>> x;
        l.d(aVar, IHostShare.ShareType.COMMAND);
        if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.l.class)) {
            View view = this.c;
            if (view != null) {
                view.setVisibility(((com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.l) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.l.class, "com.byted.broadcast.lite")).a());
            }
            View view2 = this.c;
            GiftLogUtils.a(view2 != null ? view2.getVisibility() : 8);
            return;
        }
        if (ZeusTransformUtils.instanceOf(aVar, IconBubbleCommand.class)) {
            if (a((IconBubbleCommand) ZeusTransformUtils.preCheckCast(aVar, IconBubbleCommand.class, "com.byted.broadcast.lite"))) {
                return;
            }
            if (((IconBubbleCommand) ZeusTransformUtils.preCheckCast(aVar, IconBubbleCommand.class, "com.byted.broadcast.lite")).getActionType() == 2) {
                this.o = true;
                String scheme = ((IconBubbleCommand) ZeusTransformUtils.preCheckCast(aVar, IconBubbleCommand.class, "com.byted.broadcast.lite")).getScheme();
                if (scheme == null) {
                    scheme = "";
                }
                this.p = scheme;
            }
            RoomContext roomContext = this.j;
            IToolbarBubbleManager iToolbarBubbleManager = (roomContext == null || (x = roomContext.x()) == null) ? null : (IToolbarBubbleManager) ZeusTransformUtils.preCheckCast(x.c(), IToolbarBubbleManager.class, "com.byted.broadcast.lite");
            Context context = this.r;
            View view3 = this.d;
            if (context == null || iToolbarBubbleManager == null || view3 == null) {
                return;
            }
            iToolbarBubbleManager.a(aVar, (IToolbarBubble) ZeusTransformUtils.preCheckCast(new ToolbarBubble(context, view3), IToolbarBubble.class, "com.byted.broadcast.lite"), (Function0) ZeusTransformUtils.preCheckCast(new a(aVar), Function0.class, "com.byted.broadcast.lite"));
            return;
        }
        if (ZeusTransformUtils.instanceOf(aVar, IconGrayCommand.class)) {
            a(((IconGrayCommand) ZeusTransformUtils.preCheckCast(aVar, IconGrayCommand.class, "com.byted.broadcast.lite")).getGray());
        }
    }

    private final boolean a(IconBubbleCommand iconBubbleCommand) {
        return iconBubbleCommand.getMessageType() == 3;
    }

    private final void a(boolean z) {
        HSImageView hSImageView;
        this.k = z;
        com.bytedance.ies.sdk.widgets.a aVar = this.h;
        Drawable drawable = null;
        Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_enter_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        if (room == null) {
            com.bytedance.ies.sdk.widgets.a aVar2 = this.h;
            room = aVar2 != null ? (Room) ZeusTransformUtils.preCheckCast(aVar2.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        }
        if (room != null && room.isMediaRoom() && z) {
            View view = this.c;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        if (this.i) {
            return;
        }
        if (room != null && room.isD3Room() && !z) {
            View view3 = this.d;
            if (view3 != null) {
                if (view3 != null) {
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view3.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    l.b(context, "it.context");
                    drawable = c(context);
                }
                view3.setBackground(drawable);
                return;
            }
            return;
        }
        View view4 = this.d;
        if (view4 != null) {
            if (z) {
                if (this.m && view4 != null && view4.getVisibility() == 4 && (hSImageView = this.f) != null && hSImageView.getVisibility() == 0) {
                    View view5 = this.d;
                    if (view5 != null) {
                        view5.setVisibility(0);
                    }
                    HSImageView hSImageView2 = this.f;
                    if (hSImageView2 != null) {
                        hSImageView2.setVisibility(4);
                    }
                }
                View view6 = this.d;
                if (view6 != null) {
                    Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view6.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    l.b(context2, "it.context");
                    drawable = a(context2);
                }
            } else if (view4 != null) {
                Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view4.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context3, "it.context");
                drawable = b(context3);
            }
            view4.setBackground(drawable);
        }
    }

    private final boolean a(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null) {
            return false;
        }
        return com.bytedance.android.live.core.utils.l.a(aVar).c() && ((LiveMode) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mode", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite")) == LiveMode.VIDEO;
    }

    private final boolean b(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null) {
            return false;
        }
        return com.bytedance.android.live.core.utils.l.a(aVar).c() && ((LiveMode) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mode", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite")) == LiveMode.AUDIO;
    }

    public void setStaticImage(Drawable drawable) {
        boolean z;
        l.d(drawable, "drawable");
        if (this.i || !(z = this.k)) {
            View view = this.d;
            if (view != null) {
                view.setBackgroundDrawable(drawable);
                return;
            }
            return;
        }
        a(z);
    }

    public void playAnimationOnce(ImageModel imageModel) {
        View view;
        com.facebook.drawee.b.e b2;
        l.d(imageModel, "imageModel");
        if (this.m) {
            view = (View) ZeusTransformUtils.preCheckCast(this.f, View.class, "com.byted.broadcast.lite");
        } else {
            view = this.d;
        }
        HSImageView hSImageView = this.e;
        if (hSImageView != null) {
            com.facebook.drawee.backends.pipeline.e eVar = (com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(com.bytedance.android.livesdk.chatroom.utils.l.c(imageModel)), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite");
            b2 = com.bytedance.android.livesdk.gift.platform.business.toolbar.c.b((Function0) ZeusTransformUtils.wrapperContextForParams((Function0) ZeusTransformUtils.preCheckCast(new d(view), Function0.class, "com.byted.broadcast.lite"), Function0.class, "com.byted.broadcast.lite"), (Function0) ZeusTransformUtils.wrapperContextForParams((Function0) ZeusTransformUtils.preCheckCast(new e(view), Function0.class, "com.byted.broadcast.lite"), Function0.class, "com.byted.broadcast.lite"));
            hSImageView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(eVar.a(b2), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j(), com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        String a2 = dVar != null ? dVar.a() : null;
        if (a2 != null && a2.hashCode() == -1374069208 && a2.equals("cmd_dismiss_period_popup")) {
            a();
        }
    }
}

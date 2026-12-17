package com.bytedance.android.livesdk.push.ui;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.GestureDetectorCompat;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.base.api.push.model.PushDataWrapper;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.n;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.push.ui.a;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.view.AvatarBorderViewController;
import com.bytedance.android.livesdkapi.view.LiveCircleView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.google.gson.JsonSyntaxException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.t;
import kotlin.u;

/* compiled from: PushView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u0001:\u0002\"#B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0016\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0016\u001a\u00020\u000fJ\u0006\u0010\u0017\u001a\u00020\u0018J.\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0018\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/push/ui/PushView;", "", "()V", "bundle", "Landroid/os/Bundle;", "dismissRunnable", "Ljava/lang/Runnable;", "liveBorderAnimController", "Lcom/bytedance/android/livesdkapi/view/AvatarBorderViewController;", "mDetector", "Landroidx/core/view/GestureDetectorCompat;", "popupView", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "click", "", "data", "Lcom/bytedance/android/live/base/api/push/model/PushDataWrapper;", "context", "Landroid/content/Context;", "clickPush", "pushData", "dismiss", "isShowing", "", "show", "activity", "Landroid/app/Activity;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/live/base/api/push/model/PushUIConfigWrapper;", "swipeUp", "marginTop", "", "height", "Companion", "MyGestureListener", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.push.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PushView {
    public static final a a = new a(null);
    private WeakReference<View> b;
    private GestureDetectorCompat c;
    private AvatarBorderViewController d;
    private Bundle e;
    private final Runnable f = (Runnable) ZeusTransformUtils.preCheckCast(new c(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PushView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.push.a.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends m implements Function0<ab> {
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i, int i2) {
            super(0);
            this.b = i;
            this.c = i2;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            PushView.this.a(this.b, this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PushView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.push.a.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e extends m implements Function0<ab> {
        final /* synthetic */ PushView a;
        final /* synthetic */ PushDataWrapper b;
        final /* synthetic */ Activity c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(PushView pushView, PushDataWrapper pushDataWrapper, Activity activity) {
            super(0);
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = pushView;
            this.b = pushDataWrapper;
            this.c = ZeusTransformUtils.wrapperContext2Activity(activity2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            if (this.b.getRoomId() != null) {
                PushView.a(this.a, this.b, (Context) ZeusTransformUtils.preCheckCast(this.c, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    public static final /* synthetic */ void a(PushView pushView, PushDataWrapper pushDataWrapper, Context context) {
        pushView.b(pushDataWrapper, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void a(Activity activity, PushUIConfigWrapper pushUIConfigWrapper, PushDataWrapper pushDataWrapper, Bundle bundle) {
        Integer valueOf;
        Integer valueOf2;
        Integer liveColor;
        Float borderRadiusWidth;
        Integer bgColor;
        Integer textColor;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(activity2, "activity");
        l.d(pushDataWrapper, "data");
        this.e = bundle;
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(activity2.findViewById(R.id.content), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (viewGroup != null) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.layout.ttlive_push_standard_layout, "layout", "ttlive_push_standard_layout"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.ttlive_push_anchor_name, "id", "ttlive_push_anchor_name")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.ttlive_push_info_text, "id", "ttlive_push_info_text")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.ttlive_push_avatar, "id", "ttlive_push_avatar")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String avatar = pushDataWrapper.getAvatar();
            if (avatar != null) {
                try {
                    ImageModel fromJson = ImageModel.fromJson(avatar);
                    if (fromJson != null) {
                        com.bytedance.android.livesdk.chatroom.utils.l.b(imageView, fromJson);
                    }
                } catch (JsonSyntaxException unused) {
                }
            }
            l.b(textView, "nickName");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(pushDataWrapper.getNickName(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            l.b(textView2, "infoText");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(pushDataWrapper.getInfoText(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (pushUIConfigWrapper != null && (textColor = pushUIConfigWrapper.getTextColor()) != null) {
                l.b(textColor, "it");
                textView.setTextColor(textColor.intValue());
                textView2.setTextColor(textColor.intValue());
            }
            l.b(inflate, "contentView");
            Drawable background = inflate.getBackground();
            if (background == null) {
                throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            }
            GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            gradientDrawable.mutate();
            if (pushUIConfigWrapper != null && (bgColor = pushUIConfigWrapper.getBgColor()) != null) {
                l.b(bgColor, "it");
                gradientDrawable.setColor(bgColor.intValue());
            }
            if (pushUIConfigWrapper != null && (borderRadiusWidth = pushUIConfigWrapper.getBorderRadiusWidth()) != null) {
                l.b(borderRadiusWidth, "it");
                gradientDrawable.setCornerRadius(borderRadiusWidth.floatValue());
            }
            if (pushUIConfigWrapper != null && (liveColor = pushUIConfigWrapper.getLiveColor()) != null) {
                LiveCircleView liveCircleView = (LiveCircleView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.ttlive_live_circle, "id", "ttlive_live_circle")), LiveCircleView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(liveColor, "it");
                liveCircleView.setColors(liveColor.intValue(), liveColor.intValue());
            }
            if (pushUIConfigWrapper == null || (valueOf = pushUIConfigWrapper.getHorizontalMargin()) == null) {
                valueOf = Integer.valueOf(an.a(8.0f));
            }
            l.b(valueOf, "config?.horizontalMargin ?: ResUtil.dp2Px(8f)");
            int width = viewGroup.getWidth() - (valueOf.intValue() * 2);
            if (pushUIConfigWrapper == null || (valueOf2 = pushUIConfigWrapper.getTopMargin()) == null) {
                valueOf2 = Integer.valueOf(an.a(n.a((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) ? 44.0f : 20.0f));
            }
            l.b(valueOf2, "config?.topMargin\n      …) else ResUtil.dp2Px(20f)");
            int intValue = valueOf2.intValue();
            int a2 = an.a(80.0f);
            if (!activity2.isFinishing() && !activity2.isDestroyed() && ZeusTransformUtils.instanceOf(viewGroup, FrameLayout.class)) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width, a2);
                layoutParams.topMargin = intValue;
                layoutParams.gravity = 1;
                viewGroup.addView(inflate, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            this.c = new GestureDetectorCompat((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (GestureDetector.OnGestureListener) ZeusTransformUtils.preCheckCast(new b((Function0) ZeusTransformUtils.preCheckCast(new d(intValue, a2), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function0) ZeusTransformUtils.preCheckCast(new e(this, pushDataWrapper, activity2), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), GestureDetector.OnGestureListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            inflate.setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new f(), View.OnTouchListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            inflate.postDelayed(this.f, 5000L);
            WeakReference<View> weakReference = this.b;
            if (weakReference != null && ((View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                a();
            }
            this.b = new WeakReference<>(inflate);
            a.a(pushDataWrapper, bundle);
            AvatarBorderViewController avatarBorderViewController = this.d;
            if (avatarBorderViewController != null) {
                avatarBorderViewController.endAnimation();
            }
            AvatarBorderViewController avatarBorderViewController2 = new AvatarBorderViewController(true, (View) ZeusTransformUtils.preCheckCast(imageView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (View) ZeusTransformUtils.preCheckCast(imageView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (LiveCircleView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.id.ttlive_live_circle, "id", "ttlive_live_circle")), LiveCircleView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.d = avatarBorderViewController2;
            if (avatarBorderViewController2 != null) {
                avatarBorderViewController2.startAnimation();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PushView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", Api.KEY_V1, "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.push.a.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements View.OnTouchListener {
        f() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            GestureDetectorCompat gestureDetectorCompat = PushView.this.c;
            if (gestureDetectorCompat != null) {
                return gestureDetectorCompat.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* compiled from: PushView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/push/ui/PushView$swipeUp$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.push.a.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            WeakReference weakReference = PushView.this.b;
            if (weakReference == null || ((View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                return;
            }
            PushView.this.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, int i2) {
        View view;
        ViewPropertyAnimator animate;
        ViewPropertyAnimator translationY;
        ViewPropertyAnimator alpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        WeakReference<View> weakReference = this.b;
        if (weakReference == null || (view = (View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (animate = view.animate()) == null || (translationY = animate.translationY((-i) - i2)) == null || (alpha = translationY.alpha(0.0f)) == null || (duration = alpha.setDuration(250L)) == null || (listener = duration.setListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new g(), Animator.AnimatorListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) == null) {
            return;
        }
        listener.start();
    }

    private final void b(PushDataWrapper pushDataWrapper, Context context) {
        String str;
        String str2;
        String str3;
        String string;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a();
        Long roomId = pushDataWrapper.getRoomId();
        if (roomId != null) {
            IHostAction action = TTLiveSDK.hostService().action();
            l.b(roomId, "it");
            long longValue = roomId.longValue();
            Bundle bundle = new Bundle();
            bundle.putInt(ILiveRoomPlayFragment.EXTRA_ENTER_FROM_PUSH, 1);
            String str4 = "";
            if (pushDataWrapper == null || (str = pushDataWrapper.getAnchorOpenId()) == null) {
                str = "";
            }
            bundle.putString("anchor_id", str);
            Bundle bundle2 = new Bundle();
            bundle2.putString("enter_from_merge", "inner_push");
            bundle2.putString("enter_method", "inner_push");
            if (pushDataWrapper == null || (str2 = pushDataWrapper.getRequestId()) == null) {
                str2 = "";
            }
            bundle2.putString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, str2);
            if (pushDataWrapper == null || (str3 = pushDataWrapper.getAnchorOpenId()) == null) {
                str3 = "";
            }
            bundle2.putString("anchor_id", str3);
            bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
            Bundle bundle3 = this.e;
            if (bundle3 != null && (string = bundle3.getString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB)) != null) {
                str4 = string;
            }
            bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB, str4);
            action.startLive(context2, longValue, bundle);
        }
        a.a(pushDataWrapper, new ILivePushWrapper.ClickTypeWrapper("live"), this.e);
    }

    /* compiled from: PushView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.push.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PushView.this.a();
        }
    }

    public final void a() {
        View view;
        View view2;
        View view3;
        WeakReference<View> weakReference = this.b;
        if (weakReference != null && (view3 = (View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            view3.removeCallbacks(this.f);
        }
        WeakReference<View> weakReference2 = this.b;
        if (ZeusTransformUtils.instanceOf((weakReference2 == null || (view2 = (View) ZeusTransformUtils.preCheckCast(weakReference2.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? null : view2.getParent(), ViewGroup.class)) {
            WeakReference<View> weakReference3 = this.b;
            ViewParent parent = (weakReference3 == null || (view = (View) ZeusTransformUtils.preCheckCast(weakReference3.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? null : view.getParent();
            if (parent == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            WeakReference<View> weakReference4 = this.b;
            viewGroup.removeView(weakReference4 != null ? (View) ZeusTransformUtils.preCheckCast(weakReference4.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null);
        }
        this.b = (WeakReference) ZeusTransformUtils.preCheckCast((Object) null, WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        AvatarBorderViewController avatarBorderViewController = this.d;
        if (avatarBorderViewController != null) {
            avatarBorderViewController.endAnimation();
        }
    }

    public final boolean b() {
        WeakReference<View> weakReference = this.b;
        return (weakReference != null ? (View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null) != null;
    }

    public final void a(PushDataWrapper pushDataWrapper, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(pushDataWrapper, "pushData");
        l.d(context2, "context");
        b(pushDataWrapper, context2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PushView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u000e\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/push/ui/PushView$MyGestureListener;", "Lcom/bytedance/android/livesdk/push/ui/OnSwipeListener;", "swipeAction", "Lkotlin/Function0;", "", "click", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getClick", "()Lkotlin/jvm/functions/Function0;", "getSwipeAction", "onDown", "", "e", "Landroid/view/MotionEvent;", "onSingleTapUp", "onSwipe", "direction", "Lcom/bytedance/android/livesdk/push/ui/OnSwipeListener$Direction;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.push.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends com.bytedance.android.livesdk.push.ui.a {
        private final Function0<ab> a;
        private final Function0<ab> b;

        public b(Function0<ab> function0, Function0<ab> function02) {
            Function0<ab> function03 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Function0<ab> function04 = (Function0) ZeusTransformUtils.wrapperContextForParams(function02, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(function03, "swipeAction");
            l.d(function04, "click");
            this.a = function03;
            this.b = function04;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e) {
            if (e == null || e.getAction() != 0) {
                return super.onDown(e);
            }
            return true;
        }

        @Override // com.bytedance.android.livesdk.push.ui.a
        public boolean a(a.EnumC0006a enumC0006a) {
            if (enumC0006a != a.EnumC0006a.up) {
                return false;
            }
            this.a.invoke();
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e) {
            this.b.invoke();
            return super.onSingleTapUp(e);
        }
    }

    /* compiled from: PushView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J,\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tJ\"\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tJ\u001a\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/push/ui/PushView$Companion;", "", "()V", "commonArgs", "", "", "data", "Lcom/bytedance/android/live/base/api/push/model/PushDataWrapper;", "bundle", "Landroid/os/Bundle;", "reportFailure", "", "interceptReason", "enterMethod", "reportPushClick", "clickType", "Lcom/bytedance/android/live/base/api/push/ILivePushWrapper$ClickTypeWrapper;", "reportShow", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.push.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public static /* synthetic */ void a(a aVar, String str, PushDataWrapper pushDataWrapper, String str2, Bundle bundle, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = "";
            }
            if ((i & 8) != 0) {
                bundle = (Bundle) ZeusTransformUtils.preCheckCast((Object) null, Bundle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            aVar.a(str, pushDataWrapper, str2, bundle);
        }

        public final void a(String str, PushDataWrapper pushDataWrapper, String str2, Bundle bundle) {
            l.d(str, "interceptReason");
            l.d(pushDataWrapper, "data");
            l.d(str2, "enterMethod");
            Map<String, String> b = ((a) ZeusTransformUtils.preCheckCast(this, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(pushDataWrapper, bundle);
            b.put("failure_reason", str);
            b.put("action_type", "click");
            if (((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                b.put("enter_method", str2);
            }
            h.a().a("livesdk_inner_push_show", b, new Object[0]);
        }

        public static /* synthetic */ void a(a aVar, PushDataWrapper pushDataWrapper, ILivePushWrapper.ClickTypeWrapper clickTypeWrapper, Bundle bundle, int i, Object obj) {
            if ((i & 4) != 0) {
                bundle = (Bundle) ZeusTransformUtils.preCheckCast((Object) null, Bundle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            aVar.a(pushDataWrapper, clickTypeWrapper, bundle);
        }

        public final void a(PushDataWrapper pushDataWrapper, ILivePushWrapper.ClickTypeWrapper clickTypeWrapper, Bundle bundle) {
            l.d(pushDataWrapper, "data");
            l.d(clickTypeWrapper, "clickType");
            Map<String, String> b = ((a) ZeusTransformUtils.preCheckCast(this, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(pushDataWrapper, bundle);
            String value = clickTypeWrapper.getValue();
            l.b(value, "clickType.value");
            b.put("click_type", value);
            h.a().a("livesdk_inner_push_click", b, new Object[0]);
        }

        public static /* synthetic */ void a(a aVar, PushDataWrapper pushDataWrapper, Bundle bundle, int i, Object obj) {
            if ((i & 2) != 0) {
                bundle = (Bundle) ZeusTransformUtils.preCheckCast((Object) null, Bundle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            aVar.a(pushDataWrapper, bundle);
        }

        public final void a(PushDataWrapper pushDataWrapper, Bundle bundle) {
            l.d(pushDataWrapper, "data");
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(pushDataWrapper.getOpenRoomId(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = charSequence == null || charSequence.length() == 0 ? "inner_push" : "live_3rd";
            Map<String, String> b = ((a) ZeusTransformUtils.preCheckCast(this, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(pushDataWrapper, bundle);
            b.put("action_type", "click");
            h.a().a(l.a(str, "live_3rd") ? "livesdk_live_request_success" : "livesdk_live_show", b, new Object[0]);
        }

        private final Map<String, String> b(PushDataWrapper pushDataWrapper, Bundle bundle) {
            String str;
            String string;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(pushDataWrapper.getOpenRoomId(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str2 = charSequence == null || charSequence.length() == 0 ? "inner_push" : "live_3rd";
            kotlin.n[] nVarArr = new kotlin.n[6];
            nVarArr[0] = t.a("enter_from_merge", "inner_push");
            nVarArr[1] = t.a("enter_method", str2);
            String anchorOpenId = pushDataWrapper.getAnchorOpenId();
            if (anchorOpenId == null) {
                anchorOpenId = "";
            }
            nVarArr[2] = t.a("anchor_id", anchorOpenId);
            Long roomId = pushDataWrapper.getRoomId();
            if (roomId == null || (str = String.valueOf(roomId.longValue())) == null) {
                str = "";
            }
            nVarArr[3] = t.a(IPerformanceManager.Params.room_id, str);
            String logPb = pushDataWrapper.getLogPb();
            if (logPb == null) {
                logPb = "";
            }
            nVarArr[4] = t.a(ILiveRoomPlayFragment.EXTRA_ENTER_LOG_PB, logPb);
            String requestId = pushDataWrapper.getRequestId();
            nVarArr[5] = t.a(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, requestId != null ? requestId : "");
            Map<String, String> b = ak.b(nVarArr);
            if (bundle != null && (string = bundle.getString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB)) != null) {
                if (!(((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0)) {
                    string = null;
                }
                if (string != null) {
                    b.put("enter_from_tob", string);
                }
            }
            return b;
        }
    }
}

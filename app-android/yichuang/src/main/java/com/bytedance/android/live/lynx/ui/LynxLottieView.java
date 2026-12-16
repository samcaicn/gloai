package com.bytedance.android.live.lynx.ui;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LynxLottieView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u000e\u0018\u0000 E2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002DEB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0017\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\u0018\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J(\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nH\u0002J\u0010\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u0007H\u0007J\u0010\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\nH\u0007J\u001e\u0010)\u001a\u00020\u001a2\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020,\u0018\u00010+H\u0016J\u0012\u0010-\u001a\u00020\u001a2\b\u0010.\u001a\u0004\u0018\u00010\u0012H\u0007J\u0010\u0010/\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u0007H\u0007J\u0010\u00100\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u0007H\u0007J\u0010\u00102\u001a\u00020\u001a2\u0006\u00103\u001a\u00020\u0012H\u0007J\u0010\u00104\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u0007H\u0007J\u0010\u00104\u001a\u00020\u001a2\u0006\u00105\u001a\u00020\u0012H\u0007J\u0010\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u000208H\u0007J\u0010\u00109\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\nH\u0007J\u0010\u0010:\u001a\u00020\u001a2\u0006\u0010;\u001a\u000208H\u0007J\u0012\u0010<\u001a\u00020\u001a2\b\u0010=\u001a\u0004\u0018\u00010\u0012H\u0007J\u0010\u0010>\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\u0012H\u0002J\u0010\u0010@\u001a\u00020\u001a2\u0006\u0010A\u001a\u00020\nH\u0007J\u0010\u0010B\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\nH\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/bytedance/android/live/lynx/ui/LynxLottieView;", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "Lcom/airbnb/lottie/LottieAnimationView;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "mAutoPlay", "", "mCancelPlay", "mCurrFrame", "", "mCurrLoop", "mKeepLastFrame", "mLastProgressInt", "mLastProgressUpdateTime", "", "mSetPlay", "mSrcUrl", "", "mTotalFrame", "mUpdateRate", "supportedEvents", "", "createView", "Landroid/content/Context;", "onDetach", "", "onPropsUpdated", "requestBitmapSync", IHostAction.BUNDLE_URL, "callback", "Lcom/bytedance/android/live/lynx/ui/LynxLottieView$BitmapLoadCallback;", "sendLottieEvent", "event", "currFrame", "totalFrame", "currLoop", "setAutoPlay", "enable", "setEndFrame", "endFrame", "setEvents", "events", "", "Lcom/lynx/tasm/event/EventsListener;", "setJson", "json", "setKeepLastFrame", "setLoop", "loop", "setObjectFit", "objectFit", "setPlay", "status", "setProgress", "progress", "", "setRepeat", "setSpeed", "speed", "setSrc", "src", "setSrcUrl", "directUrl", "setStartFrame", "startFrame", "setUpdateRate", "rate", "BitmapLoadCallback", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LynxLottieView extends LynxUI<LottieAnimationView> {
    public static final a a = new a(null);
    private boolean b;
    private boolean c;
    private boolean d;
    private Set<String> e;
    private int f;
    private int g;
    private int h;
    private int i;
    private boolean j;
    private int k;
    private long l;
    private String m;

    private final void a(String str) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxLottieView(com.lynx.tasm.behavior.j r3) {
        /*
            r2 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.lynx.tasm.behavior.j r3 = (com.lynx.tasm.behavior.j) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            r3 = 1
            r2.b = r3
            r2.c = r3
            r3 = 6
            r2.f = r3
            r3 = -1
            r2.h = r3
            r2.k = r3
            r0 = -1
            r2.l = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.ui.LynxLottieView.<init>(com.lynx.tasm.behavior.j):void");
    }

    public static final /* synthetic */ LottieAnimationView b(LynxLottieView lynxLottieView) {
        return (LottieAnimationView) ZeusTransformUtils.preCheckCast(lynxLottieView.mView, LottieAnimationView.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ View createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), View.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LynxLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/lynx/ui/LynxLottieView$Companion;", "", "()V", "BIND_CANCEL", "", "BIND_COMPLETION", "BIND_REPEAT", "BIND_START", "BIND_UPDATE", "KEY_CURR_FRAME", "KEY_LOOP_INDEX", "KEY_TOTAL_FRAME", "LOTTIE_VIEW_LABEL", "TAG", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public LottieAnimationView a(Context context) {
        LottieAnimationView lottieAnimationView = new LottieAnimationView((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        if (Build.VERSION.SDK_INT > 19) {
            lottieAnimationView.enableMergePathsForKitKatAndAbove(true);
        }
        lottieAnimationView.addAnimatorListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        lottieAnimationView.addAnimatorUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new c(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        try {
            Field declaredField = lottieAnimationView.getClass().getDeclaredField("autoPlay");
            l.b(declaredField, "f");
            declaredField.setAccessible(true);
            declaredField.set(lottieAnimationView, true);
        } catch (Exception unused) {
        }
        return lottieAnimationView;
    }

    /* compiled from: LynxLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/lynx/ui/LynxLottieView$createView$1", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            LynxLottieView.this.i++;
            LynxLottieView lynxLottieView = LynxLottieView.this;
            LottieAnimationView b = LynxLottieView.b(lynxLottieView);
            int frame = b != null ? b.getFrame() : 0;
            LottieAnimationView b2 = LynxLottieView.b(LynxLottieView.this);
            l.b(b2, "mView");
            LottieComposition composition = b2.getComposition();
            lynxLottieView.a("repeat", frame, (int) (composition != null ? composition.getDurationFrames() : 0.0f), LynxLottieView.this.i);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            float minFrame;
            LottieAnimationView b = LynxLottieView.b(LynxLottieView.this);
            if (b != null) {
                if (LynxLottieView.this.b) {
                    LottieAnimationView b2 = LynxLottieView.b(LynxLottieView.this);
                    l.b(b2, "mView");
                    minFrame = b2.getMaxFrame();
                } else {
                    LottieAnimationView b3 = LynxLottieView.b(LynxLottieView.this);
                    l.b(b3, "mView");
                    minFrame = b3.getMinFrame();
                }
                b.setFrame((int) minFrame);
            }
            LynxLottieView lynxLottieView = LynxLottieView.this;
            LottieAnimationView b4 = LynxLottieView.b(lynxLottieView);
            int frame = b4 != null ? b4.getFrame() : 0;
            LottieAnimationView b5 = LynxLottieView.b(LynxLottieView.this);
            l.b(b5, "mView");
            LottieComposition composition = b5.getComposition();
            lynxLottieView.a("completion", frame, (int) (composition != null ? composition.getDurationFrames() : 0.0f), LynxLottieView.this.i);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            LynxLottieView lynxLottieView = LynxLottieView.this;
            LottieAnimationView b = LynxLottieView.b(lynxLottieView);
            int frame = b != null ? b.getFrame() : 0;
            LottieAnimationView b2 = LynxLottieView.b(LynxLottieView.this);
            l.b(b2, "mView");
            LottieComposition composition = b2.getComposition();
            lynxLottieView.a("cancel", frame, (int) (composition != null ? composition.getDurationFrames() : 0.0f), LynxLottieView.this.i);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            LynxLottieView.this.i = 0;
            LynxLottieView lynxLottieView = LynxLottieView.this;
            LottieAnimationView b = LynxLottieView.b(lynxLottieView);
            int frame = b != null ? b.getFrame() : 0;
            LottieAnimationView b2 = LynxLottieView.b(LynxLottieView.this);
            l.b(b2, "mView");
            LottieComposition composition = b2.getComposition();
            lynxLottieView.a("start", frame, (int) (composition != null ? composition.getDurationFrames() : 0.0f), LynxLottieView.this.i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            LottieAnimationView b = LynxLottieView.b(LynxLottieView.this);
            l.b(b, "mView");
            LottieComposition composition = b.getComposition();
            if (composition != null) {
                l.b(valueAnimator, "animation");
                if (valueAnimator.getAnimatedValue() != null) {
                    try {
                        LynxLottieView lynxLottieView = LynxLottieView.this;
                        float durationFrames = composition.getDurationFrames();
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        if (animatedValue != null) {
                            lynxLottieView.g = (int) (durationFrames * ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
                            LynxLottieView.this.h = (int) composition.getDurationFrames();
                            int i = (int) ((LynxLottieView.this.g / LynxLottieView.this.h) * 100);
                            if (LynxLottieView.this.g == 0 || LynxLottieView.this.g == LynxLottieView.this.h || (LynxLottieView.this.k != i && SystemClock.uptimeMillis() - LynxLottieView.this.l >= 1000 / LynxLottieView.this.f)) {
                                LynxLottieView lynxLottieView2 = LynxLottieView.this;
                                lynxLottieView2.a("update", lynxLottieView2.g, LynxLottieView.this.h, LynxLottieView.this.i);
                                LynxLottieView.this.k = i;
                                LynxLottieView.this.l = SystemClock.uptimeMillis();
                                return;
                            }
                            return;
                        }
                        throw new u("null cannot be cast to non-null type kotlin.Float");
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.e("tt-lottie", e.toString());
                    }
                }
            }
        }
    }

    @LynxProp(name = "playstatus")
    public final void setPlay(String status) {
        l.d(status, "status");
        if (l.a("play", status)) {
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, "com.byted.broadcast.lite")).playAnimation();
            this.j = true;
            this.d = false;
        } else if (l.a("pause", status)) {
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, "com.byted.broadcast.lite")).cancelAnimation();
            this.d = true;
        }
    }

    @LynxProp(defaultBoolean = false, name = "play")
    public final void setPlay(boolean enable) {
        if (enable) {
            this.j = true;
            this.d = false;
        } else {
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, "com.byted.broadcast.lite")).cancelAnimation();
            this.d = true;
        }
    }

    @LynxProp(defaultBoolean = true, name = "autoplay")
    public final void setAutoPlay(boolean enable) {
        this.c = enable;
    }

    @LynxProp(name = "speed")
    public final void setSpeed(float speed) {
        View view = this.mView;
        l.b(view, "mView");
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(view, LottieAnimationView.class, "com.byted.broadcast.lite")).setSpeed(speed);
    }

    @LynxProp(name = "progress")
    public final void setProgress(float progress) {
        View view = this.mView;
        l.b(view, "mView");
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(view, LottieAnimationView.class, "com.byted.broadcast.lite")).setProgress(progress);
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        ImageView.ScaleType scaleType;
        l.d(objectFit, "objectFit");
        int hashCode = objectFit.hashCode();
        if (hashCode == 94852023) {
            if (objectFit.equals("cover")) {
                scaleType = ImageView.ScaleType.CENTER_CROP;
            }
            scaleType = ImageView.ScaleType.CENTER;
        } else {
            if (hashCode == 951526612 && objectFit.equals("contain")) {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            scaleType = ImageView.ScaleType.CENTER;
        }
        View view = this.mView;
        l.b(view, "mView");
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(view, LottieAnimationView.class, "com.byted.broadcast.lite")).setScaleType(scaleType);
    }

    @LynxProp(defaultBoolean = true, name = "keeplastframe")
    public final void setKeepLastFrame(boolean enable) {
        this.b = enable;
    }

    @LynxProp(name = "json")
    public final void setJson(String json) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(json, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, "com.byted.broadcast.lite")).setAnimationFromJson(json, (String) null);
        if (this.d || !this.c) {
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, "com.byted.broadcast.lite")).cancelAnimation();
        } else {
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, "com.byted.broadcast.lite")).playAnimation();
        }
        this.d = false;
        this.c = true;
    }

    @LynxProp(defaultBoolean = false, name = "loop")
    public final void setLoop(boolean loop) {
        if (loop) {
            View view = this.mView;
            l.b(view, "mView");
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(view, LottieAnimationView.class, "com.byted.broadcast.lite")).setRepeatCount(-1);
        } else {
            View view2 = this.mView;
            l.b(view2, "mView");
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(view2, LottieAnimationView.class, "com.byted.broadcast.lite")).setRepeatCount(0);
        }
    }

    @LynxProp(defaultInt = -1, name = "repetcount")
    public final void setRepeat(int loop) {
        if (loop < 0) {
            loop = -1;
        }
        View view = this.mView;
        l.b(view, "mView");
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(view, LottieAnimationView.class, "com.byted.broadcast.lite")).setRepeatCount(loop);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0061. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0086 A[Catch: Exception -> 0x0132, TryCatch #0 {Exception -> 0x0132, blocks: (B:6:0x0029, B:8:0x0047, B:12:0x0059, B:15:0x0066, B:18:0x0080, B:20:0x0086, B:21:0x0089, B:24:0x006f, B:27:0x00b1, B:30:0x00b9, B:32:0x00c2, B:34:0x00cd, B:35:0x00d0, B:37:0x00d6, B:38:0x0115, B:42:0x0078, B:45:0x009c, B:47:0x00a4, B:50:0x00a9, B:54:0x0124), top: B:5:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0123 A[RETURN] */
    @com.lynx.tasm.behavior.LynxProp(name = "src")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setSrc(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.ui.LynxLottieView.setSrc(java.lang.String):void");
    }

    @LynxProp(defaultInt = 6, name = "rate")
    public final void setUpdateRate(int rate) {
        if (rate <= 0) {
            return;
        }
        this.f = rate;
    }

    @LynxProp(defaultInt = 0, name = "startframe")
    public final void setStartFrame(int startFrame) {
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, "com.byted.broadcast.lite")).setMinFrame(startFrame);
    }

    @LynxProp(defaultInt = -1, name = "endframe")
    public final void setEndFrame(int endFrame) {
        if (endFrame < 0) {
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, "com.byted.broadcast.lite")).setMaxFrame(Integer.MAX_VALUE);
        }
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, "com.byted.broadcast.lite")).setMaxFrame(endFrame);
    }

    public void onPropsUpdated() {
        super.onPropsUpdated();
        Log.i("LynxLottieView", "onPropsUpdated");
        if (this.c && !this.d && !this.j) {
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, "com.byted.broadcast.lite")).playAnimation();
        }
        this.j = false;
    }

    public void setEvents(Map<String, com.lynx.tasm.b.a> events) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(events, Map.class, "com.byted.broadcast.lite");
        super.setEvents(map);
        this.e = map != null ? map.keySet() : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, int i, int i2, int i3) {
        j jVar;
        com.lynx.tasm.c j;
        Set<String> set = this.e;
        if (set == null || !set.contains(str) || (jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), "com.byted.broadcast.lite"), j.class, "com.byted.broadcast.lite")) == null || (j = jVar.j()) == null) {
            return;
        }
        j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(new d(i, i2, i3, str, getSign(), str), com.lynx.tasm.b.b.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LynxLottieView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/ui/LynxLottieView$sendLottieEvent$1", "Lcom/lynx/tasm/event/LynxCustomEvent;", "eventParams", "", "", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends com.lynx.tasm.b.b {
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i, int i2, int i3, String str, int i4, String str2) {
            super(i4, str2);
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = str;
        }

        public Map<String, Object> a() {
            Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("current", Integer.valueOf(this.b));
            map.put("total", Integer.valueOf(this.c));
            map.put("loopIndex", Integer.valueOf(this.d));
            return map;
        }
    }

    public void onDetach() {
        super.onDetach();
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, "com.byted.broadcast.lite")).removeAllAnimatorListeners();
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, "com.byted.broadcast.lite")).removeAllUpdateListeners();
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(this.mView, LottieAnimationView.class, "com.byted.broadcast.lite")).cancelAnimation();
    }
}

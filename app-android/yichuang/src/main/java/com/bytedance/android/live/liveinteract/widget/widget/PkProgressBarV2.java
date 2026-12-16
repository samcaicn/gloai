package com.bytedance.android.live.liveinteract.widget.widget;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.widget.widget.PKProgressBar;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.model.PKAtmosphereAnimationUrl;
import com.bytedance.android.livesdkapi.depend.model.live.TeamTask;
import com.bytedance.android.livesdkapi.depend.model.live.TeamTaskConfig;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: PkProgressBarV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b+\u0018\u0000 w2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0003vwxB\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\b\u0010D\u001a\u00020\u0017H\u0002J\u0006\u0010E\u001a\u00020.J\u0006\u0010F\u001a\u00020.J\b\u0010G\u001a\u00020HH\u0002J\b\u0010I\u001a\u00020\u0017H\u0002J\u0012\u0010J\u001a\u00020H2\b\u0010K\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010L\u001a\u00020H2\b\u0010M\u001a\u0004\u0018\u00010NH\u0014J\u0006\u0010O\u001a\u00020HJ\u0010\u0010P\u001a\u00020H2\u0006\u0010Q\u001a\u00020\u0013H\u0016J\u0010\u0010R\u001a\u00020H2\u0006\u0010Q\u001a\u00020\u0013H\u0016J\u0018\u0010S\u001a\u00020H2\u0006\u0010T\u001a\u00020.2\u0006\u0010U\u001a\u00020.H\u0016J\u0006\u0010V\u001a\u00020HJ\u0006\u0010W\u001a\u00020HJ \u0010X\u001a\u00020H2\u0006\u0010Y\u001a\u00020.2\u0006\u0010Z\u001a\u00020.2\u0006\u0010[\u001a\u00020\u0017H\u0002J(\u0010\\\u001a\u00020H2\u0006\u0010]\u001a\u00020\u00132\u0006\u0010^\u001a\u00020\u00132\u0006\u0010_\u001a\u00020\u00132\u0006\u0010`\u001a\u00020\u0013H\u0002J\u0010\u0010a\u001a\u00020H2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\b\u0010b\u001a\u00020HH\u0002J\u000e\u0010c\u001a\u00020H2\u0006\u0010d\u001a\u00020\u0017J\u0016\u0010e\u001a\u00020H2\u0006\u0010Y\u001a\u00020.2\u0006\u0010[\u001a\u00020\u0017J\u0018\u0010f\u001a\u00020H2\u0006\u0010g\u001a\u00020\u00172\b\u0010h\u001a\u0004\u0018\u00010\u0015J\u0016\u0010i\u001a\u00020H2\u0006\u0010Z\u001a\u00020.2\u0006\u0010[\u001a\u00020\u0017J\b\u0010j\u001a\u00020HH\u0002J\u0018\u0010k\u001a\u00020H2\u0006\u0010l\u001a\u00020\u00172\u0006\u0010m\u001a\u00020.H\u0002J\b\u0010n\u001a\u00020HH\u0002J\b\u0010o\u001a\u00020\u0017H\u0002J\b\u0010p\u001a\u00020HH\u0002J\b\u0010q\u001a\u00020HH\u0002J\b\u0010r\u001a\u00020HH\u0002J\b\u0010s\u001a\u00020HH\u0002J\u0010\u0010t\u001a\u00020H2\u0006\u0010u\u001a\u00020\u0017H\u0002R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001a\u0010&\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\u001bR\u000e\u0010)\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00103\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0019\"\u0004\b5\u0010\u001bR\u001c\u00106\u001a\u0004\u0018\u000107X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0019\"\u0004\b>\u0010\u001bR\u0010\u0010?\u001a\u0004\u0018\u00010@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010CX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006y"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkProgressBarV2;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/live/liveinteract/widget/widget/PKProgressBar$OnProgressBarChangeListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dataHolder", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "getDataHolder", "()Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "setDataHolder", "(Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;)V", "mAnimationState", "Lcom/bytedance/android/live/liveinteract/widget/widget/PkProgressBarV2$AnimationState;", "mCurrentAnimationWidth", "", "mCurrentEmojiURl", "", "mDoubleAnimShown", "", "getMDoubleAnimShown", "()Z", "setMDoubleAnimShown", "(Z)V", "mDoubleAnimTimer", "Lio/reactivex/disposables/Disposable;", "getMDoubleAnimTimer", "()Lio/reactivex/disposables/Disposable;", "setMDoubleAnimTimer", "(Lio/reactivex/disposables/Disposable;)V", "mHasSendGift", "mInAddition", "getMInAddition", "setMInAddition", "mIsAnchor", "getMIsAnchor", "setMIsAnchor", "mIsAnimationToRight", "mLastTimeProgress", "mLeftTextAnimator", "Landroid/animation/ValueAnimator;", "mOldLeftValue", "", "mOldRightValue", "mProgress", "mRightTextAnimator", "mShouldShowTaskProgressIndicator", "mShowAdditionAnim", "getMShowAdditionAnim", "setMShowAdditionAnim", "mShowPkStarAnimationListener", "Lcom/bytedance/android/live/liveinteract/widget/widget/PkProgressBarV2$ShowPkStarAnimationListener;", "getMShowPkStarAnimationListener", "()Lcom/bytedance/android/live/liveinteract/widget/widget/PkProgressBarV2$ShowPkStarAnimationListener;", "setMShowPkStarAnimationListener", "(Lcom/bytedance/android/live/liveinteract/widget/widget/PkProgressBarV2$ShowPkStarAnimationListener;)V", "mShowSecKillLine", "getMShowSecKillLine", "setMShowSecKillLine", "mTextTypeface", "Landroid/graphics/Typeface;", "mUseRelativeScore", "mWaveAnimator", "Landroid/animation/ObjectAnimator;", "canShowTaskProgressIndicator", "getLeftValue", "getRightValue", "initAnimation", "", "isNewPkRect", "onChanged", "kvData", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onProgressAnimationChange", "progress", "onProgressChange", "onTextColorUpdate", "leftTextColor", "rightTextColor", "reset", "resetProgressToMiddle", "setAnimByValue", "leftValue", "rightValue", "teamTaskStateChanged", "setAnimationLayoutParams", "width", "height", "bottomMargin", "topMargin", "setDataholder", "setEmojiAnim", "setIsAnchor", "isAnchor", "setLeftValue", "setRelativeScore", "supportRelativeScore", "relativeScore", "setRightValue", "setStrongAnimation", "setValueText", "isLeft", "value", "setWeakAnimation", "showDoubleScoreAnimIfNeeded", "showWaveAnim", "startLeftTextAnim", "startRightTextAnim", "updateLeftMargin", "updatePKTeamTaskProgressIndicator", "show", "AnimationState", "Companion", "ShowPkStarAnimationListener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkProgressBarV2 extends FrameLayout implements Observer<com.bytedance.ies.sdk.widgets.d>, PKProgressBar.a {

    @Deprecated
    public static final b a = new b(null);
    private boolean b;
    private ValueAnimator c;
    private ValueAnimator d;
    private ObjectAnimator e;
    private Typeface f;
    private float g;
    private com.bytedance.android.live.linkpk.c h;
    private boolean i;
    private float j;
    private int k;
    private int l;
    private boolean m;
    private a n;
    private String o;
    private float p;
    private c q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private Disposable v;
    private boolean w;
    private boolean x;
    private HashMap y;

    /* compiled from: PkProgressBarV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkProgressBarV2$AnimationState;", "", "(Ljava/lang/String;I)V", "MIDDLE", "WEAK", "STRONG", "EMOJI", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        MIDDLE,
        WEAK,
        STRONG,
        EMOJI;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: PkProgressBarV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkProgressBarV2$ShowPkStarAnimationListener;", "", "onShowPkStarAnimation", "", "isLeft", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface c {
        void b(boolean z);
    }

    public View a(int i) {
        if (this.y == null) {
            this.y = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.y.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.y.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PkProgressBarV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Integer> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            PkProgressBarV2.this.setMDoubleAnimShown(true);
            PkProgressBarV2.this.setMInAddition(false);
            PkProgressBarV2.this.getV().dispose();
            PkProgressBarV2 pkProgressBarV2 = PkProgressBarV2.this;
            pkProgressBarV2.a(pkProgressBarV2.k, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PkProgressBarV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Throwable> {
        public static final e a = new e();

        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.rxutils.j.b();
        }
    }

    /* compiled from: PkProgressBarV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b!\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkProgressBarV2$Companion;", "", "()V", "DEFAULT_TEXT", "", "EMOJI_ANIM_HEIGHT", "", "EMOJI_ANIM_MARGIN_BOTTOM", "EMOJI_ANIM_WIDTH", "PK_ANIM_MARGIN_TO_DIVIDE", "PK_PROGRESS_ANIM_DOUBLE_SCORE_URL", "PK_PROGRESS_ANIM_STRONG_TO_RIGHT_IN_ADDITION_URL", "PK_PROGRESS_ANIM_TYPE_DOUBLE", "PK_PROGRESS_ANIM_TYPE_NORMAL", "PK_PROGRESS_ANIM_WEAK_TO_RIGHT_IN_ADDITION_URL", "PK_TEAM_TASK_INDICATOR_TOP_HIGH", "PK_TEAM_TASK_INDICATOR_TOP_NORMAL", "PK_TEXT_ANIMATION_IN_ADDITION_SIZE", "PK_TEXT_ANIMATION_SIZE", "PK_TEXT_IN_ADDITION_SIZE", "PK_TEXT_SIZE", "PROGRESS_HALF", "PROGRESS_LESS", "PROGRESS_MORE", "SCORE_RELATIVE_MARGIN_WIDTH", "STRONG_ANIM_HEIGHT", "STRONG_ANIM_IN_ADDITION_HEIGHT", "STRONG_ANIM_IN_ADDITION_MARGIN_BOTTOM", "STRONG_ANIM_IN_ADDITION_WIDTH", "STRONG_ANIM_MARGIN_BOTTOM", "STRONG_ANIM_WIDTH", "WEAK_ANIM_HEIGHT", "WEAK_ANIM_IN_ADDITION_HEIGHT", "WEAK_ANIM_IN_ADDITION_MARGIN_BOTTOM", "WEAK_ANIM_IN_ADDITION_MARGIN_TOP", "WEAK_ANIM_IN_ADDITION_WIDTH", "WEAK_ANIM_MARGIN_BOTTOM", "WEAK_ANIM_MARGIN_TOP", "WEAK_ANIM_WIDTH", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkProgressBarV2(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.PkProgressBarV2.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: getDataHolder, reason: from getter */
    public final com.bytedance.android.live.linkpk.c getH() {
        return this.h;
    }

    public final void setDataHolder(com.bytedance.android.live.linkpk.c cVar) {
        this.h = cVar;
    }

    /* renamed from: getMIsAnchor, reason: from getter */
    public final boolean getI() {
        return this.i;
    }

    public final void setMIsAnchor(boolean z) {
        this.i = z;
    }

    /* renamed from: getMShowPkStarAnimationListener, reason: from getter */
    public final c getQ() {
        return this.q;
    }

    public final void setMShowPkStarAnimationListener(c cVar) {
        this.q = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
    }

    /* renamed from: getMShowSecKillLine, reason: from getter */
    public final boolean getR() {
        return this.r;
    }

    public final void setMShowSecKillLine(boolean z) {
        this.r = z;
    }

    /* renamed from: getMShowAdditionAnim, reason: from getter */
    public final boolean getS() {
        return this.s;
    }

    public final void setMShowAdditionAnim(boolean z) {
        this.s = z;
    }

    /* renamed from: getMInAddition, reason: from getter */
    public final boolean getT() {
        return this.t;
    }

    public final void setMInAddition(boolean z) {
        this.t = z;
    }

    /* renamed from: getMDoubleAnimShown, reason: from getter */
    public final boolean getU() {
        return this.u;
    }

    public final void setMDoubleAnimShown(boolean z) {
        this.u = z;
    }

    /* renamed from: getMDoubleAnimTimer, reason: from getter */
    public final Disposable getV() {
        return this.v;
    }

    public final void setMDoubleAnimTimer(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(disposable2, "<set-?>");
        this.v = disposable2;
    }

    private final void a(float f2, float f3, float f4, float f5) {
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite");
        ViewGroup.LayoutParams layoutParams = hSImageView != null ? hSImageView.getLayoutParams() : null;
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams2.gravity = 80;
        layoutParams2.bottomMargin = an.a(f4);
        layoutParams2.topMargin = an.a(f5);
        layoutParams2.width = an.a(f2);
        layoutParams2.height = an.a(f3);
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite");
        if (hSImageView2 != null) {
            hSImageView2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
    }

    private final void d() {
        Integer num;
        int intValue;
        com.bytedance.android.live.linkpk.c cVar = this.h;
        if ((cVar != null ? (c.f) ZeusTransformUtils.preCheckCast(cVar.b("data_pk_state", c.f.b), c.f.class, "com.byted.broadcast.lite") : null) == c.f.e) {
            j();
            return;
        }
        com.bytedance.android.live.linkpk.c cVar2 = this.h;
        if (cVar2 == null || (num = (Integer) ZeusTransformUtils.preCheckCast(cVar2.b("data_pk_time_left", 0), Integer.class, "com.byted.broadcast.lite")) == null || (intValue = ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue()) == 0) {
            return;
        }
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_PK_SCORE_ANIMATION_TIME_THRESHOLD;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_PK_…_ANIMATION_TIME_THRESHOLD");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_PK_…TION_TIME_THRESHOLD.value");
        if (kotlin.jvm.internal.l.a(intValue, ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue()) < 0) {
            j();
        }
    }

    public final void a(boolean z, String str) {
        this.w = z;
        NoPaddingTextView noPaddingTextView = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_score_relative, "id", "tv_score_relative")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        if (noPaddingTextView != null) {
            noPaddingTextView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(int i, boolean z) {
        if (h()) {
            PKProgressBar pKProgressBar = (PKProgressBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar, "id", "pk_progressbar")), PKProgressBar.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(pKProgressBar, "pk_progressbar");
            a(i, pKProgressBar.getRightValue(), z);
        }
        a(true, i);
        PKProgressBar pKProgressBar2 = (PKProgressBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar, "id", "pk_progressbar")), PKProgressBar.class, "com.byted.broadcast.lite");
        if (pKProgressBar2 != null) {
            pKProgressBar2.setLeftValue(i);
        }
    }

    public final void b(int i, boolean z) {
        if (h()) {
            PKProgressBar pKProgressBar = (PKProgressBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar, "id", "pk_progressbar")), PKProgressBar.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(pKProgressBar, "pk_progressbar");
            a(pKProgressBar.getLeftValue(), i, z);
        }
        a(false, i);
        PKProgressBar pKProgressBar2 = (PKProgressBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar, "id", "pk_progressbar")), PKProgressBar.class, "com.byted.broadcast.lite");
        if (pKProgressBar2 != null) {
            pKProgressBar2.setRightValue(i);
        }
    }

    private final void a(int i, int i2, boolean z) {
        if (i == 0 && i2 == 0) {
            return;
        }
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.middle_anim, "id", "middle_anim")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(hSImageView, "middle_anim");
        hSImageView.setVisibility(8);
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(hSImageView2, "pk_progressbar_anim");
        hSImageView2.setVisibility(0);
        if (this.n == a.EMOJI) {
            return;
        }
        if (!g()) {
            if (i / (i + i2) > 0.65f) {
                if (this.n != a.STRONG || z) {
                    f();
                }
            } else if (this.n != a.WEAK || z) {
                e();
            }
        }
        this.k = i;
        this.l = i2;
        this.m = true;
        PKProgressBar pKProgressBar = (PKProgressBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar, "id", "pk_progressbar")), PKProgressBar.class, "com.byted.broadcast.lite");
        if (pKProgressBar != null) {
            pKProgressBar.a = this.m;
        }
    }

    private final void e() {
        if (this.t) {
            com.bytedance.android.live.liveinteract.plantform.utils.m.a((SimpleDraweeView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite"), "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_progressbar_anim_weak_to_right_in_addition.webp");
            a(95.0f, 33.0f, 0.0f, 4.0f);
            this.j = 95.0f;
        } else {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite");
            SettingKey<PKAtmosphereAnimationUrl> settingKey = LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS");
            com.bytedance.android.live.liveinteract.plantform.utils.m.a((SimpleDraweeView) hSImageView, ((PKAtmosphereAnimationUrl) ZeusTransformUtils.preCheckCast(settingKey.getValue(), PKAtmosphereAnimationUrl.class, "com.byted.broadcast.lite")).getB());
            a(50.0f, 33.0f, 0.0f, 4.0f);
            this.j = 50.0f;
        }
        this.n = a.WEAK;
    }

    private final void f() {
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_PK_BRAND_OPT_AUDIENCE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_PK_BRAND_OPT_AUDIENCE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 2) {
            l();
            k();
        }
        if (this.t) {
            com.bytedance.android.live.liveinteract.plantform.utils.m.a((SimpleDraweeView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite"), "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_progressbar_anim_strong_to_right_in_addition_new.webp");
            a(95.0f, 30.0f, 0.0f, 0.0f);
            this.j = 95.0f;
        } else {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite");
            SettingKey<PKAtmosphereAnimationUrl> settingKey2 = LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS;
            kotlin.jvm.internal.l.b(settingKey2, "LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS");
            com.bytedance.android.live.liveinteract.plantform.utils.m.a((SimpleDraweeView) hSImageView, ((PKAtmosphereAnimationUrl) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), PKAtmosphereAnimationUrl.class, "com.byted.broadcast.lite")).getC());
            a(50.0f, 28.0f, 3.0f, 0.0f);
            this.j = 50.0f;
        }
        this.n = a.STRONG;
    }

    private final boolean g() {
        TeamTask teamTask;
        TeamTaskConfig teamTaskConfig;
        if (!this.v.isDisposed()) {
            return true;
        }
        SettingKey<HashMap<String, String>> settingKey = LiveConfigSettingKeys.LIVE_PK_TASK_SCORE_WEBP;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_PK_TASK_SCORE_WEBP");
        HashMap hashMap = (HashMap) ZeusTransformUtils.preCheckCast(settingKey.getValue(), HashMap.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.linkpk.c cVar = this.h;
        String valueOf = (cVar == null || (teamTask = cVar.A) == null || (teamTaskConfig = teamTask.teamTaskConfig) == null) ? null : String.valueOf(teamTaskConfig.taskType);
        if (!this.t || this.u || !kotlin.jvm.internal.l.a(IHostAction.IBeautyValueChangeService.GENDER_ALL, (String) ZeusTransformUtils.preCheckCast(hashMap.get(valueOf), String.class, "com.byted.broadcast.lite"))) {
            return false;
        }
        a(95.0f, 30.0f, 0.0f, 0.0f);
        this.j = 95.0f;
        com.bytedance.android.live.liveinteract.plantform.utils.m.a((SimpleDraweeView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite"), "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_progressbar_anim_double_score_webp.webp");
        Disposable subscribe = Observable.just(0).delay(3000L, TimeUnit.MILLISECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(e.a, Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "Observable.just(0).delay…()\n                    })");
        this.v = subscribe;
        return true;
    }

    public final int getLeftValue() {
        PKProgressBar pKProgressBar = (PKProgressBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar, "id", "pk_progressbar")), PKProgressBar.class, "com.byted.broadcast.lite");
        if (pKProgressBar != null) {
            return pKProgressBar.getLeftValue();
        }
        return 0;
    }

    public final int getRightValue() {
        PKProgressBar pKProgressBar = (PKProgressBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar, "id", "pk_progressbar")), PKProgressBar.class, "com.byted.broadcast.lite");
        if (pKProgressBar != null) {
            return pKProgressBar.getRightValue();
        }
        return 0;
    }

    public final void a() {
        this.r = false;
        this.s = false;
        this.t = false;
        a(false);
        PKProgressBar pKProgressBar = (PKProgressBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar, "id", "pk_progressbar")), PKProgressBar.class, "com.byted.broadcast.lite");
        if (pKProgressBar != null) {
            pKProgressBar.a();
        }
    }

    public final void setDataholder(com.bytedance.android.live.linkpk.c cVar) {
        com.bytedance.ies.sdk.widgets.a a2;
        com.bytedance.ies.sdk.widgets.a a3;
        com.bytedance.ies.sdk.widgets.a a4;
        com.bytedance.ies.sdk.widgets.a a5;
        com.bytedance.ies.sdk.widgets.a a6;
        this.h = cVar;
        if (cVar != null && (a2 = cVar.a("data_pk_time_left", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) != null && (a3 = a2.a("data_pk_state", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) != null && (a4 = a3.a("data_pk_team_task_state", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) != null && (a5 = a4.a("data_pk_team_task_ratio_update", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) != null && (a6 = a5.a("data_pk_team_task_sec_kill_line_show", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) != null) {
            a6.a("data_pk_team_task_addition_anim_show", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        d();
    }

    public final void setIsAnchor(boolean isAnchor) {
        this.i = isAnchor;
        ((PKProgressBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar, "id", "pk_progressbar")), PKProgressBar.class, "com.byted.broadcast.lite")).setIsAnchor(isAnchor);
        if (h()) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.middle_anim, "id", "middle_anim")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
                return;
            }
            return;
        }
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.middle_anim, "id", "middle_anim")), HSImageView.class, "com.byted.broadcast.lite");
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001d, code lost:
    
        if (((com.bytedance.android.livesdk.model.PkAtmosphereSupportConfig) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0.getValue(), com.bytedance.android.livesdk.model.PkAtmosphereSupportConfig.class, "com.byted.broadcast.lite")).getA() == false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean h() {
        /*
            r4 = this;
            boolean r0 = r4.i
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.String r2 = "LiveSettingKeys.LIVE_PK_SUPPORT_ATMOSPHERE"
            if (r0 != 0) goto L1f
            com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdk.model.k> r0 = com.bytedance.android.livesdk.config.LiveSettingKeys.LIVE_PK_SUPPORT_ATMOSPHERE
            kotlin.jvm.internal.l.b(r0, r2)
            java.lang.Object r0 = r0.getValue()
            java.lang.Class<com.bytedance.android.livesdk.model.k> r3 = com.bytedance.android.livesdk.model.PkAtmosphereSupportConfig.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
            com.bytedance.android.livesdk.model.k r0 = (com.bytedance.android.livesdk.model.PkAtmosphereSupportConfig) r0
            boolean r0 = r0.getA()
            if (r0 != 0) goto L3a
        L1f:
            boolean r0 = r4.i
            if (r0 == 0) goto L3c
            com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdk.model.k> r0 = com.bytedance.android.livesdk.config.LiveSettingKeys.LIVE_PK_SUPPORT_ATMOSPHERE
            kotlin.jvm.internal.l.b(r0, r2)
            java.lang.Object r0 = r0.getValue()
            java.lang.Class<com.bytedance.android.livesdk.model.k> r2 = com.bytedance.android.livesdk.model.PkAtmosphereSupportConfig.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            com.bytedance.android.livesdk.model.k r0 = (com.bytedance.android.livesdk.model.PkAtmosphereSupportConfig) r0
            boolean r0 = r0.getB()
            if (r0 == 0) goto L3c
        L3a:
            r0 = 1
            goto L3d
        L3c:
            r0 = 0
        L3d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.PkProgressBarV2.h():boolean");
    }

    @Override // com.bytedance.android.live.liveinteract.widget.widget.PKProgressBar.a
    public void b(float f2) {
        NoPaddingTextView noPaddingTextView;
        CharSequence text;
        float width = (f2 * (getWidth() - an.a(60.0f))) + an.a(30);
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite");
        ViewGroup.LayoutParams layoutParams = hSImageView != null ? hSImageView.getLayoutParams() : null;
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams2.gravity = 8388691;
        if (this.m) {
            layoutParams2.leftMargin = (int) ((width - an.a(this.j)) + an.a(11.0f));
        } else {
            layoutParams2.leftMargin = (int) (width - an.a(11.0f));
        }
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite");
        if (hSImageView2 != null) {
            hSImageView2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ll_wave_anim, "id", "ll_wave_anim")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(linearLayout, "ll_wave_anim");
        int i = (int) width;
        ae.a((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"), i);
        if (!this.i && this.w && (noPaddingTextView = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_score_relative, "id", "tv_score_relative")), NoPaddingTextView.class, "com.byted.broadcast.lite")) != null && (text = noPaddingTextView.getText()) != null) {
            if (text.length() > 0) {
                NoPaddingTextView noPaddingTextView2 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ttlive_left_text, "id", "ttlive_left_text")), NoPaddingTextView.class, "com.byted.broadcast.lite");
                if (noPaddingTextView2 != null) {
                    noPaddingTextView2.setVisibility(8);
                }
                NoPaddingTextView noPaddingTextView3 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_text, "id", "right_text")), NoPaddingTextView.class, "com.byted.broadcast.lite");
                if (noPaddingTextView3 != null) {
                    noPaddingTextView3.setVisibility(8);
                }
                NoPaddingTextView noPaddingTextView4 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_score_relative, "id", "tv_score_relative")), NoPaddingTextView.class, "com.byted.broadcast.lite");
                if (noPaddingTextView4 != null) {
                    noPaddingTextView4.setVisibility(0);
                }
                NoPaddingTextView noPaddingTextView5 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_score_relative, "id", "tv_score_relative")), NoPaddingTextView.class, "com.byted.broadcast.lite");
                ViewGroup.LayoutParams layoutParams3 = noPaddingTextView5 != null ? noPaddingTextView5.getLayoutParams() : null;
                if (layoutParams3 == null) {
                    throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                }
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                layoutParams4.gravity = 16;
                NoPaddingTextView noPaddingTextView6 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_score_relative, "id", "tv_score_relative")), NoPaddingTextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(noPaddingTextView6, "tv_score_relative");
                int width2 = i - noPaddingTextView6.getWidth();
                if (width2 - an.a(15.0f) > 0) {
                    layoutParams4.leftMargin = width2 - an.a(15.0f);
                    NoPaddingTextView noPaddingTextView7 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_score_relative, "id", "tv_score_relative")), NoPaddingTextView.class, "com.byted.broadcast.lite");
                    if (noPaddingTextView7 != null) {
                        noPaddingTextView7.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_relative_score_left_text_color, "color", "ttlive_pk_relative_score_left_text_color")));
                    }
                } else {
                    layoutParams4.leftMargin = i + an.a(15.0f);
                    NoPaddingTextView noPaddingTextView8 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_score_relative, "id", "tv_score_relative")), NoPaddingTextView.class, "com.byted.broadcast.lite");
                    if (noPaddingTextView8 != null) {
                        noPaddingTextView8.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_relative_score_right_text_color, "color", "ttlive_pk_relative_score_right_text_color")));
                    }
                }
                NoPaddingTextView noPaddingTextView9 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_score_relative, "id", "tv_score_relative")), NoPaddingTextView.class, "com.byted.broadcast.lite");
                if (noPaddingTextView9 != null) {
                    noPaddingTextView9.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams4, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
        }
        NoPaddingTextView noPaddingTextView10 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ttlive_left_text, "id", "ttlive_left_text")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        if (noPaddingTextView10 != null) {
            noPaddingTextView10.setVisibility(0);
        }
        NoPaddingTextView noPaddingTextView11 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_text, "id", "right_text")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        if (noPaddingTextView11 != null) {
            noPaddingTextView11.setVisibility(0);
        }
        NoPaddingTextView noPaddingTextView12 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_score_relative, "id", "tv_score_relative")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        if (noPaddingTextView12 != null) {
            noPaddingTextView12.setVisibility(8);
        }
    }

    private final void i() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a(ZeusTransformUtils.mapRes(R.id.wave_anim, "id", "wave_anim")), "translationX", -an.a(67.0f), getWidth());
        this.e = ofFloat;
        if (ofFloat != null) {
            ofFloat.setDuration(1000L);
        }
        ObjectAnimator objectAnimator = this.e;
        if (objectAnimator != null) {
            objectAnimator.setRepeatCount(-1);
        }
        ObjectAnimator objectAnimator2 = this.e;
        if (objectAnimator2 != null) {
            objectAnimator2.setRepeatMode(1);
        }
        boolean z = this.s;
        if (z) {
            View a2 = a(ZeusTransformUtils.mapRes(R.id.wave_anim, "id", "wave_anim"));
            kotlin.jvm.internal.l.b(a2, "wave_anim");
            a2.setVisibility(0);
            ObjectAnimator objectAnimator3 = this.e;
            if (objectAnimator3 != null) {
                objectAnimator3.start();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        View a3 = a(ZeusTransformUtils.mapRes(R.id.wave_anim, "id", "wave_anim"));
        kotlin.jvm.internal.l.b(a3, "wave_anim");
        a3.setVisibility(8);
        ObjectAnimator objectAnimator4 = this.e;
        if (objectAnimator4 != null) {
            objectAnimator4.end();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.widget.widget.PKProgressBar.a
    public void a(int i, int i2) {
        if (this.t) {
            return;
        }
        NoPaddingTextView noPaddingTextView = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ttlive_left_text, "id", "ttlive_left_text")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        if (noPaddingTextView != null) {
            noPaddingTextView.setTextColor(i);
        }
        NoPaddingTextView noPaddingTextView2 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_text, "id", "right_text")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        if (noPaddingTextView2 != null) {
            noPaddingTextView2.setTextColor(i2);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.widget.widget.PKProgressBar.a
    public void a(float f2) {
        c cVar;
        com.bytedance.android.live.linkpk.c cVar2;
        this.g = f2;
        if (h()) {
            if (this.n == a.EMOJI) {
                j();
            }
            float f3 = this.p;
            if (f3 <= 0.5f && f2 > 0.5f) {
                c cVar3 = this.q;
                if (cVar3 != null) {
                    cVar3.b(true);
                }
            } else if (f3 <= 0.75f && f2 > 0.75f) {
                c cVar4 = this.q;
                if (cVar4 != null) {
                    cVar4.b(true);
                }
            } else if (f3 >= 0.5f && f2 < 0.5f) {
                c cVar5 = this.q;
                if (cVar5 != null) {
                    cVar5.b(false);
                }
            } else if (f3 >= 0.25f && f2 < 0.25f && (cVar = this.q) != null) {
                cVar.b(false);
            }
            this.p = f2;
            com.bytedance.android.live.linkpk.c cVar6 = this.h;
            if (cVar6 != null) {
                float f4 = cVar6.G;
                if (f4 > 0.0f && (cVar2 = this.h) != null) {
                    cVar2.a("data_pk_team_task_over_Line", Boolean.valueOf(f2 > f4));
                }
                a(f4 > 0.0f);
            }
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if ((dVar != null ? dVar.b() : null) == null) {
            return;
        }
        if (kotlin.jvm.internal.l.a(dVar.a(), "data_pk_time_left")) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite");
            if (num != null) {
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue();
                SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_PK_SCORE_ANIMATION_TIME_THRESHOLD;
                kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_PK_…_ANIMATION_TIME_THRESHOLD");
                Object value = settingKey.getValue();
                kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_PK_…TION_TIME_THRESHOLD.value");
                if (kotlin.jvm.internal.l.a(intValue, ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue()) > 0 || this.n == a.EMOJI) {
                    return;
                }
                j();
                this.n = a.EMOJI;
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.l.a(dVar.a(), "data_pk_state")) {
            if (((c.f) ZeusTransformUtils.preCheckCast(dVar.b(), c.f.class, "com.byted.broadcast.lite")) != c.f.e || this.n == a.EMOJI) {
                return;
            }
            j();
            this.n = a.EMOJI;
            return;
        }
        if (kotlin.jvm.internal.l.a(dVar.a(), "data_pk_team_task_state")) {
            if (((c.h) ZeusTransformUtils.preCheckCast(dVar.b(), c.h.class, "com.byted.broadcast.lite")) == c.h.h) {
                this.t = true;
                ((NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ttlive_left_text, "id", "ttlive_left_text")), NoPaddingTextView.class, "com.byted.broadcast.lite")).setTextSize(2, 20.0f);
                ((NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ttlive_left_text, "id", "ttlive_left_text")), NoPaddingTextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
                if (h()) {
                    a(this.k, true);
                    return;
                }
                return;
            }
            if (((c.h) ZeusTransformUtils.preCheckCast(dVar.b(), c.h.class, "com.byted.broadcast.lite")) == c.h.i) {
                this.t = false;
                ((NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ttlive_left_text, "id", "ttlive_left_text")), NoPaddingTextView.class, "com.byted.broadcast.lite")).setTextSize(2, 15.0f);
                ((NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ttlive_left_text, "id", "ttlive_left_text")), NoPaddingTextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#7D0044"));
                if (h()) {
                    a(this.k, true);
                    return;
                }
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.l.a(dVar.a(), "data_pk_team_task_sec_kill_line_show")) {
            Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite");
            boolean booleanValue = bool != null ? bool.booleanValue() : false;
            this.r = booleanValue;
            a(booleanValue);
            return;
        }
        if (kotlin.jvm.internal.l.a(dVar.a(), "data_pk_team_task_addition_anim_show")) {
            Boolean bool2 = (Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite");
            this.s = bool2 != null ? bool2.booleanValue() : false;
            i();
        }
    }

    private final void a(boolean z) {
        int a2;
        this.x = z;
        float f2 = this.g;
        com.bytedance.android.live.linkpk.c cVar = this.h;
        boolean z2 = f2 > (cVar != null ? cVar.G : 0.0f);
        PKTeamTaskProgressIndicator pKTeamTaskProgressIndicator = (PKTeamTaskProgressIndicator) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.team_task_indicator, "id", "team_task_indicator")), PKTeamTaskProgressIndicator.class, "com.byted.broadcast.lite");
        if (pKTeamTaskProgressIndicator != null) {
            pKTeamTaskProgressIndicator.setupParams(z2);
        }
        PKTeamTaskProgressIndicator pKTeamTaskProgressIndicator2 = (PKTeamTaskProgressIndicator) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.team_task_indicator, "id", "team_task_indicator")), PKTeamTaskProgressIndicator.class, "com.byted.broadcast.lite");
        ViewGroup.LayoutParams layoutParams = pKTeamTaskProgressIndicator2 != null ? pKTeamTaskProgressIndicator2.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class) ? layoutParams : null, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.linkpk.c cVar2 = this.h;
        float f3 = cVar2 != null ? cVar2.G : 0.0f;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = ((int) ((getWidth() - an.a(60.0f)) * f3)) + an.a(30) + an.a(7);
        }
        if (marginLayoutParams != null) {
            if (z2) {
                a2 = an.a(0.0f);
            } else {
                a2 = an.a(5.0f);
            }
            marginLayoutParams.topMargin = a2;
        }
        PKTeamTaskProgressIndicator pKTeamTaskProgressIndicator3 = (PKTeamTaskProgressIndicator) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.team_task_indicator, "id", "team_task_indicator")), PKTeamTaskProgressIndicator.class, "com.byted.broadcast.lite");
        if (pKTeamTaskProgressIndicator3 != null) {
            pKTeamTaskProgressIndicator3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
        if (z && this.r && f3 > 0) {
            PKTeamTaskProgressIndicator pKTeamTaskProgressIndicator4 = (PKTeamTaskProgressIndicator) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.team_task_indicator, "id", "team_task_indicator")), PKTeamTaskProgressIndicator.class, "com.byted.broadcast.lite");
            if (pKTeamTaskProgressIndicator4 != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(pKTeamTaskProgressIndicator4, View.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        PKTeamTaskProgressIndicator pKTeamTaskProgressIndicator5 = (PKTeamTaskProgressIndicator) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.team_task_indicator, "id", "team_task_indicator")), PKTeamTaskProgressIndicator.class, "com.byted.broadcast.lite");
        if (pKTeamTaskProgressIndicator5 != null) {
            ay.a((View) ZeusTransformUtils.preCheckCast(pKTeamTaskProgressIndicator5, View.class, "com.byted.broadcast.lite"));
        }
    }

    public final void b() {
        if (h()) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.middle_anim, "id", "middle_anim")), HSImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(hSImageView, "middle_anim");
            hSImageView.setVisibility(0);
        }
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(hSImageView2, "pk_progressbar_anim");
        hSImageView2.setVisibility(8);
        NoPaddingTextView noPaddingTextView = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_score_relative, "id", "tv_score_relative")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        if (noPaddingTextView != null) {
            noPaddingTextView.setVisibility(8);
        }
        this.o = "";
        this.m = true;
        if (!this.v.isDisposed()) {
            this.v.dispose();
        }
        this.n = a.MIDDLE;
        NoPaddingTextView noPaddingTextView2 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ttlive_left_text, "id", "ttlive_left_text")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(noPaddingTextView2, "ttlive_left_text");
        noPaddingTextView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(IHostAction.IBeautyValueChangeService.GENDER_MALE, CharSequence.class, "com.byted.broadcast.lite"));
        NoPaddingTextView noPaddingTextView3 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_text, "id", "right_text")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(noPaddingTextView3, "right_text");
        noPaddingTextView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(IHostAction.IBeautyValueChangeService.GENDER_MALE, CharSequence.class, "com.byted.broadcast.lite"));
        this.g = 0.5f;
        PKProgressBar pKProgressBar = (PKProgressBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar, "id", "pk_progressbar")), PKProgressBar.class, "com.byted.broadcast.lite");
        if (pKProgressBar != null) {
            pKProgressBar.a();
        }
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        a(false);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    private final void j() {
        String g2;
        if (h()) {
            float f2 = this.g;
            if (f2 > 0.5f) {
                if (f2 > 0.75f) {
                    SettingKey<PKAtmosphereAnimationUrl> settingKey = LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS;
                    kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS");
                    g2 = ((PKAtmosphereAnimationUrl) ZeusTransformUtils.preCheckCast(settingKey.getValue(), PKAtmosphereAnimationUrl.class, "com.byted.broadcast.lite")).getD();
                } else {
                    SettingKey<PKAtmosphereAnimationUrl> settingKey2 = LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS;
                    kotlin.jvm.internal.l.b(settingKey2, "LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS");
                    g2 = ((PKAtmosphereAnimationUrl) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), PKAtmosphereAnimationUrl.class, "com.byted.broadcast.lite")).getE();
                }
            } else if (f2 == 0.5f) {
                SettingKey<PKAtmosphereAnimationUrl> settingKey3 = LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS;
                kotlin.jvm.internal.l.b(settingKey3, "LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS");
                g2 = ((PKAtmosphereAnimationUrl) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), PKAtmosphereAnimationUrl.class, "com.byted.broadcast.lite")).getG();
            } else if (f2 < 0.25f) {
                SettingKey<PKAtmosphereAnimationUrl> settingKey4 = LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS;
                kotlin.jvm.internal.l.b(settingKey4, "LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS");
                g2 = ((PKAtmosphereAnimationUrl) ZeusTransformUtils.preCheckCast(settingKey4.getValue(), PKAtmosphereAnimationUrl.class, "com.byted.broadcast.lite")).getF();
            } else {
                SettingKey<PKAtmosphereAnimationUrl> settingKey5 = LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS;
                kotlin.jvm.internal.l.b(settingKey5, "LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS");
                g2 = ((PKAtmosphereAnimationUrl) ZeusTransformUtils.preCheckCast(settingKey5.getValue(), PKAtmosphereAnimationUrl.class, "com.byted.broadcast.lite")).getG();
            }
            if (!kotlin.jvm.internal.l.a(g2, this.o)) {
                com.bytedance.android.live.liveinteract.plantform.utils.m.a((SimpleDraweeView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite"), g2);
                a(28.0f, 28.0f, 0.0f, 0.0f);
                HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite");
                ViewGroup.LayoutParams layoutParams = hSImageView != null ? hSImageView.getLayoutParams() : null;
                if (layoutParams == null) {
                    throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                layoutParams2.leftMargin = (int) (((this.g * (getWidth() - an.a(60.0f))) + an.a(30)) - an.a(11.0f));
                HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite");
                if (hSImageView2 != null) {
                    hSImageView2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                }
                this.o = g2;
                HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView3, "pk_progressbar_anim");
                hSImageView3.setScaleX(1.0f);
                HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.middle_anim, "id", "middle_anim")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView4, "middle_anim");
                hSImageView4.setVisibility(8);
                HSImageView hSImageView5 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.pk_progressbar_anim, "id", "pk_progressbar_anim")), HSImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hSImageView5, "pk_progressbar_anim");
                hSImageView5.setVisibility(0);
            }
            this.j = 28.0f;
            this.n = a.EMOJI;
        }
    }

    private final void a(boolean z, int i) {
        String valueOf = String.valueOf(i);
        if (z) {
            NoPaddingTextView noPaddingTextView = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ttlive_left_text, "id", "ttlive_left_text")), NoPaddingTextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(noPaddingTextView, "ttlive_left_text");
            noPaddingTextView.setText((CharSequence) ZeusTransformUtils.preCheckCast(valueOf, CharSequence.class, "com.byted.broadcast.lite"));
            NoPaddingTextView noPaddingTextView2 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ttlive_left_text, "id", "ttlive_left_text")), NoPaddingTextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(noPaddingTextView2, "ttlive_left_text");
            noPaddingTextView2.setVisibility(0);
            SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_PK_BRAND_OPT_AUDIENCE;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_PK_BRAND_OPT_AUDIENCE");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num == null || num.intValue() != 2 || this.b) {
                l();
                this.b = false;
                return;
            }
            return;
        }
        NoPaddingTextView noPaddingTextView3 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_text, "id", "right_text")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(noPaddingTextView3, "right_text");
        noPaddingTextView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(valueOf, CharSequence.class, "com.byted.broadcast.lite"));
        NoPaddingTextView noPaddingTextView4 = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_text, "id", "right_text")), NoPaddingTextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(noPaddingTextView4, "right_text");
        noPaddingTextView4.setVisibility(0);
        SettingKey<Integer> settingKey2 = LiveSettingKeys.LIVE_PK_BRAND_OPT_AUDIENCE;
        kotlin.jvm.internal.l.b(settingKey2, "LiveSettingKeys.LIVE_PK_BRAND_OPT_AUDIENCE");
        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num2 == null || num2.intValue() != 2 || this.b) {
            k();
            this.b = false;
        }
    }

    private final void k() {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(15.0f, 20.0f);
            this.d = ofFloat;
            if (ofFloat != null) {
                ofFloat.setDuration(300);
            }
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.setRepeatCount(1);
            }
            ValueAnimator valueAnimator3 = this.d;
            if (valueAnimator3 != null) {
                valueAnimator3.setRepeatMode(2);
            }
            ValueAnimator valueAnimator4 = this.d;
            if (valueAnimator4 != null) {
                valueAnimator4.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new g(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            }
            ValueAnimator valueAnimator5 = this.d;
            if (valueAnimator5 != null) {
                valueAnimator5.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PkProgressBarV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements ValueAnimator.AnimatorUpdateListener {
        g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            kotlin.jvm.internal.l.d(valueAnimator, "animation");
            NoPaddingTextView noPaddingTextView = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(PkProgressBarV2.this.a(ZeusTransformUtils.mapRes(R.id.right_text, "id", "right_text")), NoPaddingTextView.class, "com.byted.broadcast.lite");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            noPaddingTextView.setTextSize(2, ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
        }
    }

    private final void l() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            if (this.t) {
                this.c = ValueAnimator.ofFloat(20.0f, 25.0f);
            } else {
                this.c = ValueAnimator.ofFloat(15.0f, 20.0f);
            }
            ValueAnimator valueAnimator2 = this.c;
            if (valueAnimator2 != null) {
                valueAnimator2.setDuration(300);
            }
            ValueAnimator valueAnimator3 = this.c;
            if (valueAnimator3 != null) {
                valueAnimator3.setRepeatCount(1);
            }
            ValueAnimator valueAnimator4 = this.c;
            if (valueAnimator4 != null) {
                valueAnimator4.setRepeatMode(2);
            }
            ValueAnimator valueAnimator5 = this.c;
            if (valueAnimator5 != null) {
                valueAnimator5.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new f(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            }
            ValueAnimator valueAnimator6 = this.c;
            if (valueAnimator6 != null) {
                valueAnimator6.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PkProgressBarV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements ValueAnimator.AnimatorUpdateListener {
        f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            kotlin.jvm.internal.l.d(valueAnimator, "animation");
            NoPaddingTextView noPaddingTextView = (NoPaddingTextView) ZeusTransformUtils.preCheckCast(PkProgressBarV2.this.a(ZeusTransformUtils.mapRes(R.id.ttlive_left_text, "id", "ttlive_left_text")), NoPaddingTextView.class, "com.byted.broadcast.lite");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            noPaddingTextView.setTextSize(2, ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
        }
    }

    public final void c() {
        com.bytedance.android.live.linkpk.c cVar = this.h;
        if (cVar != null) {
            cVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        if (this.v.isDisposed()) {
            return;
        }
        this.v.dispose();
    }
}

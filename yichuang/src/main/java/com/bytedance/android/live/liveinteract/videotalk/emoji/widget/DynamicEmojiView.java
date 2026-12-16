package com.bytedance.android.live.liveinteract.videotalk.emoji.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.k;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiAction;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiState;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.EmojiAnimEvent;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.facebook.drawee.backends.pipeline.c;
import com.facebook.drawee.backends.pipeline.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.n;

/* compiled from: DynamicEmojiView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\u001d2\b\b\u0002\u0010!\u001a\u00020\u0014J\u0006\u0010\"\u001a\u00020\u001dJ\b\u0010#\u001a\u00020\u0007H\u0002J\u0006\u0010$\u001a\u00020\u0014J\b\u0010%\u001a\u00020\u001dH\u0014J\b\u0010&\u001a\u00020\u001dH\u0014J\u001c\u0010'\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)H\u0002J\u0010\u0010+\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010,\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010-\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010.\u001a\u00020\u001dH\u0002J\u000e\u0010/\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u0010J\u0010\u00101\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u0012H\u0007J\u0010\u00103\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0006\u00104\u001a\u00020\u001dJ\u0006\u00105\u001a\u00020\u001dR\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ANIMATION_SHOW_TIME", "", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mDynamicEmojiAnim", "Landroid/graphics/drawable/Animatable;", "mEmojiAnimEventCallBack", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/EmojiAnimationEventCallback;", "mEmojiAnimListener", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/EmojiAnimationListener;", "mIsVisibleOnEnd", "", "randomDurationDisposable", "Lio/reactivex/disposables/Disposable;", "randomResultBitmap", "Landroid/graphics/Bitmap;", "randomResultDisposable", "stateMachine", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiStateMachine;", "consumeDynamicEmojiMessage", "", "emojiMessage", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "disableVisibleOnEnd", "needStop", "enableVisibleOnEnd", "getResourceLayout", "isEmojiPlaying", "onAttachedToWindow", "onDetachedFromWindow", "onStateChange", "from", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiState;", "to", "playDynamicEmoji", "playDynamicEmojiOnce", "playRandomDynamicEmoji", "reset", "setEmojiAnimCallback", "callback", "setOnEmojiAnimationListener", "listener", "showEmojiRandomResult", "stopDynamicEmojiAnim", "stopEmoji", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DynamicEmojiView extends FrameLayout {
    private final long ANIMATION_SHOW_TIME;
    private HashMap _$_findViewCache;
    private final CompositeDisposable compositeDisposable;
    private Animatable mDynamicEmojiAnim;
    private EmojiAnimationEventCallback mEmojiAnimEventCallBack;
    private EmojiAnimationListener mEmojiAnimListener;
    private boolean mIsVisibleOnEnd;
    private Disposable randomDurationDisposable;
    private Bitmap randomResultBitmap;
    private Disposable randomResultDisposable;
    private DynamicEmojiStateMachine stateMachine;

    public DynamicEmojiView(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null, 0, 6, null);
    }

    public DynamicEmojiView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this._$_findViewCache.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public /* synthetic */ DynamicEmojiView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DynamicEmojiView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiStateMachine r4 = new com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiStateMachine
            r4.<init>()
            r2.stateMachine = r4
            io.reactivex.disposables.CompositeDisposable r4 = new io.reactivex.disposables.CompositeDisposable
            r4.<init>()
            r2.compositeDisposable = r4
            r4 = 3000(0xbb8, double:1.482E-320)
            r2.ANIMATION_SHOW_TIME = r4
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = r2.getResourceLayout()
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            r0 = 1
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.compositeDisposable.add(k.a(this.stateMachine.stateObserver()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<n<? extends DynamicEmojiState, ? extends DynamicEmojiState>>() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiView$onAttachedToWindow$1
            public /* synthetic */ void accept(Object obj) {
                accept((n<? extends DynamicEmojiState, ? extends DynamicEmojiState>) ZeusTransformUtils.preCheckCast(obj, n.class, "com.byted.broadcast.lite"));
            }

            public final void accept(n<? extends DynamicEmojiState, ? extends DynamicEmojiState> nVar) {
                DynamicEmojiView.this.onStateChange((DynamicEmojiState) ZeusTransformUtils.preCheckCast(nVar.c(), DynamicEmojiState.class, "com.byted.broadcast.lite"), (DynamicEmojiState) ZeusTransformUtils.preCheckCast(nVar.d(), DynamicEmojiState.class, "com.byted.broadcast.lite"));
            }
        }, Consumer.class, "com.byted.broadcast.lite")));
    }

    private final int getResourceLayout() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_dynamic_emoji, "layout", "ttlive_view_dynamic_emoji");
    }

    @Deprecated(message = "监听动画进度方式替换，为了扩展监听多个动画节点", replaceWith = @ReplaceWith(expression = "DynamicEmoji.setEmojiAnimCallback()", imports = {}))
    public final void setOnEmojiAnimationListener(EmojiAnimationListener listener) {
        EmojiAnimationListener emojiAnimationListener = (EmojiAnimationListener) ZeusTransformUtils.wrapperContextForParams(listener, EmojiAnimationListener.class, "com.byted.broadcast.lite");
        l.d(emojiAnimationListener, "listener");
        this.mEmojiAnimListener = emojiAnimationListener;
    }

    public final void setEmojiAnimCallback(EmojiAnimationEventCallback callback) {
        EmojiAnimationEventCallback emojiAnimationEventCallback = (EmojiAnimationEventCallback) ZeusTransformUtils.wrapperContextForParams(callback, EmojiAnimationEventCallback.class, "com.byted.broadcast.lite");
        l.d(emojiAnimationEventCallback, "callback");
        this.mEmojiAnimEventCallBack = emojiAnimationEventCallback;
    }

    public final void consumeDynamicEmojiMessage(DynamicEmojiCoreInfo emojiMessage) {
        DynamicEmojiCoreInfo currMessage;
        l.d(emojiMessage, "emojiMessage");
        if (!ZeusTransformUtils.instanceOf(this.stateMachine.getState(), DynamicEmojiState.Idle.class) && (currMessage = this.stateMachine.currMessage()) != null) {
            this.stateMachine.transform((DynamicEmojiAction) ZeusTransformUtils.preCheckCast(new DynamicEmojiAction.End(currMessage), DynamicEmojiAction.class, "com.byted.broadcast.lite"));
        }
        this.stateMachine.transform((DynamicEmojiAction) ZeusTransformUtils.preCheckCast(new DynamicEmojiAction.Show(emojiMessage), DynamicEmojiAction.class, "com.byted.broadcast.lite"));
    }

    public final void enableVisibleOnEnd() {
        this.mIsVisibleOnEnd = true;
    }

    public static /* synthetic */ void disableVisibleOnEnd$default(DynamicEmojiView dynamicEmojiView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        dynamicEmojiView.disableVisibleOnEnd(z);
    }

    public final void disableVisibleOnEnd(boolean needStop) {
        this.mIsVisibleOnEnd = false;
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.emoji_animation, "id", "emoji_animation")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView, "emoji_animation");
        hSImageView.setVisibility(8);
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.emoji_animation, "id", "emoji_animation")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView2, "emoji_animation");
        hSImageView2.setVisibility(8);
        HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.emoji_random_result_iv, "id", "emoji_random_result_iv")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView3, "emoji_random_result_iv");
        hSImageView3.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStateChange(DynamicEmojiState from, DynamicEmojiState to) {
        if (ZeusTransformUtils.instanceOf(to, DynamicEmojiState.Show.class)) {
            playDynamicEmoji(((DynamicEmojiState.Show) ZeusTransformUtils.preCheckCast(to, DynamicEmojiState.Show.class, "com.byted.broadcast.lite")).getMessage());
            return;
        }
        if (ZeusTransformUtils.instanceOf(to, DynamicEmojiState.Randoming.class)) {
            playRandomDynamicEmoji(((DynamicEmojiState.Randoming) ZeusTransformUtils.preCheckCast(to, DynamicEmojiState.Randoming.class, "com.byted.broadcast.lite")).getMessage());
            return;
        }
        if (ZeusTransformUtils.instanceOf(to, DynamicEmojiState.ShowRandomResult.class)) {
            EmojiAnimationEventCallback emojiAnimationEventCallback = this.mEmojiAnimEventCallBack;
            if (emojiAnimationEventCallback != null) {
                emojiAnimationEventCallback.onEmojiAnimEvent((EmojiAnimEvent) ZeusTransformUtils.preCheckCast(new EmojiAnimEvent.EmojiOnRandomResultEvent(((DynamicEmojiState.ShowRandomResult) ZeusTransformUtils.preCheckCast(to, DynamicEmojiState.ShowRandomResult.class, "com.byted.broadcast.lite")).getMessage()), EmojiAnimEvent.class, "com.byted.broadcast.lite"));
            }
            showEmojiRandomResult(((DynamicEmojiState.ShowRandomResult) ZeusTransformUtils.preCheckCast(to, DynamicEmojiState.ShowRandomResult.class, "com.byted.broadcast.lite")).getMessage());
            return;
        }
        if (ZeusTransformUtils.instanceOf(to, DynamicEmojiState.End.class)) {
            EmojiAnimationEventCallback emojiAnimationEventCallback2 = this.mEmojiAnimEventCallBack;
            if (emojiAnimationEventCallback2 != null) {
                emojiAnimationEventCallback2.onEmojiAnimEvent((EmojiAnimEvent) ZeusTransformUtils.preCheckCast(new EmojiAnimEvent.EmojiOnEndEvent(((DynamicEmojiState.End) ZeusTransformUtils.preCheckCast(to, DynamicEmojiState.End.class, "com.byted.broadcast.lite")).getMessage()), EmojiAnimEvent.class, "com.byted.broadcast.lite"));
            }
            EmojiAnimationListener emojiAnimationListener = this.mEmojiAnimListener;
            if (emojiAnimationListener != null) {
                emojiAnimationListener.onEnd(((DynamicEmojiState.End) ZeusTransformUtils.preCheckCast(to, DynamicEmojiState.End.class, "com.byted.broadcast.lite")).getMessage());
            }
            a.a().a(new TalkRoomEmojiEvent(2, ((DynamicEmojiState.End) ZeusTransformUtils.preCheckCast(to, DynamicEmojiState.End.class, "com.byted.broadcast.lite")).getMessage().getDynamicEmoji(), false, 4, null));
            reset();
            return;
        }
        ZeusTransformUtils.instanceOf(to, DynamicEmojiState.Idle.class);
    }

    private final void playDynamicEmoji(DynamicEmojiCoreInfo emojiMessage) {
        if (emojiMessage.getDynamicEmoji().isRandomEmoji) {
            this.stateMachine.transform((DynamicEmojiAction) ZeusTransformUtils.preCheckCast(new DynamicEmojiAction.Random(emojiMessage), DynamicEmojiAction.class, "com.byted.broadcast.lite"));
        } else {
            playDynamicEmojiOnce(emojiMessage);
        }
    }

    private final void playDynamicEmojiOnce(final DynamicEmojiCoreInfo emojiMessage) {
        this.randomDurationDisposable = Observable.timer(emojiMessage.getDynamicEmoji().getDynamicAnimDuration(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiView$playDynamicEmojiOnce$1
            public /* synthetic */ void accept(Object obj) {
                accept((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Long l) {
                DynamicEmojiStateMachine dynamicEmojiStateMachine;
                dynamicEmojiStateMachine = DynamicEmojiView.this.stateMachine;
                dynamicEmojiStateMachine.transform((DynamicEmojiAction) ZeusTransformUtils.preCheckCast(new DynamicEmojiAction.End(emojiMessage), DynamicEmojiAction.class, "com.byted.broadcast.lite"));
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.emoji_animation, "id", "emoji_animation")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView, "emoji_animation");
        hSImageView.setVisibility(0);
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.emoji_animation, "id", "emoji_animation")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView2, "emoji_animation");
        hSImageView2.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(c.a().a(com.bytedance.android.livesdk.chatroom.utils.l.c(emojiMessage.getDynamicEmoji().emojiDynamicImage)), e.class, "com.byted.broadcast.lite")).c(true), e.class, "com.byted.broadcast.lite")).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new com.facebook.drawee.b.c<Object>() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiView$playDynamicEmojiOnce$2
            public void onFinalImageSet(String id, Object imageInfo, Animatable animatable) {
                DynamicEmojiView.this.mDynamicEmojiAnim = (Animatable) ZeusTransformUtils.wrapperContextForParams((Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"), Animatable.class, "com.byted.broadcast.lite");
            }

            public void onFailure(String id, Throwable throwable) {
                super.onFailure(id, throwable);
            }
        }, com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), e.class, "com.byted.broadcast.lite")).j(), com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
    }

    private final void playRandomDynamicEmoji(final DynamicEmojiCoreInfo emojiMessage) {
        this.randomDurationDisposable = Observable.timer(emojiMessage.getDynamicEmoji().getDynamicAnimDuration(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiView$playRandomDynamicEmoji$1
            public /* synthetic */ void accept(Object obj) {
                accept((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Long l) {
                DynamicEmojiStateMachine dynamicEmojiStateMachine;
                dynamicEmojiStateMachine = DynamicEmojiView.this.stateMachine;
                dynamicEmojiStateMachine.transform((DynamicEmojiAction) ZeusTransformUtils.preCheckCast(new DynamicEmojiAction.ShowRandomResult(emojiMessage), DynamicEmojiAction.class, "com.byted.broadcast.lite"));
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
        this.randomResultBitmap = (Bitmap) ZeusTransformUtils.preCheckCast((Object) null, Bitmap.class, "com.byted.broadcast.lite");
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.emoji_animation, "id", "emoji_animation")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView, "emoji_animation");
        hSImageView.setVisibility(0);
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.emoji_animation, "id", "emoji_animation")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView2, "emoji_animation");
        hSImageView2.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(c.a().a(com.bytedance.android.livesdk.chatroom.utils.l.c(emojiMessage.getDynamicEmoji().emojiDynamicImage)), e.class, "com.byted.broadcast.lite")).c(true), e.class, "com.byted.broadcast.lite")).j(), com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        x.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), emojiMessage.getRandomEmojiImage());
    }

    private final void showEmojiRandomResult(final DynamicEmojiCoreInfo emojiMessage) {
        this.randomResultDisposable = Observable.timer(emojiMessage.getDynamicEmoji().getEmojiResultShowDuration(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiView$showEmojiRandomResult$1
            public /* synthetic */ void accept(Object obj) {
                accept((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Long l) {
                DynamicEmojiStateMachine dynamicEmojiStateMachine;
                dynamicEmojiStateMachine = DynamicEmojiView.this.stateMachine;
                dynamicEmojiStateMachine.transform((DynamicEmojiAction) ZeusTransformUtils.preCheckCast(new DynamicEmojiAction.End(emojiMessage), DynamicEmojiAction.class, "com.byted.broadcast.lite"));
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.emoji_random_result_iv, "id", "emoji_random_result_iv")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView, "emoji_random_result_iv");
        hSImageView.setVisibility(0);
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.emoji_animation, "id", "emoji_animation")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView2, "emoji_animation");
        hSImageView2.setVisibility(8);
        HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.emoji_random_result_iv, "id", "emoji_random_result_iv")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView3, "emoji_random_result_iv");
        hSImageView3.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(c.a().a(com.bytedance.android.livesdk.chatroom.utils.l.c(emojiMessage.getRandomEmojiImage())), e.class, "com.byted.broadcast.lite")).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new com.facebook.drawee.b.c<Object>() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiView$showEmojiRandomResult$2
            public void onFinalImageSet(String id, Object imageInfo, Animatable animatable) {
            }

            public void onFailure(String id, Throwable throwable) {
                DynamicEmojiStateMachine dynamicEmojiStateMachine;
                dynamicEmojiStateMachine = DynamicEmojiView.this.stateMachine;
                dynamicEmojiStateMachine.transform((DynamicEmojiAction) ZeusTransformUtils.preCheckCast(new DynamicEmojiAction.End(emojiMessage), DynamicEmojiAction.class, "com.byted.broadcast.lite"));
            }
        }, com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), e.class, "com.byted.broadcast.lite")).j(), com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
    }

    private final void reset() {
        this.stateMachine.transform((DynamicEmojiAction) ZeusTransformUtils.preCheckCast(new DynamicEmojiAction.Reset(), DynamicEmojiAction.class, "com.byted.broadcast.lite"));
        this.randomResultBitmap = (Bitmap) ZeusTransformUtils.preCheckCast((Object) null, Bitmap.class, "com.byted.broadcast.lite");
        Disposable disposable = this.randomDurationDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        Disposable disposable2 = this.randomResultDisposable;
        if (disposable2 != null && !disposable2.isDisposed()) {
            disposable2.dispose();
        }
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.emoji_animation, "id", "emoji_animation")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView, "emoji_animation");
        if (hSImageView.getVisibility() == 0 && !this.mIsVisibleOnEnd) {
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.emoji_animation, "id", "emoji_animation")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView2, "emoji_animation");
            hSImageView2.setVisibility(8);
        }
        HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.emoji_random_result_iv, "id", "emoji_random_result_iv")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView3, "emoji_random_result_iv");
        if (hSImageView3.getVisibility() != 0 || this.mIsVisibleOnEnd) {
            return;
        }
        HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.emoji_random_result_iv, "id", "emoji_random_result_iv")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView4, "emoji_random_result_iv");
        hSImageView4.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        reset();
        this.compositeDisposable.clear();
    }

    public final void stopEmoji() {
        DynamicEmojiCoreInfo currMessage = this.stateMachine.currMessage();
        if (currMessage != null) {
            this.stateMachine.transform((DynamicEmojiAction) ZeusTransformUtils.preCheckCast(new DynamicEmojiAction.End(currMessage), DynamicEmojiAction.class, "com.byted.broadcast.lite"));
        }
    }

    public final void stopDynamicEmojiAnim() {
        Animatable animatable = this.mDynamicEmojiAnim;
        if (animatable != null) {
            animatable.stop();
        }
    }

    public final boolean isEmojiPlaying() {
        return !ZeusTransformUtils.instanceOf(this.stateMachine.getState(), DynamicEmojiState.Idle.class);
    }
}

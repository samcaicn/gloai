package com.bytedance.android.livesdk.interactivity.comment.audio;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.effect.soundeffect.AudioWaveView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bm;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: AudioPanelView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\r\u0018\u0000 =2\u00020\u0001:\u0006<=>?@AB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u0010/\u001a\u00020!2\u0006\u0010-\u001a\u00020.H\u0002J\u000e\u00100\u001a\u00020'2\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u00020'2\u0006\u00104\u001a\u000205J\b\u00106\u001a\u00020'H\u0014J\u0010\u00107\u001a\u00020!2\u0006\u0010-\u001a\u00020.H\u0016J\u000e\u00108\u001a\u00020'2\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u00109\u001a\u00020'*\u00020\u00142\u0006\u0010:\u001a\u00020\u001fH\u0002J\u0014\u0010;\u001a\u00020'*\u00020\u00142\u0006\u0010:\u001a\u00020\u001fH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00060\u0010R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\"\u001a\u001a\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "asrWaveView", "Lcom/bytedance/android/live/effect/soundeffect/AudioWaveView;", "audioPresenter", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$IAudioPresenter;", "cancelBtn", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/RoundScaleView;", "countDownTask", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$CountDownTask;", "countDownView", "Lcom/airbnb/lottie/LottieAnimationView;", "displayAreaBg", "Landroid/view/View;", "hintText", "Landroid/widget/TextView;", "lastArea", "openKeyboardBtn", "recordBtn", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/RecordBtnView;", "recordWaveView", "startTask", "Ljava/lang/Runnable;", "startTime", "", "starting", "", "stateMachine", "Lcom/bytedance/android/livesdk/utils/StateMachine;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "Lkotlin/Function0;", "", "textShadow", "transferBtn", "transferTextWarning", "transferredText", "getArea", "event", "Landroid/view/MotionEvent;", "inRecordBtn", "onAudioAsrResultReceived", "result", "", "onAudioPCMDataReceived", "data", "", "onDetachedFromWindow", "onTouchEvent", "setAudioPresenter", "fadeIn", "duration", "fadeOut", "AutoRotateImageSpan", "Companion", "CountDownTask", "Event", "IAudioPresenter", "State", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AudioPanelView extends ConstraintLayout {
    private View c;
    private RecordBtnView d;
    private RoundScaleView e;
    private RoundScaleView f;
    private View g;
    private TextView h;
    private AudioWaveView i;
    private LottieAnimationView j;
    private AudioWaveView k;
    private TextView l;
    private TextView m;
    private View n;
    private int o;
    private e p;
    private long q;
    private boolean r;
    private Runnable s;
    private final c t;
    private final bm<f, d, Function0<ab>> u;
    public static final b b = new b(null);
    public static final int a = an.a(350.0f);

    /* compiled from: AudioPanelView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$IAudioPresenter;", "", "cancel", "", "disableTouchEvent", "enableTouchEvent", "finishAsr", "finishRecord", "resetAsrResult", "startRecord", "switchToAsr", "switchToKeyboard", "switchToRecord", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface e {
        void a();

        void b();

        void c();

        void d();

        void e();

        void f();

        void g();

        void h();

        void i();

        void j();
    }

    public AudioPanelView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudioPanelView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u0002H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "Lkotlin/Function0;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i extends m implements Function1<bm.c<f, d, Function0<? extends ab>>, ab> {
        i() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*$\u0012\u0004\u0012\u00020\u00030\u0002R\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Init;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "Lkotlin/Function0;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<bm.c<f, d, Function0<? extends ab>>.a<f.b>, ab> {
            AnonymousClass1() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lkotlin/Function0;", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Init;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$InitToRecord;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01541 extends m implements Function2<f.b, d.e, bm.b.a.a<? extends f, ? extends Function0<? extends ab>>> {
                final /* synthetic */ bm.c.a b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01541(bm.c.a aVar) {
                    super(2);
                    this.b = aVar;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: AudioPanelView.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class C01551 extends m implements Function0<ab> {
                    C01551() {
                        super(0);
                    }

                    public /* synthetic */ Object invoke() {
                        a();
                        return ab.a;
                    }

                    public final void a() {
                        ay.a(AudioPanelView.this.c);
                        ay.c((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.f, View.class, "com.byted.broadcast.lite"));
                        ay.c((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.e, View.class, "com.byted.broadcast.lite"));
                        ay.c(AudioPanelView.this.g);
                        ay.c((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.i, View.class, "com.byted.broadcast.lite"));
                        AudioPanelView.this.i.a();
                        e eVar = AudioPanelView.this.p;
                        if (eVar != null) {
                            eVar.i();
                        }
                        AudioPanelView.this.q = System.currentTimeMillis();
                        AudioPanelView.this.t.a();
                        e eVar2 = AudioPanelView.this.p;
                        if (eVar2 != null) {
                            eVar2.b();
                        }
                    }
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((f.b) ZeusTransformUtils.preCheckCast(obj, f.b.class, "com.byted.broadcast.lite"), (d.e) ZeusTransformUtils.preCheckCast(obj2, d.e.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<f, Function0<ab>> a(f.b bVar, d.e eVar) {
                    l.d(bVar, "$receiver");
                    l.d(eVar, "it");
                    return this.b.a(bVar, f.c.a, new C01551());
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Init;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$1$2, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass2 extends m implements Function2<f.b, d, ab> {
                AnonymousClass2() {
                    super(2);
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((f.b) ZeusTransformUtils.preCheckCast(obj, f.b.class, "com.byted.broadcast.lite"), (d) ZeusTransformUtils.preCheckCast(obj2, d.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }

                public final void a(f.b bVar, d dVar) {
                    l.d(bVar, "$receiver");
                    l.d(dVar, "it");
                    com.bytedance.android.live.core.b.a.b("AudioPanelView", "enter init");
                    AudioPanelView.this.o = -1;
                    ay.c(AudioPanelView.this.c);
                    TextView textView = AudioPanelView.this.h;
                    textView.animate().cancel();
                    textView.setAlpha(1.0f);
                    ay.c((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"));
                    textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_audio_comment_record_press_speak, "string", "ttlive_audio_comment_record_press_speak")), CharSequence.class, "com.byted.broadcast.lite"));
                    ay.a(AudioPanelView.this.g);
                    ay.a((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.f, View.class, "com.byted.broadcast.lite"));
                    ay.a((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.e, View.class, "com.byted.broadcast.lite"));
                    AudioPanelView.this.d.c();
                    ay.a((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.i, View.class, "com.byted.broadcast.lite"));
                    ay.a((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.k, View.class, "com.byted.broadcast.lite"));
                    e eVar = AudioPanelView.this.p;
                    if (eVar != null) {
                        eVar.j();
                    }
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<f, d, Function0<ab>>.a<f.b> aVar) {
                l.d(aVar, "$receiver");
                aVar.a(bm.d.a.a(d.e.class), (Function2) ZeusTransformUtils.preCheckCast(new C01541(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a((Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass2(), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*$\u0012\u0004\u0012\u00020\u00030\u0002R\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Record;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "Lkotlin/Function0;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$2, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass2 extends m implements Function1<bm.c<f, d, Function0<? extends ab>>.a<f.c>, ab> {
            AnonymousClass2() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lkotlin/Function0;", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Record;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$RecordToCancel;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$2$1, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass1 extends m implements Function2<f.c, d.g, bm.b.a.a<? extends f, ? extends Function0<? extends ab>>> {
                final /* synthetic */ bm.c.a b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(bm.c.a aVar) {
                    super(2);
                    this.b = aVar;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: AudioPanelView.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$2$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class C01561 extends m implements Function0<ab> {
                    C01561() {
                        super(0);
                    }

                    public /* synthetic */ Object invoke() {
                        a();
                        return ab.a;
                    }

                    public final void a() {
                        AudioPanelView.this.d.b();
                    }
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((f.c) ZeusTransformUtils.preCheckCast(obj, f.c.class, "com.byted.broadcast.lite"), (d.g) ZeusTransformUtils.preCheckCast(obj2, d.g.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<f, Function0<ab>> a(f.c cVar, d.g gVar) {
                    l.d(cVar, "$receiver");
                    l.d(gVar, "it");
                    return this.b.a(cVar, f.a.a, new C01561());
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lkotlin/Function0;", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Record;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$RecordToTransfer;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$2$2, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01572 extends m implements Function2<f.c, d.h, bm.b.a.a<? extends f, ? extends Function0<? extends ab>>> {
                final /* synthetic */ bm.c.a b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01572(bm.c.a aVar) {
                    super(2);
                    this.b = aVar;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: AudioPanelView.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$2$2$1, reason: invalid class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class AnonymousClass1 extends m implements Function0<ab> {
                    AnonymousClass1() {
                        super(0);
                    }

                    public /* synthetic */ Object invoke() {
                        a();
                        return ab.a;
                    }

                    public final void a() {
                        AudioPanelView.this.b((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.h, View.class, "com.byted.broadcast.lite"), 200L);
                        AudioPanelView.this.b((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.i, View.class, "com.byted.broadcast.lite"), 200L);
                        AudioPanelView.this.d.b();
                        AudioPanelView.this.t.b();
                        e eVar = AudioPanelView.this.p;
                        if (eVar != null) {
                            eVar.e();
                        }
                    }
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((f.c) ZeusTransformUtils.preCheckCast(obj, f.c.class, "com.byted.broadcast.lite"), (d.h) ZeusTransformUtils.preCheckCast(obj2, d.h.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<f, Function0<ab>> a(f.c cVar, d.h hVar) {
                    l.d(cVar, "$receiver");
                    l.d(hVar, "it");
                    return this.b.a(cVar, f.d.a, new AnonymousClass1());
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lkotlin/Function0;", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Record;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$FinishRecord;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$2$3, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass3 extends m implements Function2<f.c, d.c, bm.b.a.a<? extends f, ? extends Function0<? extends ab>>> {
                final /* synthetic */ bm.c.a b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass3(bm.c.a aVar) {
                    super(2);
                    this.b = aVar;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: AudioPanelView.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$2$3$1, reason: invalid class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class AnonymousClass1 extends m implements Function0<ab> {
                    AnonymousClass1() {
                        super(0);
                    }

                    public /* synthetic */ Object invoke() {
                        a();
                        return ab.a;
                    }

                    public final void a() {
                        AudioPanelView.this.t.b();
                        if (System.currentTimeMillis() - AudioPanelView.this.q > 800) {
                            e eVar = AudioPanelView.this.p;
                            if (eVar != null) {
                                eVar.g();
                                return;
                            }
                            return;
                        }
                        e eVar2 = AudioPanelView.this.p;
                        if (eVar2 != null) {
                            eVar2.h();
                        }
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_audio_duration_too_short, "string", "ttlive_audio_duration_too_short"));
                    }
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((f.c) ZeusTransformUtils.preCheckCast(obj, f.c.class, "com.byted.broadcast.lite"), (d.c) ZeusTransformUtils.preCheckCast(obj2, d.c.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<f, Function0<ab>> a(f.c cVar, d.c cVar2) {
                    l.d(cVar, "$receiver");
                    l.d(cVar2, "it");
                    return this.b.a(cVar, f.b.a, new AnonymousClass1());
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lkotlin/Function0;", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Record;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$Interrupt;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$2$4, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass4 extends m implements Function2<f.c, d.f, bm.b.a.a<? extends f, ? extends Function0<? extends ab>>> {
                final /* synthetic */ bm.c.a b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass4(bm.c.a aVar) {
                    super(2);
                    this.b = aVar;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: AudioPanelView.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$2$4$1, reason: invalid class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class AnonymousClass1 extends m implements Function0<ab> {
                    AnonymousClass1() {
                        super(0);
                    }

                    public /* synthetic */ Object invoke() {
                        a();
                        return ab.a;
                    }

                    public final void a() {
                        AudioPanelView.this.t.b();
                        e eVar = AudioPanelView.this.p;
                        if (eVar != null) {
                            eVar.h();
                        }
                    }
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((f.c) ZeusTransformUtils.preCheckCast(obj, f.c.class, "com.byted.broadcast.lite"), (d.f) ZeusTransformUtils.preCheckCast(obj2, d.f.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<f, Function0<ab>> a(f.c cVar, d.f fVar) {
                    l.d(cVar, "$receiver");
                    l.d(fVar, "it");
                    return this.b.a(cVar, f.b.a, new AnonymousClass1());
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Record;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$2$5, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass5 extends m implements Function2<f.c, d, ab> {
                AnonymousClass5() {
                    super(2);
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((f.c) ZeusTransformUtils.preCheckCast(obj, f.c.class, "com.byted.broadcast.lite"), (d) ZeusTransformUtils.preCheckCast(obj2, d.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }

                public final void a(f.c cVar, d dVar) {
                    l.d(cVar, "$receiver");
                    l.d(dVar, "it");
                    AudioPanelView.this.h.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_record_hint_text, "string", "ttlive_record_hint_text")), CharSequence.class, "com.byted.broadcast.lite"));
                    AudioPanelView.this.d.a();
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<f, d, Function0<ab>>.a<f.c> aVar) {
                l.d(aVar, "$receiver");
                aVar.a(bm.d.a.a(d.g.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a.a(d.h.class), (Function2) ZeusTransformUtils.preCheckCast(new C01572(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a.a(d.c.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass3(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a.a(d.f.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass4(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a((Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass5(), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*$\u0012\u0004\u0012\u00020\u00030\u0002R\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Transfer;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "Lkotlin/Function0;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$3, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass3 extends m implements Function1<bm.c<f, d, Function0<? extends ab>>.a<f.d>, ab> {
            AnonymousClass3() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lkotlin/Function0;", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Transfer;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$TransferToRecord;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$3$1, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass1 extends m implements Function2<f.d, d.i, bm.b.a.a<? extends f, ? extends Function0<? extends ab>>> {
                final /* synthetic */ bm.c.a b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(bm.c.a aVar) {
                    super(2);
                    this.b = aVar;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: AudioPanelView.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$3$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class C01581 extends m implements Function0<ab> {
                    C01581() {
                        super(0);
                    }

                    public /* synthetic */ Object invoke() {
                        a();
                        return ab.a;
                    }

                    public final void a() {
                        AudioPanelView.this.b((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.k, View.class, "com.byted.broadcast.lite"), 200L);
                        AudioPanelView.this.a((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.h, View.class, "com.byted.broadcast.lite"), 200L);
                        AudioPanelView.this.a((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.i, View.class, "com.byted.broadcast.lite"), 200L);
                        AudioPanelView.this.i.a();
                        AudioPanelView.this.q = System.currentTimeMillis();
                        AudioPanelView.this.t.a();
                        AudioPanelView.this.l.setText((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite"));
                        e eVar = AudioPanelView.this.p;
                        if (eVar != null) {
                            eVar.c();
                        }
                    }
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((f.d) ZeusTransformUtils.preCheckCast(obj, f.d.class, "com.byted.broadcast.lite"), (d.i) ZeusTransformUtils.preCheckCast(obj2, d.i.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<f, Function0<ab>> a(f.d dVar, d.i iVar) {
                    l.d(dVar, "$receiver");
                    l.d(iVar, "it");
                    return this.b.a(dVar, f.c.a, new C01581());
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lkotlin/Function0;", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Transfer;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$FinishTransfer;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$3$2, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass2 extends m implements Function2<f.d, d.C0153d, bm.b.a.a<? extends f, ? extends Function0<? extends ab>>> {
                final /* synthetic */ bm.c.a b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(bm.c.a aVar) {
                    super(2);
                    this.b = aVar;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: AudioPanelView.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$3$2$1, reason: invalid class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class AnonymousClass1 extends m implements Function0<ab> {
                    AnonymousClass1() {
                        super(0);
                    }

                    public /* synthetic */ Object invoke() {
                        a();
                        return ab.a;
                    }

                    public final void a() {
                        AudioPanelView.this.h.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_color_BF_161823, "color", "ttlive_color_BF_161823")));
                        e eVar = AudioPanelView.this.p;
                        if (eVar != null) {
                            eVar.f();
                        }
                    }
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((f.d) ZeusTransformUtils.preCheckCast(obj, f.d.class, "com.byted.broadcast.lite"), (d.C0153d) ZeusTransformUtils.preCheckCast(obj2, d.C0153d.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<f, Function0<ab>> a(f.d dVar, d.C0153d c0153d) {
                    l.d(dVar, "$receiver");
                    l.d(c0153d, "it");
                    return this.b.a(dVar, f.b.a, new AnonymousClass1());
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lkotlin/Function0;", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Transfer;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$Interrupt;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$3$3, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01593 extends m implements Function2<f.d, d.f, bm.b.a.a<? extends f, ? extends Function0<? extends ab>>> {
                final /* synthetic */ bm.c.a b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01593(bm.c.a aVar) {
                    super(2);
                    this.b = aVar;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: AudioPanelView.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$3$3$1, reason: invalid class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class AnonymousClass1 extends m implements Function0<ab> {
                    AnonymousClass1() {
                        super(0);
                    }

                    public /* synthetic */ Object invoke() {
                        a();
                        return ab.a;
                    }

                    public final void a() {
                        AudioPanelView.this.h.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_color_BF_161823, "color", "ttlive_color_BF_161823")));
                        e eVar = AudioPanelView.this.p;
                        if (eVar != null) {
                            eVar.h();
                        }
                    }
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((f.d) ZeusTransformUtils.preCheckCast(obj, f.d.class, "com.byted.broadcast.lite"), (d.f) ZeusTransformUtils.preCheckCast(obj2, d.f.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<f, Function0<ab>> a(f.d dVar, d.f fVar) {
                    l.d(dVar, "$receiver");
                    l.d(fVar, "it");
                    return this.b.a(dVar, f.b.a, new AnonymousClass1());
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Transfer;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$3$4, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass4 extends m implements Function2<f.d, d, ab> {
                AnonymousClass4() {
                    super(2);
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((f.d) ZeusTransformUtils.preCheckCast(obj, f.d.class, "com.byted.broadcast.lite"), (d) ZeusTransformUtils.preCheckCast(obj2, d.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }

                public final void a(f.d dVar, d dVar2) {
                    l.d(dVar, "$receiver");
                    l.d(dVar2, "it");
                    AudioPanelView.this.a((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.k, View.class, "com.byted.broadcast.lite"), 200L);
                    AudioPanelView.this.k.a();
                    AudioPanelView.this.e.a();
                    AudioPanelView.this.a((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.l, View.class, "com.byted.broadcast.lite"), 200L);
                    AudioPanelView.this.a("");
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Transfer;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$3$5, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass5 extends m implements Function2<f.d, d, ab> {
                AnonymousClass5() {
                    super(2);
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((f.d) ZeusTransformUtils.preCheckCast(obj, f.d.class, "com.byted.broadcast.lite"), (d) ZeusTransformUtils.preCheckCast(obj2, d.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }

                public final void a(f.d dVar, d dVar2) {
                    l.d(dVar, "$receiver");
                    l.d(dVar2, "it");
                    e eVar = AudioPanelView.this.p;
                    if (eVar != null) {
                        eVar.d();
                    }
                    AudioPanelView.this.e.b();
                    ay.a((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.m, View.class, "com.byted.broadcast.lite"));
                    TextView textView = AudioPanelView.this.l;
                    textView.setText((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite"));
                    Object tag = textView.getTag();
                    if (!ZeusTransformUtils.instanceOf(tag, a.class)) {
                        tag = null;
                    }
                    a aVar = (a) ZeusTransformUtils.preCheckCast(tag, a.class, "com.byted.broadcast.lite");
                    if (aVar != null) {
                        aVar.c();
                    }
                    if (textView.getScrollY() > 0) {
                        textView.scrollTo(0, 0);
                    }
                    AudioPanelView.this.b((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), 200L);
                    ay.a(AudioPanelView.this.n);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<f, d, Function0<ab>>.a<f.d> aVar) {
                l.d(aVar, "$receiver");
                aVar.a(bm.d.a.a(d.i.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a.a(d.C0153d.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass2(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a.a(d.f.class), (Function2) ZeusTransformUtils.preCheckCast(new C01593(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a((Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass4(), Function2.class, "com.byted.broadcast.lite"));
                aVar.b((Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass5(), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*$\u0012\u0004\u0012\u00020\u00030\u0002R\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Cancel;", "Lcom/bytedance/android/livesdk/utils/StateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "Lkotlin/Function0;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$4, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass4 extends m implements Function1<bm.c<f, d, Function0<? extends ab>>.a<f.a>, ab> {
            AnonymousClass4() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lkotlin/Function0;", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Cancel;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$CancelToRecord;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$4$1, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass1 extends m implements Function2<f.a, d.a, bm.b.a.a<? extends f, ? extends Function0<? extends ab>>> {
                final /* synthetic */ bm.c.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(bm.c.a aVar) {
                    super(2);
                    this.a = aVar;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: AudioPanelView.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$4$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class C01601 extends m implements Function0<ab> {
                    public static final C01601 a = new C01601();

                    C01601() {
                        super(0);
                    }

                    public final void a() {
                    }

                    public /* synthetic */ Object invoke() {
                        a();
                        return ab.a;
                    }
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((f.a) ZeusTransformUtils.preCheckCast(obj, f.a.class, "com.byted.broadcast.lite"), (d.a) ZeusTransformUtils.preCheckCast(obj2, d.a.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<f, Function0<ab>> a(f.a aVar, d.a aVar2) {
                    l.d(aVar, "$receiver");
                    l.d(aVar2, "it");
                    return this.a.a(aVar, f.c.a, C01601.a);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/utils/StateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lkotlin/Function0;", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Cancel;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$FinishCancel;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$4$2, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass2 extends m implements Function2<f.a, d.b, bm.b.a.a<? extends f, ? extends Function0<? extends ab>>> {
                final /* synthetic */ bm.c.a b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(bm.c.a aVar) {
                    super(2);
                    this.b = aVar;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: AudioPanelView.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$4$2$1, reason: invalid class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class AnonymousClass1 extends m implements Function0<ab> {
                    AnonymousClass1() {
                        super(0);
                    }

                    public /* synthetic */ Object invoke() {
                        a();
                        return ab.a;
                    }

                    public final void a() {
                        AudioPanelView.this.t.b();
                        e eVar = AudioPanelView.this.p;
                        if (eVar != null) {
                            eVar.h();
                        }
                    }
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((f.a) ZeusTransformUtils.preCheckCast(obj, f.a.class, "com.byted.broadcast.lite"), (d.b) ZeusTransformUtils.preCheckCast(obj2, d.b.class, "com.byted.broadcast.lite"));
                }

                public final bm.b.a.a<f, Function0<ab>> a(f.a aVar, d.b bVar) {
                    l.d(aVar, "$receiver");
                    l.d(bVar, "it");
                    return this.b.a(aVar, f.b.a, new AnonymousClass1());
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Cancel;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$4$3, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass3 extends m implements Function2<f.a, d, ab> {
                AnonymousClass3() {
                    super(2);
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((f.a) ZeusTransformUtils.preCheckCast(obj, f.a.class, "com.byted.broadcast.lite"), (d) ZeusTransformUtils.preCheckCast(obj2, d.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }

                public final void a(f.a aVar, d dVar) {
                    l.d(aVar, "$receiver");
                    l.d(dVar, "it");
                    TextView textView = AudioPanelView.this.h;
                    textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel_record_hint_text, "string", "ttlive_cancel_record_hint_text")), CharSequence.class, "com.byted.broadcast.lite"));
                    textView.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_audio_speaking_warning, "color", "ttlive_audio_speaking_warning")));
                    AudioPanelView.this.f.a();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: AudioPanelView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Cancel;", "it", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$4$4, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01614 extends m implements Function2<f.a, d, ab> {
                C01614() {
                    super(2);
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((f.a) ZeusTransformUtils.preCheckCast(obj, f.a.class, "com.byted.broadcast.lite"), (d) ZeusTransformUtils.preCheckCast(obj2, d.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }

                public final void a(f.a aVar, d dVar) {
                    l.d(aVar, "$receiver");
                    l.d(dVar, "it");
                    AudioPanelView.this.h.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_color_BF_161823, "color", "ttlive_color_BF_161823")));
                    AudioPanelView.this.f.b();
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.c.a) ZeusTransformUtils.preCheckCast(obj, bm.c.a.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.c<f, d, Function0<ab>>.a<f.a> aVar) {
                l.d(aVar, "$receiver");
                aVar.a(bm.d.a.a(d.a.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a(bm.d.a.a(d.b.class), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass2(aVar), Function2.class, "com.byted.broadcast.lite"));
                aVar.a((Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass3(), Function2.class, "com.byted.broadcast.lite"));
                aVar.b((Function2) ZeusTransformUtils.preCheckCast(new C01614(), Function2.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/utils/StateMachine$Transition;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "Lkotlin/Function0;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$i$5, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass5 extends m implements Function1<bm.e<? extends f, ? extends d, ? extends Function0<? extends ab>>, ab> {
            public static final AnonymousClass5 a = new AnonymousClass5();

            AnonymousClass5() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((bm.e) ZeusTransformUtils.preCheckCast(obj, bm.e.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(bm.e<? extends f, ? extends d, ? extends Function0<ab>> eVar) {
                l.d(eVar, "it");
                if (!ZeusTransformUtils.instanceOf(eVar, bm.e.b.class)) {
                    eVar = null;
                }
                bm.e.b bVar = (bm.e.b) ZeusTransformUtils.preCheckCast(eVar, bm.e.b.class, "com.byted.broadcast.lite");
                if (bVar != null) {
                    com.bytedance.android.live.core.b.a.b("AudioPanelView", ((f) ZeusTransformUtils.preCheckCast(bVar.a(), f.class, "com.byted.broadcast.lite")) + " to " + ((f) ZeusTransformUtils.preCheckCast(bVar.c(), f.class, "com.byted.broadcast.lite")));
                    Function0 function0 = (Function0) ZeusTransformUtils.preCheckCast(bVar.d(), Function0.class, "com.byted.broadcast.lite");
                    if (function0 != null) {
                    }
                }
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((bm.c) ZeusTransformUtils.preCheckCast(obj, bm.c.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(bm.c<f, d, Function0<ab>> cVar) {
            l.d(cVar, "$receiver");
            cVar.a(f.b.a);
            cVar.a(bm.d.a.a(f.b.class), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, "com.byted.broadcast.lite"));
            cVar.a(bm.d.a.a(f.c.class), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass2(), Function1.class, "com.byted.broadcast.lite"));
            cVar.a(bm.d.a.a(f.d.class), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass3(), Function1.class, "com.byted.broadcast.lite"));
            cVar.a(bm.d.a.a(f.a.class), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass4(), Function1.class, "com.byted.broadcast.lite"));
            cVar.a((Function1) ZeusTransformUtils.preCheckCast(AnonymousClass5.a, Function1.class, "com.byted.broadcast.lite"));
        }
    }

    public /* synthetic */ AudioPanelView(Context context, AttributeSet attributeSet, int i2, int i3, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i3 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AudioPanelView(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* compiled from: AudioPanelView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Companion;", "", "()V", "ANIM_DURATION", "", "AREA_WIDTH", "", "LEFT", "MIDDLE", "MIN_HEIGHT", "RIGHT", "TAG", "", "UNKNOWN", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: AudioPanelView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (AudioPanelView.this.r && l.a((f) ZeusTransformUtils.preCheckCast(AudioPanelView.this.u.a(), f.class, "com.byted.broadcast.lite"), f.b.a)) {
                AudioPanelView.this.r = false;
                if (AudioPanelView.this.o != 1) {
                    AudioPanelView.this.o = -1;
                } else {
                    AudioPanelView.this.performHapticFeedback(0, 1);
                    AudioPanelView.this.u.a(d.e.a);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        if (r0 != 6) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    private final boolean a(MotionEvent motionEvent) {
        int[] iArr = new int[2];
        this.d.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        return motionEvent.getRawX() >= ((float) i2) && motionEvent.getRawX() <= ((float) (i2 + this.d.getWidth())) && motionEvent.getRawY() >= ((float) i3) && motionEvent.getRawY() <= ((float) (i3 + this.d.getHeight()));
    }

    private final int b(MotionEvent motionEvent) {
        Resources resources = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite");
        l.b(resources, "resources");
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        float f2 = 106;
        if (motionEvent.getRawX() / displayMetrics.density < f2) {
            return 0;
        }
        return (((float) displayMetrics.widthPixels) - motionEvent.getRawX()) / displayMetrics.density < f2 ? 2 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AudioPanelView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$CountDownTask;", "", "(Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView;)V", "countDownAnimRunnable", "Ljava/lang/Runnable;", "state", "", "timeOutRunnable", "cancel", "", "start", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class c {
        private int b;
        private final Runnable c = (Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, "com.byted.broadcast.lite");
        private final Runnable d = (Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, "com.byted.broadcast.lite");

        public c() {
        }

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (c.this.b == 1) {
                    c.this.b = 2;
                    ay.a((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.i, View.class, "com.byted.broadcast.lite"));
                    LottieAnimationView lottieAnimationView = AudioPanelView.this.j;
                    ay.c((View) ZeusTransformUtils.preCheckCast(lottieAnimationView, View.class, "com.byted.broadcast.lite"));
                    lottieAnimationView.playAnimation();
                }
            }
        }

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (c.this.b != 0) {
                    c.this.b = 0;
                    AudioPanelView.this.j.cancelAnimation();
                    ay.a((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.j, View.class, "com.byted.broadcast.lite"));
                    if (l.a((f) ZeusTransformUtils.preCheckCast(AudioPanelView.this.u.a(), f.class, "com.byted.broadcast.lite"), f.c.a)) {
                        AudioPanelView.this.u.a(d.c.a);
                    } else if (l.a((f) ZeusTransformUtils.preCheckCast(AudioPanelView.this.u.a(), f.class, "com.byted.broadcast.lite"), f.a.a)) {
                        AudioPanelView.this.u.a(d.b.a);
                    }
                }
            }
        }

        public final void a() {
            if (this.b == 0) {
                com.bytedance.android.live.core.b.a.b("AudioPanelView", "start countdown");
                this.b = 1;
                AudioPanelView.this.postDelayed(this.c, 10000L);
                AudioPanelView.this.postDelayed(this.d, 15000L);
            }
        }

        public final void b() {
            int i = this.b;
            if (i == 0) {
                return;
            }
            com.bytedance.android.live.core.b.a.b("AudioPanelView", "stop countdown");
            this.b = 0;
            if (i != 1) {
                AudioPanelView.this.j.cancelAnimation();
                ay.a((View) ZeusTransformUtils.preCheckCast(AudioPanelView.this.j, View.class, "com.byted.broadcast.lite"));
            } else {
                AudioPanelView.this.removeCallbacks(this.c);
            }
            AudioPanelView.this.removeCallbacks(this.d);
        }
    }

    public final void setAudioPresenter(e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        l.d(eVar2, "audioPresenter");
        this.p = eVar2;
    }

    /* compiled from: AudioPanelView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0005\u0006\u0007\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016\u0082\u0001\u0004\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "", "()V", "toString", "", "Cancel", "Init", "Record", "Transfer", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Init;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Record;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Transfer;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Cancel;", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class f {
        private f() {
        }

        public /* synthetic */ f(kotlin.jvm.internal.g gVar) {
            this();
        }

        public String toString() {
            String simpleName = getClass().getSimpleName();
            l.b(simpleName, "javaClass.simpleName");
            return simpleName;
        }

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Init;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "()V", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b extends f {
            public static final b a = new b();

            private b() {
                super(null);
            }
        }

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Record;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "()V", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c extends f {
            public static final c a = new c();

            private c() {
                super(null);
            }
        }

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Transfer;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "()V", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class d extends f {
            public static final d a = new d();

            private d() {
                super(null);
            }
        }

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State$Cancel;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$State;", "()V", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends f {
            public static final a a = new a();

            private a() {
                super(null);
            }
        }
    }

    /* compiled from: AudioPanelView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0003\u0004\u0005\u0006\u0007\b\t\n\u000bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\t\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "", "()V", "CancelToRecord", "FinishCancel", "FinishRecord", "FinishTransfer", "InitToRecord", "Interrupt", "RecordToCancel", "RecordToTransfer", "TransferToRecord", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$InitToRecord;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$RecordToCancel;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$CancelToRecord;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$RecordToTransfer;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$TransferToRecord;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$FinishRecord;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$FinishTransfer;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$FinishCancel;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$Interrupt;", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class d {

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$InitToRecord;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "()V", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class e extends d {
            public static final e a = new e();

            private e() {
                super(null);
            }
        }

        private d() {
        }

        public /* synthetic */ d(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$RecordToCancel;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "()V", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class g extends d {
            public static final g a = new g();

            private g() {
                super(null);
            }
        }

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$CancelToRecord;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "()V", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends d {
            public static final a a = new a();

            private a() {
                super(null);
            }
        }

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$RecordToTransfer;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "()V", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class h extends d {
            public static final h a = new h();

            private h() {
                super(null);
            }
        }

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$TransferToRecord;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "()V", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class i extends d {
            public static final i a = new i();

            private i() {
                super(null);
            }
        }

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$FinishRecord;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "()V", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c extends d {
            public static final c a = new c();

            private c() {
                super(null);
            }
        }

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$FinishTransfer;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "()V", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$d$d, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0153d extends d {
            public static final C0153d a = new C0153d();

            private C0153d() {
                super(null);
            }
        }

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$FinishCancel;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "()V", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b extends d {
            public static final b a = new b();

            private b() {
                super(null);
            }
        }

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event$Interrupt;", "Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$Event;", "()V", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class f extends d {
            public static final f a = new f();

            private f() {
                super(null);
            }
        }
    }

    public final void a(byte[] bArr) {
        l.d(bArr, "data");
        short[] sArr = new short[bArr.length / 2];
        ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(sArr);
        f fVar = (f) ZeusTransformUtils.preCheckCast(this.u.a(), f.class, "com.byted.broadcast.lite");
        if (l.a(fVar, f.c.a) || l.a(fVar, f.a.a)) {
            this.i.a(sArr);
        } else if (l.a(fVar, f.d.a)) {
            this.k.a(sArr);
        }
    }

    public final void a(String str) {
        boolean z;
        CharSequence charSequence;
        l.d(str, "result");
        if (!l.a((f) ZeusTransformUtils.preCheckCast(this.u.a(), f.class, "com.byted.broadcast.lite"), f.d.a)) {
            return;
        }
        if (str.length() >= 50) {
            ay.c((View) ZeusTransformUtils.preCheckCast(this.m, View.class, "com.byted.broadcast.lite"));
            str = str.substring(0, 50);
            l.c(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            z = false;
        } else {
            z = true;
        }
        TextView textView = this.l;
        if (!z) {
            charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        } else {
            Object tag = textView.getTag();
            if (!ZeusTransformUtils.instanceOf(tag, a.class)) {
                tag = null;
            }
            a aVar = (a) ZeusTransformUtils.preCheckCast(tag, a.class, "com.byted.broadcast.lite");
            if (aVar == null) {
                Drawable c2 = an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_transfer_text_loading, "drawable", "ttlive_ic_transfer_text_loading"));
                if (c2 != null) {
                    c2.setBounds(0, 0, c2.getIntrinsicWidth(), c2.getIntrinsicHeight());
                    aVar = new a(this, textView, c2);
                    textView.setTag(aVar);
                    aVar.a();
                }
            } else if (aVar != null && !aVar.b() && aVar != null) {
                aVar.a();
            }
            if (aVar == null) {
                charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            } else {
                SpannableString spannableString = new SpannableString((CharSequence) ZeusTransformUtils.preCheckCast(str + ' ', CharSequence.class, "com.byted.broadcast.lite"));
                spannableString.setSpan(aVar, spannableString.length() - 1, spannableString.length(), 33);
                charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(spannableString, CharSequence.class, "com.byted.broadcast.lite");
            }
        }
        textView.setText(charSequence);
        if (textView.getLineCount() > 3) {
            textView.scrollTo(0, textView.getLineHeight() * (textView.getLineCount() - 3));
            ay.c(this.n);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AudioPanelView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006JR\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020'H\u0016J\u0006\u0010(\u001a\u00020)J\u0006\u0010\u001f\u001a\u00020\u001aJ\u0006\u0010*\u001a\u00020\u001aR\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006+"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$AutoRotateImageSpan;", "Landroid/text/style/ImageSpan;", "tv", "Landroid/widget/TextView;", "drawable", "Landroid/graphics/drawable/Drawable;", "(Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView;Landroid/widget/TextView;Landroid/graphics/drawable/Drawable;)V", "anim", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "value", "", "duration", "getDuration", "()J", "setDuration", "(J)V", "rotation", "", "getRotation", "()F", "setRotation", "(F)V", "getTv", "()Landroid/widget/TextView;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "text", "", "start", "", "end", "x", "top", "y", "bottom", "paint", "Landroid/graphics/Paint;", "isStarted", "", "stop", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class a extends ImageSpan {
        final /* synthetic */ AudioPanelView a;
        private float b;
        private long c;
        private ValueAnimator d;
        private final TextView e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AudioPanelView audioPanelView, TextView textView, Drawable drawable) {
            super(drawable, 2);
            l.d(textView, "tv");
            l.d(drawable, "drawable");
            this.a = audioPanelView;
            this.e = textView;
            this.c = 1000L;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 359.0f);
            ofFloat.setDuration(this.c);
            ofFloat.setRepeatCount(-1);
            ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new LinearInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new C0152a(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            this.d = ofFloat;
        }

        /* renamed from: d, reason: from getter */
        public final TextView getE() {
            return this.e;
        }

        public final void a(float f) {
            this.b = f;
        }

        /* compiled from: AudioPanelView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/interactivity/comment/audio/AudioPanelView$AutoRotateImageSpan$anim$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class C0152a implements ValueAnimator.AnimatorUpdateListener {
            C0152a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                a aVar = a.this;
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                aVar.a(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
                a.this.getE().invalidate();
            }
        }

        public final void a() {
            this.d.start();
        }

        public final boolean b() {
            ValueAnimator valueAnimator = this.d;
            l.b(valueAnimator, "anim");
            return valueAnimator.isStarted();
        }

        public final void c() {
            this.d.cancel();
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public void draw(Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, Paint paint) {
            l.d(canvas, "canvas");
            l.d(paint, "paint");
            Drawable drawable = getDrawable();
            l.b(drawable, "d");
            int width = drawable.getBounds().width();
            int height = drawable.getBounds().height();
            int i = drawable.getBounds().left;
            int i2 = drawable.getBounds().top;
            int i3 = drawable.getBounds().right;
            int i4 = drawable.getBounds().bottom;
            canvas.save();
            int i5 = top + ((bottom - top) / 2);
            int i6 = height / 2;
            int i7 = width / 2;
            canvas.translate(x + i7, (i5 - i6) + i6);
            canvas.rotate(this.b);
            drawable.setBounds((-width) / 2, (-height) / 2, i7, i6);
            drawable.draw(canvas);
            drawable.setBounds(i, i2, i3, i4);
            canvas.restore();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.t.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view, long j) {
        view.setAlpha(0.0f);
        ay.c(view);
        view.animate().setDuration(j).alpha(1.0f).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(View view, long j) {
        view.animate().setDuration(j).alpha(0.0f).withEndAction((Runnable) ZeusTransformUtils.preCheckCast(new g(view), Runnable.class, "com.byted.broadcast.lite")).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudioPanelView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements Runnable {
        final /* synthetic */ View a;

        g(View view) {
            this.a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ay.a(this.a);
            this.a.setAlpha(1.0f);
        }
    }
}

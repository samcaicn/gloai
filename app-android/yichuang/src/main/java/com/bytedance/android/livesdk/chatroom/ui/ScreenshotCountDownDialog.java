package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: ScreenshotCountDownDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0007H\u0016J\b\u0010\u0016\u001a\u00020\u0007H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/ScreenshotCountDownDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "countDownListener", "Lkotlin/Function0;", "", "value", "", "countdown", "setCountdown", "(I)V", "countdownTextView", "Landroid/widget/TextView;", "disposable", "Lio/reactivex/disposables/Disposable;", "remain", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "startCountdown", "Companion", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.ao, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ScreenshotCountDownDialog extends Dialog {
    public static final a a = new a(null);
    private TextView b;
    private Disposable c;
    private int d;
    private Function0<kotlin.ab> e;
    private int f;

    /* compiled from: ScreenshotCountDownDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ao$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        public static final b a = new b();

        b() {
            super(0);
        }

        public final void a() {
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScreenshotCountDownDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ao$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Long> {
        final /* synthetic */ Animation b;

        c(Animation animation) {
            this.b = animation;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            ScreenshotCountDownDialog.a(ScreenshotCountDownDialog.this).setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(ScreenshotCountDownDialog.this.d), CharSequence.class, "com.byted.broadcast.lite"));
            this.b.reset();
            ScreenshotCountDownDialog.a(ScreenshotCountDownDialog.this).startAnimation(this.b);
            if (ScreenshotCountDownDialog.this.d <= 0) {
                Disposable disposable = ScreenshotCountDownDialog.this.c;
                if (disposable != null) {
                    disposable.dispose();
                }
                ScreenshotCountDownDialog.this.e.invoke();
                ScreenshotCountDownDialog.this.dismiss();
            }
            ScreenshotCountDownDialog screenshotCountDownDialog = ScreenshotCountDownDialog.this;
            screenshotCountDownDialog.d--;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ScreenshotCountDownDialog(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            int r0 = com.byted.broadcast.lite.R.style.ttlivebase_ec_countdown_dialog
            java.lang.String r2 = "style"
            java.lang.String r3 = "ttlivebase_ec_countdown_dialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r4.<init>(r5, r0)
            com.bytedance.android.livesdk.chatroom.ui.ao$b r5 = com.bytedance.android.livesdk.chatroom.ui.ScreenshotCountDownDialog.b.a
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r4.e = r5
            r5 = 3
            r4.f = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.ScreenshotCountDownDialog.<init>(android.content.Context):void");
    }

    public static final /* synthetic */ TextView a(ScreenshotCountDownDialog screenshotCountDownDialog) {
        TextView textView = screenshotCountDownDialog.b;
        if (textView == null) {
            kotlin.jvm.internal.l.c("countdownTextView");
        }
        return textView;
    }

    public static final /* synthetic */ void a(ScreenshotCountDownDialog screenshotCountDownDialog, Function0 function0) {
        screenshotCountDownDialog.e = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i) {
        if (i > 0) {
            this.f = i;
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-2, -2);
        }
        setCancelable(false);
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_ec_directed_flash_countdown, "layout", "ttlive_dialog_ec_directed_flash_countdown"));
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.countdown_text, "id", "countdown_text"));
        kotlin.jvm.internal.l.b(findViewById, "findViewById(R.id.countdown_text)");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        this.b = textView;
        if (textView == null) {
            kotlin.jvm.internal.l.c("countdownTextView");
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(this.f), CharSequence.class, "com.byted.broadcast.lite"));
        a();
    }

    private final void a() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = this.f;
        TextView textView = this.b;
        if (textView == null) {
            kotlin.jvm.internal.l.c("countdownTextView");
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(this.d), CharSequence.class, "com.byted.broadcast.lite"));
        this.c = RxJavaPlugins.onAssembly((Observable) ZeusTransformUtils.preCheckCast(new ObservableInterval(500L, 1000L, TimeUnit.MILLISECONDS, Schedulers.io()), Observable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_count_down, "anim", "ttlive_count_down"))), Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* compiled from: ScreenshotCountDownDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/ScreenshotCountDownDialog$Companion;", "", "()V", "showDialog", "Lcom/bytedance/android/livesdk/chatroom/ui/ScreenshotCountDownDialog;", "context", "Landroid/content/Context;", "countTime", "", "onCountDownListener", "Lkotlin/Function0;", "", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ao$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final ScreenshotCountDownDialog a(Context context, int i, Function0<kotlin.ab> function0) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(context2, "context");
            kotlin.jvm.internal.l.d(function02, "onCountDownListener");
            ScreenshotCountDownDialog screenshotCountDownDialog = new ScreenshotCountDownDialog(context2);
            screenshotCountDownDialog.a(i);
            ScreenshotCountDownDialog.a(screenshotCountDownDialog, function02);
            screenshotCountDownDialog.show();
            return screenshotCountDownDialog;
        }
    }
}

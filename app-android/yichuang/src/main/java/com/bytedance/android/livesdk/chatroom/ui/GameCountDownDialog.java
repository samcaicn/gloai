package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* compiled from: GameCountDownDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 #2\u00020\u0001:\u0002#$B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\b\u0010!\u001a\u00020\u001eH\u0016J\b\u0010\"\u001a\u00020\u001eH\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/GameCountDownDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "countDownListener", "Lcom/bytedance/android/livesdk/chatroom/ui/GameCountDownDialog$OnCountDownListener;", "getCountDownListener", "()Lcom/bytedance/android/livesdk/chatroom/ui/GameCountDownDialog$OnCountDownListener;", "setCountDownListener", "(Lcom/bytedance/android/livesdk/chatroom/ui/GameCountDownDialog$OnCountDownListener;)V", "value", "", "countdown", "getCountdown", "()I", "setCountdown", "(I)V", "countdownMsg", "", "getCountdownMsg", "()Ljava/lang/String;", "setCountdownMsg", "(Ljava/lang/String;)V", "countdownTextView", "Landroid/widget/TextView;", "disposable", "Lio/reactivex/disposables/Disposable;", "remain", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "startCountdown", "Companion", "OnCountDownListener", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GameCountDownDialog extends Dialog {
    public static final a a = new a(null);
    private TextView b;
    private Disposable c;
    private int d;
    private b e;
    private int f;
    private String g;

    /* compiled from: GameCountDownDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/GameCountDownDialog$OnCountDownListener;", "", "onCountDownComplete", "", "onCountDownStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GameCountDownDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.k$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Long> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            GameCountDownDialog.a(GameCountDownDialog.this).setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(GameCountDownDialog.this.d), CharSequence.class, "com.byted.broadcast.lite"));
            if (GameCountDownDialog.this.d != GameCountDownDialog.this.getF()) {
                if (GameCountDownDialog.this.d <= 0) {
                    Disposable disposable = GameCountDownDialog.this.c;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    b e = GameCountDownDialog.this.getE();
                    if (e != null) {
                        e.b();
                    }
                    GameCountDownDialog.this.dismiss();
                }
            } else {
                b e2 = GameCountDownDialog.this.getE();
                if (e2 != null) {
                    e2.a();
                }
            }
            GameCountDownDialog gameCountDownDialog = GameCountDownDialog.this;
            gameCountDownDialog.d--;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GameCountDownDialog(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            int r0 = com.byted.broadcast.lite.R.style.ttlivebase_game_countdown_dialog
            java.lang.String r1 = "style"
            java.lang.String r2 = "ttlivebase_game_countdown_dialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            r3.<init>(r4, r0)
            r4 = 3
            r3.f = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.GameCountDownDialog.<init>(android.content.Context):void");
    }

    public static final /* synthetic */ TextView a(GameCountDownDialog gameCountDownDialog) {
        TextView textView = gameCountDownDialog.b;
        if (textView == null) {
            kotlin.jvm.internal.l.c("countdownTextView");
        }
        return textView;
    }

    /* compiled from: GameCountDownDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/GameCountDownDialog$Companion;", "", "()V", "showDialog", "Lcom/bytedance/android/livesdk/chatroom/ui/GameCountDownDialog;", "context", "Landroid/content/Context;", "countTime", "", "countdownMsg", "", "onCountDownListener", "Lcom/bytedance/android/livesdk/chatroom/ui/GameCountDownDialog$OnCountDownListener;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final GameCountDownDialog a(Context context, int i, String str, b bVar) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(context2, "context");
            GameCountDownDialog gameCountDownDialog = new GameCountDownDialog(context2);
            gameCountDownDialog.a(i);
            gameCountDownDialog.a(str);
            gameCountDownDialog.a(bVar2);
            gameCountDownDialog.show();
            return gameCountDownDialog;
        }
    }

    /* renamed from: a, reason: from getter */
    public final b getE() {
        return this.e;
    }

    public final void a(b bVar) {
        this.e = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
    }

    /* renamed from: b, reason: from getter */
    public final int getF() {
        return this.f;
    }

    public final void a(int i) {
        if (i > 0) {
            this.f = i;
        }
    }

    public final void a(String str) {
        this.g = str;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-2, -2);
        }
        setCancelable(false);
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_game_countdown, "layout", "ttlive_dialog_game_countdown"));
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.countdown_text, "id", "countdown_text"));
        kotlin.jvm.internal.l.b(findViewById, "findViewById(R.id.countdown_text)");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        this.b = textView;
        if (textView == null) {
            kotlin.jvm.internal.l.c("countdownTextView");
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(this.f), CharSequence.class, "com.byted.broadcast.lite"));
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.g, CharSequence.class, "com.byted.broadcast.lite"))) {
            View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.countdown_msg, "id", "countdown_msg"));
            kotlin.jvm.internal.l.b(findViewById2, "findViewById<TextView>(R.id.countdown_msg)");
            ((TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.preCheckCast(this.g, CharSequence.class, "com.byted.broadcast.lite"));
        }
        c();
    }

    private final void c() {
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
        this.c = com.bytedance.android.live.core.rxutils.ObservableCompat.a.a(500L, 1000L, TimeUnit.MILLISECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = (b) ZeusTransformUtils.preCheckCast((Object) null, b.class, "com.byted.broadcast.lite");
    }
}

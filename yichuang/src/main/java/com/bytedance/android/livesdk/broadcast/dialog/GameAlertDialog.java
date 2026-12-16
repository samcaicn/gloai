package com.bytedance.android.livesdk.broadcast.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: GameAlertDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\fB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\u000b\u001a\u00020\bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/dialog/GameAlertDialog;", "Landroid/app/Dialog;", "activity", "Landroid/app/Activity;", "builder", "Lcom/bytedance/android/livesdk/broadcast/dialog/GameAlertDialog$Builder;", "(Landroid/app/Activity;Lcom/bytedance/android/livesdk/broadcast/dialog/GameAlertDialog$Builder;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "Builder", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GameAlertDialog extends Dialog {
    private final a a;

    public /* synthetic */ GameAlertDialog(Activity activity, a aVar, g gVar) {
        this((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), aVar);
    }

    private GameAlertDialog(Activity activity, a aVar) {
        super((Context) ZeusTransformUtils.preCheckCast((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.style.ttlive_float_window_dialog, "style", "ttlive_float_window_dialog"));
        this.a = aVar;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_layout_game_alert_dialog, "layout", "ttlive_layout_game_alert_dialog"));
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
            window.setLayout(-2, -2);
        }
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE)), TextView.class, "com.byted.broadcast.lite");
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.content, "id", "content")), TextView.class, "com.byted.broadcast.lite");
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.positive_btn, "id", "positive_btn")), TextView.class, "com.byted.broadcast.lite");
        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.negative_btn, "id", "negative_btn")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "titleTextView");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.a.getA(), CharSequence.class, "com.byted.broadcast.lite"));
        String b2 = this.a.getB();
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(b2, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            l.b(textView2, "contentTextView");
            ay.a((View) ZeusTransformUtils.preCheckCast(textView2, View.class, "com.byted.broadcast.lite"));
        } else {
            l.b(textView2, "contentTextView");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(b2, CharSequence.class, "com.byted.broadcast.lite"));
        }
        l.b(textView3, "positiveButton");
        textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.a.getC(), CharSequence.class, "com.byted.broadcast.lite"));
        l.b(textView4, "negativeButton");
        textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.a.getD(), CharSequence.class, "com.byted.broadcast.lite"));
        textView3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        textView4.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: GameAlertDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Function1<GameAlertDialog, ab> e = GameAlertDialog.this.a.e();
            if (e != null) {
            }
        }
    }

    /* compiled from: GameAlertDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Function1<GameAlertDialog, ab> f = GameAlertDialog.this.a.f();
            if (f != null) {
            }
        }
    }

    /* compiled from: GameAlertDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001b\u001a\u00020\rJ\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J1\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00062!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fJ1\u0010 \u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00062!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fJ\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0006J\u0006\u0010\"\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tRX\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\f2#\u0010\u0005\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\f@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\tRX\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\f2#\u0010\u0005\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\f@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\t¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/dialog/GameAlertDialog$Builder;", "", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "<set-?>", "", "content", "getContent$livesdk_release", "()Ljava/lang/String;", "negative", "getNegative$livesdk_release", "Lkotlin/Function1;", "Lcom/bytedance/android/livesdk/broadcast/dialog/GameAlertDialog;", "Lkotlin/ParameterName;", "name", "dialog", "", "negativeAction", "getNegativeAction$livesdk_release", "()Lkotlin/jvm/functions/Function1;", "positive", "getPositive$livesdk_release", "positiveAction", "getPositiveAction$livesdk_release", IHostAction.BUNDLE_TITLE, "getTitle$livesdk_release", "build", "setContent", "setNegative", "text", "callback", "setPositive", "setTitle", "show", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private String a;
        private String b;
        private String c;
        private String d;
        private Function1<? super GameAlertDialog, ab> e;
        private Function1<? super GameAlertDialog, ab> f;
        private final Activity g;

        public a(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            l.d(activity2, "activity");
            this.g = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
            this.c = "确认";
            this.d = "取消";
        }

        /* renamed from: a, reason: from getter */
        public final String getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final String getB() {
            return this.b;
        }

        /* renamed from: c, reason: from getter */
        public final String getC() {
            return this.c;
        }

        /* renamed from: d, reason: from getter */
        public final String getD() {
            return this.d;
        }

        public final Function1<GameAlertDialog, ab> e() {
            return this.e;
        }

        public final Function1<GameAlertDialog, ab> f() {
            return this.f;
        }

        public final a a(String str) {
            l.d(str, IHostAction.BUNDLE_TITLE);
            this.a = str;
            return this;
        }

        public final a b(String str) {
            this.b = str;
            return this;
        }

        public final a a(String str, Function1<? super GameAlertDialog, ab> function1) {
            Function1<? super GameAlertDialog, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            l.d(str, "text");
            l.d(function12, "callback");
            this.c = str;
            this.e = function12;
            return this;
        }

        public final a b(String str, Function1<? super GameAlertDialog, ab> function1) {
            Function1<? super GameAlertDialog, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            l.d(str, "text");
            l.d(function12, "callback");
            this.d = str;
            this.f = function12;
            return this;
        }

        public final GameAlertDialog g() {
            return new GameAlertDialog(this.g, this, null);
        }

        public final void h() {
            g().show();
        }
    }
}

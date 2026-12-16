package com.bytedance.android.live.recharge.view;

import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: PeriodCountDownView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\u0018\u0000 !2\u00020\u0001:\u0001!B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007H\u0002J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u000e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0007J(\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/live/recharge/view/PeriodCountDownView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mCountDownTimer", "Landroid/os/CountDownTimer;", "mCountTime", "mHour", "mMillis", "mMinute", "mSeconds", "cancelCounting", "", "formatNum", "", "time", "initShowZero", "initView", "resetTime", "ms", "", "startCounting", "countTime", "updateShow", "hour", "minute", "seconds", "millis", "Companion", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PeriodCountDownView extends LinearLayout {
    public static final a a = new a(null);
    private CountDownTimer b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private HashMap h;

    public PeriodCountDownView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public View b(int i) {
        if (this.h == null) {
            this.h = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.h.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.h.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public /* synthetic */ PeriodCountDownView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PeriodCountDownView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r3 = -1
            r2.d = r3
            r2.e = r3
            r2.f = r3
            r2.g = r3
            android.os.CountDownTimer r3 = r2.b
            if (r3 == 0) goto L2a
            r3.cancel()
        L2a:
            r2.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.view.PeriodCountDownView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* compiled from: PeriodCountDownView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/recharge/view/PeriodCountDownView$Companion;", "", "()V", "DIVIDE_HOUR", "", "DIVIDE_SECOND", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    private final void b() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_period_package_countdown_view, "layout", "ttlive_period_package_countdown_view"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        a(0, 0, 0, 0);
    }

    /* compiled from: PeriodCountDownView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/recharge/view/PeriodCountDownView$startCounting$1", "Landroid/os/CountDownTimer;", "onFinish", "", "onTick", "millisUntilFinished", "", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends CountDownTimer {
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i, long j, long j2) {
            super(j, j2);
            this.b = i;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            PeriodCountDownView.this.c();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            PeriodCountDownView.this.a(millisUntilFinished);
        }
    }

    public final void a(int i) {
        this.c = i;
        CountDownTimer countDownTimer = (CountDownTimer) ZeusTransformUtils.preCheckCast(new b(i, i, 10L), CountDownTimer.class, "com.byted.broadcast.lite");
        this.b = countDownTimer;
        if (countDownTimer == null) {
            throw new u("null cannot be cast to non-null type android.os.CountDownTimer");
        }
        countDownTimer.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j) {
        long j2 = 3600000;
        long j3 = 60000;
        long j4 = 1000;
        a((int) (j / j2), (int) ((j % j2) / j3), (int) ((j % j3) / j4), (int) (j % j4));
    }

    private final void a(int i, int i2, int i3, int i4) {
        if (this.d != i) {
            this.d = i;
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.hour_tv, "id", "hour_tv")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "hour_tv");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(c(this.d), CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (this.e != i2) {
            this.e = i2;
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.minute_tv, "id", "minute_tv")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "minute_tv");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(c(this.e), CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (this.f != i3) {
            this.f = i3;
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.second_tv, "id", "second_tv")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView3, "second_tv");
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(c(this.f), CharSequence.class, "com.byted.broadcast.lite"));
        }
        this.g = i4;
        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.milli_tv, "id", "milli_tv")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView4, "milli_tv");
        textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(c(this.g), CharSequence.class, "com.byted.broadcast.lite"));
    }

    public final void a() {
        CountDownTimer countDownTimer = this.b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.b = (CountDownTimer) ZeusTransformUtils.preCheckCast((Object) null, CountDownTimer.class, "com.byted.broadcast.lite");
    }

    private final String c(int i) {
        if (i >= 10) {
            return String.valueOf(i);
        }
        StringBuilder sb = new StringBuilder();
        sb.append('0');
        sb.append(i);
        return sb.toString();
    }
}

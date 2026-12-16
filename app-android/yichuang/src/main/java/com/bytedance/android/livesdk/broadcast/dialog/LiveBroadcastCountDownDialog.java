package com.bytedance.android.livesdk.broadcast.dialog;

import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveBroadcastCountDownDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u000f\u001a\u00020\fH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/dialog/LiveBroadcastCountDownDialog;", "Lcom/bytedance/android/livesdk/broadcast/dialog/BaseGameBroadcastDialog;", "context", "Landroid/content/Context;", "isGame", "", "(Landroid/content/Context;Z)V", "layoutId", "", "getLayoutId", "()I", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveBroadcastCountDownDialog extends BaseGameBroadcastDialog {
    private final boolean b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveBroadcastCountDownDialog(android.content.Context r3, boolean r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            r2.b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.dialog.LiveBroadcastCountDownDialog.<init>(android.content.Context, boolean):void");
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog, android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        a("抖音直播");
        c();
        d();
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog
    public int b() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_window_loading_view, "layout", "ttlive_layout_window_loading_view");
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.tips_text, "id", "tips_text"));
        l.b(findViewById, "findViewById(R.id.tips_text)");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        sb.append("直播即将开始，请进入");
        sb.append(this.b ? "游戏" : "直播");
        sb.append("状态");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(sb.toString(), CharSequence.class, "com.byted.broadcast.lite"));
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.count_down_text, "id", "count_down_text"));
        l.b(findViewById2, "findViewById(R.id.count_down_text)");
        new a((TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite"), AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_count_down, "anim", "ttlive_count_down")), 3000L, 1000L).start();
    }

    /* compiled from: LiveBroadcastCountDownDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/broadcast/dialog/LiveBroadcastCountDownDialog$onStart$1", "Landroid/os/CountDownTimer;", "onFinish", "", "onTick", "millisUntilFinished", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends CountDownTimer {
        final /* synthetic */ TextView b;
        final /* synthetic */ Animation c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(TextView textView, Animation animation, long j, long j2) {
            super(j, j2);
            this.b = textView;
            this.c = animation;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            this.b.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf((millisUntilFinished + 999) / 1000), CharSequence.class, "com.byted.broadcast.lite"));
            this.b.startAnimation(this.c);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            LiveBroadcastCountDownDialog.this.dismiss();
        }
    }
}

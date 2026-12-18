package com.bytedance.android.livesdk.authorize;

import android.app.Dialog;
import android.content.Context;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.viewmodule.CrossRoomCountdownProvider;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.slideuptip.SlideTaskManager;
import com.bytedance.android.livesdk.user.LoginParams;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.z;

/* compiled from: AuthRewardTreasureBoxDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 #2\u00020\u0001:\u0001#B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u001a\u001a\u00020\u001bH\u0003J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010!\u001a\u00020\u001bH\u0016J\b\u0010\"\u001a\u00020\u001bH\u0002R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \r*\u0004\u0018\u00010\u00120\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/AuthRewardTreasureBoxDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "type", "", "afterInterceptRunnable", "Ljava/lang/Runnable;", "(Landroid/content/Context;ILjava/lang/Runnable;)V", "getAfterInterceptRunnable", "()Ljava/lang/Runnable;", "desc", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "mCountDownTimer", "Landroid/os/CountDownTimer;", "mainActionBtn", "rootLayout", "Landroid/widget/LinearLayout;", "rootView", "Landroid/view/View;", "subActionBtn", "getType", "()I", "setType", "(I)V", "doOauthImmediately", "", "getDialogDesc", "", "countDownDuration", "", "setMainActionText", "show", "startTimer", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.authorize.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AuthRewardTreasureBoxDialog extends Dialog {
    public static final a a = new a(null);
    private static long j = 30;
    private View b;
    private LinearLayout c;
    private TextView d;
    private TextView e;
    private TextView f;
    private CountDownTimer g;
    private int h;
    private final Runnable i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthRewardTreasureBoxDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/base/model/user/IUser;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<com.bytedance.android.live.base.model.user.h> {
        public static final b a = new b();

        b() {
        }

        public final void a(com.bytedance.android.live.base.model.user.h hVar) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthRewardTreasureBoxDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            if (th != null) {
                th.printStackTrace();
            }
        }
    }

    public final void a(int i) {
        this.h = i;
    }

    /* renamed from: getType, reason: from getter */
    public final int getH() {
        return this.h;
    }

    /* compiled from: AuthRewardTreasureBoxDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/AuthRewardTreasureBoxDialog$Companion;", "", "()V", "TYPE_AUTH_AND_FULL_TIME", "", "TYPE_AUTH_NOT_FULL_TIME", "TYPE_NOT_AUTH_FULL_TIME", "TYPE_NOT_AUTH_NOT_FULL_TIME", "value", "", "roomCountDownTime", "getRoomCountDownTime", "()J", "setRoomCountDownTime", "(J)V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a(long j) {
            if (j == 0) {
                j = 30;
            }
            AuthRewardTreasureBoxDialog.j = j;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AuthRewardTreasureBoxDialog(android.content.Context r5, int r6, java.lang.Runnable r7) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.authorize.AuthRewardTreasureBoxDialog.<init>(android.content.Context, int, java.lang.Runnable):void");
    }

    /* renamed from: a, reason: from getter */
    public final Runnable getI() {
        return this.i;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        NewAuthReport.a.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i) {
        if (i == 3) {
            TextView textView = this.e;
            kotlin.jvm.internal.l.b(textView, "mainActionBtn");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_auth_reward_stay_in_room, "string", "ttlive_auth_reward_stay_in_room")), CharSequence.class, "com.byted.broadcast.lite"));
            return;
        }
        if (i == 4) {
            a.a f = com.bytedance.android.livesdk.slideuptip.SlideTaskManager.a.f();
            if (f != null && glide.a()) {
                TextView textView2 = this.e;
                kotlin.jvm.internal.l.b(textView2, "mainActionBtn");
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_auth_reward_return_get_reward_with_cut_time, "string", "ttlive_auth_reward_return_get_reward_with_cut_time")), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            } else {
                TextView textView3 = this.e;
                kotlin.jvm.internal.l.b(textView3, "mainActionBtn");
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_auth_reward_return_get_reward, "string", "ttlive_auth_reward_return_get_reward")), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
        }
        TextView textView4 = this.e;
        kotlin.jvm.internal.l.b(textView4, "mainActionBtn");
        textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_auth_reward_auth_immediately, "string", "ttlive_auth_reward_auth_immediately")), CharSequence.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        if (user.d()) {
            return;
        }
        user.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setFromType(-1).setSource("excitation_auth_guide").build()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AuthRewardTreasureBoxDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/authorize/AuthRewardTreasureBoxDialog$startTimer$1", "Landroid/os/CountDownTimer;", "onFinish", "", "onTick", "millisUntilFinished", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends CountDownTimer {
        d(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            TextView textView = AuthRewardTreasureBoxDialog.this.d;
            kotlin.jvm.internal.l.b(textView, "desc");
            AuthRewardTreasureBoxDialog authRewardTreasureBoxDialog = AuthRewardTreasureBoxDialog.this;
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(authRewardTreasureBoxDialog.a(authRewardTreasureBoxDialog.getH(), CrossRoomCountdownProvider.a.c()), CharSequence.class, "com.byted.broadcast.lite"));
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (AuthRewardTreasureBoxDialog.this.getH() == 1) {
                AuthRewardTreasureBoxDialog.this.a(2);
                TextView textView = AuthRewardTreasureBoxDialog.this.d;
                kotlin.jvm.internal.l.b(textView, "desc");
                AuthRewardTreasureBoxDialog authRewardTreasureBoxDialog = AuthRewardTreasureBoxDialog.this;
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(authRewardTreasureBoxDialog.a(authRewardTreasureBoxDialog.getH(), CrossRoomCountdownProvider.a.c()), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
            if (AuthRewardTreasureBoxDialog.this.getH() == 3) {
                AuthRewardTreasureBoxDialog.this.a(4);
                TextView textView2 = AuthRewardTreasureBoxDialog.this.d;
                kotlin.jvm.internal.l.b(textView2, "desc");
                AuthRewardTreasureBoxDialog authRewardTreasureBoxDialog2 = AuthRewardTreasureBoxDialog.this;
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(authRewardTreasureBoxDialog2.a(authRewardTreasureBoxDialog2.getH(), CrossRoomCountdownProvider.a.c()), CharSequence.class, "com.byted.broadcast.lite"));
                AuthRewardTreasureBoxDialog authRewardTreasureBoxDialog3 = AuthRewardTreasureBoxDialog.this;
                authRewardTreasureBoxDialog3.b(authRewardTreasureBoxDialog3.getH());
                TextView textView3 = AuthRewardTreasureBoxDialog.this.f;
                kotlin.jvm.internal.l.b(textView3, "subActionBtn");
                textView3.setVisibility(8);
            }
        }
    }

    private final void c() {
        this.g = new d(CrossRoomCountdownProvider.a.c(), 1000L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(int i, long j2) {
        if (i == 1) {
            z zVar = z.a;
            String string = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_auth_reward_message_type_1, "string", "ttlive_auth_reward_message_type_1"));
            kotlin.jvm.internal.l.b(string, "context.getString(R.stri…th_reward_message_type_1)");
            String format = String.format(string, Arrays.copyOf(new Object[]{Long.valueOf(j2 / 1000)}, 1));
            kotlin.jvm.internal.l.c(format, "java.lang.String.format(format, *args)");
            return format;
        }
        if (i == 2) {
            String string2 = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_auth_reward_message_type_2, "string", "ttlive_auth_reward_message_type_2"));
            kotlin.jvm.internal.l.b(string2, "context.getString(R.stri…th_reward_message_type_2)");
            return string2;
        }
        if (i == 3) {
            z zVar2 = z.a;
            String string3 = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_auth_reward_message_type_3, "string", "ttlive_auth_reward_message_type_3"));
            kotlin.jvm.internal.l.b(string3, "context.getString(R.stri…th_reward_message_type_3)");
            String format2 = String.format(string3, Arrays.copyOf(new Object[]{Long.valueOf(j2 / 1000)}, 1));
            kotlin.jvm.internal.l.c(format2, "java.lang.String.format(format, *args)");
            return format2;
        }
        if (i == 4) {
            String string4 = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_auth_reward_message_type_4, "string", "ttlive_auth_reward_message_type_4"));
            kotlin.jvm.internal.l.b(string4, "context.getString(R.stri…th_reward_message_type_4)");
            return string4;
        }
        String string5 = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_auth_reward_message_type_2, "string", "ttlive_auth_reward_message_type_2"));
        kotlin.jvm.internal.l.b(string5, "context.getString(R.stri…th_reward_message_type_2)");
        return string5;
    }
}

package com.bytedance.android.live.liveinteract.widget.widget;

import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Metadata;

/* compiled from: LinkAudioView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0002\u0010\u0011B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0014J\u0006\u0010\u000f\u001a\u00020\u000eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/LinkAudioView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "user", "Lcom/bytedance/android/live/base/model/user/User;", "(Landroid/content/Context;Lcom/bytedance/android/live/base/model/user/User;)V", "mAnimation", "Landroid/graphics/drawable/AnimationDrawable;", "mAvatarUrl", "", "mHandler", "Lcom/bytedance/android/live/liveinteract/widget/widget/LinkAudioView$MyHandler;", "onDetachedFromWindow", "", "onSpeaking", "Companion", "MyHandler", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.widget.widget.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LinkAudioView extends FrameLayout {
    public static final a a = new a(null);
    private static final int[] e = {ZeusTransformUtils.mapRes(R.drawable.ttlive_audio_interact_01, "drawable", "ttlive_audio_interact_01"), ZeusTransformUtils.mapRes(R.drawable.ttlive_audio_interact_02, "drawable", "ttlive_audio_interact_02"), ZeusTransformUtils.mapRes(R.drawable.ttlive_audio_interact_03, "drawable", "ttlive_audio_interact_03"), ZeusTransformUtils.mapRes(R.drawable.ttlive_audio_interact_04, "drawable", "ttlive_audio_interact_04"), ZeusTransformUtils.mapRes(R.drawable.ttlive_audio_interact_05, "drawable", "ttlive_audio_interact_05"), ZeusTransformUtils.mapRes(R.drawable.ttlive_audio_interact_06, "drawable", "ttlive_audio_interact_06"), ZeusTransformUtils.mapRes(R.drawable.ttlive_audio_interact_07, "drawable", "ttlive_audio_interact_07"), ZeusTransformUtils.mapRes(R.drawable.ttlive_audio_interact_08, "drawable", "ttlive_audio_interact_08"), ZeusTransformUtils.mapRes(R.drawable.ttlive_audio_interact_09, "drawable", "ttlive_audio_interact_09"), ZeusTransformUtils.mapRes(R.drawable.ttlive_audio_interact_10, "drawable", "ttlive_audio_interact_10"), ZeusTransformUtils.mapRes(R.drawable.ttlive_audio_interact_11, "drawable", "ttlive_audio_interact_11"), ZeusTransformUtils.mapRes(R.drawable.ttlive_audio_interact_12, "drawable", "ttlive_audio_interact_12"), ZeusTransformUtils.mapRes(R.drawable.ttlive_audio_interact_13, "drawable", "ttlive_audio_interact_13"), ZeusTransformUtils.mapRes(R.drawable.ttlive_audio_interact_14, "drawable", "ttlive_audio_interact_14")};
    private AnimationDrawable b;
    private String c;
    private b d;
    private HashMap f;

    public View a(int i) {
        if (this.f == null) {
            this.f = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* compiled from: LinkAudioView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/LinkAudioView$Companion;", "", "()V", "TAG", "", "mEffectIds", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LinkAudioView(android.content.Context r7, com.bytedance.android.live.base.model.user.User r8) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.LinkAudioView.<init>(android.content.Context, com.bytedance.android.live.base.model.user.User):void");
    }

    /* compiled from: LinkAudioView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/LinkAudioView$MyHandler;", "Landroid/os/Handler;", "animationView", "Landroidx/appcompat/widget/AppCompatImageView;", "animation", "Landroid/graphics/drawable/AnimationDrawable;", "(Landroid/support/v7/widget/AppCompatImageView;Landroid/graphics/drawable/AnimationDrawable;)V", "mAnimation", "Ljava/lang/ref/WeakReference;", "mAnimationView", "handleMessage", "", "msg", "Landroid/os/Message;", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class b extends Handler {
        public static final a a = new a(null);
        private WeakReference<AppCompatImageView> b;
        private WeakReference<AnimationDrawable> c;

        /* compiled from: LinkAudioView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/LinkAudioView$MyHandler$Companion;", "", "()V", "MSG_WHAT_WANT_STOP", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.d$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
                this();
            }
        }

        public b(AppCompatImageView appCompatImageView, AnimationDrawable animationDrawable) {
            kotlin.jvm.internal.l.d(appCompatImageView, "animationView");
            kotlin.jvm.internal.l.d(animationDrawable, "animation");
            this.b = new WeakReference<>(appCompatImageView);
            this.c = new WeakReference<>(animationDrawable);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            Integer valueOf = msg != null ? Integer.valueOf(msg.what) : null;
            if (valueOf != null && valueOf.intValue() == 18845) {
                AnimationDrawable animationDrawable = (AnimationDrawable) ZeusTransformUtils.preCheckCast(this.c.get(), AnimationDrawable.class, "com.byted.broadcast.lite");
                if (animationDrawable != null) {
                    animationDrawable.stop();
                }
                AppCompatImageView appCompatImageView = (AppCompatImageView) ZeusTransformUtils.preCheckCast(this.b.get(), AppCompatImageView.class, "com.byted.broadcast.lite");
                if (appCompatImageView != null) {
                    appCompatImageView.setVisibility(8);
                }
            }
        }
    }

    public final void a() {
        AppCompatImageView appCompatImageView = (AppCompatImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ttlive_animationView, "id", "ttlive_animationView")), AppCompatImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(appCompatImageView, "ttlive_animationView");
        if (appCompatImageView.getVisibility() == 8) {
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ttlive_animationView, "id", "ttlive_animationView")), AppCompatImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(appCompatImageView2, "ttlive_animationView");
            appCompatImageView2.setVisibility(0);
            this.b.start();
            this.d.sendEmptyMessageDelayed(18845, 2000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.removeMessages(18845);
    }
}

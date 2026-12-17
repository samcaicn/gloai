package com.bytedance.android.livesdk.broadcast.userinfo;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.live.core.rxutils.autodispose.d;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.j;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.t;

/* compiled from: DiggCountFlipperLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u0016H\u0002J\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u000fj\b\u0012\u0004\u0012\u00020\u0005`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u000fj\b\u0012\u0004\u0012\u00020\u0005`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/userinfo/DiggCountFlipperLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "normalView", "Landroid/view/View;", "countView", "descriptionView", "flipType", "", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;Landroid/view/View;Ljava/lang/String;)V", "diggCountView", "Landroid/widget/TextView;", "diggDescriptionView", "diggViews", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "originViews", "createEnterAnimation", "Landroid/view/animation/TranslateAnimation;", "createExitAnimation", "onAttachedToWindow", "", "showDiggViewsOnly", "showOriginViewOnly", "startFlipping", "updateDiggCount", "count", "", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.userinfo.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DiggCountFlipperLayout extends FrameLayout {

    @Deprecated
    public static final a a = new a(null);
    private final TextView b;
    private final TextView c;
    private final ArrayList<View> d;
    private final ArrayList<View> e;
    private final View f;
    private final View g;
    private final View h;
    private final String i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiggCountFlipperLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "count", "", "apply", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.userinfo.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T, R> implements Function<T, R> {
        c() {
        }

        public /* synthetic */ Object apply(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Long l) {
            String str;
            l.d(l, "count");
            TranslateAnimation d = DiggCountFlipperLayout.this.d();
            TranslateAnimation e = DiggCountFlipperLayout.this.e();
            if (((int) l.longValue()) % 2 == 1) {
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(DiggCountFlipperLayout.this.e, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    ((View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite")).startAnimation((Animation) ZeusTransformUtils.preCheckCast(d, Animation.class, "com.byted.broadcast.lite"));
                }
                Iterator<T> it2 = ((Iterable) ZeusTransformUtils.preCheckCast(DiggCountFlipperLayout.this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it2.hasNext()) {
                    ((View) ZeusTransformUtils.preCheckCast(it2.next(), View.class, "com.byted.broadcast.lite")).startAnimation((Animation) ZeusTransformUtils.preCheckCast(e, Animation.class, "com.byted.broadcast.lite"));
                }
                str = "like";
            } else {
                Iterator<T> it3 = ((Iterable) ZeusTransformUtils.preCheckCast(DiggCountFlipperLayout.this.e, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it3.hasNext()) {
                    ((View) ZeusTransformUtils.preCheckCast(it3.next(), View.class, "com.byted.broadcast.lite")).startAnimation((Animation) ZeusTransformUtils.preCheckCast(e, Animation.class, "com.byted.broadcast.lite"));
                }
                Iterator<T> it4 = ((Iterable) ZeusTransformUtils.preCheckCast(DiggCountFlipperLayout.this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it4.hasNext()) {
                    ((View) ZeusTransformUtils.preCheckCast(it4.next(), View.class, "com.byted.broadcast.lite")).startAnimation((Animation) ZeusTransformUtils.preCheckCast(d, Animation.class, "com.byted.broadcast.lite"));
                }
                str = "room_money";
            }
            h.a().a("live_room_info_change", ak.a(t.a("rank_type", str)), new Object[]{Room.class});
        }
    }

    public /* synthetic */ DiggCountFlipperLayout(Context context, View view, View view2, View view3, String str, int i, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i & 2) != 0 ? (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite") : view, (i & 4) != 0 ? (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite") : view2, (i & 8) != 0 ? (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite") : view3, (i & 16) != 0 ? "" : str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DiggCountFlipperLayout(android.content.Context r10, android.view.View r11, android.view.View r12, android.view.View r13, java.lang.String r14) {
        /*
            r9 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            android.content.Context r10 = (android.content.Context) r10
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r10, r0)
            java.lang.String r0 = "flipType"
            kotlin.jvm.internal.l.d(r14, r0)
            r9.<init>(r10)
            r9.f = r11
            r9.g = r12
            r9.h = r13
            r9.i = r14
            r14 = 16
            r0 = 8
            r2 = 0
            r3 = -2
            r4 = 1
            if (r12 == 0) goto L6c
            android.widget.TextView r5 = new android.widget.TextView
            r5.<init>(r10)
            r5.setVisibility(r0)
            r6 = 1094713344(0x41400000, float:12.0)
            r5.setTextSize(r6)
            java.lang.String r6 = "#FFFFFF"
            int r6 = android.graphics.Color.parseColor(r6)
            r5.setTextColor(r6)
            r5.setMaxLines(r4)
            r5.setSingleLine(r4)
            java.lang.Class<java.lang.CharSequence> r6 = java.lang.CharSequence.class
            java.lang.String r7 = "0"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r6, r1)
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r5.setText(r6)
            java.lang.Class<android.view.View> r6 = android.view.View.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            android.view.View r6 = (android.view.View) r6
            android.widget.FrameLayout$LayoutParams r7 = new android.widget.FrameLayout$LayoutParams
            r7.<init>(r3, r3)
            r7.gravity = r14
            java.lang.Class<android.view.ViewGroup$LayoutParams> r8 = android.view.ViewGroup.LayoutParams.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r1)
            android.view.ViewGroup$LayoutParams r7 = (android.view.ViewGroup.LayoutParams) r7
            r9.addView(r6, r7)
            goto L6d
        L6c:
            r5 = r2
        L6d:
            r9.b = r5
            if (r13 == 0) goto Lb5
            android.widget.TextView r2 = new android.widget.TextView
            r2.<init>(r10)
            r2.setVisibility(r0)
            r10 = 1092616192(0x41200000, float:10.0)
            r2.setTextSize(r10)
            java.lang.String r10 = "#EAE9E9"
            int r10 = android.graphics.Color.parseColor(r10)
            r2.setTextColor(r10)
            r2.setMaxLines(r4)
            r2.setSingleLine(r4)
            java.lang.Class<java.lang.CharSequence> r10 = java.lang.CharSequence.class
            java.lang.String r0 = "本场点赞"
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r10, r1)
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            r2.setText(r10)
            java.lang.Class<android.view.View> r10 = android.view.View.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r10, r1)
            android.view.View r10 = (android.view.View) r10
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r0.<init>(r3, r3)
            r0.gravity = r14
            java.lang.Class<android.view.ViewGroup$LayoutParams> r14 = android.view.ViewGroup.LayoutParams.class
            java.lang.Object r14 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r14, r1)
            android.view.ViewGroup$LayoutParams r14 = (android.view.ViewGroup.LayoutParams) r14
            r9.addView(r10, r14)
        Lb5:
            r9.c = r2
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            if (r11 == 0) goto Lc1
            r10.add(r11)
        Lc1:
            if (r12 == 0) goto Lc6
            r10.add(r12)
        Lc6:
            if (r13 == 0) goto Lcb
            r10.add(r13)
        Lcb:
            r9.d = r10
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            if (r5 == 0) goto Ld7
            r10.add(r5)
        Ld7:
            if (r2 == 0) goto Ldc
            r10.add(r2)
        Ldc:
            r9.e = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.userinfo.DiggCountFlipperLayout.<init>(android.content.Context, android.view.View, android.view.View, android.view.View, java.lang.String):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            View view = (View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite");
            ViewParent parent = view.getParent();
            if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 16;
            addView(view, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
        String str = this.i;
        if (l.a(str, "origin")) {
            a();
        } else if (l.a(str, "new")) {
            b();
        } else if (l.a(str, "flip")) {
            c();
        }
    }

    private final void a() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite")).setVisibility(0);
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.e, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            ((View) ZeusTransformUtils.preCheckCast(it2.next(), View.class, "com.byted.broadcast.lite")).setVisibility(8);
        }
    }

    private final void b() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite")).setVisibility(8);
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.e, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            ((View) ZeusTransformUtils.preCheckCast(it2.next(), View.class, "com.byted.broadcast.lite")).setVisibility(0);
        }
    }

    private final void c() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.e, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite")).setVisibility(0);
        }
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.utils.c.b.a(0L, 5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doFinally((Action) ZeusTransformUtils.preCheckCast(new b(), Action.class, "com.byted.broadcast.lite")).map((Function) ZeusTransformUtils.preCheckCast(new c(), Function.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(d.a((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiggCountFlipperLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.userinfo.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Action {
        b() {
        }

        public final void run() {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(DiggCountFlipperLayout.this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite")).clearAnimation();
            }
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(DiggCountFlipperLayout.this.e, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                ((View) ZeusTransformUtils.preCheckCast(it2.next(), View.class, "com.byted.broadcast.lite")).clearAnimation();
            }
        }
    }

    public final void a(int i) {
        String e = j.e(i);
        TextView textView = this.b;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(e, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TranslateAnimation d() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 2, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        return translateAnimation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TranslateAnimation e() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 1, 0.0f, 2, -1.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        return translateAnimation;
    }

    /* compiled from: DiggCountFlipperLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/userinfo/DiggCountFlipperLayout$Companion;", "", "()V", "ANIMATION_DURATION", "", "FLIP", "", "FLIP_INTERVAL", "NEW", "ORIGIN", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.userinfo.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}

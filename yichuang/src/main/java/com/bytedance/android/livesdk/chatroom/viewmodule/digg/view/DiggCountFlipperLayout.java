package com.bytedance.android.livesdk.chatroom.viewmodule.digg.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.d;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.j;
import com.bytedance.android.livesdk.chatroom.utils.FollowMoveDownStyleUtils;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u001cH\u0002J\b\u0010\u001f\u001a\u00020\u001cH\u0002J\u000e\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0010j\b\u0012\u0004\u0012\u00020\u0005`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0010j\b\u0012\u0004\u0012\u00020\u0005`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggCountFlipperLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "normalView", "Landroid/view/View;", "countView", "descriptionView", "flipType", "", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;Landroid/view/View;Ljava/lang/String;)V", "diggCountView", "Landroid/widget/TextView;", "diggDescriptionView", "diggNormalView", "diggViews", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "isAnchor", "", "()Z", "setAnchor", "(Z)V", "originViews", "createEnterAnimation", "Landroid/view/animation/TranslateAnimation;", "createExitAnimation", "onAttachedToWindow", "", "showDiggViewsOnly", "showOriginViewOnly", "startFlipping", "updateDiggCount", "count", "", "Companion", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DiggCountFlipperLayout extends FrameLayout {

    @Deprecated
    public static final a a = new a(null);
    private boolean b;
    private final TextView c;
    private final TextView d;
    private final TextView e;
    private final ArrayList<View> f;
    private final ArrayList<View> g;
    private final View h;
    private final View i;
    private final View j;
    private final String k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiggCountFlipperLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "count", "", "apply", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.b$c */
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
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(DiggCountFlipperLayout.this.g, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    ((View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite")).startAnimation((Animation) ZeusTransformUtils.preCheckCast(d, Animation.class, "com.byted.broadcast.lite"));
                }
                Iterator<T> it2 = ((Iterable) ZeusTransformUtils.preCheckCast(DiggCountFlipperLayout.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it2.hasNext()) {
                    ((View) ZeusTransformUtils.preCheckCast(it2.next(), View.class, "com.byted.broadcast.lite")).startAnimation((Animation) ZeusTransformUtils.preCheckCast(e, Animation.class, "com.byted.broadcast.lite"));
                }
                str = "like";
            } else {
                Iterator<T> it3 = ((Iterable) ZeusTransformUtils.preCheckCast(DiggCountFlipperLayout.this.g, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it3.hasNext()) {
                    ((View) ZeusTransformUtils.preCheckCast(it3.next(), View.class, "com.byted.broadcast.lite")).startAnimation((Animation) ZeusTransformUtils.preCheckCast(e, Animation.class, "com.byted.broadcast.lite"));
                }
                Iterator<T> it4 = ((Iterable) ZeusTransformUtils.preCheckCast(DiggCountFlipperLayout.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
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
    public DiggCountFlipperLayout(android.content.Context r17, android.view.View r18, android.view.View r19, android.view.View r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggCountFlipperLayout.<init>(android.content.Context, android.view.View, android.view.View, android.view.View, java.lang.String):void");
    }

    public final void setAnchor(boolean z) {
        this.b = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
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
        String str = this.k;
        if (l.a(str, "origin")) {
            a();
        } else if (l.a(str, "new")) {
            b();
        } else if (l.a(str, "flip")) {
            c();
        }
    }

    private final void a() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite")).setVisibility(0);
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.g, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            ((View) ZeusTransformUtils.preCheckCast(it2.next(), View.class, "com.byted.broadcast.lite")).setVisibility(8);
        }
    }

    private final void b() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite")).setVisibility(8);
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.g, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            ((View) ZeusTransformUtils.preCheckCast(it2.next(), View.class, "com.byted.broadcast.lite")).setVisibility(0);
        }
    }

    private final void c() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.g, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite")).setVisibility(0);
        }
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.utils.c.b.a(0L, 5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doFinally((Action) ZeusTransformUtils.preCheckCast(new b(), Action.class, "com.byted.broadcast.lite")).map((Function) ZeusTransformUtils.preCheckCast(new c(), Function.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(d.a((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiggCountFlipperLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Action {
        b() {
        }

        public final void run() {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(DiggCountFlipperLayout.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite")).clearAnimation();
            }
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(DiggCountFlipperLayout.this.g, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                ((View) ZeusTransformUtils.preCheckCast(it2.next(), View.class, "com.byted.broadcast.lite")).clearAnimation();
            }
        }
    }

    public final void a(int i) {
        String e = j.e(i);
        TextView textView = this.c;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_digg_current_room_digg_count, "string", "ttlive_digg_current_room_digg_count"), new Object[]{e}), CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(e, CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (!FollowMoveDownStyleUtils.a.c() || this.b) {
            return;
        }
        TextView textView3 = this.d;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        TextView textView4 = this.c;
        if (textView4 != null) {
            textView4.setVisibility(8);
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
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggCountFlipperLayout$Companion;", "", "()V", "ANIMATION_DURATION", "", "FLIP", "", "FLIP_INTERVAL", "NEW", "ORIGIN", "ROOM_ANCHOR_TAB_TYPE_DIGG_COUNT", "", "ROOM_ANCHOR_TAB_TYPE_EMPTY", "ROOM_ANCHOR_TAB_TYPE_TICKET", "ROOM_ANCHOR_TAB_TYPE_TOTAL_USER", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}

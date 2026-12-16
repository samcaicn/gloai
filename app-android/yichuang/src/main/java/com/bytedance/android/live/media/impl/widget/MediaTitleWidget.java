package com.bytedance.android.live.media.impl.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.media.impl.FadingEdgeHorizontalScrollView;
import com.bytedance.android.live.media.impl.portrait.IIntroductionView;
import com.bytedance.android.livesdk.chatroom.event.LandscapeSpiltAreaShowEvent;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: MediaTitleWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0012H\u0002J\b\u0010 \u001a\u00020\u001eH\u0002J \u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020\u0014H\u0016J\b\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020\u001eH\u0002J\u0012\u0010+\u001a\u00020\u001e2\b\u0010,\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010-\u001a\u00020\u001e2\b\u0010.\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010/\u001a\u00020\u001eH\u0016J\u001f\u00100\u001a\u00020\u001e2\u0010\u00101\u001a\f\u0012\u0006\b\u0001\u0012\u000203\u0018\u000102H\u0016¢\u0006\u0002\u00104J\u001f\u00105\u001a\u00020\u001e2\u0010\u00101\u001a\f\u0012\u0006\b\u0001\u0012\u000203\u0018\u000102H\u0016¢\u0006\u0002\u00104J\b\u00106\u001a\u00020\u001eH\u0016J\b\u00107\u001a\u00020\u001eH\u0016J,\u00108\u001a\u00020\u001e\"\u0004\b\u0000\u001092\f\u0010:\u001a\b\u0012\u0004\u0012\u0002H90;2\u000e\u0010<\u001a\n\u0012\u0004\u0012\u0002H9\u0018\u00010=H\u0003J\b\u0010>\u001a\u00020\u001eH\u0002J\b\u0010?\u001a\u00020\u001eH\u0002J\b\u0010@\u001a\u00020\u001eH\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/bytedance/android/live/media/impl/widget/MediaTitleWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroid/view/View$OnClickListener;", "Lcom/bytedance/android/live/media/impl/portrait/IIntroductionView$Callback;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "animator", "Landroid/view/ViewPropertyAnimator;", "iconView", "Landroid/view/View;", "introductionView", "Lcom/bytedance/android/live/media/impl/portrait/IIntroductionView;", "getIntroductionView", "()Lcom/bytedance/android/live/media/impl/portrait/IIntroductionView;", "setIntroductionView", "(Lcom/bytedance/android/live/media/impl/portrait/IIntroductionView;)V", "landscapeTitleView", "Landroid/widget/TextView;", "maxTitleLength", "", "mediaReplayLabel", "portraitTitleScroll", "Lcom/bytedance/android/live/media/impl/FadingEdgeHorizontalScrollView;", "portraitTitleView", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "scrollAnimation", "Landroid/animation/ValueAnimator;", "animateIfNeed", "", "titleView", "dismissAnimation", "generateDisplayText", "", "origin", "totalWidth", "paint", "Landroid/graphics/Paint;", "getLayoutId", "getMaxContentWidth", "", "logClick", "onChanged", "kvData", "onClick", v.a, "onDismiss", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onShow", "onUnload", "registerRxBus", "T", "clazz", "Ljava/lang/Class;", "consumer", "Lio/reactivex/functions/Consumer;", "showAnimation", "updateReplayLabel", "updateTitle", "livemedia-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MediaTitleWidget extends LiveRecyclableWidget implements View.OnClickListener, Observer<com.bytedance.ies.sdk.widgets.d>, IIntroductionView.a {
    private Room a;
    private ViewPropertyAnimator b;
    private TextView c;
    private View d;
    private IIntroductionView e;
    private TextView f;
    private View g;
    private FadingEdgeHorizontalScrollView h;
    private int i;
    private ValueAnimator j;

    /* compiled from: MediaTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/LandscapeSpiltAreaShowEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<LandscapeSpiltAreaShowEvent> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((LandscapeSpiltAreaShowEvent) ZeusTransformUtils.preCheckCast(obj, LandscapeSpiltAreaShowEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(LandscapeSpiltAreaShowEvent landscapeSpiltAreaShowEvent) {
            if (landscapeSpiltAreaShowEvent.getShow()) {
                UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(MediaTitleWidget.this.f, View.class, "com.byted.broadcast.lite"), -3, -3, ay.b(270), -3);
            } else {
                UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(MediaTitleWidget.this.f, View.class, "com.byted.broadcast.lite"), -3, -3, ay.b(300), -3);
            }
            MediaTitleWidget.this.k();
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.a(), CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        String a2 = dVar.a();
        int hashCode = a2.hashCode();
        if (hashCode == -1672663294) {
            if (a2.equals("data_is_media_replay")) {
                d();
            }
        } else if (hashCode == 956730793) {
            if (a2.equals("data_room_title")) {
                k();
            }
        } else if (hashCode == 1511434086 && a2.equals("data_room_short_title")) {
            k();
        }
    }

    @Override // com.bytedance.android.live.media.impl.portrait.IIntroductionView.a
    public void b() {
        com.bytedance.ies.sdk.widgets.a aVar;
        if (w() && (aVar = this.dataCenter) != null) {
            aVar.a("data_media_introduction_showing", true);
        }
        f();
    }

    @Override // com.bytedance.android.live.media.impl.portrait.IIntroductionView.a
    public void c() {
        com.bytedance.ies.sdk.widgets.a aVar;
        if (w() && (aVar = this.dataCenter) != null) {
            aVar.a("data_media_introduction_showing", false);
        }
        j();
    }

    public final void a(IIntroductionView iIntroductionView) {
        this.e = (IIntroductionView) ZeusTransformUtils.wrapperContextForParams(iIntroductionView, IIntroductionView.class, "com.byted.broadcast.lite");
    }

    public void a(Object[] objArr) {
        this.c = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.media_title, "id", "media_title")), TextView.class, "com.byted.broadcast.lite");
        this.d = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.media_title_icon, "id", "media_title_icon"));
        this.f = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.media_landscape_title, "id", "media_landscape_title")), TextView.class, "com.byted.broadcast.lite");
        this.g = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.media_replay_label, "id", "media_replay_label"));
        View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.sv_media_title, "id", "sv_media_title"));
        FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = (FadingEdgeHorizontalScrollView) ZeusTransformUtils.preCheckCast(findViewById, FadingEdgeHorizontalScrollView.class, "com.byted.broadcast.lite");
        if (fadingEdgeHorizontalScrollView != null) {
            fadingEdgeHorizontalScrollView.setNeedLeftEdge(false);
        }
        this.h = (FadingEdgeHorizontalScrollView) ZeusTransformUtils.preCheckCast(findViewById, FadingEdgeHorizontalScrollView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = this.h;
        if (fadingEdgeHorizontalScrollView != null) {
            fadingEdgeHorizontalScrollView.scrollTo(0, 0);
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        this.a = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        if (!w()) {
            View view = this.d;
            if (view != null) {
                view.setVisibility(8);
            }
            TextView textView = this.c;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.f;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        } else {
            View view2 = this.d;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            TextView textView3 = this.c;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = this.f;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
        }
        if (w()) {
            View view3 = this.contentView;
            if (view3 != null) {
                view3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
            TextView textView5 = this.c;
            if (textView5 != null) {
                textView5.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
        } else {
            View view4 = this.contentView;
            if (view4 != null) {
                view4.setOnClickListener(null);
            }
        }
        k();
        d();
        this.dataCenter.a("data_room_title", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_is_media_replay", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_room_short_title", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        a(LandscapeSpiltAreaShowEvent.class, (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
    }

    private final <T> void a(Class<T> cls, Consumer<T> consumer) {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"));
    }

    private final void d() {
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        Object e = aVar.e("data_is_media_replay");
        if (e == null) {
            e = false;
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(e, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            ConstraintSet constraintSet = new ConstraintSet();
            View view = this.contentView;
            if (view == null) {
                throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout");
            }
            constraintSet.clone((ConstraintLayout) ZeusTransformUtils.preCheckCast(view, ConstraintLayout.class, "com.byted.broadcast.lite"));
            int mapRes = ZeusTransformUtils.mapRes(R.id.sv_media_title, "id", "sv_media_title");
            int d2 = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_media_replay_paddingRight, "dimen", "ttlive_media_replay_paddingRight"));
            View view2 = this.g;
            if (view2 != null) {
                view2.setPadding(0, 0, d2, 0);
            }
            if (!w()) {
                mapRes = ZeusTransformUtils.mapRes(R.id.media_landscape_title, "id", "media_landscape_title");
                TextView textView = this.f;
                if (textView != null) {
                    textView.post((Runnable) ZeusTransformUtils.preCheckCast(new c(), Runnable.class, "com.byted.broadcast.lite"));
                }
            }
            constraintSet.connect(ZeusTransformUtils.mapRes(R.id.media_replay_label, "id", "media_replay_label"), 3, mapRes, 3);
            constraintSet.connect(ZeusTransformUtils.mapRes(R.id.media_replay_label, "id", "media_replay_label"), 4, mapRes, 4);
            constraintSet.applyTo((ConstraintLayout) ZeusTransformUtils.preCheckCast(this.contentView, ConstraintLayout.class, "com.byted.broadcast.lite"));
            View view3 = this.g;
            if (view3 != null) {
                view3.setVisibility(0);
                return;
            }
            return;
        }
        View view4 = this.g;
        if (view4 != null) {
            view4.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(MediaTitleWidget.this.f, View.class, "com.byted.broadcast.lite"), ay.b(34), -3, -3, -3);
        }
    }

    public void a_() {
        ViewPropertyAnimator viewPropertyAnimator = this.b;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        View view = this.d;
        if (view != null) {
            view.setRotation(0.0f);
        }
        this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_media_title_widget, "layout", "ttlive_media_title_widget");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Boolean bool;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        boolean z = false;
        if (aVar != null && (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_media_introduction_showing", false), Boolean.class, "com.byted.broadcast.lite")) != null) {
            z = bool.booleanValue();
        }
        if (z) {
            IIntroductionView iIntroductionView = this.e;
            if (iIntroductionView != null) {
                iIntroductionView.c();
                return;
            }
            return;
        }
        IIntroductionView iIntroductionView2 = this.e;
        if (iIntroductionView2 != null) {
            iIntroductionView2.b();
        }
        e();
    }

    private final void e() {
        h.a().a("livesdk_click_room_title", new Object[]{s.class, Room.class});
    }

    private final void f() {
        ViewPropertyAnimator animate;
        ViewPropertyAnimator rotation;
        ViewPropertyAnimator duration;
        View view = this.d;
        ViewPropertyAnimator interpolator = (view == null || (animate = view.animate()) == null || (rotation = animate.rotation(180.0f)) == null || (duration = rotation.setDuration(200L)) == null) ? null : duration.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new DecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        this.b = interpolator;
        if (interpolator != null) {
            interpolator.start();
        }
    }

    private final void j() {
        ViewPropertyAnimator animate;
        ViewPropertyAnimator rotation;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        View view = this.d;
        if (view == null || (animate = view.animate()) == null || (rotation = animate.rotation(0.0f)) == null || (duration = rotation.setDuration(200L)) == null || (interpolator = duration.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new DecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"))) == null) {
            return;
        }
        interpolator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        TextView textView;
        if (w()) {
            textView = this.c;
        } else {
            textView = this.f;
        }
        if (textView != null) {
            textView.post((Runnable) ZeusTransformUtils.preCheckCast(new d(textView), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements Runnable {
        final /* synthetic */ TextView b;

        d(TextView textView) {
            this.b = textView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Room room;
            User owner;
            TextPaint paint;
            float f;
            FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView;
            TextPaint paint2;
            CharSequence text;
            User owner2;
            TextPaint paint3;
            float l = MediaTitleWidget.this.l();
            TextView textView = this.b;
            String str = null;
            Float valueOf = (textView == null || (paint3 = textView.getPaint()) == null) ? null : Float.valueOf(paint3.measureText("..."));
            if (valueOf != null) {
                l -= valueOf.floatValue();
            }
            MediaTitleWidget mediaTitleWidget = MediaTitleWidget.this;
            com.bytedance.ies.sdk.widgets.a aVar = mediaTitleWidget.dataCenter;
            if (aVar == null || (room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite")) == null) {
                room = MediaTitleWidget.this.a;
            }
            mediaTitleWidget.a = room;
            Room room2 = MediaTitleWidget.this.a;
            String title = room2 != null ? room2.getTitle() : null;
            if (title == null) {
                TextView textView2 = this.b;
                if (textView2 != null) {
                    Room room3 = MediaTitleWidget.this.a;
                    textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast((room3 == null || (owner2 = room3.getOwner()) == null) ? null : owner2.getNickName(), CharSequence.class, "com.byted.broadcast.lite"));
                }
            } else {
                TextView textView3 = this.b;
                Float valueOf2 = (textView3 == null || (paint = textView3.getPaint()) == null) ? null : Float.valueOf(paint.measureText(title));
                if (valueOf2 == null || valueOf2.floatValue() <= l) {
                    Room room4 = MediaTitleWidget.this.a;
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room4 != null ? room4.getTitle() : null, CharSequence.class, "com.byted.broadcast.lite"))) {
                        TextView textView4 = this.b;
                        if (textView4 != null) {
                            Room room5 = MediaTitleWidget.this.a;
                            textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(room5 != null ? room5.getTitle() : null, CharSequence.class, "com.byted.broadcast.lite"));
                        }
                    } else {
                        TextView textView5 = this.b;
                        if (textView5 != null) {
                            Room room6 = MediaTitleWidget.this.a;
                            textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast((room6 == null || (owner = room6.getOwner()) == null) ? null : owner.getNickName(), CharSequence.class, "com.byted.broadcast.lite"));
                        }
                    }
                } else {
                    Room room7 = MediaTitleWidget.this.a;
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room7 != null ? room7.shortTitle : null, CharSequence.class, "com.byted.broadcast.lite"))) {
                        TextView textView6 = this.b;
                        if (textView6 != null) {
                            Room room8 = MediaTitleWidget.this.a;
                            textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(room8 != null ? room8.shortTitle : null, CharSequence.class, "com.byted.broadcast.lite"));
                        }
                    } else {
                        TextView textView7 = this.b;
                        if (textView7 != null) {
                            textView7.setText((CharSequence) ZeusTransformUtils.preCheckCast(title, CharSequence.class, "com.byted.broadcast.lite"));
                        }
                    }
                }
            }
            MediaTitleWidget.this.i = (int) l;
            TextView textView8 = this.b;
            if (textView8 == null || (paint2 = textView8.getPaint()) == null) {
                f = 0.0f;
            } else {
                TextView textView9 = this.b;
                if (textView9 != null && (text = textView9.getText()) != null) {
                    str = text.toString();
                }
                f = paint2.measureText(str);
            }
            int i = (int) f;
            FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView2 = MediaTitleWidget.this.h;
            if (fadingEdgeHorizontalScrollView2 != null) {
                ae.a((View) ZeusTransformUtils.preCheckCast(fadingEdgeHorizontalScrollView2, View.class, "com.byted.broadcast.lite"), Math.min(MediaTitleWidget.this.i, i));
            }
            if (this.b == null) {
                return;
            }
            FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView3 = MediaTitleWidget.this.h;
            if (fadingEdgeHorizontalScrollView3 != null) {
                fadingEdgeHorizontalScrollView3.setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new View.OnTouchListener() { // from class: com.bytedance.android.live.media.impl.widget.MediaTitleWidget.d.1
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return true;
                    }
                }, View.OnTouchListener.class, "com.byted.broadcast.lite"));
            }
            if (MediaTitleWidget.this.w() && (fadingEdgeHorizontalScrollView = MediaTitleWidget.this.h) != null) {
                fadingEdgeHorizontalScrollView.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.live.media.impl.widget.MediaTitleWidget.d.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaTitleWidget.this.a(d.this.b);
                    }
                }, Runnable.class, "com.byted.broadcast.lite"), 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float l() {
        if (w()) {
            int d2 = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_media_title_intro_icon_width, "dimen", "ttlive_media_title_intro_icon_width"));
            int d3 = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_media_title_intro_icon_width, "dimen", "ttlive_media_title_intro_icon_width"));
            l.b(this.contentView, "contentView");
            float width = (r9.getWidth() - d3) - (d2 * 1.0f);
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            l.b(aVar, "dataCenter");
            Object e = aVar.e("data_is_media_replay");
            return ((Boolean) ZeusTransformUtils.preCheckCast(e != null ? e : false, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? (width - an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_media_replay_width, "dimen", "ttlive_media_replay_width"))) - an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_media_replay_paddingRight, "dimen", "ttlive_media_replay_paddingRight")) : width;
        }
        View view = this.contentView;
        l.b(view, "contentView");
        float width2 = view.getWidth();
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        if (aVar2 == null) {
            return width2;
        }
        Object e2 = aVar2.e("data_is_media_replay");
        return ((Boolean) ZeusTransformUtils.preCheckCast(e2 != null ? e2 : false, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? (width2 - an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_media_replay_width, "dimen", "ttlive_media_replay_width"))) - an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_media_replay_paddingRight, "dimen", "ttlive_media_replay_paddingRight")) : width2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(TextView textView) {
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.test_title, "id", "test_title")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "test");
        textView2.setVisibility(4);
        textView2.setText(textView.getText());
        textView2.setMaxWidth(this.i);
        textView2.post((Runnable) ZeusTransformUtils.preCheckCast(new a(textView2, textView), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements Runnable {
        final /* synthetic */ TextView b;
        final /* synthetic */ TextView c;

        a(TextView textView, TextView textView2) {
            this.b = textView;
            this.c = textView2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextPaint paint;
            TextPaint paint2;
            Layout layout = this.b.getLayout();
            Integer valueOf = layout != null ? Integer.valueOf(layout.getEllipsisStart(0)) : null;
            TextView textView = this.b;
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (valueOf == null || valueOf.intValue() <= 0 || valueOf.intValue() >= this.c.getText().length() || MediaTitleWidget.this.h == null) {
                return;
            }
            TextView textView2 = this.b;
            if ((textView2 != null ? textView2.getPaint() : null) == null) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.c.getText());
            sb.append("       ");
            MediaTitleWidget mediaTitleWidget = MediaTitleWidget.this;
            CharSequence text = this.c.getText();
            l.b(text, "titleView.text");
            String obj = text.subSequence(0, valueOf.intValue()).toString();
            int i = MediaTitleWidget.this.i;
            TextPaint paint3 = this.b.getPaint();
            l.b(paint3, "test.paint");
            sb.append(mediaTitleWidget.a(obj, i, (Paint) ZeusTransformUtils.preCheckCast(paint3, Paint.class, "com.byted.broadcast.lite")));
            String sb2 = sb.toString();
            TextView textView3 = this.c;
            if (textView3 != null) {
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(sb2, CharSequence.class, "com.byted.broadcast.lite"));
            }
            final FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = MediaTitleWidget.this.h;
            if (fadingEdgeHorizontalScrollView != null) {
                TextView textView4 = this.c;
                float f = 0.0f;
                MediaTitleWidget.this.j = ValueAnimator.ofInt(0, (int) ((textView4 == null || (paint2 = textView4.getPaint()) == null) ? 0.0f : paint2.measureText(sb2)));
                ValueAnimator valueAnimator = MediaTitleWidget.this.j;
                if (valueAnimator != null) {
                    valueAnimator.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.live.media.impl.widget.MediaTitleWidget.a.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            l.b(valueAnimator2, "animation");
                            Object animatedValue = valueAnimator2.getAnimatedValue();
                            if (animatedValue == null) {
                                throw new u("null cannot be cast to non-null type kotlin.Int");
                            }
                            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
                            FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView2 = FadingEdgeHorizontalScrollView.this;
                            if (fadingEdgeHorizontalScrollView2 != null) {
                                fadingEdgeHorizontalScrollView2.scrollTo(intValue, 0);
                            }
                        }
                    }, ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
                }
                ValueAnimator valueAnimator2 = MediaTitleWidget.this.j;
                if (valueAnimator2 != null) {
                    valueAnimator2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new LinearInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
                }
                TextView textView5 = this.c;
                if (textView5 != null && (paint = textView5.getPaint()) != null) {
                    f = paint.measureText("正");
                }
                int i2 = (int) f;
                ValueAnimator valueAnimator3 = MediaTitleWidget.this.j;
                if (valueAnimator3 != null) {
                    valueAnimator3.setDuration((r0 / i2) * 307.69232f);
                }
                ValueAnimator valueAnimator4 = MediaTitleWidget.this.j;
                if (valueAnimator4 != null) {
                    valueAnimator4.start();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(String str, int i, Paint paint) {
        float f;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append("...");
        while (true) {
            f = i;
            if (paint.measureText(sb.toString()) >= f) {
                break;
            }
            sb.append(' ');
        }
        if (paint.measureText(sb.toString()) >= f) {
            sb.deleteCharAt(sb.length() - 1);
        }
        String sb2 = sb.toString();
        l.b(sb2, "res.toString()");
        return sb2;
    }
}

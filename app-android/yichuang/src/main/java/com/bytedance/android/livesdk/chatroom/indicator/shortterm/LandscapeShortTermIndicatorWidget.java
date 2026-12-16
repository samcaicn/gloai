package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.Plan;
import com.bytedance.android.livesdk.d.mvvm.IView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.sti.ShortTermIcon;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.u;

/* compiled from: LandscapeShortTermIndicatorWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003H\u0016J$\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016J \u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\rH\u0017J\u001f\u0010\u001b\u001a\u00020\u00142\u0010\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001e\u0018\u00010\u001dH\u0017¢\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140$H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/LandscapeShortTermIndicatorWidget;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/AbsShortTermIndicatorWidget;", "Lcom/bytedance/android/livesdk/arch/mvvm/IView;", "", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "()V", "scrollView", "Landroid/widget/ScrollView;", "tag", "", "getTag", "()Ljava/lang/String;", "getLayoutId", "", "getSpm", "layout", "Landroid/graphics/Rect;", "views", "Landroid/view/View;", "makePlan", "", "oldState", "newState", "moveTo", "view", "x", "y", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "processPlan", "plan", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan;", "finish", "Lkotlin/Function0;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapeShortTermIndicatorWidget extends AbsShortTermIndicatorWidget implements IView<List<? extends ShortTermIcon>> {
    private ScrollView b;

    public String getSpm() {
        return "a100.a100.a277";
    }

    public static final /* synthetic */ ScrollView a(LandscapeShortTermIndicatorWidget landscapeShortTermIndicatorWidget) {
        ScrollView scrollView = landscapeShortTermIndicatorWidget.b;
        if (scrollView == null) {
            l.c("scrollView");
        }
        return scrollView;
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public String b() {
        return "LandSTIW@" + hashCode();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_landscape_short_term_indicator, "layout", "ttlive_layout_landscape_short_term_indicator");
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public void a(Object[] objArr) {
        super.a(objArr);
        a((int) bs.b(this.context, 10.0f));
        View findViewById = this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.short_term_indicator_scroll_view, "id", "short_term_indicator_scroll_view"));
        l.b(findViewById, "containerView.findViewBy…rm_indicator_scroll_view)");
        this.b = (ScrollView) ZeusTransformUtils.preCheckCast(findViewById, ScrollView.class, "com.byted.broadcast.lite");
        w.b bVar = new w.b();
        bVar.a = 0;
        float b = bs.b(this.context, 5.0f);
        ScrollView scrollView = this.b;
        if (scrollView == null) {
            l.c("scrollView");
        }
        scrollView.setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new a(bVar, b), View.OnTouchListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LandscapeShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "event", "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnTouchListener {
        final /* synthetic */ w.b b;
        final /* synthetic */ float c;

        a(w.b bVar, float f) {
            this.b = bVar;
            this.c = f;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            l.b(motionEvent, "event");
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b.a = LandscapeShortTermIndicatorWidget.a(LandscapeShortTermIndicatorWidget.this).getScrollY();
                return false;
            }
            if (action != 1 || LandscapeShortTermIndicatorWidget.a(LandscapeShortTermIndicatorWidget.this).getScaleY() - this.b.a <= this.c) {
                return false;
            }
            ShortTermIndicatorUtils.a();
            return false;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public void a(List<ShortTermIcon> list, List<ShortTermIcon> list2) {
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        l.d(list3, "oldState");
        l.d(list4, "newState");
        if (w()) {
            return;
        }
        d().add(new Plan.Place(s.i((Iterable) ZeusTransformUtils.preCheckCast(list4, Iterable.class, "com.byted.broadcast.lite"))));
        d().add(new Plan.Scroll(list4.size() * ay.b(40)));
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public void a(Plan plan, Function0<ab> function0) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        l.d(plan, "plan");
        l.d(function02, "finish");
        if (ZeusTransformUtils.instanceOf(plan, Plan.Scroll.class)) {
            ScrollView scrollView = this.b;
            if (scrollView == null) {
                l.c("scrollView");
            }
            scrollView.smoothScrollBy(0, ((Plan.Scroll) ZeusTransformUtils.preCheckCast(plan, Plan.Scroll.class, "com.byted.broadcast.lite")).getDx());
            function02.invoke();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public List<Rect> b(List<? extends View> list) {
        Rect rect;
        int measuredWidth;
        int e;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "views");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            View view = (View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite");
            if (!l.a(view.getParent(), c())) {
                a(view);
            }
            if (!w()) {
                rect = new Rect(0, i, view.getMeasuredWidth() + 0, view.getMeasuredHeight() + i);
                measuredWidth = view.getMeasuredHeight();
                e = getG();
            } else {
                rect = new Rect(i, 0, view.getMeasuredWidth() + i, view.getMeasuredHeight() + 0);
                measuredWidth = view.getMeasuredWidth();
                e = getG();
            }
            i += measuredWidth + e;
            collection.add(rect);
        }
        List<Rect> list3 = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.livesdk.utils.b.a.a(w())) {
            ScrollView scrollView = this.b;
            if (scrollView == null) {
                l.c("scrollView");
            }
            ViewGroup.LayoutParams layoutParams = scrollView.getLayoutParams();
            layoutParams.height = list2.size() > 3 ? ((Rect) ZeusTransformUtils.preCheckCast(list3.get(3), Rect.class, "com.byted.broadcast.lite")).bottom : -2;
            ScrollView scrollView2 = this.b;
            if (scrollView2 == null) {
                l.c("scrollView");
            }
            scrollView2.setLayoutParams(layoutParams);
        }
        return list3;
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public void a(View view, int i, int i2) {
        l.d(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        if (layoutParams2.leftMargin == i && layoutParams2.topMargin == i2 && layoutParams2.rightMargin == 0 && layoutParams2.bottomMargin == 0 && layoutParams2.gravity == 5) {
            return;
        }
        layoutParams2.leftMargin = i;
        layoutParams2.topMargin = i2;
        layoutParams2.rightMargin = 0;
        layoutParams2.bottomMargin = 0;
        layoutParams2.gravity = 5;
        view.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
    }
}

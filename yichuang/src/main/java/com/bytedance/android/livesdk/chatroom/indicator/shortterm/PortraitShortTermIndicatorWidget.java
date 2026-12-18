package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.Plan;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.d.mvvm.IView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.sti.ShortTermIcon;
import com.bytedance.android.livesdkapi.sti.ShortTermIndicatorEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.w;
import kotlin.n;
import kotlin.ranges.RangesKt;
import kotlin.u;

/* compiled from: PortraitShortTermIndicatorWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003H\u0016J$\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016J \u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\rH\u0017J\u001f\u0010\u001b\u001a\u00020\u00142\u0010\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001e\u0018\u00010\u001dH\u0017¢\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140$H\u0016J\n\u0010%\u001a\u0004\u0018\u00010&H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/PortraitShortTermIndicatorWidget;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/AbsShortTermIndicatorWidget;", "Lcom/bytedance/android/livesdk/arch/mvvm/IView;", "", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "()V", "scrollView", "Landroid/widget/HorizontalScrollView;", "tag", "", "getTag", "()Ljava/lang/String;", "getLayoutId", "", "getSpm", "layout", "Landroid/graphics/Rect;", "views", "Landroid/view/View;", "makePlan", "", "oldState", "newState", "moveTo", "view", "x", "y", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "processPlan", "plan", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan;", "finish", "Lkotlin/Function0;", "startShowAnimation", "Landroid/animation/Animator;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class PortraitShortTermIndicatorWidget extends AbsShortTermIndicatorWidget implements IView<List<? extends ShortTermIcon>> {
    private HorizontalScrollView b;

    public String getSpm() {
        return "a100.a100.a187";
    }

    /* compiled from: PortraitShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends m implements Function0<Integer> {
        final /* synthetic */ int a;
        final /* synthetic */ w.b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i, w.b bVar) {
            super(0);
            this.a = i;
            this.b = bVar;
        }

        public /* synthetic */ Object invoke() {
            return Integer.valueOf(a());
        }

        public final int a() {
            return RangesKt.coerceIn(this.a, 0, this.b.a);
        }
    }

    /* compiled from: PortraitShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/Animator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends m implements Function1<Animator, ab> {
        final /* synthetic */ Function0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Function0 function0) {
            super(1);
            this.a = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Animator) ZeusTransformUtils.preCheckCast(obj, Animator.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Animator animator) {
            l.d(animator, "it");
            this.a.invoke();
        }
    }

    public static final /* synthetic */ HorizontalScrollView a(PortraitShortTermIndicatorWidget portraitShortTermIndicatorWidget) {
        HorizontalScrollView horizontalScrollView = portraitShortTermIndicatorWidget.b;
        if (horizontalScrollView == null) {
            l.c("scrollView");
        }
        return horizontalScrollView;
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public String b() {
        return "PortSTIW@" + hashCode();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_short_term_indicator, "layout", "ttlive_layout_short_term_indicator");
    }

    public Animator startShowAnimation() {
        SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_ENABLE_WIDGET_LOAD_OPTIMIZE_SHORTTOUCH;
        l.b(settingKey, "LiveSettingKeys.LIVE_ENA…_LOAD_OPTIMIZE_SHORTTOUCH");
        Object value = settingKey.getValue();
        l.b(value, "LiveSettingKeys.LIVE_ENA…OPTIMIZE_SHORTTOUCH.value");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f).setDuration(300L);
        l.b(duration, "ObjectAnimator.ofFloat(c… 0f, 1f).setDuration(300)");
        Animator animator = (Animator) ZeusTransformUtils.preCheckCast(duration, Animator.class, "com.byted.broadcast.lite");
        animator.start();
        return animator;
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public void a(Object[] objArr) {
        super.a(objArr);
        View findViewById = this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.short_term_indicator_scroll_view, "id", "short_term_indicator_scroll_view"));
        l.b(findViewById, "containerView.findViewBy…rm_indicator_scroll_view)");
        this.b = (HorizontalScrollView) ZeusTransformUtils.preCheckCast(findViewById, HorizontalScrollView.class, "com.byted.broadcast.lite");
        w.b bVar = new w.b();
        bVar.a = 0;
        float b2 = bs.b(this.context, 5.0f);
        HorizontalScrollView horizontalScrollView = this.b;
        if (horizontalScrollView == null) {
            l.c("scrollView");
        }
        horizontalScrollView.setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new f(bVar, b2), View.OnTouchListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PortraitShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "event", "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f implements View.OnTouchListener {
        final /* synthetic */ w.b b;
        final /* synthetic */ float c;

        f(w.b bVar, float f) {
            this.b = bVar;
            this.c = f;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            l.b(motionEvent, "event");
            int action = motionEvent.getAction();
            if (action == 0) {
                this.b.a = PortraitShortTermIndicatorWidget.a(PortraitShortTermIndicatorWidget.this).getScrollX();
                return false;
            }
            if (action != 1 || PortraitShortTermIndicatorWidget.a(PortraitShortTermIndicatorWidget.this).getScrollX() - this.b.a <= this.c) {
                return false;
            }
            ShortTermIndicatorUtils.a();
            return false;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public void a(List<ShortTermIcon> list, List<ShortTermIcon> list2) {
        List list3;
        int i;
        ShortTermIcon shortTermIcon;
        int indexOf;
        boolean z;
        int i2;
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list5 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        l.d(list4, "oldState");
        l.d(list5, "newState");
        if (list5.size() > list4.size()) {
            List a2 = s.a((Iterable) ZeusTransformUtils.preCheckCast(list5, Iterable.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(list4, Iterable.class, "com.byted.broadcast.lite"));
            if (a2.size() == 1) {
                int indexOf2 = list5.indexOf(s.g(a2));
                ShortTermIcon shortTermIcon2 = (ShortTermIcon) ZeusTransformUtils.preCheckCast(list5.get(indexOf2), ShortTermIcon.class, "com.byted.broadcast.lite");
                List subList = list5.subList(0, indexOf2);
                List subList2 = list5.subList(indexOf2 + 1, list5.size());
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(s.b((Iterable) ZeusTransformUtils.preCheckCast(list4, Iterable.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(s.b((Collection) ZeusTransformUtils.preCheckCast(subList, Collection.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(subList2, Iterable.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite");
                if (!ZeusTransformUtils.instanceOf(iterable, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        n nVar = (n) ZeusTransformUtils.preCheckCast(it.next(), n.class, "com.byted.broadcast.lite");
                        if (!l.a((ShortTermIcon) ZeusTransformUtils.preCheckCast(nVar.c(), ShortTermIcon.class, "com.byted.broadcast.lite"), (ShortTermIcon) ZeusTransformUtils.preCheckCast(nVar.d(), ShortTermIcon.class, "com.byted.broadcast.lite"))) {
                            z = false;
                            break;
                        }
                    }
                }
                z = true;
                if (z) {
                    View view = shortTermIcon2.getView();
                    a(view);
                    int measuredWidth = view.getMeasuredWidth() + getG();
                    Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(list5, Iterable.class, "com.byted.broadcast.lite");
                    Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable2, 10)), Collection.class, "com.byted.broadcast.lite");
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        collection.add(((ShortTermIcon) ZeusTransformUtils.preCheckCast(it2.next(), ShortTermIcon.class, "com.byted.broadcast.lite")).getView());
                    }
                    Rect rect = (Rect) ZeusTransformUtils.preCheckCast(b((List<? extends View>) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite")).get(indexOf2), Rect.class, "com.byted.broadcast.lite");
                    Rect rect2 = new Rect(rect);
                    HorizontalScrollView horizontalScrollView = this.b;
                    if (horizontalScrollView == null) {
                        l.c("scrollView");
                    }
                    rect2.offset(-horizontalScrollView.getScrollX(), 0);
                    HorizontalScrollView horizontalScrollView2 = this.b;
                    if (horizontalScrollView2 == null) {
                        l.c("scrollView");
                    }
                    int width = horizontalScrollView2.getWidth();
                    HorizontalScrollView horizontalScrollView3 = this.b;
                    if (horizontalScrollView3 == null) {
                        l.c("scrollView");
                    }
                    Rect rect3 = new Rect(0, 0, width, horizontalScrollView3.getHeight());
                    if (rect3.contains(rect2)) {
                        d().add(new Plan.Lazy((Function0) ZeusTransformUtils.preCheckCast(new d(rect, shortTermIcon2), Function0.class, "com.byted.broadcast.lite")));
                        d().add(Plan.j.a);
                        if (shortTermIcon2.getBlockingEntryMs() > 0) {
                            d().add(new Plan.Tok(300L));
                        }
                        d().add(new Plan.Shift(subList2, measuredWidth));
                        SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_SHORT_TOUCH_QUEUE_EXPAND_ANIMATION;
                        l.b(settingKey, "LIVE_SHORT_TOUCH_QUEUE_EXPAND_ANIMATION");
                        Object value = settingKey.getValue();
                        l.b(value, "LIVE_SHORT_TOUCH_QUEUE_EXPAND_ANIMATION.value");
                        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                            d().add(new Plan.Tok(shortTermIcon2.getBlockingEntryMs() - 500));
                            if (!f()) {
                                d().add(new Plan.Scale(shortTermIcon2, rect));
                            }
                        } else {
                            d().add(new Plan.Tok(shortTermIcon2.getBlockingEntryMs()));
                        }
                        d().add(new Plan.Place(list5));
                        return;
                    }
                    int centerX = rect3.centerX() - (rect.width() / 2);
                    HorizontalScrollView horizontalScrollView4 = this.b;
                    if (horizontalScrollView4 == null) {
                        l.c("scrollView");
                    }
                    int scrollX = horizontalScrollView4.getScrollX();
                    int i3 = rect.left - centerX;
                    w.b bVar = new w.b();
                    bVar.a = Integer.MAX_VALUE;
                    Function0 function0 = (Function0) ZeusTransformUtils.preCheckCast(new e(i3, bVar), Function0.class, "com.byted.broadcast.lite");
                    Queue<Plan> d2 = d();
                    d2.add(new Plan.Lazy((Function0) ZeusTransformUtils.preCheckCast(new a(this, bVar, rect3, measuredWidth, rect, function0, shortTermIcon2, list4, subList2, list5, scrollX), Function0.class, "com.byted.broadcast.lite")));
                    d2.add(new Plan.Lazy((Function0) ZeusTransformUtils.preCheckCast(new b(this, bVar, rect3, measuredWidth, rect, function0, shortTermIcon2, list4, subList2, list5, scrollX), Function0.class, "com.byted.broadcast.lite")));
                    if (!((Collection) ZeusTransformUtils.preCheckCast(list4, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                        i2 = measuredWidth;
                        d2.add(new Plan.PreserveWidth(((ShortTermIcon) ZeusTransformUtils.preCheckCast(s.i(list4), ShortTermIcon.class, "com.byted.broadcast.lite")).getView(), i2));
                    } else {
                        i2 = measuredWidth;
                    }
                    d2.add(Plan.j.a);
                    d2.add(new Plan.Scroll(((Number) ZeusTransformUtils.preCheckCast(function0.invoke(), Number.class, "com.byted.broadcast.lite")).intValue()));
                    if (shortTermIcon2.getBlockingEntryMs() > 0) {
                        d2.add(new Plan.Tok(300L));
                    }
                    d2.add(new Plan.Shift(subList2, i2));
                    SettingKey<Boolean> settingKey2 = LiveSettingKeys.LIVE_SHORT_TOUCH_QUEUE_EXPAND_ANIMATION;
                    l.b(settingKey2, "LIVE_SHORT_TOUCH_QUEUE_EXPAND_ANIMATION");
                    Object value2 = settingKey2.getValue();
                    l.b(value2, "LIVE_SHORT_TOUCH_QUEUE_EXPAND_ANIMATION.value");
                    if (((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        d2.add(new Plan.Tok(shortTermIcon2.getBlockingEntryMs() - 500));
                        if (!f()) {
                            d2.add(new Plan.Scale(shortTermIcon2, rect));
                        }
                    } else {
                        d2.add(new Plan.Tok(shortTermIcon2.getBlockingEntryMs()));
                    }
                    d2.add(new Plan.Place(list5));
                    d2.add(new Plan.Pause(500L));
                    d2.add(new Plan.Scroll(scrollX));
                    return;
                }
            }
            list3 = list5;
        } else {
            list3 = list5;
            if (list3.size() != list4.size()) {
                SettingKey<Boolean> settingKey3 = LiveSettingKeys.LIVE_USE_DISMISS_ANIMATION;
                l.b(settingKey3, "LIVE_USE_DISMISS_ANIMATION");
                Object value3 = settingKey3.getValue();
                l.b(value3, "LIVE_USE_DISMISS_ANIMATION.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value3, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && list3.size() < list4.size()) {
                    int indexOf3 = list4.indexOf(s.g(s.a((Iterable) ZeusTransformUtils.preCheckCast(list4, Iterable.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite"))));
                    ShortTermIcon shortTermIcon3 = (ShortTermIcon) ZeusTransformUtils.preCheckCast(list4.get(indexOf3), ShortTermIcon.class, "com.byted.broadcast.lite");
                    List subList3 = list4.subList(indexOf3 + 1, list4.size());
                    if (indexOf3 != -1) {
                        int i4 = -(shortTermIcon3.getView().getMeasuredWidth() + getG());
                        Queue<Plan> d3 = d();
                        d3.add(new Plan.Shift(subList3, i4));
                        d3.add(new Plan.Place(list3));
                        return;
                    }
                }
            } else if (list3.size() >= 2) {
                Iterator it3 = s.b((Iterable) ZeusTransformUtils.preCheckCast(list4, Iterable.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite")).iterator();
                int i5 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        i = -1;
                        break;
                    }
                    n nVar2 = (n) ZeusTransformUtils.preCheckCast(it3.next(), n.class, "com.byted.broadcast.lite");
                    if (!l.a((ShortTermIcon) ZeusTransformUtils.preCheckCast(nVar2.c(), ShortTermIcon.class, "com.byted.broadcast.lite"), (ShortTermIcon) ZeusTransformUtils.preCheckCast(nVar2.d(), ShortTermIcon.class, "com.byted.broadcast.lite"))) {
                        i = i5;
                        break;
                    }
                    i5++;
                }
                if (i != -1 && (indexOf = list4.indexOf((shortTermIcon = (ShortTermIcon) ZeusTransformUtils.preCheckCast(list3.get(i), ShortTermIcon.class, "com.byted.broadcast.lite")))) != -1) {
                    ShortTermIcon shortTermIcon4 = (ShortTermIcon) ZeusTransformUtils.preCheckCast(list4.get(indexOf), ShortTermIcon.class, "com.byted.broadcast.lite");
                    Iterable iterable3 = (Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite");
                    Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                    for (Object obj : iterable3) {
                        if (!l.a((ShortTermIcon) ZeusTransformUtils.preCheckCast(obj, ShortTermIcon.class, "com.byted.broadcast.lite"), shortTermIcon)) {
                            collection2.add(obj);
                        }
                    }
                    List list6 = (List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite");
                    Iterable iterable4 = (Iterable) ZeusTransformUtils.preCheckCast(list4, Iterable.class, "com.byted.broadcast.lite");
                    Collection collection3 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                    for (Object obj2 : iterable4) {
                        if (!l.a((ShortTermIcon) ZeusTransformUtils.preCheckCast(obj2, ShortTermIcon.class, "com.byted.broadcast.lite"), shortTermIcon4)) {
                            collection3.add(obj2);
                        }
                    }
                    if (l.a(list6, (List) ZeusTransformUtils.preCheckCast(collection3, List.class, "com.byted.broadcast.lite"))) {
                        Iterable iterable5 = (Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite");
                        Collection collection4 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable5, 10)), Collection.class, "com.byted.broadcast.lite");
                        Iterator it4 = iterable5.iterator();
                        while (it4.hasNext()) {
                            collection4.add(((ShortTermIcon) ZeusTransformUtils.preCheckCast(it4.next(), ShortTermIcon.class, "com.byted.broadcast.lite")).getView());
                        }
                        List<Rect> b2 = b((List<? extends View>) ZeusTransformUtils.preCheckCast(collection4, List.class, "com.byted.broadcast.lite"));
                        int e2 = getG() + shortTermIcon.getView().getMeasuredWidth();
                        List subList4 = list4.subList(i, indexOf);
                        Queue<Plan> d4 = d();
                        d4.add(new Plan.Parallel((Iterable) ZeusTransformUtils.preCheckCast(s.b(new Plan[]{(Plan) ZeusTransformUtils.preCheckCast(new Plan.Shift(subList4, e2), Plan.class, "com.byted.broadcast.lite"), (Plan) ZeusTransformUtils.preCheckCast(new Plan.Lazy((Function0) ZeusTransformUtils.preCheckCast(new c(subList4, e2, b2, i, shortTermIcon, list3), Function0.class, "com.byted.broadcast.lite")), Plan.class, "com.byted.broadcast.lite")}), Iterable.class, "com.byted.broadcast.lite")));
                        d4.add(new Plan.Place(list3));
                        return;
                    }
                }
            }
        }
        d().add(new Plan.Place(list3));
    }

    /* compiled from: PortraitShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Pause;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/PortraitShortTermIndicatorWidget$makePlan$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<Plan.Pause> {
        final /* synthetic */ PortraitShortTermIndicatorWidget a;
        final /* synthetic */ w.b b;
        final /* synthetic */ Rect c;
        final /* synthetic */ int d;
        final /* synthetic */ Rect e;
        final /* synthetic */ Function0 f;
        final /* synthetic */ ShortTermIcon g;
        final /* synthetic */ List h;
        final /* synthetic */ List i;
        final /* synthetic */ List j;
        final /* synthetic */ int k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(PortraitShortTermIndicatorWidget portraitShortTermIndicatorWidget, w.b bVar, Rect rect, int i, Rect rect2, Function0 function0, ShortTermIcon shortTermIcon, List list, List list2, List list3, int i2) {
            super(0);
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            List list5 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
            List list6 = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite");
            this.a = portraitShortTermIndicatorWidget;
            this.b = bVar;
            this.c = rect;
            this.d = i;
            this.e = rect2;
            this.f = function02;
            this.g = shortTermIcon;
            this.h = list4;
            this.i = list5;
            this.j = list6;
            this.k = i2;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Plan.Pause invoke() {
            this.b.a = RangesKt.coerceAtLeast((this.a.c().getWidth() - this.c.width()) + this.d, 0);
            PortraitShortTermIndicatorWidget.a(this.a).getLocationOnScreen(new int[]{0, 0});
            return new Plan.Pause(0L);
        }
    }

    /* compiled from: PortraitShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Notify;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/PortraitShortTermIndicatorWidget$makePlan$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<Plan.Notify> {
        final /* synthetic */ PortraitShortTermIndicatorWidget a;
        final /* synthetic */ w.b b;
        final /* synthetic */ Rect c;
        final /* synthetic */ int d;
        final /* synthetic */ Rect e;
        final /* synthetic */ Function0 f;
        final /* synthetic */ ShortTermIcon g;
        final /* synthetic */ List h;
        final /* synthetic */ List i;
        final /* synthetic */ List j;
        final /* synthetic */ int k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(PortraitShortTermIndicatorWidget portraitShortTermIndicatorWidget, w.b bVar, Rect rect, int i, Rect rect2, Function0 function0, ShortTermIcon shortTermIcon, List list, List list2, List list3, int i2) {
            super(0);
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            List list5 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
            List list6 = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite");
            this.a = portraitShortTermIndicatorWidget;
            this.b = bVar;
            this.c = rect;
            this.d = i;
            this.e = rect2;
            this.f = function02;
            this.g = shortTermIcon;
            this.h = list4;
            this.i = list5;
            this.j = list6;
            this.k = i2;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Plan.Notify invoke() {
            int[] iArr = {0, 0};
            PortraitShortTermIndicatorWidget.a(this.a).getLocationOnScreen(iArr);
            int intValue = (iArr[0] + this.e.left) - ((Number) ZeusTransformUtils.preCheckCast(this.f.invoke(), Number.class, "com.byted.broadcast.lite")).intValue();
            int i = iArr[1];
            return new Plan.Notify((ShortTermIndicatorEvent) ZeusTransformUtils.preCheckCast(new ShortTermIndicatorEvent.InsertionStarted(this.g, new Rect(intValue, i, this.e.width() + intValue, this.e.height() + i)), ShortTermIndicatorEvent.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: PortraitShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Notify;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function0<Plan.Notify> {
        final /* synthetic */ Rect b;
        final /* synthetic */ ShortTermIcon c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Rect rect, ShortTermIcon shortTermIcon) {
            super(0);
            this.b = rect;
            this.c = shortTermIcon;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Plan.Notify invoke() {
            int[] iArr = {0, 0};
            PortraitShortTermIndicatorWidget.a(PortraitShortTermIndicatorWidget.this).getLocationOnScreen(iArr);
            int scrollX = (iArr[0] + this.b.left) - PortraitShortTermIndicatorWidget.a(PortraitShortTermIndicatorWidget.this).getScrollX();
            int i = iArr[1];
            return new Plan.Notify((ShortTermIndicatorEvent) ZeusTransformUtils.preCheckCast(new ShortTermIndicatorEvent.InsertionStarted(this.c, new Rect(scrollX, i, this.b.width() + scrollX, this.b.height() + i)), ShortTermIndicatorEvent.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: PortraitShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Shift;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/PortraitShortTermIndicatorWidget$makePlan$5$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<Plan.Shift> {
        final /* synthetic */ List a;
        final /* synthetic */ int b;
        final /* synthetic */ List c;
        final /* synthetic */ int d;
        final /* synthetic */ ShortTermIcon e;
        final /* synthetic */ List f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List list, int i, List list2, int i2, ShortTermIcon shortTermIcon, List list3) {
            super(0);
            List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            List list5 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
            List list6 = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite");
            this.a = list4;
            this.b = i;
            this.c = list5;
            this.d = i2;
            this.e = shortTermIcon;
            this.f = list6;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Plan.Shift invoke() {
            return new Plan.Shift(s.a(this.e), (int) (((Rect) ZeusTransformUtils.preCheckCast(this.c.get(this.d), Rect.class, "com.byted.broadcast.lite")).left - this.e.getView().getX()));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public void a(Plan plan, Function0<ab> function0) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        l.d(plan, "plan");
        l.d(function02, "finish");
        if (ZeusTransformUtils.instanceOf(plan, Plan.Scroll.class)) {
            HorizontalScrollView horizontalScrollView = this.b;
            if (horizontalScrollView == null) {
                l.c("scrollView");
            }
            ObjectAnimator ofInt = ObjectAnimator.ofInt(horizontalScrollView, "scrollX", ((Plan.Scroll) ZeusTransformUtils.preCheckCast(plan, Plan.Scroll.class, "com.byted.broadcast.lite")).getDx());
            l.b(ofInt, "animator");
            ofInt.setDuration(500L);
            ofInt.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.4f, 0.73f, 0.74f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.core.utils.c_.b((Animator) ZeusTransformUtils.preCheckCast(ofInt, Animator.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new g(function02), Function1.class, "com.byted.broadcast.lite"));
            Disposable fromAction = Disposables.fromAction((Action) ZeusTransformUtils.preCheckCast(new h(ofInt), Action.class, "com.byted.broadcast.lite"));
            l.b(fromAction, "Disposables.fromAction { animator.cancel() }");
            b(fromAction);
            ofInt.start();
        }
    }

    /* compiled from: PortraitShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h implements Action {
        final /* synthetic */ ObjectAnimator a;

        h(ObjectAnimator objectAnimator) {
            this.a = objectAnimator;
        }

        public final void run() {
            this.a.cancel();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public List<Rect> b(List<? extends View> list) {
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
            Rect rect = new Rect(i, 0, view.getMeasuredWidth() + i, view.getMeasuredHeight() + 0);
            i += view.getMeasuredWidth() + getG();
            collection.add(rect);
        }
        return (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public void a(View view, int i, int i2) {
        l.d(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        if (layoutParams2.leftMargin == i && layoutParams2.topMargin == i2 && layoutParams2.rightMargin == 0 && layoutParams2.bottomMargin == 0 && layoutParams2.gravity == 3) {
            return;
        }
        layoutParams2.leftMargin = i;
        layoutParams2.topMargin = i2;
        layoutParams2.rightMargin = 0;
        layoutParams2.bottomMargin = 0;
        layoutParams2.gravity = 3;
        view.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
    }
}

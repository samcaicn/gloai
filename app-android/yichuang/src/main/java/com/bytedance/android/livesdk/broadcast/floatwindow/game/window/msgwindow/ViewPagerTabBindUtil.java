package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.LiveOuterTabLayout;
import com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: ViewPagerTabBindUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u000e\u001a\u00020\nJ\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\tH\u0016J \u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0016J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\tH\u0016J\u0012\u0010\u0017\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0012\u0010\u001b\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/ViewPagerTabBindUtil;", "Lcom/bytedance/android/livesdk/widget/viewpager2/widget/LiveOuterViewPager2$OnPageChangeCallback;", "Lcom/bytedance/android/livesdk/widget/LiveOuterTabLayout$OnTabSelectedListener;", "viewPager", "Lcom/bytedance/android/livesdk/widget/viewpager2/widget/LiveOuterViewPager2;", "tabLayout", "Lcom/bytedance/android/livesdk/widget/LiveOuterTabLayout;", "selectListener", "Lkotlin/Function1;", "", "", "(Lcom/bytedance/android/livesdk/widget/viewpager2/widget/LiveOuterViewPager2;Lcom/bytedance/android/livesdk/widget/LiveOuterTabLayout;Lkotlin/jvm/functions/Function1;)V", "pageChangeListener", "Lcom/bytedance/android/livesdk/widget/LiveOuterTabLayout$TabLayoutOnPageChangeListener;", "bind", "onPageScrollStateChanged", "state", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "onTabReselected", "tab", "Lcom/bytedance/android/livesdk/widget/LiveOuterTabLayout$Tab;", "onTabSelected", "onTabUnselected", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ViewPagerTabBindUtil extends LiveOuterViewPager2.e implements LiveOuterTabLayout.c {
    private final LiveOuterTabLayout.g a;
    private final LiveOuterViewPager2 b;
    private final LiveOuterTabLayout c;
    private final Function1<Integer, ab> d;

    public void b(LiveOuterTabLayout.f fVar) {
    }

    public void c(LiveOuterTabLayout.f fVar) {
    }

    public ViewPagerTabBindUtil(LiveOuterViewPager2 liveOuterViewPager2, LiveOuterTabLayout liveOuterTabLayout, Function1<? super Integer, ab> function1) {
        Function1<Integer, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(liveOuterViewPager2, "viewPager");
        l.d(liveOuterTabLayout, "tabLayout");
        l.d(function12, "selectListener");
        this.b = liveOuterViewPager2;
        this.c = liveOuterTabLayout;
        this.d = function12;
        this.a = new LiveOuterTabLayout.g(liveOuterTabLayout);
    }

    public final void a() {
        this.b.b((LiveOuterViewPager2.e) ZeusTransformUtils.preCheckCast(this, LiveOuterViewPager2.e.class, "com.byted.broadcast.lite"));
        this.b.a((LiveOuterViewPager2.e) ZeusTransformUtils.preCheckCast(this, LiveOuterViewPager2.e.class, "com.byted.broadcast.lite"));
        this.c.b((LiveOuterTabLayout.b) ZeusTransformUtils.preCheckCast(this, LiveOuterTabLayout.b.class, "com.byted.broadcast.lite"));
        this.c.a((LiveOuterTabLayout.b) ZeusTransformUtils.preCheckCast(this, LiveOuterTabLayout.b.class, "com.byted.broadcast.lite"));
    }

    public void a(int i, float f, int i2) {
        this.a.onPageScrolled(i, f, i2);
    }

    public void a(int i) {
        this.a.onPageSelected(i);
        this.d.invoke(Integer.valueOf(i));
    }

    public void b(int i) {
        this.a.onPageScrollStateChanged(i);
    }

    public void a(LiveOuterTabLayout.f fVar) {
        l.d(fVar, "tab");
        this.b.setCurrentItem(fVar.c());
    }
}

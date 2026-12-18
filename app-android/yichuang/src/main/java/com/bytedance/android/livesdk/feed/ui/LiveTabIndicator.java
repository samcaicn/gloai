package com.bytedance.android.livesdk.feed.ui;

import android.content.Context;
import android.os.Build;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.feed.k_.f;
import com.bytedance.android.livesdkapi.view.ISupportNestedScrollViewPager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveTabIndicator extends HorizontalScrollView {
    LinearLayout a;
    private a b;
    private boolean c;
    private Map<Long, Boolean> d;
    private List<f> e;
    private b f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void onTabClick(f fVar);
    }

    static /* synthetic */ void a(LiveTabIndicator liveTabIndicator, List list) {
        liveTabIndicator.a((List<f>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public LiveTabIndicator(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.c = true;
        this.d = new HashMap();
        e();
    }

    public LiveTabIndicator(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        this.c = true;
        this.d = new HashMap();
        e();
    }

    public void e() {
        inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), getLayoutId(), this);
        setHorizontalScrollBarEnabled(false);
        this.a = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.container_root, "id", "container_root")), LinearLayout.class, "com.byted.broadcast.lite");
    }

    public void setTitles(List<f> list) {
        List<f> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (getWidth() != 0) {
            a(list2);
            return;
        }
        if (this.f == null) {
            this.f = new b(this, list2);
        }
        b.a(this.f, list2);
        removeOnLayoutChangeListener(this.f);
        addOnLayoutChangeListener(this.f);
    }

    private void a(List<f> list) {
        List<f> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            if (CollectionUtils.isEmpty(list2)) {
                return;
            }
            this.e = list2;
            for (int i = 0; i < list2.size(); i++) {
                f fVar = (f) ZeusTransformUtils.preCheckCast(list2.get(i), glide.class, "com.byted.broadcast.lite");
                if (i == 0 && this.c) {
                    this.d.put(Long.valueOf(fVar.h()), true);
                    this.c = false;
                }
                this.a.addView(a(fVar, i));
            }
            if (list2.size() == 1) {
                setVisibility(8);
            }
        }
    }

    public com.bytedance.android.livesdk.feed.tab.c.a a(final f fVar, final int i) {
        final com.bytedance.android.livesdk.feed.tab.c.a aVar = new com.bytedance.android.livesdk.feed.tab.c.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        float dip2Px = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.e.size() <= 5 ? (375 / this.e.size()) - 32 : 48.0f);
        TextPaint textPaint = new TextPaint();
        float measureText = textPaint.measureText(fVar.e());
        textPaint.setTextSize(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDisplayMetrics().scaledDensity * 16.0f);
        if (dip2Px <= measureText) {
            dip2Px = measureText;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) dip2Px, -1);
        int[] leftAndRightPadding = getLeftAndRightPadding();
        int itemGap = getItemGap();
        if (i == 0) {
            layoutParams.setMargins(leftAndRightPadding[0], 0, 0, 0);
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams.setMarginStart(leftAndRightPadding[0]);
                layoutParams.setMarginEnd(0);
            }
        } else if (i == this.e.size() - 1) {
            layoutParams.setMargins(itemGap, 0, leftAndRightPadding[1], 0);
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams.setMarginStart(itemGap);
                layoutParams.setMarginEnd(leftAndRightPadding[1]);
            }
        } else {
            layoutParams.setMargins(itemGap, 0, 0, 0);
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams.setMarginStart(itemGap);
                layoutParams.setMarginEnd(0);
            }
        }
        aVar.setLayoutParams(layoutParams);
        aVar.setGravity(17);
        if (Build.VERSION.SDK_INT >= 17) {
            aVar.setTextAlignment(4);
        }
        aVar.setTextColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColorStateList(ZeusTransformUtils.mapRes(R.color.ttlive_live_tab_text, "color", "ttlive_live_tab_text")));
        aVar.setText(fVar.e());
        aVar.setIndicatorWidth((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.e.size() <= 5 ? (375 / this.e.size()) - 32 : 48.0f));
        if (this.d.containsKey(Long.valueOf(fVar.h()))) {
            aVar.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(this.d.get(Long.valueOf(fVar.h())), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }
        aVar.a(1, 16.0f);
        aVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.ui.-$$Lambda$LiveTabIndicator$wYq6B6781fKSTECm5bkLzD8F_5A
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveTabIndicator.this.a(i, fVar, aVar, view);
            }
        });
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, f fVar, com.bytedance.android.livesdk.feed.tab.c.a aVar, View view) {
        a(i);
        fVar.a(true);
        aVar.setChecked(true);
        this.d.put(Long.valueOf(fVar.h()), true);
        a aVar2 = this.b;
        if (aVar2 != null) {
            aVar2.onTabClick(fVar);
        }
    }

    public void a(f fVar) {
        int childCount = this.a.getChildCount();
        for (int i = 0; i < childCount; i++) {
            com.bytedance.android.livesdk.feed.tab.c.a aVar = (com.bytedance.android.livesdk.feed.tab.c.a) ZeusTransformUtils.preCheckCast(this.a.getChildAt(i), com.bytedance.android.livesdk.feed.tab.c.a.class, "com.byted.broadcast.lite");
            long h = ((f) ZeusTransformUtils.preCheckCast(this.e.get(i), glide.class, "com.byted.broadcast.lite")).h();
            if (h == fVar.h()) {
                aVar.setChecked(true);
                this.d.put(Long.valueOf(h), true);
                ((f) ZeusTransformUtils.preCheckCast(this.e.get(i), glide.class, "com.byted.broadcast.lite")).a(true);
            } else {
                aVar.setChecked(false);
                this.d.put(Long.valueOf(h), false);
                ((f) ZeusTransformUtils.preCheckCast(this.e.get(i), glide.class, "com.byted.broadcast.lite")).a(false);
            }
        }
    }

    public void a(int i) {
        int childCount = this.a.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            if (i2 != i) {
                ((com.bytedance.android.livesdk.feed.tab.c.a) ZeusTransformUtils.preCheckCast(this.a.getChildAt(i2), com.bytedance.android.livesdk.feed.tab.c.a.class, "com.byted.broadcast.lite")).setChecked(false);
                f fVar = (f) ZeusTransformUtils.preCheckCast(this.e.get(i2), glide.class, "com.byted.broadcast.lite");
                fVar.a(false);
                this.d.put(Long.valueOf(fVar.h()), false);
            }
        }
    }

    public int[] getLeftAndRightPadding() {
        if (this.e.size() == 1) {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDisplayMetrics().scaledDensity * 16.0f);
            int screenWidth = (int) ((UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) - textPaint.measureText(((f) ZeusTransformUtils.preCheckCast(this.e.get(0), glide.class, "com.byted.broadcast.lite")).e())) / 2.0f);
            return new int[]{screenWidth, screenWidth};
        }
        int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f);
        return new int[]{dip2Px, dip2Px};
    }

    public int getItemGap() {
        if (this.e.size() <= 5 && this.e.size() > 1) {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDisplayMetrics().scaledDensity * 16.0f);
            float dip2Px = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.e.size() <= 5 ? (375 / this.e.size()) - 32 : 48.0f);
            Iterator<f> it = this.e.iterator();
            int i = 0;
            while (it.hasNext()) {
                float measureText = textPaint.measureText(((f) ZeusTransformUtils.preCheckCast(it.next(), glide.class, "com.byted.broadcast.lite")).e());
                float f = i;
                if (measureText <= dip2Px) {
                    measureText = dip2Px;
                }
                i = (int) (f + measureText);
            }
            int width = getWidth();
            int[] leftAndRightPadding = getLeftAndRightPadding();
            return (((width - leftAndRightPadding[0]) - leftAndRightPadding[1]) - i) / (this.e.size() - 1);
        }
        return (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 30.0f);
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_live_tab, "layout", "ttlive_view_live_tab");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (motionEvent.getAction() == 0) {
            a();
        } else if (motionEvent.getAction() != 2) {
            b();
        } else if (onInterceptTouchEvent) {
            a();
        }
        return onInterceptTouchEvent;
    }

    private void a() {
        ISupportNestedScrollViewPager parentViewPager = getParentViewPager();
        if (parentViewPager != null) {
            parentViewPager.supportNestViewPagerNoScroll(false);
        }
    }

    private void b() {
        ISupportNestedScrollViewPager parentViewPager = getParentViewPager();
        if (parentViewPager != null) {
            parentViewPager.supportNestViewPagerNoScroll(true);
        }
    }

    private ISupportNestedScrollViewPager getParentViewPager() {
        ViewParent viewParent = this;
        while (viewParent != null && !ZeusTransformUtils.instanceOf(viewParent, ISupportNestedScrollViewPager.class)) {
            viewParent = viewParent.getParent();
        }
        return (ISupportNestedScrollViewPager) ZeusTransformUtils.preCheckCast(viewParent, ISupportNestedScrollViewPager.class, "com.byted.broadcast.lite");
    }

    public void setOnTabClickListener(a aVar) {
        this.b = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private class b implements View.OnLayoutChangeListener {
        final /* synthetic */ LiveTabIndicator a;
        private List<f> b;

        static /* synthetic */ List a(b bVar, List list) {
            List<f> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            bVar.b = list2;
            return list2;
        }

        b(LiveTabIndicator liveTabIndicator, List<f> list) {
            List<f> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.a = liveTabIndicator;
            this.b = list2;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            LiveTabIndicator.a(this.a, this.b);
            this.a.removeOnLayoutChangeListener(this);
        }
    }
}

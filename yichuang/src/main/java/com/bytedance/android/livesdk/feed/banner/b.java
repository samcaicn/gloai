package com.bytedance.android.livesdk.feed.banner;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.feed.k_.c;
import com.bytedance.android.livesdk.feed.l_;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: BannerViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends com.bytedance.android.live.core.g.a<FeedItem> {
    ViewPager a;
    RoundIndicatorView b;
    PublishSubject<Object> c;
    PublishSubject<Object> d;
    PublishSubject<Boolean> e;
    private com.bytedance.android.livesdk.feed.banner.a_.b f;
    private RunnableC0098b g;
    private a h;
    private List<com.bytedance.android.live.base.model.b_.a> i;
    private Context j;
    private String k;
    private boolean l;
    private l m;

    public boolean b() {
        return true;
    }

    static /* synthetic */ void a(ViewPager viewPager, Runnable runnable) {
        b(viewPager, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void a(Object obj, int i) {
        a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"), i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View view, BannerSwipeRefreshLayout.a aVar, c cVar, PublishSubject<Object> publishSubject, PublishSubject<Object> publishSubject2, PublishSubject<Boolean> publishSubject3, l lVar) {
        super(view);
        BannerSwipeRefreshLayout.a aVar2 = (BannerSwipeRefreshLayout.a) ZeusTransformUtils.wrapperContextForParams(aVar, BannerSwipeRefreshLayout.a.class, "com.byted.broadcast.lite");
        l lVar2 = (l) ZeusTransformUtils.wrapperContextForParams(lVar, l.class, "com.byted.broadcast.lite");
        this.a = (ViewPager) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.viewpager, "id", "viewpager")), ViewPager.class, "com.byted.broadcast.lite");
        this.b = (RoundIndicatorView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.indicator, "id", "indicator")), RoundIndicatorView.class, "com.byted.broadcast.lite");
        this.j = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.k = cVar.a();
        this.m = lVar2;
        this.c = publishSubject;
        this.d = publishSubject2;
        this.e = publishSubject3;
        RunnableC0098b runnableC0098b = new RunnableC0098b(this.a);
        this.g = runnableC0098b;
        this.a.removeCallbacks(runnableC0098b);
        this.h = new a(this.a, this.g, this.k);
        this.a.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.feed.banner.-$$Lambda$b$dfmVW1MKl-t0L0pVSP0hphkLKKo
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean a2;
                a2 = b.this.a(view2, motionEvent);
                return a2;
            }
        });
        this.b.setViewPager(this.a);
        this.b.a(this.h);
        if (aVar2 != null) {
            aVar2.a(this.a, view);
        }
        this.e.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.banner.-$$Lambda$b$QKwa0YwR95Kc-C-lZuhTZBjnrmU
            public final void accept(Object obj) {
                b.this.a((Boolean) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.banner.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
        this.c.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.banner.-$$Lambda$b$39d_1WQKMcZ91XK7d_HSs3p43-o
            public final void accept(Object obj) {
                b.this.c(obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.banner.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
        this.d.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.banner.-$$Lambda$b$w_kdSfa4a1N575aCsj1_y7D-gpo
            public final void accept(Object obj) {
                b.this.b(obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.banner.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.a.removeCallbacks(this.g);
            return false;
        }
        if (action != 3 && action != 1) {
            return false;
        }
        this.a.postDelayed(this.g, 5000L);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            f();
        } else {
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Object obj) throws Exception {
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Object obj) throws Exception {
        g();
    }

    public void a(FeedItem feedItem, int i) {
        int i2;
        if (feedItem == null || feedItem.banners == null) {
            return;
        }
        List<com.bytedance.android.live.base.model.b_.a> list = feedItem.banners;
        if (a(this.i, list)) {
            return;
        }
        a(list);
        this.a.removeCallbacks(this.g);
        this.i = list;
        this.a.setAdapter((PagerAdapter) null);
        if (list != null && !list.isEmpty()) {
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            Iterator<com.bytedance.android.live.base.model.b_.a> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i2 = 0;
                    break;
                }
                com.bytedance.android.live.base.model.b_.a aVar = (com.bytedance.android.live.base.model.b_.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.base.model.b_.a.class, "com.byted.broadcast.lite");
                if (aVar != null && aVar.e() != 0) {
                    i2 = (UIUtils.getScreenWidth(this.j) * aVar.d()) / aVar.e();
                    break;
                }
            }
            if (i2 != layoutParams.height) {
                layoutParams.height = i2;
                this.a.setLayoutParams(layoutParams);
            }
            if (this.f == null) {
                this.f = new com.bytedance.android.livesdk.feed.banner.a_.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), this.k, this.m);
            }
            this.f.a(this.i);
            this.a.setAdapter(this.f);
            if (this.i.size() > 1) {
                b(this.a, this.g);
                this.a.clearOnPageChangeListeners();
                this.a.addOnPageChangeListener(this.h);
                a aVar2 = this.h;
                if (aVar2 != null) {
                    aVar2.a(true);
                }
                this.b.setViewPager(this.a);
                this.b.setVisibility(0);
                this.b.setCount(list.size());
                this.a.setCurrentItem(this.i.size() * (Integer.MAX_VALUE / (this.i.size() * 2)));
                return;
            }
            this.b.setVisibility(8);
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
        layoutParams2.height = 0;
        this.a.setLayoutParams(layoutParams2);
        this.f = null;
        this.b.setVisibility(8);
    }

    private void a(List<com.bytedance.android.live.base.model.b_.a> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        a aVar = this.h;
        int a2 = aVar != null ? aVar.a() : 0;
        if (list2 == null || list2.isEmpty() || !this.l) {
            return;
        }
        com.bytedance.android.live.base.model.b_.a aVar2 = (com.bytedance.android.live.base.model.b_.a) ZeusTransformUtils.preCheckCast(list2.get(a2 % list2.size()), com.bytedance.android.live.base.model.b_.a.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        hashMap.put("show_source", this.k);
        hashMap.put("banner_id", String.valueOf(aVar2.getId()));
        hashMap.put("banner_page", "more_anchor");
        com.bytedance.android.livesdk.feed.log.b.a().a("banner_show", hashMap);
    }

    private static void b(ViewPager viewPager, Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        viewPager.removeCallbacks(runnable2);
        viewPager.postDelayed(runnable2, 5000L);
    }

    public void f() {
        if (this.l && this.itemView != null && this.itemView.getVisibility() == 0) {
            a(this.i);
            List<com.bytedance.android.live.base.model.b_.a> list = this.i;
            if (list == null || list.size() <= 1 || this.a == null || this.b == null) {
                return;
            }
            a aVar = this.h;
            if (aVar != null) {
                aVar.a(true);
            }
            this.a.clearOnPageChangeListeners();
            this.a.addOnPageChangeListener(this.h);
            this.b.setViewPager(this.a);
            b(this.a, this.g);
        }
    }

    public void g() {
        this.a.removeCallbacks(this.g);
        this.a.clearOnPageChangeListeners();
        a aVar = this.h;
        if (aVar != null) {
            aVar.a(false);
        }
    }

    /* compiled from: BannerViewHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a implements ViewPager.OnPageChangeListener {
        private ViewPager a;
        private RunnableC0098b b;
        private String c;
        private boolean d;
        private int e = 0;
        private boolean f = true;

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f, int i2) {
        }

        public a(ViewPager viewPager, RunnableC0098b runnableC0098b, String str) {
            this.a = viewPager;
            this.b = runnableC0098b;
            this.c = str;
        }

        public void onPageSelected(int i) {
            com.bytedance.android.live.base.model.b_.a a;
            this.e = i;
            if (this.d) {
                b.a(this.a, this.b);
                if (!this.f || ((com.bytedance.android.livesdk.feed.banner.a_.b) ZeusTransformUtils.preCheckCast(this.a.getAdapter(), com.bytedance.android.livesdk.feed.banner.a_.b.class, "com.byted.broadcast.lite")) == null || (a = ((com.bytedance.android.livesdk.feed.banner.a_.b) ZeusTransformUtils.preCheckCast(this.a.getAdapter(), com.bytedance.android.livesdk.feed.banner.a_.b.class, "com.byted.broadcast.lite")).a(i)) == null) {
                    return;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("show_source", this.c);
                hashMap.put("banner_id", String.valueOf(a.getId()));
                hashMap.put("banner_page", "more_anchor");
                com.bytedance.android.livesdk.feed.log.b.a().a("banner_show", hashMap);
                if (ZeusTransformUtils.instanceOf(this.a, BannerViewPager.class)) {
                    ((BannerViewPager) ZeusTransformUtils.preCheckCast(this.a, BannerViewPager.class, "com.byted.broadcast.lite")).a();
                }
            }
        }

        public void a(boolean z) {
            this.d = z;
        }

        public void b(boolean z) {
            this.f = z;
        }

        public int a() {
            return this.e;
        }
    }

    /* compiled from: BannerViewHolder.java */
    /* renamed from: com.bytedance.android.livesdk.feed.banner.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class RunnableC0098b implements Runnable {
        ViewPager a;

        public RunnableC0098b(ViewPager viewPager) {
            this.a = viewPager;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.android.livesdk.feed.b.a && com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                ViewPager viewPager = this.a;
                viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
                return;
            }
            try {
                Field declaredField = ViewPager.class.getDeclaredField("mFirstLayout");
                declaredField.setAccessible(true);
                declaredField.set(this.a, false);
                declaredField.setAccessible(false);
                Method declaredMethod = ViewPager.class.getDeclaredMethod("setCurrentItemInternal", Integer.TYPE, Boolean.TYPE, Boolean.TYPE, Integer.TYPE);
                declaredMethod.setAccessible(true);
                ViewPager viewPager2 = this.a;
                declaredMethod.invoke(viewPager2, Integer.valueOf(viewPager2.getCurrentItem() + 1), true, true, 1);
                declaredMethod.setAccessible(false);
            } catch (Exception unused) {
                ViewPager viewPager3 = this.a;
                viewPager3.setCurrentItem(viewPager3.getCurrentItem() + 1);
            }
        }
    }

    public static boolean a(List<com.bytedance.android.live.base.model.b_.a> list, List<com.bytedance.android.live.base.model.b_.a> list2) {
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        if (list3 == list4) {
            return true;
        }
        if (list3 != null && list4 == null) {
            return false;
        }
        if ((list3 == null && list4 != null) || list3.size() != list4.size()) {
            return false;
        }
        for (int i = 0; i < list3.size(); i++) {
            com.bytedance.android.live.base.model.b_.a aVar = (com.bytedance.android.live.base.model.b_.a) ZeusTransformUtils.preCheckCast(list3.get(i), com.bytedance.android.live.base.model.b_.a.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.base.model.b_.a aVar2 = (com.bytedance.android.live.base.model.b_.a) ZeusTransformUtils.preCheckCast(list4.get(i), com.bytedance.android.live.base.model.b_.a.class, "com.byted.broadcast.lite");
            if (aVar != null && !aVar.a(aVar2)) {
                return false;
            }
            if (aVar2 != null && !aVar2.a(aVar)) {
                return false;
            }
        }
        return true;
    }

    public void c() {
        super.c();
        this.l = true;
        a aVar = this.h;
        if (aVar != null) {
            aVar.b(true);
        }
        f();
    }

    public void d() {
        super.d();
        this.l = false;
        a aVar = this.h;
        if (aVar != null) {
            aVar.b(false);
        }
        g();
    }
}

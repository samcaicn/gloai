package com.bytedance.android.livesdk.feed.drawerfeed.b;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.feed.banner.RoundIndicatorView;
import com.bytedance.android.livesdk.feed.banner.b;
import com.bytedance.android.livesdk.feed.l;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: DrawerBannerViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends com.bytedance.android.live.core.g.a<FeedItem> {
    ViewPager a;
    RoundIndicatorView b;
    PublishSubject<Object> c;
    PublishSubject<Object> d;
    PublishSubject<Boolean> e;
    private com.bytedance.android.livesdk.feed.banner.a.b f;
    private b.RunnableC0098b g;
    private b.a h;
    private List<com.bytedance.android.live.base.model.b.a> i;
    private Context j;
    private String k;
    private boolean l;
    private l m;
    private ViewGroup n;

    public boolean b() {
        return true;
    }

    public /* synthetic */ void a(Object obj, int i) {
        a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"), i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View view, BannerSwipeRefreshLayout.a aVar, com.bytedance.android.livesdk.feed.k.c cVar, PublishSubject<Object> publishSubject, PublishSubject<Object> publishSubject2, PublishSubject<Boolean> publishSubject3, l lVar, ViewGroup viewGroup) {
        super(view);
        BannerSwipeRefreshLayout.a aVar2 = (BannerSwipeRefreshLayout.a) ZeusTransformUtils.wrapperContextForParams(aVar, BannerSwipeRefreshLayout.a.class, "com.byted.broadcast.lite");
        l lVar2 = (l) ZeusTransformUtils.wrapperContextForParams(lVar, l.class, "com.byted.broadcast.lite");
        this.n = viewGroup;
        this.a = (ViewPager) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.viewpager, "id", "viewpager")), ViewPager.class, "com.byted.broadcast.lite");
        this.b = (RoundIndicatorView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.indicator, "id", "indicator")), RoundIndicatorView.class, "com.byted.broadcast.lite");
        this.j = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.k = cVar.a();
        this.m = lVar2;
        this.c = publishSubject;
        this.d = publishSubject2;
        this.e = publishSubject3;
        b.RunnableC0098b runnableC0098b = new b.RunnableC0098b(this.a);
        this.g = runnableC0098b;
        this.a.removeCallbacks(runnableC0098b);
        this.h = new b.a(this.a, this.g, this.k);
        this.a.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$a$X-O10PSJzum0QqjlVv9JoEFGuts
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean a;
                a = a.this.a(view2, motionEvent);
                return a;
            }
        });
        this.b.setViewPager(this.a);
        this.b.a(this.h);
        if (aVar2 != null) {
            aVar2.a(this.a, view);
        }
        this.e.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$a$tEQCihiT3dMBcEalBk6BJzztnnE
            public final void accept(Object obj) {
                a.this.a((Boolean) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
        this.c.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$a$NNGsC_HmcQ8ATkTawM-bcqkzBgg
            public final void accept(Object obj) {
                a.this.c(obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
        this.d.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$a$RPu_5vLiCPXF9-pIUk3Zy29gdgE
            public final void accept(Object obj) {
                a.this.b(obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.b.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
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
        List<com.bytedance.android.live.base.model.b.a> list = feedItem.banners;
        if (a(this.i, list)) {
            return;
        }
        a(list);
        this.a.removeCallbacks(this.g);
        this.i = list;
        this.a.setAdapter((PagerAdapter) null);
        if (list != null && !list.isEmpty()) {
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            Iterator<com.bytedance.android.live.base.model.b.a> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i2 = 0;
                    break;
                }
                com.bytedance.android.live.base.model.b.a aVar = (com.bytedance.android.live.base.model.b.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.base.model.b.a.class, "com.byted.broadcast.lite");
                if (aVar != null && aVar.e() != 0) {
                    i2 = (this.n.getMeasuredWidth() * aVar.d()) / aVar.e();
                    break;
                }
            }
            if (i2 != layoutParams.height) {
                layoutParams.height = i2;
                this.a.setLayoutParams(layoutParams);
            }
            if (this.f == null) {
                this.f = new com.bytedance.android.livesdk.feed.banner.a.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), this.k, this.m);
            }
            this.f.a(this.i);
            this.a.setAdapter(this.f);
            if (this.i.size() > 1) {
                a(this.a, this.g);
                this.a.clearOnPageChangeListeners();
                this.a.addOnPageChangeListener(this.h);
                b.a aVar2 = this.h;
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

    private void a(List<com.bytedance.android.live.base.model.b.a> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        b.a aVar = this.h;
        int a = aVar != null ? aVar.a() : 0;
        if (list2 == null || list2.isEmpty() || !this.l) {
            return;
        }
        com.bytedance.android.live.base.model.b.a aVar2 = (com.bytedance.android.live.base.model.b.a) ZeusTransformUtils.preCheckCast(list2.get(a % list2.size()), com.bytedance.android.live.base.model.b.a.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        hashMap.put("show_source", this.k);
        hashMap.put("banner_id", String.valueOf(aVar2.getId()));
        hashMap.put("banner_page", "more_anchor");
        com.bytedance.android.livesdk.feed.log.b.a().a("banner_show", hashMap);
    }

    private static void a(ViewPager viewPager, Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        viewPager.removeCallbacks(runnable2);
        viewPager.postDelayed(runnable2, 5000L);
    }

    public void f() {
        if (this.l && this.itemView != null && this.itemView.getVisibility() == 0) {
            a(this.i);
            List<com.bytedance.android.live.base.model.b.a> list = this.i;
            if (list == null || list.size() <= 1 || this.a == null || this.b == null) {
                return;
            }
            b.a aVar = this.h;
            if (aVar != null) {
                aVar.a(true);
            }
            this.a.clearOnPageChangeListeners();
            this.a.addOnPageChangeListener(this.h);
            this.b.setViewPager(this.a);
            a(this.a, this.g);
        }
    }

    public void g() {
        this.a.removeCallbacks(this.g);
        this.a.clearOnPageChangeListeners();
        b.a aVar = this.h;
        if (aVar != null) {
            aVar.a(false);
        }
    }

    public static boolean a(List<com.bytedance.android.live.base.model.b.a> list, List<com.bytedance.android.live.base.model.b.a> list2) {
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
            com.bytedance.android.live.base.model.b.a aVar = (com.bytedance.android.live.base.model.b.a) ZeusTransformUtils.preCheckCast(list3.get(i), com.bytedance.android.live.base.model.b.a.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.base.model.b.a aVar2 = (com.bytedance.android.live.base.model.b.a) ZeusTransformUtils.preCheckCast(list4.get(i), com.bytedance.android.live.base.model.b.a.class, "com.byted.broadcast.lite");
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
        b.a aVar = this.h;
        if (aVar != null) {
            aVar.b(true);
        }
        f();
    }

    public void d() {
        super.d();
        this.l = false;
        b.a aVar = this.h;
        if (aVar != null) {
            aVar.b(false);
        }
        g();
    }
}

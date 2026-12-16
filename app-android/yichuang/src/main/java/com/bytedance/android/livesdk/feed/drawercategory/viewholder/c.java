package com.bytedance.android.livesdk.feed.drawercategory.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.g.a;
import com.bytedance.android.live.core.rxutils.g;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.feed.drawer.b;
import com.bytedance.android.livesdk.feed.drawercategory.ui.NoticeViewSwitcher;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: LiveNoticeViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends a<FeedItem> {
    private NoticeViewSwitcher a;
    private PublishSubject<Object> b;
    private PublishSubject<Object> c;
    private PublishSubject<Boolean> d;
    private Disposable e;
    private List<com.bytedance.android.live.base.model.b.a> f;
    private int g;

    public boolean b() {
        return true;
    }

    public /* synthetic */ void a(Object obj, int i) {
        a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"), i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View view, BannerSwipeRefreshLayout.a aVar, com.bytedance.android.livesdk.feed.k.c cVar, PublishSubject<Object> publishSubject, PublishSubject<Object> publishSubject2, PublishSubject<Boolean> publishSubject3) {
        super(view);
        this.g = 0;
        this.a = (NoticeViewSwitcher) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.switcher_notice, "id", "switcher_notice")), NoticeViewSwitcher.class, "com.byted.broadcast.lite");
        this.b = publishSubject;
        this.c = publishSubject2;
        this.d = publishSubject3;
        publishSubject3.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawercategory.c.-$$Lambda$c$20aGwY936MfQSi2bRfcepHChPu4
            public final void accept(Object obj) {
                c.this.a((Boolean) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawercategory.c.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
        this.b.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawercategory.c.-$$Lambda$c$lmwGsgA4sVo7pD9vmnd2FReb4e0
            public final void accept(Object obj) {
                c.this.c(obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawercategory.c.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
        this.c.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawercategory.c.-$$Lambda$c$WPdJQvclHAA3OFAnvRosTdtSlcI
            public final void accept(Object obj) {
                c.this.b(obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawercategory.c.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            g();
        } else {
            f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Object obj) throws Exception {
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Object obj) throws Exception {
        f();
    }

    private void f() {
        Disposable disposable = this.e;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.e.dispose();
    }

    private void g() {
        this.e = g.a.a(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawercategory.c.-$$Lambda$c$A1RDR-eI3hBL3j5npQna2uLFReM
            public final void accept(Object obj) {
                c.this.a((Long) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawercategory.c.-$$Lambda$c$pLOb9s8h7GWmEqpp56V5k_BU__Y
            public final void accept(Object obj) {
                c.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        int i = this.g + 1;
        this.g = i;
        int size = i % this.f.size();
        this.g = size;
        NoticeViewSwitcher noticeViewSwitcher = this.a;
        List<com.bytedance.android.live.base.model.b.a> list = this.f;
        noticeViewSwitcher.setText(((com.bytedance.android.live.base.model.b.a) ZeusTransformUtils.preCheckCast(list.get(size % list.size()), com.bytedance.android.live.base.model.b.a.class, "com.byted.broadcast.lite")).c());
        this.a.getCurrentView().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.drawercategory.c.-$$Lambda$c$Hutfdh2GGWBCK7JnrXlGjPVG4Nk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.this.b(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        a((com.bytedance.android.live.base.model.b.a) ZeusTransformUtils.preCheckCast(this.f.get(this.g), com.bytedance.android.live.base.model.b.a.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
        Logger.e(th.toString());
    }

    public void a(FeedItem feedItem, int i) {
        if (feedItem == null || feedItem.bannerContainer == null) {
            return;
        }
        List<com.bytedance.android.live.base.model.b.a> a = feedItem.bannerContainer.a();
        this.f = a;
        if (a.isEmpty()) {
            return;
        }
        int size = this.f.size();
        int i2 = this.g;
        if (size > i2) {
            NoticeViewSwitcher noticeViewSwitcher = this.a;
            List<com.bytedance.android.live.base.model.b.a> list = this.f;
            noticeViewSwitcher.setCurrentText(((com.bytedance.android.live.base.model.b.a) ZeusTransformUtils.preCheckCast(list.get(i2 % list.size()), com.bytedance.android.live.base.model.b.a.class, "com.byted.broadcast.lite")).c());
            this.a.getCurrentView().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.drawercategory.c.-$$Lambda$c$6JNMeVy1TiqLzXliWrxjCwDsf7A
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c.this.a(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        a((com.bytedance.android.live.base.model.b.a) ZeusTransformUtils.preCheckCast(this.f.get(this.g), com.bytedance.android.live.base.model.b.a.class, "com.byted.broadcast.lite"));
    }

    private void a(com.bytedance.android.live.base.model.b.a aVar) {
        if (TextUtils.isEmpty(aVar.b())) {
            return;
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put("notice_id", String.valueOf(aVar.getId()));
        if (TTLiveService.getLiveService() != null && ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getLiveOntologyRecord() != null) {
            hashMap.put("drawer_page", ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getLiveOntologyRecord().getEnterFromMerge());
        }
        h.a().a("livesdk_notice_entrance_click", hashMap, new Object[]{s.class});
        ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler().handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), aVar.b());
        h();
    }

    private void h() {
        com.bytedance.android.livesdk.ak.a.a().a(new b(0));
    }

    public void c() {
        super.c();
        g();
    }

    public void d() {
        super.d();
        f();
    }
}

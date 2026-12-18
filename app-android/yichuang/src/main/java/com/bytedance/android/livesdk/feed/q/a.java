package com.bytedance.android.livesdk.feed.q;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.media.IPlayable;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.android.livesdk.feed.repository.IFeedRepository;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.Map;

/* compiled from: BaseFeedDataViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends com.bytedance.android.live.core.e.d.a<FeedItem> {
    protected IFeedRepository a;
    protected MutableLiveData<Integer> b;
    protected MutableLiveData<IPlayable> c;
    protected MutableLiveData<Integer> d;
    protected MutableLiveData<Integer> e;
    protected MutableLiveData<List<ImageModel>> f;
    protected MutableLiveData<BaseFeedRepository.a> g;
    protected MutableLiveData<BaseFeedRepository.a> h;
    protected com.bytedance.android.live.core.e.b<FeedItem> i;
    protected String j;
    protected Map<String, Object> k;
    protected String l;
    protected com.bytedance.android.livesdk.feed.k_.c m;
    private com.bytedance.android.livesdk.feed.k_.a<com.bytedance.android.live.core.e.b<FeedItem>, com.bytedance.android.livesdk.feed.k_.b> n;
    private com.bytedance.android.livesdk.feed.k_.b o;
    private int p;
    private int q;
    private com.bytedance.android.livesdk.feed.g_.a r;
    private long s;
    private MutableLiveData<h.a> t;

    public void b(String str) {
    }

    public void m() {
    }

    public boolean w() {
        return false;
    }

    public a(IFeedRepository iFeedRepository, com.bytedance.android.livesdk.feed.g gVar, com.bytedance.android.livesdk.feed.g_.a aVar) {
        IFeedRepository iFeedRepository2 = (IFeedRepository) ZeusTransformUtils.wrapperContextForParams(iFeedRepository, IFeedRepository.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.g gVar2 = (com.bytedance.android.livesdk.feed.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.bytedance.android.livesdk.feed.g_.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.g_.a aVar2 = (com.bytedance.android.livesdk.feed.g_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.feed.g_.a.class, "com.byted.broadcast.lite");
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.t = new MutableLiveData<>();
        this.a = iFeedRepository2;
        if (gVar2 != null) {
            this.j = gVar2.a();
            this.k = gVar2.f();
            this.p = gVar2.J_();
            this.q = gVar2.K_();
            this.l = gVar2.b();
            this.r = aVar2;
            this.s = gVar2.c();
            k();
        }
    }

    public void k() {
        this.a.a(new IFeedRepository.a() { // from class: com.bytedance.android.livesdk.feed.q.a.1
            @Override // com.bytedance.android.livesdk.feed.repository.IFeedRepository.a
            public com.bytedance.android.livesdk.feed.k_.c a() {
                return a.this.q();
            }

            @Override // com.bytedance.android.livesdk.feed.repository.IFeedRepository.a
            public int b() {
                return a.this.p;
            }

            @Override // com.bytedance.android.livesdk.feed.repository.IFeedRepository.a
            public int c() {
                return a.this.q;
            }
        });
    }

    public void l() {
        try {
            com.bytedance.android.livesdk.feed.k_.a<com.bytedance.android.live.core.e.b<FeedItem>, com.bytedance.android.livesdk.feed.k_.b> a = this.a.a(o(), y());
            this.n = a;
            this.i = (com.bytedance.android.live.core.e.b) ZeusTransformUtils.preCheckCast(a.a, com.bytedance.android.live.core.e.b_.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.k_.b bVar = (com.bytedance.android.livesdk.feed.k_.b) ZeusTransformUtils.preCheckCast(this.n.b, com.bytedance.android.livesdk.feed.k_.b.class, "com.byted.broadcast.lite");
            this.o = bVar;
            bVar.a.observeForever(new Observer() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$a$TIM7igEZAcBxxem-AJNo2GxeDhQ
                public final void onChanged(Object obj) {
                    a.this.a((Integer) obj);
                }
            });
            this.o.b.observeForever(new Observer() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$a$4KUjCwy0vY0n2yEUIQFBxkxla6g
                public final void onChanged(Object obj) {
                    a.this.a((IPlayable) obj);
                }
            });
            a(this.i);
            n();
            a(this.a.b().observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$a$GZsVOqBYv-U_bgnx3kRLZx1mDxA
                public final void accept(Object obj) {
                    a.this.d((String) obj);
                }
            }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE));
            a(this.a.k().observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$a$gCch-vpvPL0npXk8wdvM36JBRW8
                public final void accept(Object obj) {
                    a.this.a((List<ImageModel>) obj);
                }
            }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE));
            if (ZeusTransformUtils.instanceOf(this.a, BaseFeedRepository.class)) {
                a(((BaseFeedRepository) ZeusTransformUtils.preCheckCast(this.a, BaseFeedRepository.class, "com.byted.broadcast.lite")).m().observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$a$iTTL4XAwwBf-d441H73JG-DuAPo
                    public final void accept(Object obj) {
                        a.this.c((BaseFeedRepository.a) obj);
                    }
                }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE));
                a(((BaseFeedRepository) ZeusTransformUtils.preCheckCast(this.a, BaseFeedRepository.class, "com.byted.broadcast.lite")).n().observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$a$waAAaVKQDFy8bYq1UprzpGPQIAk
                    public final void accept(Object obj) {
                        a.this.b((BaseFeedRepository.a) obj);
                    }
                }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE));
            }
            b("enter_auto");
        } catch (Exception unused) {
        }
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Integer num) {
        this.b.setValue(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(IPlayable iPlayable) {
        this.c.setValue((IPlayable) ZeusTransformUtils.wrapperContextForParams(iPlayable, IPlayable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(BaseFeedRepository.a aVar) throws Exception {
        this.g.setValue(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(BaseFeedRepository.a aVar) throws Exception {
        this.h.setValue(aVar);
    }

    private Map<String, Object> y() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<ImageModel> list) {
        this.f.setValue((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public void n() {
        this.h.observeForever(new Observer() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$a$vk8A9cg00FX5Ou88vrl6527Axcw
            public final void onChanged(Object obj) {
                a.this.a((BaseFeedRepository.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(BaseFeedRepository.a aVar) {
        if (aVar == BaseFeedRepository.a.SUCCESS) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.e.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num == null) {
                num = 0;
            }
            this.e.setValue(Integer.valueOf(num.intValue() + 1));
        }
    }

    public String o() {
        return this.j;
    }

    public String p() {
        return this.l;
    }

    public com.bytedance.android.livesdk.feed.k_.c q() {
        if (this.m == null) {
            this.m = r();
        }
        return this.m;
    }

    public void a(com.bytedance.android.livesdk.feed.k_.c cVar) {
        this.m = cVar;
    }

    public void a(String str, String str2) {
        if (!StringUtils.isEmpty(str)) {
            this.j = str;
        }
        if (StringUtils.isEmpty(str2)) {
            return;
        }
        this.l = str2;
    }

    public com.bytedance.android.livesdk.feed.k_.c r() {
        return com.bytedance.android.livesdk.feed.k_.c.a(this.l, o(), this.s);
    }

    public LiveData<Integer> s() {
        return this.b;
    }

    public IFeedRepository t() {
        return this.a;
    }

    public LiveData<h.a> u() {
        return this.t;
    }

    public LiveData<List<ImageModel>> v() {
        return this.f;
    }

    public boolean f() {
        boolean f = super.f();
        if (f) {
            this.b.setValue(0);
        }
        return f;
    }

    public final boolean a(String str) {
        this.a.a(str, (String) null);
        d(str);
        boolean f = f();
        if (f) {
            b(str);
        }
        return f;
    }

    public void b(String str, String str2) {
        IFeedRepository iFeedRepository = this.a;
        if (iFeedRepository != null) {
            iFeedRepository.a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void d(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "enter_auto") || TextUtils.equals(str, "detail_loadmore") || !this.r.b()) {
            return;
        }
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.d.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num == null) {
            this.d.setValue(1);
        } else {
            this.d.setValue(Integer.valueOf(num.intValue() + 1));
        }
    }

    public LiveData<BaseFeedRepository.a> x() {
        return this.g;
    }
}

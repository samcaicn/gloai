package com.bytedance.android.livesdk.feed.f_;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.a_.f;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.livesdk.feed.adapter.b;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.feed.g_;
import com.bytedance.android.livesdk.feed.i_;
import com.bytedance.android.livesdk.feed.m;
import com.bytedance.android.livesdk.feed.q.d;
import com.bytedance.android.livesdk.feed.q.e;
import com.bytedance.android.livesdk.feed.repository.FeedRepository;
import com.bytedance.android.livesdk.feed.ui.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: BaseFeedFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a extends com.bytedance.android.live.core.f.a implements g, i {
    protected e i;
    protected d j;
    protected RecyclerView k;
    protected com.bytedance.android.livesdk.feed.adapter.b l;

    @Override // com.bytedance.android.livesdk.feed.g
    public int J_() {
        return 10;
    }

    public int K_() {
        return 4;
    }

    public b.a a(b.a aVar) {
        return aVar;
    }

    /* renamed from: a */
    public String getJ() {
        return "";
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(FeedItem feedItem) {
    }

    public String b() {
        return "";
    }

    @Override // com.bytedance.android.livesdk.feed.g
    public long c() {
        return 0L;
    }

    public int n() {
        return 2;
    }

    public abstract com.bytedance.android.livesdk.feed.adapter.a p();

    public abstract int q();

    public abstract RecyclerView.ItemDecoration v();

    public boolean y() {
        return false;
    }

    public boolean z() {
        return true;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.j = x();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.i = m();
        com.bytedance.android.livesdk.feed.adapter.b a = a(new b.a().a((LifecycleOwner) this).a(this.i).a(this.k).a(new b.InterfaceC0096b() { // from class: com.bytedance.android.livesdk.feed.f_.-$$Lambda$a$0pJhW6rXgwHaBrQBKhff64fZNgI
            @Override // com.bytedance.android.livesdk.feed.adapter.b.InterfaceC0096b
            public final void onEnterDetail(FeedItem feedItem) {
                a.this.b(feedItem);
            }
        }).a(p()).a(s()).a(v()).a(y()).a(n()).a(this)).a();
        this.l = a;
        a.b();
        this.i.b(getUserVisibleHint());
        this.k.addOnScrollListener(new c(n()));
        this.k.addOnScrollListener(new com.bytedance.android.livesdk.feed.l_.d("feed_drawer_slide"));
        this.i.v().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.feed.f_.-$$Lambda$a$s8H5UkGGKo-AZmhg8GiNuGA32Lo
            public final void onChanged(Object obj) {
                a.this.a((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list) {
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            x.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (ImageModel) ZeusTransformUtils.preCheckCast(it.next(), ImageModel.class, "com.byted.broadcast.lite"));
        }
    }

    public e m() {
        return (e) ZeusTransformUtils.preCheckCast(ViewModelProviders.of(this, this.j.a(this)).get(e.class), e.class, "com.byted.broadcast.lite");
    }

    public RecyclerView.LayoutManager s() {
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(n(), 1);
        staggeredGridLayoutManager.setGapStrategy(0);
        return staggeredGridLayoutManager;
    }

    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        e eVar = this.i;
        if (eVar != null) {
            eVar.b(z);
        }
        if (p() != null) {
            p().c(z);
        }
    }

    public void onStop() {
        super.onStop();
        if (p() != null) {
            p().r();
        }
    }

    public void onResume() {
        super.onResume();
        if (p() != null) {
            p().s();
        }
    }

    public void onPause() {
        super.onPause();
        if (p() != null) {
            p().t();
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, q(), viewGroup, false, "com.byted.broadcast.lite");
        this.k = (RecyclerView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.list, "id", "list")), RecyclerView.class, "com.byted.broadcast.lite");
        return inflate;
    }

    public d x() {
        return new d(new FeedRepository(com.bytedance.android.livesdk.feed.n.c.a().b(), (FeedApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(FeedApi.class), FeedApi.class, "com.byted.broadcast.lite"), new com.bytedance.android.live.core.a_.e(), new f(), new com.bytedance.android.live.core.a_.e(), com.bytedance.android.livesdk.feed.n.c.a().c(), null, new com.bytedance.android.livesdk.feed.d(com.bytedance.android.livesdk.feed.tab.b.c.a())), com.bytedance.android.livesdk.feed.tab.b.c.a(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveFeedContext.appContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), new m() { // from class: com.bytedance.android.livesdk.feed.f_.a.1
            @Override // com.bytedance.android.livesdk.feed.m
            public boolean a(com.bytedance.android.livesdk.feed.k_.c cVar) {
                return false;
            }
        }, new com.bytedance.android.livesdk.feed.o.a(), z());
    }
}

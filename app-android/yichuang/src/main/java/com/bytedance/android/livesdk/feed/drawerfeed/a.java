package com.bytedance.android.livesdk.feed.drawerfeed;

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
import com.bytedance.android.live.core.a.f;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.livesdk.feed.adapter.b;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.feed.g;
import com.bytedance.android.livesdk.feed.i;
import com.bytedance.android.livesdk.feed.m;
import com.bytedance.android.livesdk.feed.repository.FeedRepository;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: BaseDrawerFeedFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a extends com.bytedance.android.live.core.f.a implements g, i {
    protected com.bytedance.android.livesdk.feed.q.e a;
    protected com.bytedance.android.livesdk.feed.q.d b;
    protected RecyclerView c;
    protected com.bytedance.android.livesdk.feed.adapter.b d;

    public boolean C() {
        return false;
    }

    public int D() {
        return 2;
    }

    public boolean E() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.feed.g
    public int J_() {
        return 10;
    }

    @Override // com.bytedance.android.livesdk.feed.g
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

    public long c() {
        return 0L;
    }

    public boolean q() {
        return false;
    }

    public abstract com.bytedance.android.livesdk.feed.adapter.a r();

    public abstract int s();

    public abstract RecyclerView.ItemDecoration t();

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.b = v();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.a = w();
        this.d = a(new b.a().a((LifecycleOwner) this).a(this.a).a(this.c).a(new b.InterfaceC0096b() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$a$d6GvNV0_S8sWo9iC2062tHNxf4w
            @Override // com.bytedance.android.livesdk.feed.adapter.b.InterfaceC0096b
            public final void onEnterDetail(FeedItem feedItem) {
                a.this.b(feedItem);
            }
        }).a(r()).a(u()).a(t()).a(C()).a(D()).a(this)).a();
        if (!q()) {
            B();
        }
        this.c.addOnScrollListener(new com.bytedance.android.livesdk.feed.ui.c(D()));
        this.c.addOnScrollListener(new com.bytedance.android.livesdk.feed.l.d("feed_drawer_slide"));
        this.a.v().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$a$cy7xXdF6Ccjknbn9j8s3D3XdCZg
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

    public void B() {
        this.d.b();
        this.a.b(getUserVisibleHint());
    }

    public com.bytedance.android.livesdk.feed.q.e w() {
        return (com.bytedance.android.livesdk.feed.q.e) ZeusTransformUtils.preCheckCast(ViewModelProviders.of(this, this.b.a(this)).get(com.bytedance.android.livesdk.feed.q.e.class), com.bytedance.android.livesdk.feed.q.e.class, "com.byted.broadcast.lite");
    }

    public RecyclerView.LayoutManager u() {
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(D(), 1);
        staggeredGridLayoutManager.setGapStrategy(0);
        return staggeredGridLayoutManager;
    }

    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        com.bytedance.android.livesdk.feed.q.e eVar = this.a;
        if (eVar != null) {
            eVar.b(z);
        }
        if (r() != null) {
            r().c(z);
        }
    }

    public void onStop() {
        super.onStop();
        if (r() != null) {
            r().r();
        }
    }

    public void onResume() {
        super.onResume();
        if (r() != null) {
            r().s();
        }
    }

    public void onPause() {
        super.onPause();
        if (r() != null) {
            r().t();
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, s(), viewGroup, false, "com.byted.broadcast.lite");
        this.c = (RecyclerView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.list, "id", "list")), RecyclerView.class, "com.byted.broadcast.lite");
        return inflate;
    }

    public com.bytedance.android.livesdk.feed.q.d v() {
        return new com.bytedance.android.livesdk.feed.q.d(new FeedRepository(com.bytedance.android.livesdk.feed.n.c.a().b(), (FeedApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(FeedApi.class), FeedApi.class, "com.byted.broadcast.lite"), new com.bytedance.android.live.core.a.e(), new f(), new com.bytedance.android.live.core.a.e(), com.bytedance.android.livesdk.feed.n.c.a().c(), null, new com.bytedance.android.livesdk.feed.d(com.bytedance.android.livesdk.feed.tab.b.c.a())), com.bytedance.android.livesdk.feed.tab.b.c.a(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveFeedContext.appContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), new m() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.a.1
            @Override // com.bytedance.android.livesdk.feed.m
            public boolean a(com.bytedance.android.livesdk.feed.k.c cVar) {
                return false;
            }
        }, new com.bytedance.android.livesdk.feed.o.a(), E());
    }
}

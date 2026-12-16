package com.bytedance.android.livesdk.official.feed.b;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.a.c;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.official.feed.DLiveApi;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.RoomPreloadDataSource;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: ActivityFeedFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends com.bytedance.android.live.core.f.a {
    private RecyclerView a;
    private LoadingStatusView b;
    private c c;
    private final CompositeDisposable d = new CompositeDisposable();

    public static a a() {
        return new a();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_activity_feed_layout, "layout", "ttlive_fragment_activity_feed_layout"), viewGroup, false, "com.byted.broadcast.lite");
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rv_activity_feed, "id", "rv_activity_feed")), RecyclerView.class, "com.byted.broadcast.lite");
        this.a = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2));
        this.a.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.bytedance.android.livesdk.official.feed.b.a.1
            public void getItemOffsets(Rect rect, View view2, RecyclerView recyclerView2, RecyclerView.State state) {
                int b = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1.5f);
                rect.set(b, view2.getVisibility() == 0 ? b : 0, b, b);
            }
        });
        LoadingStatusView loadingStatusView = (LoadingStatusView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.status_view, "id", "status_view")), LoadingStatusView.class, "com.byted.broadcast.lite");
        this.b = loadingStatusView;
        loadingStatusView.setBuilder(LoadingStatusView.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).c(d()).a(c()));
        this.b.c();
        this.b.setVisibility(0);
        b();
    }

    private View c() {
        return ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_activity_feed_loading, "layout", "ttlive_view_activity_feed_loading"), (ViewGroup) null, "com.byted.broadcast.lite");
    }

    private View d() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_loading_error, "layout", "ttlive_view_loading_error"), (ViewGroup) null, "com.byted.broadcast.lite");
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.official.feed.b.-$$Lambda$a$DmCrjoz9DU3YxOt7f3Iln8pMmWY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.a(view);
            }
        });
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        b();
    }

    public void b() {
        this.b.setVisibility(0);
        this.b.c();
        this.d.add(((DLiveApi) ZeusTransformUtils.preCheckCast(h.k().b().a(DLiveApi.class), DLiveApi.class, "com.byted.broadcast.lite")).feed().map(new Function() { // from class: com.bytedance.android.livesdk.official.feed.b.-$$Lambda$a$I2r0a4UtdqugPyDym63qYhk8gTo
            public final Object apply(Object obj) {
                List a;
                a = a.this.a((com.bytedance.android.live.network.response.a) obj);
                return a;
            }
        }).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.official.feed.b.-$$Lambda$a$zc70jv54Vjh_fnTjJ1Vjec8bsJI
            public final void accept(Object obj) {
                a.this.a((List<Room>) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.official.feed.b.-$$Lambda$a$DcKbA2H9JmSDf-e3bxv4umnCs4Q
            public final void accept(Object obj) {
                a.this.a((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List a(com.bytedance.android.live.network.response.a aVar) throws Exception {
        ArrayList arrayList = new ArrayList(aVar.b);
        a(arrayList, (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(aVar.c, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite"));
        RoomPreloadDataSource.getInstance().addRoomList(arrayList);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        f();
        com.bytedance.android.live.core.b.a.b("ActivityFeedFragment", th);
    }

    private void a(List<Room> list, com.bytedance.android.live.base.model.feed.a aVar) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list2) || aVar == null) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(it.next(), Room.class, "com.byted.broadcast.lite");
            room.setRequestId(aVar.f);
            if (aVar.a() != null) {
                room.setLog_pb(aVar.a().toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<Room> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list2)) {
            e();
            return;
        }
        if (this.c == null) {
            c cVar = new c();
            this.c = cVar;
            cVar.a(Room.class, new com.bytedance.android.livesdk.official.feed.b());
        }
        this.c.a(list2);
        this.a.setAdapter(this.c);
        this.a.setVisibility(0);
        this.b.setVisibility(8);
    }

    private void e() {
        this.b.e();
        this.b.setVisibility(0);
        com.bytedance.android.live.core.b.a.e("ActivityFeedFragment", "feed list is empty !");
    }

    private void f() {
        this.b.e();
        this.b.setVisibility(0);
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.d.clear();
        c cVar = this.c;
        if (cVar != null) {
            cVar.b().a(Room.class);
        }
    }
}

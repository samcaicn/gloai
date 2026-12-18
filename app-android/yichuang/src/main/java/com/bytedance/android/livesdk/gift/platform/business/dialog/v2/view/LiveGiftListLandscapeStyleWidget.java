package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.ui.RtlViewPagerShower;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.gift.model.GiftBanner;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftListResInterpolator;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveGiftListLandscapeStyleWidget extends LiveRecyclableWidget {
    private final r a;
    private RecyclerView c;
    private j d;
    private RtlViewPagerShower e;
    private ImageView f;
    private int g;
    private int h;
    private int i;
    private com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b j;
    private long k;
    private boolean m;
    private final List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> b = new ArrayList();
    private int l = -1;
    private final CompositeDisposable n = new CompositeDisposable();

    public LiveGiftListLandscapeStyleWidget(r rVar) {
        this.a = rVar;
    }

    public void a(Object[] objArr) {
        ILiveGiftListResInterpolator iLiveGiftListResInterpolator = (ILiveGiftListResInterpolator) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(ILiveGiftListResInterpolator.class), ILiveGiftListResInterpolator.class, "com.byted.broadcast.lite");
        this.c = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(iLiveGiftListResInterpolator.b()), RecyclerView.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.livesdk.utils.b.a.a(w())) {
            this.c.setOverScrollMode(2);
        }
        this.e = (RtlViewPagerShower) ZeusTransformUtils.preCheckCast(findViewById(iLiveGiftListResInterpolator.c()), RtlViewPagerShower.class, "com.byted.broadcast.lite");
        this.f = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(iLiveGiftListResInterpolator.d()), ImageView.class, "com.byted.broadcast.lite");
        this.f.setImageResource(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_LIST_EMPTY_ICON, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_gift_dialog_empty, "drawable", "ttlive_gift_dialog_empty"))), Integer.class, "com.byted.broadcast.lite")).intValue());
    }

    public void b(Object[] objArr) {
        this.d = new j(this.context, this.a);
        this.c.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.c.setAdapter(this.d);
        boolean z = true;
        this.c.setHasFixedSize(true);
        this.c.setItemViewCacheSize(16);
        if (!this.a.j() && ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_LANDSCAPE_SINGLE_LIST, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            z = false;
        }
        this.m = z;
        if (z) {
            this.c.setLayoutManager(new a(this, this.context, 2, 0, false));
            c();
        } else {
            this.c.setLayoutManager(new SSLinearLayoutManager(this.context, 0, false));
        }
        this.e.setMargin(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_PAGER_BOTTOM_SHOWER_MARGIN, 0), Integer.class, "com.byted.broadcast.lite")).intValue());
        kotlin.n nVar = (kotlin.n) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_PAGER_BOTTOM_SHOWER_ICON, new kotlin.n(Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_gift_pager_shower_normal, "drawable", "ttlive_bg_gift_pager_shower_normal")), Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_gift_pager_shower_selected, "drawable", "ttlive_bg_gift_pager_shower_selected")))), kotlin.n.class, "com.byted.broadcast.lite");
        this.e.a(ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getDrawable(((Integer) ZeusTransformUtils.preCheckCast(nVar.a(), Integer.class, "com.byted.broadcast.lite")).intValue()), ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getDrawable(((Integer) ZeusTransformUtils.preCheckCast(nVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue()));
        this.a.a((LifecycleOwner) this, new Observer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftListLandscapeStyleWidget$ZEqHdjjQLgaF7DbRxrTSpFQEC0w
            public final void onChanged(Object obj) {
                LiveGiftListLandscapeStyleWidget.this.a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e) obj);
            }
        });
        com.bytedance.android.livesdk.gift.util.a.a("GiftListViewModel", this, new Observer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftListLandscapeStyleWidget$x62aCawVa6xF346Iy7ENxLyBbLc
            public final void onChanged(Object obj) {
                LiveGiftListLandscapeStyleWidget.this.a((GiftStateMachineConfig.g) obj);
            }
        });
        com.bytedance.android.livesdk.gift.util.a.a("GiftTabViewModel", this, new Observer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftListLandscapeStyleWidget$x62aCawVa6xF346Iy7ENxLyBbLc
            public final void onChanged(Object obj) {
                LiveGiftListLandscapeStyleWidget.this.a((GiftStateMachineConfig.g) obj);
            }
        });
        com.bytedance.android.livesdk.gift.util.a.a("GifDialogViewModel", this, new Observer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftListLandscapeStyleWidget$x62aCawVa6xF346Iy7ENxLyBbLc
            public final void onChanged(Object obj) {
                LiveGiftListLandscapeStyleWidget.this.a((GiftStateMachineConfig.g) obj);
            }
        });
        com.bytedance.android.livesdk.gift.util.a.a("GiftExtraViewModel", this, new Observer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftListLandscapeStyleWidget$x62aCawVa6xF346Iy7ENxLyBbLc
            public final void onChanged(Object obj) {
                LiveGiftListLandscapeStyleWidget.this.a((GiftStateMachineConfig.g) obj);
            }
        });
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a2 != null) {
            Disposable subscribe = a2.g().c().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftListLandscapeStyleWidget$FLL5bH-atpJiiZsrnAHtUfTOzR4
                public final void accept(Object obj) {
                    LiveGiftListLandscapeStyleWidget.this.a((kotlin.n) obj);
                }
            });
            Disposable subscribe2 = a2.n().c().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftListLandscapeStyleWidget$uiz-JZB0KrI59XxwsZ1yZ6bg9i4
                public final void accept(Object obj) {
                    LiveGiftListLandscapeStyleWidget.this.c((List<Long>) obj);
                }
            });
            this.n.add(subscribe);
            this.n.add(subscribe2);
        }
        this.a.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(2, null));
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(kotlin.n nVar) throws Exception {
        a(((Long) ZeusTransformUtils.preCheckCast(nVar.a(), Long.class, "com.byted.broadcast.lite")).longValue(), (GiftBanner) ZeusTransformUtils.preCheckCast(nVar.b(), GiftBanner.class, "com.byted.broadcast.lite"));
    }

    private void b() {
        this.a.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(4, null));
        this.a.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(3, null));
        com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.p());
        com.bytedance.android.livesdk.gift.util.a.a(GiftStateMachineConfig.b.s.a);
    }

    public void a_() {
        this.a.a((LifecycleOwner) this);
        com.bytedance.android.livesdk.gift.util.a.a((LifecycleOwner) this);
        this.n.clear();
    }

    public int getLayoutId() {
        return ((ILiveGiftListResInterpolator) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(ILiveGiftListResInterpolator.class), ILiveGiftListResInterpolator.class, "com.byted.broadcast.lite")).i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
        Prop prop;
        if (eVar == null) {
            return;
        }
        int a2 = eVar.a();
        if (a2 == 1) {
            GiftPage h = eVar.h();
            int i = h != null ? h.pageType : 1;
            a(eVar.g());
            if (i != this.l) {
                this.k = 0L;
                this.l = i;
                c(1);
            }
            if (this.a.r()) {
                return;
            }
            this.k = 0L;
            return;
        }
        int i2 = 0;
        if (a2 != 2) {
            if (a2 == 3) {
                if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_PROP_PANEL_UPDATE_ON_SEND_FINISH, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    b(eVar.b());
                    return;
                }
                return;
            } else {
                if (a2 == 4) {
                    a(eVar.g());
                    if (eVar.b() != null) {
                        this.a.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(6, eVar.b()));
                        return;
                    }
                    return;
                }
                if (a2 == 6) {
                    a(b.a.IDLE);
                    this.k = 0L;
                    return;
                } else {
                    if (a2 != 8) {
                        return;
                    }
                    b(eVar.b());
                    return;
                }
            }
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b b = eVar.b();
        if (b == null) {
            return;
        }
        if (b.s() == this.k) {
            RecyclerView.ViewHolder c = c(b);
            if (ZeusTransformUtils.instanceOf(c, c.class)) {
                if (ZeusTransformUtils.instanceOf(b.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                    i2 = ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(b.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).e();
                } else if (ZeusTransformUtils.instanceOf(b.y(), Prop.class) && (prop = (Prop) ZeusTransformUtils.preCheckCast(b.y(), Prop.class, "com.byted.broadcast.lite")) != null) {
                    i2 = prop.diamond;
                }
                int i3 = i2 * eVar.i();
                if (i3 > 0) {
                    ((c) ZeusTransformUtils.preCheckCast(c, c.class, "com.byted.broadcast.lite")).a(i3);
                }
            }
        } else {
            a(b);
            this.k = b.s();
        }
        if (eVar.t()) {
            eVar.u();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(GiftStateMachineConfig.g gVar) {
        GiftStateMachineConfig.g gVar2 = (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite");
        if (gVar2 == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.e.b.class) || ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.e.c.class)) {
            a(com.bytedance.android.livesdk.gift.util.f.e());
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.h.a.class)) {
            a(com.bytedance.android.livesdk.gift.util.f.e());
            c(1);
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.g.class)) {
            a(b.a.IDLE);
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.d.class) || ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.f.class)) {
            a(((GiftStateMachineConfig.a) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.class, "com.byted.broadcast.lite")).a());
        }
    }

    private void a(List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> list) {
        final List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (this.c.isComputingLayout()) {
            this.c.post(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftListLandscapeStyleWidget$p98ATBsOht4ZLA3NH6JE-VNXo1M
                @Override // java.lang.Runnable
                public final void run() {
                    LiveGiftListLandscapeStyleWidget.this.d(list2);
                }
            });
        } else {
            b(list2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(List list) {
        b((List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    private boolean a(List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> list, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null && bVar != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite")).s() == bVar.s()) {
                    return true;
                }
            }
        }
        return false;
    }

    private void b(List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> list) {
        List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return;
        }
        this.b.clear();
        this.b.addAll(list2);
        this.d.b();
        if (a(list2, com.bytedance.android.livesdk.gift.util.f.d())) {
            a(com.bytedance.android.livesdk.gift.util.f.d());
        }
        this.d.a(list2, this.m);
        this.c.scrollToPosition(0);
        if (!Lists.isEmpty(list2)) {
            this.g = 0;
            this.e.setVisibility(0);
            int size = ((list2.size() - 1) / 8) + 1;
            this.i = size;
            this.e.a(size, this.g);
            this.f.setVisibility(8);
            this.c.setVisibility(0);
            this.e.setVisibility((this.i <= 1 || !this.m) ? 8 : 0);
            return;
        }
        this.f.setVisibility(0);
        this.c.setVisibility(4);
        this.e.setVisibility(4);
    }

    private void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        a(b.a.IDLE);
        this.j = bVar;
        a(b.a.NORMAL_SELECTED);
    }

    private void a(b.a aVar) {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b a2;
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.j;
        if (bVar == null || (a2 = a(bVar.s())) == null) {
            return;
        }
        a2.a(aVar);
        a2.b(this.j.A());
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.j;
        if (a2 != bVar2) {
            bVar2.b(false);
        }
        int a3 = this.d.a(a2);
        b(a3);
        RecyclerView.LayoutManager layoutManager = this.c.getLayoutManager();
        if (ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
            ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).scrollToPositionWithOffset(a(a3), 0);
        } else {
            this.c.scrollToPosition(a3);
        }
        this.d.notifyItemRangeChanged(a3, 1);
    }

    public com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b a(long j) {
        Iterator<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> it = this.b.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
            if (bVar != null && bVar.s() == j) {
                return bVar;
            }
        }
        return null;
    }

    private int a(int i) {
        return (i / 8) * 8;
    }

    private void b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b a2;
        if (bVar == null || !ZeusTransformUtils.instanceOf(bVar.y(), Prop.class)) {
            return;
        }
        this.j = bVar;
        int b = this.d.b(bVar.s());
        if (b < 0 || (a2 = this.d.a(b)) == null || !ZeusTransformUtils.instanceOf(a2.y(), Prop.class)) {
            return;
        }
        Prop prop = (Prop) ZeusTransformUtils.preCheckCast(bVar.y(), Prop.class, "com.byted.broadcast.lite");
        Prop prop2 = (Prop) ZeusTransformUtils.preCheckCast(a2.y(), Prop.class, "com.byted.broadcast.lite");
        if (prop.count <= prop2.count) {
            prop2.count = prop.count;
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.c.findViewHolderForAdapterPosition(b);
            if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.d.class)) {
                ((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.d) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.d.class, "com.byted.broadcast.lite")).a(prop.count);
            } else if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, glide.class)) {
                ((f) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, glide.class, "com.byted.broadcast.lite")).b(prop.count);
            }
        }
    }

    private RecyclerView.ViewHolder c(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        j jVar;
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b a2;
        if (this.c == null || (jVar = this.d) == null || bVar == null || (a2 = jVar.a(bVar.s())) == null) {
            return null;
        }
        return this.c.findViewHolderForAdapterPosition(this.d.a(a2));
    }

    private void c() {
        com.bytedance.android.livesdk.gift.platform.core.ui.a_.a aVar = new com.bytedance.android.livesdk.gift.platform.core.ui.a_.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftListLandscapeStyleWidget.1
            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a_.a, com.bytedance.android.livesdk.gift.platform.core.ui.a_.c
            public int a(RecyclerView.LayoutManager layoutManager, int i, int i2) {
                LiveGiftListLandscapeStyleWidget.this.h = super.a(layoutManager, i, i2);
                LiveGiftListLandscapeStyleWidget liveGiftListLandscapeStyleWidget = LiveGiftListLandscapeStyleWidget.this;
                liveGiftListLandscapeStyleWidget.b(liveGiftListLandscapeStyleWidget.h);
                return LiveGiftListLandscapeStyleWidget.this.h;
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a_.a, com.bytedance.android.livesdk.gift.platform.core.ui.a_.c
            public View a(RecyclerView.LayoutManager layoutManager) {
                View a2 = super.a(layoutManager);
                if (a2 == null) {
                    return null;
                }
                LiveGiftListLandscapeStyleWidget.this.h = layoutManager.getPosition(a2);
                LiveGiftListLandscapeStyleWidget liveGiftListLandscapeStyleWidget = LiveGiftListLandscapeStyleWidget.this;
                liveGiftListLandscapeStyleWidget.b(liveGiftListLandscapeStyleWidget.h);
                return a2;
            }
        };
        aVar.a(2).b(4);
        aVar.a(this.c);
        final int a2 = an.a(40.0f);
        this.c.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftListLandscapeStyleWidget.2
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 0) {
                    if (com.bytedance.android.livesdk.utils.b.a.a(LiveGiftListLandscapeStyleWidget.this.w())) {
                        LiveGiftListLandscapeStyleWidget.this.c.setHorizontalFadingEdgeEnabled(false);
                    }
                } else {
                    if (com.bytedance.android.livesdk.utils.b.a.a(LiveGiftListLandscapeStyleWidget.this.w())) {
                        LiveGiftListLandscapeStyleWidget.this.c.setFadingEdgeLength(a2);
                        LiveGiftListLandscapeStyleWidget.this.c.setHorizontalFadingEdgeEnabled(true);
                    }
                    LiveGiftListLandscapeStyleWidget liveGiftListLandscapeStyleWidget = LiveGiftListLandscapeStyleWidget.this;
                    liveGiftListLandscapeStyleWidget.b(liveGiftListLandscapeStyleWidget.h);
                    super.onScrollStateChanged(recyclerView, i);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        int i2 = i / 8;
        if (i2 < 0 || i2 >= this.i) {
            return;
        }
        if (i2 != this.g) {
            c(i2 + 1);
        }
        this.g = i2;
        this.e.a(i2);
    }

    private void c(int i) {
        HashMap hashMap = new HashMap(8);
        int i2 = (i - 1) * 8;
        int i3 = (i2 + 8) - 1;
        for (int i4 = i2; i4 <= i3; i4++) {
            if (i4 >= 0 && i4 < this.b.size()) {
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(this.b.get(i4), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f.class) && ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                    hashMap.put(Long.valueOf(((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).d()), Integer.valueOf((i4 - i2) + 1));
                }
            }
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a((Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite"), i, this.l, com.bytedance.android.livesdk.gift.d.a_.a(hashMap));
        if (this.l != 5) {
            return;
        }
        while (i2 <= i3 && i2 >= 0 && i2 < this.b.size()) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(this.b.get(i2), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(bVar2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class) && ZeusTransformUtils.instanceOf(bVar2.y(), Prop.class)) {
                Prop prop = (Prop) ZeusTransformUtils.preCheckCast(bVar2.y(), Prop.class, "com.byted.broadcast.lite");
                if (prop.propType == 4) {
                    com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(prop.count, prop.description);
                    return;
                }
            }
            i2++;
        }
    }

    private void a(long j, GiftBanner giftBanner) {
        Iterator<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> it = this.b.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                if (cVar.d() == j) {
                    cVar.a(giftBanner);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(List<Long> list) {
        c cVar;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (this.d == null || this.c == null || list2 == null || list2.isEmpty()) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            int a2 = this.d.a(this.d.a(((Long) ZeusTransformUtils.preCheckCast(it.next(), Long.class, "com.byted.broadcast.lite")).longValue()));
            if (a2 != -1 && (cVar = (c) ZeusTransformUtils.preCheckCast(this.c.findViewHolderForAdapterPosition(a2), c.class, "com.byted.broadcast.lite")) != null) {
                cVar.p();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private class a extends SSGridLayoutManager {
        final /* synthetic */ LiveGiftListLandscapeStyleWidget a;
        private boolean b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftListLandscapeStyleWidget r3, android.content.Context r4, int r5, int r6, boolean r7) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                r2.a = r3
                r2.<init>(r4, r5, r6, r7)
                r3 = 1
                r2.b = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftListLandscapeStyleWidget.a.<init>(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftListLandscapeStyleWidget, android.content.Context, int, int, boolean):void");
        }

        public boolean canScrollHorizontally() {
            return super.canScrollHorizontally() && this.b;
        }

        public boolean canScrollVertically() {
            return super.canScrollVertically() && this.b;
        }
    }
}

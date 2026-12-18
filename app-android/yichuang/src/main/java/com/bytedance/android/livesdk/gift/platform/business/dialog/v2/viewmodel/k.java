package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import android.util.LongSparseArray;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.gift.e;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor;
import com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService;
import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.a;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g;
import com.bytedance.android.livesdk.gift.platform.core.api.GiftRetrofitApi;
import com.bytedance.android.livesdk.gift.platform.core.api.PropApi;
import com.bytedance.android.livesdk.gift.platform.core.api.TaskGiftApi;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.manager.f;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.user.h;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: GiftListViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class k extends a {
    private int d;
    private j e;
    private boolean h;
    private int i;
    private a.InterfaceC0117a j;
    private com.bytedance.ies.sdk.widgets.a k;
    private User l;
    private WeakReference<Context> m;
    private e o;
    private final Map<GiftPage, LongSparseArray<Integer>> f = new HashMap();
    private final Map<GiftPage, List<b>> g = new HashMap();
    private boolean n = true;
    private LongSparseArray<String> p = new LongSparseArray<>();
    private LongSparseArray<String> q = new LongSparseArray<>();
    private glide.a r = new glide.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.k.1
        @Override // com.bytedance.android.livesdk.gift.platform.core.manager.f.a
        public void a(List<Prop> list) {
            k.a(k.this, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.manager.f.a
        public void a() {
            if (k.this.b != null) {
                k.this.b.e(true);
            }
            k.this.b();
        }
    };

    static /* synthetic */ void a(k kVar, List list) {
        kVar.a((List<Prop>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ void a(k kVar, List list, boolean z, boolean z2) {
        kVar.a((List<GiftPage>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), z, z2);
    }

    public k() {
        glide.a().a(this.r);
        k();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a
    public boolean b(d dVar) {
        if (dVar == null) {
            return false;
        }
        int a = dVar.a();
        if (a == 2) {
            c();
        } else if (a == 3) {
            e();
        } else if (a == 4) {
            d();
        } else if (a == 6) {
            j();
        } else {
            if (a == 7) {
                return a(false, 0);
            }
            if (a == 12) {
                h();
            } else {
                if (a == 17) {
                    return a(true, ((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue());
                }
                if (a != 21) {
                    return false;
                }
                b();
            }
        }
        return true;
    }

    private void c() {
        List<GiftPage> giftPageList;
        if (GiftManager.inst().isGiftListLoaded()) {
            if (!this.a.p()) {
                giftPageList = GiftManager.inst().getGiftPageList();
            } else {
                giftPageList = GiftManager.inst().getGiftPageList(Long.valueOf(this.a.f().getLiveRoomId()));
            }
            a(giftPageList, false, true);
            this.b.c(true);
            b();
        }
    }

    private void d() {
        this.n = true;
        com.bytedance.ies.sdk.widgets.a aVar = this.k;
        Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        glide.a().b(room != null ? room.getId() : 0L);
    }

    private void a(List<Prop> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.b.e(true);
        if (list2 == null) {
            list2 = new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Prop prop = (Prop) ZeusTransformUtils.preCheckCast(it.next(), Prop.class, "com.byted.broadcast.lite");
            if (prop.count > 0) {
                g gVar = new g(prop);
                if (this.n) {
                    a(gVar);
                }
                arrayList.add(gVar);
            }
        }
        this.b.b(arrayList);
        if (this.n) {
            a(new d(13, null));
            b();
        }
    }

    private void e() {
        com.bytedance.ies.sdk.widgets.a aVar = this.k;
        boolean z = false;
        if (aVar != null && ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            z = true;
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.k;
        Room room = aVar2 != null ? (Room) ZeusTransformUtils.preCheckCast(aVar2.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        if (room == null) {
            return;
        }
        if (this.o == null) {
            this.o = new e() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.k.2
                public void a(List<GiftPage> list) {
                    k.a(k.this, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), true, false);
                    if (k.this.b != null) {
                        k.this.b.d(true);
                    }
                    k.this.b();
                }

                public void a() {
                    if (k.this.b != null) {
                        k.this.b.d(true);
                    }
                    k.this.b();
                }
            };
        }
        if (this.a.p()) {
            this.l = this.a.f();
            GiftManager.inst().syncGiftList(this.o, room.getId(), this.l.getLiveRoomId(), 4, 3, z, room.getOwner() != null ? room.getOwner().getId() : "", this.l.getId());
        } else {
            GiftManager.inst().syncGiftList(this.o, room.getId(), 3, z, room.getOwner() != null ? room.getOwner().getId() : "");
        }
    }

    private void a(List<GiftPage> list, boolean z, boolean z2) {
        List<GiftPage> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (this.b == null) {
            return;
        }
        this.b.c(GiftManager.inst().getGroupCountInfo());
        if ((this.a.u() || !Lists.isEmpty(list2)) && this.k != null) {
            this.b.c(GiftManager.inst().getGroupCountInfo());
            boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.k.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            this.g.clear();
            IGiftInternalService b = com.bytedance.android.livesdk.gift.util.a.b();
            Iterator<GiftPage> it = list2.iterator();
            while (it.hasNext()) {
                GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
                if (giftPage != null && !Lists.isEmpty(giftPage.gifts)) {
                    if (this.a.b() || this.a.u()) {
                        GiftManager.filterNotSupportGift(giftPage.gifts, booleanValue);
                    } else {
                        GiftManager.filterInteractNotSupportGift(giftPage.gifts, booleanValue);
                    }
                    GiftManager.filterNotDisplayedOnPanel(giftPage.gifts);
                    if (b != null) {
                        Iterator<IGiftPlugin> it2 = b.e().values().iterator();
                        while (it2.hasNext()) {
                            ((IGiftPlugin) ZeusTransformUtils.preCheckCast(it2.next(), IGiftPlugin.class, "com.byted.broadcast.lite")).a(giftPage);
                        }
                    }
                    if (giftPage.pageType != 5) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<c> it3 = giftPage.gifts.iterator();
                        while (it3.hasNext()) {
                            c cVar = (c) ZeusTransformUtils.preCheckCast(it3.next(), c.class, "com.byted.broadcast.lite");
                            arrayList.add(a(cVar));
                            if (!z2) {
                                com.bytedance.android.livesdk.gift.util.a.a(cVar.d(), cVar.P);
                                arrayList2.add(Long.valueOf(cVar.d()));
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            com.bytedance.android.livesdk.gift.util.a.a(arrayList2);
                        }
                        this.g.put(giftPage, arrayList);
                        f();
                    }
                }
            }
            this.b.a(list2);
            this.b.a(this.g);
            int f = this.b.f();
            GiftPage h = this.b.h();
            if (h == null || !h.display) {
                f = 1;
            }
            a(new d(13, null));
            a(new d(5, Integer.valueOf(f)));
        }
    }

    private void a(b bVar) {
        if (this.b.b() == null || !this.b.b().w() || bVar == null || this.b.b().s() != bVar.s()) {
            return;
        }
        bVar.a(b.a.NORMAL_SELECTED);
        this.b.a(bVar);
    }

    private b a(c cVar) {
        if (com.bytedance.android.livesdk.gift.util.a.b() != null) {
            Iterator<IGiftPlugin> it = com.bytedance.android.livesdk.gift.util.a.b().e().values().iterator();
            while (it.hasNext()) {
                b<?> a = ((IGiftPlugin) ZeusTransformUtils.preCheckCast(it.next(), IGiftPlugin.class, "com.byted.broadcast.lite")).a(cVar);
                if (a != null) {
                    a(a);
                    return a;
                }
            }
        }
        b<c> b = ((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).b(cVar);
        a(b);
        return b;
    }

    private void f() {
        Set<GiftPage> keySet = this.g.keySet();
        this.f.clear();
        Iterator<GiftPage> it = keySet.iterator();
        while (it.hasNext()) {
            GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
            List list = (List) ZeusTransformUtils.preCheckCast(this.g.get(giftPage), List.class, "com.byted.broadcast.lite");
            if (!Lists.isEmpty(list)) {
                LongSparseArray<Integer> longSparseArray = new LongSparseArray<>();
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    b bVar = (b) ZeusTransformUtils.preCheckCast(list.get(i), b.class, "com.byted.broadcast.lite");
                    if (ZeusTransformUtils.instanceOf(bVar.y(), c.class)) {
                        longSparseArray.append(bVar.s(), Integer.valueOf(i + 1));
                    }
                }
                this.f.put(giftPage, longSparseArray);
            }
        }
    }

    private boolean g() {
        return this.a.b();
    }

    private boolean a(boolean z, int i) {
        if (!this.h && this.a.a() && !((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(h.d)) {
            if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
                return false;
            }
            if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
                a(new d(11, 1001));
                return false;
            }
            if (((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).isNeedProtectUnderage()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_protect_underage, "string", "ttlive_live_protect_underage"));
                return false;
            }
            b b = this.b.b();
            GiftPage h = this.b.h();
            if (b != null && h != null) {
                int i2 = this.b.i();
                if (!z) {
                    i = i2;
                }
                this.l = this.a.f();
                if (ZeusTransformUtils.instanceOf(b, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class) && ZeusTransformUtils.instanceOf(b.y(), c.class)) {
                    return a((c) ZeusTransformUtils.preCheckCast(b.y(), c.class, "com.byted.broadcast.lite"), h.pageType, i, ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(b, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).h());
                }
                if (ZeusTransformUtils.instanceOf(b, g.class) && ZeusTransformUtils.instanceOf(b.y(), Prop.class)) {
                    g gVar = (g) ZeusTransformUtils.preCheckCast(b, g.class, "com.byted.broadcast.lite");
                    this.i = i;
                    return a((Prop) ZeusTransformUtils.preCheckCast(b.y(), Prop.class, "com.byted.broadcast.lite"), i, gVar.h());
                }
            }
        }
        return false;
    }

    private boolean a(c cVar, int i, int i2, boolean z) {
        boolean a;
        if (!g() && cVar.x()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_fans_gift_send_to_guest, "string", "ttlive_live_fans_gift_send_to_guest"));
            return false;
        }
        int e = cVar.e();
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null && !iWalletService.walletCenter().b(e) && !com.bytedance.android.livesdk.utils.k.a()) {
            a(new d(8, i != 1 ? i != 2 ? i != 3 ? i != 4 ? "other_gift" : "noble_gift" : "honor_level_gift" : "fans_club_gift" : "gift"));
            return false;
        }
        if (((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).a(cVar)) {
            a = b(cVar);
        } else {
            a = a(cVar, i2);
        }
        if (z) {
            a(new d(1, null));
        }
        return a;
    }

    private boolean a(final Prop prop, final int i, final boolean z) {
        int i2;
        int i3;
        if (this.h) {
            return false;
        }
        if (!g()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_prop_send_to_guest, "string", "ttlive_live_prop_send_to_guest"));
            return false;
        }
        if (i == 1) {
            i2 = this.b.b(prop.id) - this.b.c(prop.id);
            if (i2 <= 0) {
                return false;
            }
            this.b.a(prop.id, this.b.b(prop.id));
            i3 = this.b.n() ? 3 : 4;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.i = i2;
        this.h = true;
        final long uptimeMillis = SystemClock.uptimeMillis();
        com.bytedance.ies.sdk.widgets.a aVar = this.k;
        Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        final long id = room != null ? room.getId() : 0L;
        int n = this.a.n();
        CompositeDisposable compositeDisposable = this.c;
        PropApi propApi = (PropApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(PropApi.class), PropApi.class, "com.byted.broadcast.lite");
        long j = prop.id;
        User user = this.l;
        compositeDisposable.add(propApi.sendProp(j, id, i2, user != null ? user.getId() : "", i3, n, prop.isAwemeFreeGift).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$k$AQXslMhIkGhQiTBQe8kiybXE0u0
            public final void accept(Object obj) {
                k.this.a(prop, id, uptimeMillis, i, z, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$k$fKDCsy1yftBBlKxmX74JFJdFVA4
            public final void accept(Object obj) {
                k.this.a(prop, id, (Throwable) obj);
            }
        }));
        if (!z) {
            return true;
        }
        a(new d(1, null));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Prop prop, long j, long j2, int i, boolean z, d dVar) throws Exception {
        j jVar = (j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite");
        jVar.a = dVar.logId;
        long j3 = ((Extra) dVar.extra).now;
        long currentTimeMillis = System.currentTimeMillis();
        Iterator<Prop> it = jVar.o.iterator();
        while (it.hasNext()) {
            ((Prop) ZeusTransformUtils.preCheckCast(it.next(), Prop.class, "com.byted.broadcast.lite")).setNowTimeDiff((j3 - currentTimeMillis) / 1000);
        }
        this.h = false;
        this.a.a(jVar.g);
        b(jVar);
        com.bytedance.android.livesdk.gift.platform.core.h.c(prop.id, j, dVar.logId, SystemClock.uptimeMillis() - j2);
        a();
        if (i == 1) {
            a(prop, 1, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Prop prop, long j, Throwable th) throws Exception {
        if (ZeusTransformUtils.instanceOf(th, Exception.class)) {
            b((Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.livesdk.gift.platform.core.h.c(prop.id, j, th);
        this.h = false;
    }

    private boolean a(c cVar, final int i) {
        int i2;
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        int i3 = 0;
        if (iWalletService != null && !com.bytedance.android.livesdk.utils.k.a() && !iWalletService.walletCenter().b(cVar.e())) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_failed_insufficient_balance, "string", "ttlive_send_failed_insufficient_balance"));
            return false;
        }
        if (cVar == null) {
            return false;
        }
        final long d = cVar.d();
        final long uptimeMillis = SystemClock.uptimeMillis();
        com.bytedance.ies.sdk.widgets.a aVar = this.k;
        Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        final long id = room != null ? room.getId() : 0L;
        if (i == 1) {
            i2 = this.b.b(d) - this.b.c(d);
            if (i2 <= 0) {
                return false;
            }
            this.b.a(d, this.b.b(d));
            i3 = this.b.n() ? 3 : 4;
        } else {
            i2 = i;
        }
        this.h = true;
        Log.d("test_combo_count", "count: " + i2 + " type: " + i3);
        int n = this.a.n();
        long liveRoomId = this.a.p() ? this.l.getLiveRoomId() : id;
        CompositeDisposable compositeDisposable = this.c;
        GiftRetrofitApi giftRetrofitApi = (GiftRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GiftRetrofitApi.class), GiftRetrofitApi.class, "com.byted.broadcast.lite");
        User user = this.l;
        compositeDisposable.add(giftRetrofitApi.send(d, id, user != null ? user.getId() : IHostAction.IBeautyValueChangeService.GENDER_MALE, i2, i3, n, liveRoomId).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$k$sWY6W06AdhTofFJjjM7fjFTp_KQ
            public final void accept(Object obj) {
                k.this.a(d, id, uptimeMillis, i, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$k$6iJL0mNoIc4xDMhu7Fk9H1sub4s
            public final void accept(Object obj) {
                k.this.a(d, id, (Throwable) obj);
            }
        }, new Action() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$k$2tvOhThqj644uhaTINOIiEw4BAc
            public final void run() {
                k.this.n();
            }
        }));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, long j2, long j3, int i, d dVar) throws Exception {
        ((j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite")).a = dVar.logId;
        this.a.a(((j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite")).g);
        b((j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.gift.platform.core.h.a(j, j2, dVar.logId, SystemClock.uptimeMillis() - j3);
        this.h = false;
        a();
        if (i == 1) {
            a(GiftManager.inst().findGiftById(j), 1);
        }
        a((j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, long j2, Throwable th) throws Exception {
        b((Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.gift.platform.core.h.a(j, j2, th);
        this.h = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() throws Exception {
        this.h = false;
    }

    private void a(j jVar) {
        List<com.bytedance.android.livesdk.gift.model.g> list = jVar.r;
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<com.bytedance.android.livesdk.gift.model.g> it = list.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.model.g gVar = (com.bytedance.android.livesdk.gift.model.g) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.model.g.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.gift.util.a.a(gVar.c, gVar.j);
            arrayList.add(Long.valueOf(gVar.c));
        }
        com.bytedance.android.livesdk.gift.util.a.a(arrayList);
    }

    private boolean b(final c cVar) {
        if (cVar.o() > this.b.j()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_xg_coin_not_enough, "string", "ttlive_xg_coin_not_enough"));
            return false;
        }
        this.h = true;
        com.bytedance.ies.sdk.widgets.a aVar = this.k;
        Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        final long id = room != null ? room.getId() : 0L;
        final long uptimeMillis = SystemClock.uptimeMillis();
        this.c.add(((TaskGiftApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(TaskGiftApi.class), TaskGiftApi.class, "com.byted.broadcast.lite")).sendTaskGift(cVar.d(), 1L, id).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$k$fOGj4INx-sZnBPM12DwQypd01dY
            public final void accept(Object obj) {
                k.this.a(cVar, id, uptimeMillis, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$k$rvm0WibaaSIULZCogtqAKVUNEBs
            public final void accept(Object obj) {
                k.this.a(cVar, id, (Throwable) obj);
            }
        }, new Action() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$k$w8q5UdJigiwkPCsZaOZVSRKkOJ4
            public final void run() {
                k.this.m();
            }
        }));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(c cVar, long j, long j2, d dVar) throws Exception {
        this.h = false;
        a((com.bytedance.android.livesdk.gift.platform.core.model.h) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.gift.platform.core.model.h.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.gift.platform.core.h.b(cVar.d(), j, dVar.logId, SystemClock.uptimeMillis() - j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(c cVar, long j, Throwable th) throws Exception {
        this.h = false;
        a((Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.gift.platform.core.h.b(cVar.d(), j, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() throws Exception {
        this.h = false;
    }

    private void a(com.bytedance.android.livesdk.gift.platform.core.model.h hVar) {
        if (hVar == null) {
            return;
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.k;
        if (aVar != null) {
            User user = (User) ZeusTransformUtils.preCheckCast(aVar.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite");
            com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.k.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.k.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
            if (dVar != null) {
                dVar.a(com.bytedance.android.livesdk.gift.platform.core.utils.d.a(room != null ? room.getId() : 0L, hVar, user), true);
            }
        }
        a(new d(14, null));
    }

    private void a(Exception exc) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            o.a(context, exc, ZeusTransformUtils.mapRes(R.string.ttlive_send_gift_fail, "string", "ttlive_send_gift_fail"));
        }
    }

    private void b(j jVar) {
        boolean z;
        if (jVar == null || jVar.a() == 2) {
            return;
        }
        c findGiftById = GiftManager.inst().findGiftById(jVar.d());
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            if (findGiftById.getType() == 10) {
                iWalletService.walletCenter().a(jVar.n());
            } else {
                iWalletService.walletCenter().a(jVar.c());
            }
        }
        if (jVar.m > 0) {
            jVar.u = glide.a().a(jVar.m);
            if (jVar.u != null) {
                jVar.a(jVar.u.gift.d());
                if (!Lists.isEmpty(jVar.o)) {
                    Iterator<Prop> it = jVar.o.iterator();
                    while (it.hasNext()) {
                        if (((Prop) ZeusTransformUtils.preCheckCast(it.next(), Prop.class, "com.byted.broadcast.lite")).id == jVar.m) {
                            z = false;
                            break;
                        }
                    }
                }
                z = true;
                if (z) {
                    Prop newInstance = Prop.newInstance(jVar.u);
                    newInstance.count -= this.i;
                    if (newInstance.count < 0) {
                        newInstance.count = 0;
                    }
                    if (jVar.o == null) {
                        jVar.o = new ArrayList();
                    }
                    jVar.o.add(newInstance);
                }
            }
        }
        a.InterfaceC0117a interfaceC0117a = this.j;
        if (interfaceC0117a == null || interfaceC0117a.a(jVar, this.d, true, -63L)) {
            com.bytedance.ies.sdk.widgets.a aVar = this.k;
            Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
            long id = room != null ? room.getId() : 0L;
            if (jVar.o != null && !jVar.o.isEmpty()) {
                this.n = false;
                glide.a().a(jVar.o);
                this.b.e();
            }
            ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(true);
            if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_NEED_PROMOTION_AD, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                com.bytedance.android.livesdk.ah.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), room, findGiftById);
            }
            com.bytedance.ies.sdk.widgets.a aVar2 = this.k;
            com.ss.ugc.live.b.a.c_.d dVar = aVar2 != null ? (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(aVar2.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite") : null;
            com.bytedance.ies.sdk.widgets.a aVar3 = this.k;
            User user = aVar3 != null ? (User) ZeusTransformUtils.preCheckCast(aVar3.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite") : null;
            List<bb> b = com.bytedance.android.livesdk.gift.platform.core.utils.d.b(id, jVar, this.l, user);
            if (dVar != null) {
                if (Lists.isEmpty(b)) {
                    dVar.a(com.bytedance.android.livesdk.gift.platform.core.utils.d.a(id, jVar, this.l, user));
                } else {
                    Iterator<bb> it2 = b.iterator();
                    while (it2.hasNext()) {
                        dVar.a((bb) ZeusTransformUtils.preCheckCast(it2.next(), bb.class, "com.byted.broadcast.lite"));
                    }
                }
            }
            c(jVar);
            this.b.a(jVar);
            this.e = jVar;
            a();
            if (com.bytedance.android.livesdk.gift.util.a.b() != null) {
                Iterator<IGiftDialogInterceptor> it3 = com.bytedance.android.livesdk.gift.util.a.b().g().iterator();
                while (it3.hasNext() && !((IGiftDialogInterceptor) ZeusTransformUtils.preCheckCast(it3.next(), IGiftDialogInterceptor.class, "com.byted.broadcast.lite")).a(jVar)) {
                }
            }
        }
    }

    private void c(j jVar) {
        boolean z = (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_GIFT_PANEL_FUNCTION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() & 2) == 2;
        if (jVar == null || !z) {
            return;
        }
        if (jVar.m > 0) {
            this.q.append(jVar.m, String.valueOf(jVar.k()));
            com.bytedance.android.livesdk.ao.b.dk.setValue(this.q);
        } else {
            this.p.append(jVar.d(), String.valueOf(jVar.k()));
            com.bytedance.android.livesdk.ao.b.dj.setValue(this.p);
        }
    }

    private void b(Exception exc) {
        a.InterfaceC0117a interfaceC0117a = this.j;
        if (interfaceC0117a != null) {
            interfaceC0117a.a(exc, new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$k$KyHteUjkVgoDrTH7YTFpVcg6gdA
                @Override // java.lang.Runnable
                public final void run() {
                    k.this.l();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        a(new d(1, null));
    }

    private void h() {
        this.b.c(0);
        i();
    }

    private void i() {
        if (this.e != null && this.a != null) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(this.e, this.l, this.a.i(), this.a.h(), this.b.f(), this.d, this.a.j(), this.k);
        }
        this.e = null;
    }

    private void j() {
        b b = this.b.b();
        if (b == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(b.y(), c.class)) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(b.y(), c.class, "com.byted.broadcast.lite");
            LongSparseArray longSparseArray = null;
            Iterator<GiftPage> it = this.f.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
                if (giftPage.pageType == this.b.f()) {
                    longSparseArray = (LongSparseArray) ZeusTransformUtils.preCheckCast(this.f.get(giftPage), LongSparseArray.class, "com.byted.broadcast.lite");
                    break;
                }
            }
            i();
            if (longSparseArray != null && longSparseArray.get(cVar.d()) != null) {
                this.d = ((Integer) ZeusTransformUtils.preCheckCast(longSparseArray.get(cVar.d()), Integer.class, "com.byted.broadcast.lite")).intValue();
            } else {
                this.d = -1;
            }
        }
        b(b);
        if (ZeusTransformUtils.instanceOf(b, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class)) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a aVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(b, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite");
            if (com.bytedance.android.livesdk.gift.util.a.a() != null && ZeusTransformUtils.instanceOf(aVar.y(), c.class)) {
                com.bytedance.android.livesdk.gift.util.a.a().k().a((c) ZeusTransformUtils.preCheckCast(aVar.y(), c.class, "com.byted.broadcast.lite"));
            }
            if (aVar.w() && aVar.i()) {
                new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1).b(aVar.j()).a(2, ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$k$GiARzN3Dl8x_tddrCAtSYKuKBbU
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        k.a(dialogInterface, i);
                    }
                }).b();
                Set<Long> set = (Set) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.J.getValue(), Set.class, "com.byted.broadcast.lite");
                set.add(Long.valueOf(b.s()));
                com.bytedance.android.livesdk.ao.b.J.setValue(set);
                return;
            }
            if (b.w() && aVar.k()) {
                a(aVar.l());
                Set<String> set2 = (Set) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.K.getValue(), Set.class, "com.byted.broadcast.lite");
                set2.add(String.valueOf(b.s()));
                com.bytedance.android.livesdk.ao.b.K.setValue(set2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    private void a(String str) {
        ((com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite")).handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Uri.parse(new UrlBuilder(str).build()));
    }

    private void b(b bVar) {
        boolean z = (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_GIFT_PANEL_FUNCTION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() & 2) == 2;
        if (bVar == null || !z) {
        }
    }

    private void k() {
        if ((((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_GIFT_PANEL_FUNCTION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() & 2) == 2) {
            LongSparseArray<String> longSparseArray = (LongSparseArray) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.dj.getValue(), LongSparseArray.class, "com.byted.broadcast.lite");
            if (longSparseArray != null) {
                this.p = longSparseArray;
            }
            LongSparseArray<String> longSparseArray2 = (LongSparseArray) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.dk.getValue(), LongSparseArray.class, "com.byted.broadcast.lite");
            if (longSparseArray2 != null) {
                this.q = longSparseArray2;
            }
        }
    }

    public void a(a.InterfaceC0117a interfaceC0117a) {
        this.j = (a.InterfaceC0117a) ZeusTransformUtils.wrapperContextForParams(interfaceC0117a, a.InterfaceC0117a.class, "com.byted.broadcast.lite");
    }

    public void b() {
        String a;
        if (this.b == null || !this.b.r()) {
            return;
        }
        c o = this.b.o();
        if (o == null) {
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_GIFT_SELECT_AND_DOODLE_SETTING.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
            if ((intValue == 1 || intValue == 3) && this.a.k() && this.a.r()) {
                c cVar = new c();
                cVar.a(this.a.o());
                this.b.a(cVar);
                if (a(cVar.d())) {
                    return;
                }
                c d = this.b.d();
                if (d == null) {
                    this.b.u();
                    return;
                } else {
                    this.b.a(d);
                    b(d.d());
                    return;
                }
            }
            return;
        }
        if (a(o.d()) || (a = o.a()) == null) {
            return;
        }
        au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_no_support_gift, "string", "ttlive_no_support_gift"), new Object[]{a}));
    }

    private boolean a(long j) {
        Iterator<g> it = this.b.p().iterator();
        while (it.hasNext()) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(bVar.y(), Prop.class)) {
                Prop prop = (Prop) ZeusTransformUtils.preCheckCast(bVar.y(), Prop.class, "com.byted.broadcast.lite");
                if (prop.gift != null && prop.gift.d() > 0 && prop.gift.d() == j && prop.count > 0) {
                    bVar.b(true);
                    this.b.b(bVar);
                    a(new d(5, 5));
                    return true;
                }
            }
        }
        return b(j);
    }

    private boolean b(long j) {
        Map<GiftPage, List<b>> q = this.b.q();
        Iterator<GiftPage> it = q.keySet().iterator();
        while (it.hasNext()) {
            GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
            List list = (List) ZeusTransformUtils.preCheckCast(q.get(giftPage), List.class, "com.byted.broadcast.lite");
            if (list != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    b bVar = (b) ZeusTransformUtils.preCheckCast(it2.next(), b.class, "com.byted.broadcast.lite");
                    if (ZeusTransformUtils.instanceOf(bVar.y(), c.class) && ((c) ZeusTransformUtils.preCheckCast(bVar.y(), c.class, "com.byted.broadcast.lite")).d() == j) {
                        bVar.b(true);
                        this.b.b(bVar);
                        a(new d(5, Integer.valueOf(giftPage.pageType)));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a
    public void onCleared() {
        glide.a().b(this.r);
        this.k = null;
        this.m = null;
        this.o = null;
        super.onCleared();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a
    public void a(r rVar) {
        super.a(rVar);
        this.k = rVar.e();
        this.l = rVar.f();
        this.m = new WeakReference<>((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(rVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
    }

    public Context getContext() {
        WeakReference<Context> weakReference = this.m;
        if (weakReference != null) {
            return (Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, "com.byted.broadcast.lite");
        }
        return null;
    }
}

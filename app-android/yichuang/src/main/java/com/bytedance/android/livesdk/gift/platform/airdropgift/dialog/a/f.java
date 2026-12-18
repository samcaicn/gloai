package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.SystemClock;
import android.util.LongSparseArray;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.airdropgift.core.AirdropGiftManager;
import com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor;
import com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService;
import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.a;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.core.api.GiftRetrofitApi;
import com.bytedance.android.livesdk.gift.platform.core.api.PropApi;
import com.bytedance.android.livesdk.gift.platform.core.manager.f;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.utils.k;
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
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AirdropGiftListViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f extends a {
    private int d;
    private j e;
    private boolean h;
    private int i;
    private a.InterfaceC0117a j;
    private com.bytedance.ies.sdk.widgets.a k;
    private User l;
    private WeakReference<Context> m;
    private com.bytedance.android.live.gift.e o;
    private final Map<GiftPage, LongSparseArray<Integer>> f = new HashMap();
    private final Map<GiftPage, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b>> g = new HashMap();
    private boolean n = true;
    private LongSparseArray<String> p = new LongSparseArray<>();
    private LongSparseArray<String> q = new LongSparseArray<>();
    private glide.a r = new glide.a() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.f.1
        @Override // com.bytedance.android.livesdk.gift.platform.core.manager.f.a
        public void a(List<Prop> list) {
            glide.a(glide.this, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.manager.f.a
        public void a() {
            if (glide.this.b != null) {
                glide.this.b.e(true);
            }
            glide.this.b();
        }
    };

    static /* synthetic */ void a(f fVar, List list) {
        fVar.a((List<Prop>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ void a(f fVar, List list, boolean z) {
        fVar.a((List<GiftPage>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), z);
    }

    public f() {
        com.bytedance.android.livesdk.gift.platform.core.manager.f.a().a(this.r);
        l();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.a
    public boolean b(b bVar) {
        if (bVar == null) {
            return false;
        }
        int a = bVar.a();
        if (a == 2) {
            c();
        } else if (a == 3) {
            e();
        } else if (a == 4) {
            d();
        } else if (a == 6) {
            k();
        } else {
            if (a == 7) {
                return h();
            }
            if (a == 12) {
                i();
            } else {
                if (a == 17) {
                    return a(true, ((Integer) ZeusTransformUtils.preCheckCast(bVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue());
                }
                if (a == 21) {
                    b();
                } else {
                    if (a != 24) {
                        return false;
                    }
                    com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar = (com.bytedance.android.livesdk.gift.platform.airdropgift.a) ZeusTransformUtils.preCheckCast(this.k.b("data_airdrop_gift_config", (Object) null), com.bytedance.android.livesdk.gift.platform.airdropgift.a.class, "com.byted.broadcast.lite");
                    if (aVar != null) {
                        a(aVar.a);
                    }
                }
            }
        }
        return true;
    }

    private void c() {
        List<GiftPage> giftPageList;
        if (AirdropGiftManager.inst().isGiftListLoaded()) {
            if (!this.a.n()) {
                giftPageList = AirdropGiftManager.inst().getGiftPageList();
            } else {
                giftPageList = AirdropGiftManager.inst().getGiftPageList(Long.valueOf(this.a.f().getLiveRoomId()));
            }
            a(giftPageList, false);
            this.b.c(true);
            b();
        }
    }

    private void a(long j) {
        List<GiftPage> airdropGiftPageList = AirdropGiftManager.inst().getAirdropGiftPageList(j);
        if (airdropGiftPageList == null || airdropGiftPageList.isEmpty()) {
            return;
        }
        a(airdropGiftPageList, false);
    }

    private void d() {
        this.n = true;
        com.bytedance.ies.sdk.widgets.a aVar = this.k;
        Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        com.bytedance.android.livesdk.gift.platform.core.manager.f.a().b(room != null ? room.getId() : 0L);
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
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g gVar = new com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g(prop);
                if (this.n) {
                    a(gVar);
                }
                arrayList.add(gVar);
            }
        }
        this.b.b(arrayList);
        if (this.n) {
            a(new b(13, null));
        }
        b();
    }

    private void e() {
        com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar;
        com.bytedance.ies.sdk.widgets.a aVar2 = this.k;
        boolean z = aVar2 != null && ((Boolean) ZeusTransformUtils.preCheckCast(aVar2.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        com.bytedance.ies.sdk.widgets.a aVar3 = this.k;
        Room room = aVar3 != null ? (Room) ZeusTransformUtils.preCheckCast(aVar3.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        if (room == null) {
            return;
        }
        if (this.o == null) {
            this.o = new com.bytedance.android.live.gift.e() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.f.2
                public void a(List<GiftPage> list) {
                    glide.a(glide.this, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), true);
                    if (glide.this.b != null) {
                        glide.this.b.d(true);
                    }
                    glide.this.b();
                }

                public void a() {
                    if (glide.this.b != null) {
                        glide.this.b.d(true);
                    }
                    glide.this.b();
                }
            };
        }
        com.bytedance.ies.sdk.widgets.a aVar4 = this.k;
        if (aVar4 == null || (aVar = (com.bytedance.android.livesdk.gift.platform.airdropgift.a) ZeusTransformUtils.preCheckCast(aVar4.b("data_airdrop_gift_config", (Object) null), com.bytedance.android.livesdk.gift.platform.airdropgift.a.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        AirdropGiftManager.inst().syncGiftList(this.o, room.getId(), room.getId(), 3, z, room.getOwner() != null ? room.getOwner().getId() : "", room.getOwner() != null ? room.getOwner().getId() : "", aVar);
    }

    private String a(com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar) {
        JSONObject jSONObject = new JSONObject();
        if (aVar == null) {
            return jSONObject.toString();
        }
        try {
            jSONObject.put("round_id", aVar.b);
            jSONObject.put("game_id", aVar.a);
            jSONObject.put("play_kind", aVar.c);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    private void a(List<GiftPage> list, boolean z) {
        List<GiftPage> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (this.b == null) {
            return;
        }
        this.b.c(AirdropGiftManager.inst().getGroupCountInfo());
        if ((this.a.r() || !Lists.isEmpty(list2)) && this.k != null) {
            this.b.c(AirdropGiftManager.inst().getGroupCountInfo());
            boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.k.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            this.g.clear();
            IGiftInternalService b = com.bytedance.android.livesdk.gift.util.a.b();
            Iterator<GiftPage> it = list2.iterator();
            boolean z2 = true;
            while (it.hasNext()) {
                GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
                if (giftPage != null && !Lists.isEmpty(giftPage.gifts)) {
                    if (z && this.b.d() == giftPage.pageType && giftPage.display) {
                        z2 = false;
                    }
                    if (this.a.b() || this.a.r()) {
                        AirdropGiftManager.filterNotSupportGift(giftPage.gifts, booleanValue);
                    } else {
                        AirdropGiftManager.filterInteractNotSupportGift(giftPage.gifts, booleanValue);
                    }
                    AirdropGiftManager.filterNotDisplayedOnPanel(giftPage.gifts);
                    if (b != null) {
                        Iterator<IGiftPlugin> it2 = b.e().values().iterator();
                        while (it2.hasNext()) {
                            ((IGiftPlugin) ZeusTransformUtils.preCheckCast(it2.next(), IGiftPlugin.class, "com.byted.broadcast.lite")).a(giftPage);
                        }
                    }
                    if (giftPage.pageType != 5) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<com.bytedance.android.livesdk.gift.model.c> it3 = giftPage.gifts.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(a((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")));
                        }
                        this.g.put(giftPage, arrayList);
                        f();
                    }
                }
            }
            this.b.a(list2);
            this.b.a(this.g);
            if (z) {
                a(new b(13, null));
                if (z2) {
                    a(new b(5, 100));
                }
            } else {
                a(new b(13, null));
                a(new b(5, 1));
            }
            b();
        }
    }

    private void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        if (this.b.b() == null || !this.b.b().w() || bVar == null || this.b.b().s() != bVar.s()) {
            return;
        }
        bVar.a(b.a.NORMAL_SELECTED);
        this.b.a(bVar);
    }

    private com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b a(com.bytedance.android.livesdk.gift.model.c cVar) {
        if (com.bytedance.android.livesdk.gift.util.a.b() != null) {
            Iterator<IGiftPlugin> it = com.bytedance.android.livesdk.gift.util.a.b().e().values().iterator();
            while (it.hasNext()) {
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a = ((IGiftPlugin) ZeusTransformUtils.preCheckCast(it.next(), IGiftPlugin.class, "com.byted.broadcast.lite")).a(cVar);
                if (a != null) {
                    a(a);
                    return a;
                }
            }
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<com.bytedance.android.livesdk.gift.model.c> b = ((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).b(cVar);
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
                    com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(list.get(i), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
                    if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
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

    private boolean h() {
        return a(false, 0);
    }

    private boolean a(boolean z, int i) {
        Context context;
        if (!this.a.a() || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || this.h) {
            return false;
        }
        if (!NetworkUtils.isNetworkAvailable(context)) {
            com.bytedance.android.live.uikit.c.a.a(context, ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
            return false;
        }
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            a(new b(11, 1001));
            return false;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(com.bytedance.android.livesdk.user.h.d)) {
            return false;
        }
        if (((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).isNeedProtectUnderage()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_protect_underage, "string", "ttlive_live_protect_underage"));
            return false;
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b b = this.b.b();
        GiftPage f = this.b.f();
        if (b != null && f != null) {
            com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar = (com.bytedance.android.livesdk.gift.platform.airdropgift.a) ZeusTransformUtils.preCheckCast(this.k.b("data_airdrop_gift_config", (Object) null), com.bytedance.android.livesdk.gift.platform.airdropgift.a.class, "com.byted.broadcast.lite");
            if (aVar != null && aVar.a() && !((Boolean) ZeusTransformUtils.preCheckCast(this.k.b("data_airdrop_gift_name_is_authorized", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.k.a("cmd_airdrop_gift_check_name_permission", Long.valueOf(b.s()));
                return false;
            }
            int g = this.b.g();
            if (!z) {
                i = g;
            }
            this.l = this.a.f();
            if (ZeusTransformUtils.instanceOf(b, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class) && ZeusTransformUtils.instanceOf(b.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                return a((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(b.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite"), glide.pageType, i, ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(b, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).h());
            }
            if (ZeusTransformUtils.instanceOf(b, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class) && ZeusTransformUtils.instanceOf(b.y(), Prop.class)) {
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g gVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g) ZeusTransformUtils.preCheckCast(b, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class, "com.byted.broadcast.lite");
                this.i = i;
                return a((Prop) ZeusTransformUtils.preCheckCast(b.y(), Prop.class, "com.byted.broadcast.lite"), this.i, gVar.h());
            }
        }
        return false;
    }

    private boolean a(com.bytedance.android.livesdk.gift.model.c cVar, int i, int i2, boolean z) {
        if (cVar == null) {
            return false;
        }
        if (!g() && cVar.x()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_fans_gift_send_to_guest, "string", "ttlive_live_fans_gift_send_to_guest"));
            return false;
        }
        int e = cVar.e();
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null && !iWalletService.walletCenter().b(e) && !k.a()) {
            a(new b(8, i != 1 ? i != 2 ? i != 3 ? i != 4 ? "other_gift" : "noble_gift" : "honor_level_gift" : "fans_club_gift" : "gift"));
            return false;
        }
        boolean a = a(cVar, i2);
        if (z) {
            a(new b(1, null));
        }
        return a;
    }

    private boolean a(final Prop prop, int i, boolean z) {
        if (!g()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_prop_send_to_guest, "string", "ttlive_live_prop_send_to_guest"));
            return false;
        }
        if (prop == null) {
            return false;
        }
        if (prop.count <= 0) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_prop_count_error_title, "string", "ttlive_live_prop_count_error_title"));
            return false;
        }
        this.i = i;
        this.h = true;
        final long uptimeMillis = SystemClock.uptimeMillis();
        com.bytedance.ies.sdk.widgets.a aVar = this.k;
        Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        final long id = room != null ? room.getId() : 0L;
        int m = this.a.m();
        CompositeDisposable compositeDisposable = this.c;
        PropApi propApi = (PropApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(PropApi.class), PropApi.class, "com.byted.broadcast.lite");
        long j = prop.id;
        User user = this.l;
        final long j2 = id;
        compositeDisposable.add(propApi.sendProp(j, j2, i, user != null ? user.getId() : "", m, 0, prop.isAwemeFreeGift).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.-$$Lambda$f$u0s_48X3_yl8sK3FLbC3ARbL1co
            public final void accept(Object obj) {
                glide.this.a(prop, id, uptimeMillis, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.-$$Lambda$f$5VH5Kpk0Cigh7PraA_3IA_xprQ0
            public final void accept(Object obj) {
                glide.this.a(prop, j2, (Throwable) obj);
            }
        }, new Action() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.-$$Lambda$f$8cTsGvm-nBO6wdCyk42Z7SVPW3w
            public final void run() {
                glide.this.o();
            }
        }));
        if (z) {
            a(new b(1, null));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Prop prop, long j, long j2, com.bytedance.android.live.network.response.d dVar) throws Exception {
        j jVar = (j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite");
        jVar.a = dVar.logId;
        long j3 = ((Extra) dVar.extra).now;
        long currentTimeMillis = System.currentTimeMillis();
        Iterator<Prop> it = jVar.o.iterator();
        while (it.hasNext()) {
            ((Prop) ZeusTransformUtils.preCheckCast(it.next(), Prop.class, "com.byted.broadcast.lite")).setNowTimeDiff((j3 - currentTimeMillis) / 1000);
        }
        this.h = false;
        a(jVar);
        com.bytedance.android.livesdk.gift.platform.core.h.c(prop.id, j, dVar.logId, SystemClock.uptimeMillis() - j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Prop prop, long j, Throwable th) throws Exception {
        this.h = false;
        if (ZeusTransformUtils.instanceOf(th, Exception.class)) {
            a((Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.livesdk.gift.platform.core.h.c(prop.id, j, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() throws Exception {
        this.h = false;
    }

    private boolean a(final com.bytedance.android.livesdk.gift.model.c cVar, final int i) {
        int i2;
        int i3;
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null && !k.a() && !iWalletService.walletCenter().b(cVar.e())) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_failed_insufficient_balance, "string", "ttlive_send_failed_insufficient_balance"));
            return false;
        }
        if (cVar == null || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return false;
        }
        final long d = cVar.d();
        final long uptimeMillis = SystemClock.uptimeMillis();
        com.bytedance.ies.sdk.widgets.a aVar = this.k;
        Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        final long id = room != null ? room.getId() : 0L;
        if (i == 1) {
            int a = this.b.a(d) - this.b.b(d);
            if (a <= 0) {
                return false;
            }
            this.b.a(d, this.b.a(d));
            i2 = a;
            i3 = this.b.j() ? 3 : 4;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.h = true;
        int i4 = this.a.l() ? 2 : 1;
        com.bytedance.ies.sdk.widgets.a aVar2 = this.k;
        final com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar3 = aVar2 != null ? (com.bytedance.android.livesdk.gift.platform.airdropgift.a) ZeusTransformUtils.preCheckCast(aVar2.b("data_airdrop_gift_config", (Object) null), com.bytedance.android.livesdk.gift.platform.airdropgift.a.class, "com.byted.broadcast.lite") : null;
        if (aVar3 == null) {
            return false;
        }
        CompositeDisposable compositeDisposable = this.c;
        GiftRetrofitApi giftRetrofitApi = (GiftRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GiftRetrofitApi.class), GiftRetrofitApi.class, "com.byted.broadcast.lite");
        User user = this.l;
        compositeDisposable.add(giftRetrofitApi.send(d, id, user != null ? user.getId() : IHostAction.IBeautyValueChangeService.GENDER_MALE, i2, i3, i4, id, a(aVar3)).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.-$$Lambda$f$1LRofM2iNCsvPrcjQt1EWPiX_1o
            public final void accept(Object obj) {
                glide.this.a(d, id, uptimeMillis, i, aVar3, cVar, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.-$$Lambda$f$EDDzcl8-NyL-PTwC1AdJ7eY61Kw
            public final void accept(Object obj) {
                glide.this.a(d, id, aVar3, cVar, (Throwable) obj);
            }
        }, new Action() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.-$$Lambda$f$tSaGavCwF-eN6aTczO1rvrvzt3Q
            public final void run() {
                glide.this.n();
            }
        }));
        com.bytedance.android.livesdk.gift.platform.airdropgift.a.a.a(aVar3);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, long j2, long j3, int i, com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar, com.bytedance.android.livesdk.gift.model.c cVar, com.bytedance.android.live.network.response.d dVar) throws Exception {
        ((j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite")).a = dVar.logId;
        a((j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.gift.platform.core.h.a(j, j2, dVar.logId, SystemClock.uptimeMillis() - j3);
        this.h = false;
        a();
        if (i == 1) {
            a(AirdropGiftManager.inst().findGiftById(j), 1);
        }
        com.bytedance.android.livesdk.gift.platform.airdropgift.a.a.a(aVar, cVar.getType(), j, dVar.logId, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, long j2, com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar, com.bytedance.android.livesdk.gift.model.c cVar, Throwable th) throws Exception {
        a((Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.gift.platform.core.h.a(j, j2, th);
        com.bytedance.android.livesdk.gift.platform.airdropgift.a.a.a(aVar, cVar.getType(), j, null, th);
        this.h = false;
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.core.d.a_.class)) {
            int b = ((com.bytedance.android.live.core.d.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.core.d.a_.class, "com.byted.broadcast.lite")).b();
            if (b == 4014014 || b == 4014015) {
                a(new b(1, null));
                com.bytedance.ies.sdk.widgets.a aVar2 = this.k;
                if (aVar2 != null) {
                    aVar2.a("data_airdrop_gift_status", 2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() throws Exception {
        this.h = false;
    }

    private void a(j jVar) {
        boolean z;
        if (jVar == null || jVar.a() == 2) {
            return;
        }
        com.bytedance.android.livesdk.gift.model.c findGiftById = AirdropGiftManager.inst().findGiftById(jVar.d());
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            if (findGiftById.getType() == 10) {
                iWalletService.walletCenter().a(jVar.n());
            } else {
                iWalletService.walletCenter().a(jVar.c());
            }
        }
        if (jVar.m > 0) {
            jVar.u = com.bytedance.android.livesdk.gift.platform.core.manager.f.a().a(jVar.m);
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
                com.bytedance.android.livesdk.gift.platform.core.manager.f.a().a(jVar.o);
                this.b.c();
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
            b(jVar);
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

    private void b(j jVar) {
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

    private void a(Exception exc) {
        a.InterfaceC0117a interfaceC0117a = this.j;
        if (interfaceC0117a != null) {
            interfaceC0117a.a(exc, new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.-$$Lambda$f$ohzttAkKEpG_N_Q74m2KbTsiB2s
                @Override // java.lang.Runnable
                public final void run() {
                    glide.this.m();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        a(new b(1, null));
    }

    private void i() {
        this.b.c(0);
        j();
    }

    private void j() {
        if (this.e != null && this.a != null) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(this.e, this.l, this.a.i(), this.a.h(), this.b.d(), this.d, this.a.j(), this.k);
        }
        this.e = null;
    }

    private void k() {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b b = this.b.b();
        if (b == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(b.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(b.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            LongSparseArray longSparseArray = null;
            Iterator<GiftPage> it = this.f.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
                if (giftPage.pageType == this.b.d()) {
                    longSparseArray = (LongSparseArray) ZeusTransformUtils.preCheckCast(this.f.get(giftPage), LongSparseArray.class, "com.byted.broadcast.lite");
                    break;
                }
            }
            j();
            if (longSparseArray != null && longSparseArray.get(cVar.d()) != null) {
                this.d = ((Integer) ZeusTransformUtils.preCheckCast(longSparseArray.get(cVar.d()), Integer.class, "com.byted.broadcast.lite")).intValue();
            } else {
                this.d = -1;
            }
        }
        b(b);
        if (ZeusTransformUtils.instanceOf(b, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class)) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a aVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(b, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite");
            if (aVar.w() && aVar.i()) {
                new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1).b(aVar.j()).a(2, ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.-$$Lambda$f$7NtJRIfeO6TRpM7FgNwPuu1dIZo
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        glide.a(dialogInterface, i);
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

    private void b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        boolean z = (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_GIFT_PANEL_FUNCTION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() & 2) == 2;
        if (bVar == null || !z) {
        }
    }

    private void l() {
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
        if (this.b == null || !this.b.n() || this.b.k() == null) {
            return;
        }
        com.bytedance.android.livesdk.gift.model.c k = this.b.k();
        Iterator<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> it = this.b.l().iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(bVar.y(), Prop.class)) {
                Prop prop = (Prop) ZeusTransformUtils.preCheckCast(bVar.y(), Prop.class, "com.byted.broadcast.lite");
                if (prop.gift != null && prop.gift.d() > 0 && prop.gift.d() == k.d() && prop.count > 0) {
                    bVar.b(true);
                    this.b.b(bVar);
                    a(new b(5, 5));
                    return;
                }
            }
        }
        Map<GiftPage, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b>> m = this.b.m();
        Iterator<GiftPage> it2 = m.keySet().iterator();
        while (it2.hasNext()) {
            GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it2.next(), GiftPage.class, "com.byted.broadcast.lite");
            List list = (List) ZeusTransformUtils.preCheckCast(m.get(giftPage), List.class, "com.byted.broadcast.lite");
            if (list != null) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
                    if (ZeusTransformUtils.instanceOf(bVar2.y(), com.bytedance.android.livesdk.gift.model.c.class) && ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(bVar2.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).d() == k.d()) {
                        bVar2.b(true);
                        this.b.b(bVar2);
                        a(new b(5, Integer.valueOf(giftPage.pageType)));
                        return;
                    }
                }
            }
        }
        String a = k.a();
        if (a != null) {
            au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_no_support_gift, "string", "ttlive_no_support_gift"), new Object[]{a}));
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.a
    public void onCleared() {
        com.bytedance.android.livesdk.gift.platform.core.manager.f.a().b(this.r);
        this.k = null;
        this.m = null;
        this.o = null;
        super.onCleared();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.a
    public void a(i iVar) {
        super.a(iVar);
        this.k = iVar.e();
        this.l = iVar.f();
        this.m = new WeakReference<>((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
    }

    public Context getContext() {
        WeakReference<Context> weakReference = this.m;
        if (weakReference != null) {
            return (Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, "com.byted.broadcast.lite");
        }
        return null;
    }
}

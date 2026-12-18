package com.bytedance.android.livesdk.gift.platform.airdropgift.core;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.collection.LongSparseArray;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.platform.airdropgift.AirdropMonitor;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.d;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.f;
import com.bytedance.android.livesdk.gift.platform.core.api.GiftRetrofitApi;
import com.bytedance.android.livesdk.gift.platform.core.h;
import com.bytedance.android.livesdk.gift.platform.core.model.b;
import com.bytedance.android.livesdk.gift.platform.core.model.c;
import com.bytedance.android.livesdk.user.g;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.Gson;
import com.ss.android.common.util.NetworkUtils;
import com.ss.ugc.live.a.a.c_.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class AirdropGiftManager {
    private static final int DEFAULT_LIVE_TYPE = 0;
    private static AirdropGiftManager sInst;
    Gson gson = GsonHelper.get();
    private Map<Integer, c> mGiftsMap = new HashMap();
    private Map<Long, c> mGiftsMapByRoomId = new HashMap();
    private Map<Long, c> mAirdropGiftsMap = new HashMap();
    private SparseArray<LongSparseArray<com.bytedance.android.livesdk.gift.model.c>> mGiftsMapByFind = new SparseArray<>();
    private final List<b> mGroupCountInfo = new ArrayList();
    private com.ss.ugc.live.a.a.b mGetResourceListener = new com.ss.ugc.live.a.a.b() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.core.AirdropGiftManager.1
        public void a(long j, com.ss.ugc.live.a.a.c cVar) {
            long f = cVar != null ? cVar.f() : -1L;
            AssetsModel c = d.a("effects").c((int) j);
            int resourceType = c != null ? c.getResourceType() : -1;
            a.a().a(new com.bytedance.android.livesdk.gift.a(j));
            h.a(j, resourceType, f);
        }

        public void a(com.ss.ugc.live.a.a.c_.a aVar) {
            int i;
            if (ZeusTransformUtils.instanceOf(aVar, com.ss.ugc.live.a.a.c_.c.class)) {
                i = 1;
            } else if (ZeusTransformUtils.instanceOf(aVar, e.class)) {
                i = 2;
            } else if (ZeusTransformUtils.instanceOf(aVar, com.ss.ugc.live.a.a.c_.b.class)) {
                i = 3;
            } else if (ZeusTransformUtils.instanceOf(aVar, com.ss.ugc.live.a.a.c_.d.class)) {
                i = 4;
            } else {
                i = ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.gift.platform.core.a_.a.class) ? 5 : -1;
            }
            long f = aVar.c() != null ? aVar.c().f() : -1L;
            AssetsModel c = d.a("effects").c((int) aVar.b());
            int resourceType = c != null ? c.getResourceType() : -1;
            if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.gift.platform.core.a_.a.class)) {
                i = ((com.bytedance.android.livesdk.gift.platform.core.a_.a) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.gift.platform.core.a_.a.class, "com.byted.broadcast.lite")).a();
            }
            h.a(aVar.b(), resourceType, f, i, aVar.toString());
        }
    };
    private final f mAssetsManager = d.a("effects");

    private AirdropGiftManager() {
        ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).initImageLib();
        loadLocal();
        try {
            ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).initGiftResourceManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        com.ss.ugc.live.a.a.f.a().a(this.mGetResourceListener);
    }

    public static synchronized AirdropGiftManager inst() {
        AirdropGiftManager airdropGiftManager;
        synchronized (AirdropGiftManager.class) {
            if (sInst == null) {
                sInst = new AirdropGiftManager();
            }
            airdropGiftManager = sInst;
        }
        return airdropGiftManager;
    }

    public com.bytedance.android.livesdk.gift.model.c findGiftById(long j) {
        LongSparseArray longSparseArray = (LongSparseArray) ZeusTransformUtils.preCheckCast(this.mGiftsMapByFind.get(0), LongSparseArray.class, "com.byted.broadcast.lite");
        if (longSparseArray == null) {
            return null;
        }
        return (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(longSparseArray.get(j), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
    }

    public boolean isGiftListLoaded() {
        List<GiftPage> giftPageList = getGiftPageList();
        return (giftPageList == null || giftPageList.isEmpty()) ? false : true;
    }

    public List<GiftPage> getAirdropGiftPageList(long j) {
        c cVar = (c) ZeusTransformUtils.preCheckCast(this.mAirdropGiftsMap.get(Long.valueOf(j)), c.class, "com.byted.broadcast.lite");
        if (cVar != null && !Lists.isEmpty(cVar.c())) {
            return new ArrayList(cVar.c());
        }
        return new ArrayList();
    }

    public List<GiftPage> getGiftPageList() {
        c cVar = (c) ZeusTransformUtils.preCheckCast(this.mGiftsMap.get(0), c.class, "com.byted.broadcast.lite");
        if (cVar != null && !Lists.isEmpty(cVar.c())) {
            return new ArrayList(cVar.c());
        }
        return new ArrayList();
    }

    public List<GiftPage> getGiftPageList(Long l) {
        c cVar = (c) ZeusTransformUtils.preCheckCast(this.mGiftsMapByRoomId.get(l), c.class, "com.byted.broadcast.lite");
        if (cVar != null && !Lists.isEmpty(cVar.c())) {
            return new ArrayList(cVar.c());
        }
        return new ArrayList();
    }

    public boolean getAllowSendToOtherAnchors() {
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
        if (l.b(linkMode, 64)) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eC.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        if (l.b(linkMode, 4)) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eB.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        return false;
    }

    public List<b> getGroupCountInfo() {
        return new ArrayList(this.mGroupCountInfo);
    }

    public void syncGiftList(com.bytedance.android.live.gift.e eVar, final long j, final long j2, final int i, final boolean z, String str, String str2, final com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar) {
        if (NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            this.mAssetsManager.a(i, z);
            final WeakReference weakReference = new WeakReference(eVar);
            boolean z2 = j != 0;
            final long uptimeMillis = SystemClock.uptimeMillis();
            final boolean equals = TextUtils.equals(str2, str);
            final boolean z3 = z2;
            ((com.bytedance.android.livesdk.utils.c.b) ZeusTransformUtils.preCheckCast(((GiftRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GiftRetrofitApi.class), GiftRetrofitApi.class, "com.byted.broadcast.lite")).syncGiftList(String.valueOf(j), i, str, 2, getAirDropGiftExtra(aVar)).compose(j.a()).as(com.bytedance.android.livesdk.utils.c.c.a()), com.bytedance.android.livesdk.utils.c.b.class, "com.byted.broadcast.lite")).a(j.a(3)).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.core.-$$Lambda$AirdropGiftManager$_KhAq9mqh4USvoEqhZLb6GrNRqQ
                public final void accept(Object obj) {
                    AirdropGiftManager.this.lambda$syncGiftList$1$AirdropGiftManager(i, z, j, weakReference, j2, equals, aVar, uptimeMillis, z3, (com.bytedance.android.live.network.response.d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.core.-$$Lambda$AirdropGiftManager$WZWu7kRb0tn_hNDgB2IcxeCH0dc
                public final void accept(Object obj) {
                    AirdropGiftManager.lambda$syncGiftList$2(z3, weakReference, aVar, (Throwable) obj);
                }
            });
        }
    }

    public /* synthetic */ void lambda$syncGiftList$1$AirdropGiftManager(int i, final boolean z, final long j, final WeakReference weakReference, final long j2, final boolean z2, final com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar, long j3, boolean z3, final com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (dVar != null && dVar.data != 0) {
            if (i == 1) {
                Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.core.-$$Lambda$AirdropGiftManager$ZhJjYoHpksBYX_-zc5_SzbsNPkQ
                    public final void subscribe(SingleEmitter singleEmitter) {
                        AirdropGiftManager.this.lambda$null$0$AirdropGiftManager(dVar, z, j, weakReference, j2, z2, aVar, singleEmitter);
                    }
                }).subscribeOn(Schedulers.io()).subscribe(new g());
            } else {
                onSyncGiftListSuccess((c) ZeusTransformUtils.preCheckCast(dVar.data, c.class, "com.byted.broadcast.lite"), z, Long.valueOf(j), (com.bytedance.android.live.gift.e) ZeusTransformUtils.preCheckCast(weakReference.get(), com.bytedance.android.live.gift.e.class, "com.byted.broadcast.lite"), Long.valueOf(j2), z2, getAirDropGiftExtra(aVar));
            }
            long uptimeMillis = SystemClock.uptimeMillis() - j3;
            if (z3) {
                h.a(uptimeMillis);
            }
        } else if (z3) {
            h.a(dVar == null ? "response is empty" : "response.data is empty");
        }
        AirdropMonitor.a.a(dVar, aVar, null);
    }

    public /* synthetic */ void lambda$null$0$AirdropGiftManager(com.bytedance.android.live.network.response.d dVar, boolean z, long j, WeakReference weakReference, long j2, boolean z2, com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar, SingleEmitter singleEmitter) throws Exception {
        onSyncGiftListSuccess((c) ZeusTransformUtils.preCheckCast(dVar.data, c.class, "com.byted.broadcast.lite"), z, Long.valueOf(j), (com.bytedance.android.live.gift.e) ZeusTransformUtils.preCheckCast(weakReference.get(), com.bytedance.android.live.gift.e.class, "com.byted.broadcast.lite"), Long.valueOf(j2), z2, getAirDropGiftExtra(aVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$syncGiftList$2(boolean z, WeakReference weakReference, com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar, Throwable th) throws Exception {
        Exception exc = new Exception(th);
        exc.printStackTrace();
        com.bytedance.android.live.core.b_.a.e("AIRDROP_GIFT_MANAGER", "syncgiftlist error! " + exc.getMessage());
        if (z) {
            h.a(exc.getMessage());
        }
        if (weakReference.get() != null) {
            ((com.bytedance.android.live.gift.e) ZeusTransformUtils.preCheckCast(weakReference.get(), com.bytedance.android.live.gift.e.class, "com.byted.broadcast.lite")).a();
        }
        AirdropMonitor.a.a(null, aVar, th);
        AirdropMonitor.a.a(aVar, th);
    }

    private String getAirDropGiftExtra(com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar) {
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

    private void onCurrentAnchorSyncGiftListSuccess(final c cVar, List<GiftPage> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        addGiftMap(cVar, 0);
        if (!Lists.isEmpty(list2)) {
            Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.core.-$$Lambda$AirdropGiftManager$cubZu47_jPb21wpcABxb0dU9hlk
                public final void subscribe(SingleEmitter singleEmitter) {
                    AirdropGiftManager.this.lambda$onCurrentAnchorSyncGiftListSuccess$3$AirdropGiftManager(cVar, singleEmitter);
                }
            }).subscribeOn(Schedulers.io()).subscribe(new g());
        }
    }

    public /* synthetic */ void lambda$onCurrentAnchorSyncGiftListSuccess$3$AirdropGiftManager(c cVar, SingleEmitter singleEmitter) throws Exception {
        updateCache(cVar, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$onSyncGiftListSuccess$4(com.bytedance.android.live.gift.e eVar, SingleEmitter singleEmitter) throws Exception {
        eVar.a(new ArrayList());
    }

    private void onSyncGiftListSuccess(c cVar, boolean z, Long l, final com.bytedance.android.live.gift.e eVar, Long l2, boolean z2, String str) {
        if (cVar == null) {
            if (eVar != null) {
                Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.core.-$$Lambda$AirdropGiftManager$wzNZ_mA8HrqnMPTywkQgsUpNHko
                    public final void subscribe(SingleEmitter singleEmitter) {
                        AirdropGiftManager.lambda$onSyncGiftListSuccess$4(eVar, singleEmitter);
                    }
                }).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new g());
                return;
            }
            return;
        }
        try {
            this.mAirdropGiftsMap.put(Long.valueOf(new JSONObject(str).getLong("game_id")), cVar);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.mGiftsMapByRoomId.put(l2, cVar);
        final ArrayList arrayList = new ArrayList();
        if (cVar.c() != null) {
            Iterator<GiftPage> it = cVar.c().iterator();
            while (it.hasNext()) {
                arrayList.add(new GiftPage((GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite")));
            }
        }
        if (z2) {
            onCurrentAnchorSyncGiftListSuccess(cVar, arrayList);
        }
        if (!Lists.isEmpty(arrayList)) {
            Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.core.-$$Lambda$AirdropGiftManager$WlyRCLo7MzlvRe8xgzt9mWiE_OM
                public final void subscribe(SingleEmitter singleEmitter) {
                    AirdropGiftManager.this.lambda$onSyncGiftListSuccess$5$AirdropGiftManager(arrayList, singleEmitter);
                }
            }).subscribeOn(Schedulers.io()).subscribe(new g());
        }
        if (eVar != null) {
            Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.core.-$$Lambda$AirdropGiftManager$EQNmLxHkzjasaB7x9tJzU25iyPk
                public final void subscribe(SingleEmitter singleEmitter) {
                    AirdropGiftManager.this.lambda$onSyncGiftListSuccess$6$AirdropGiftManager(eVar, arrayList, singleEmitter);
                }
            }).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new g());
        }
        updateGiftsInfo(cVar, z, z2);
    }

    public /* synthetic */ void lambda$onSyncGiftListSuccess$5$AirdropGiftManager(List list, SingleEmitter singleEmitter) throws Exception {
        List<GiftPage> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        tryDownloadLoadGiftImage(list2);
    }

    public /* synthetic */ void lambda$onSyncGiftListSuccess$6$AirdropGiftManager(com.bytedance.android.live.gift.e eVar, List list, SingleEmitter singleEmitter) throws Exception {
        List<GiftPage> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        notifyCallback(eVar, list2);
    }

    private void notifyCallback(com.bytedance.android.live.gift.e eVar, List<GiftPage> list) {
        eVar.a((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    private void tryDownloadLoadGiftImage(List<GiftPage> list) {
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
            if (giftPage != null && !Lists.isEmpty(giftPage.gifts)) {
                Iterator<com.bytedance.android.livesdk.gift.model.c> it2 = giftPage.gifts.iterator();
                while (it2.hasNext()) {
                    com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                    if (cVar != null && cVar.j() && cVar.p() && TextUtils.isEmpty(com.bytedance.android.livesdk.gift.platform.core.utils.a.a(cVar.d()))) {
                        com.bytedance.android.livesdk.gift.platform.core.utils.a.b(cVar.d());
                    }
                }
            }
        }
    }

    private void updateCache(c cVar, int i) {
        getPropertyByLiveType(i).setValue(this.gson.toJson(cVar));
        Set<String> set = (Set) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.b.getValue(), Set.class, "com.byted.broadcast.lite");
        set.add(String.valueOf(i));
        com.bytedance.android.livesdk.ao.b.b.setValue(set);
    }

    private void updateCurrentAnchorGiftsInfo(com.bytedance.android.livesdk.gift.platform.core.model.d dVar) {
        if (dVar.b() != null) {
            this.mGroupCountInfo.clear();
            this.mGroupCountInfo.addAll(dVar.b());
        }
    }

    private void updateGiftsInfo(c cVar, boolean z, boolean z2) {
        com.bytedance.android.livesdk.gift.platform.core.model.d b;
        if (cVar == null || (b = cVar.b()) == null || !z2) {
            return;
        }
        updateCurrentAnchorGiftsInfo(b);
    }

    private void addGiftMap(c cVar, int i) {
        if (cVar == null) {
            return;
        }
        this.mGiftsMap.put(Integer.valueOf(i), cVar);
        LongSparseArray<com.bytedance.android.livesdk.gift.model.c> longSparseArray = (LongSparseArray) ZeusTransformUtils.preCheckCast(this.mGiftsMapByFind.get(i), LongSparseArray.class, "com.byted.broadcast.lite");
        if (longSparseArray != null) {
            longSparseArray.clear();
        } else {
            longSparseArray = new LongSparseArray<>();
            this.mGiftsMapByFind.append(i, longSparseArray);
        }
        ArrayList arrayList = new ArrayList();
        List<GiftPage> c = cVar.c();
        if (c != null) {
            Iterator<GiftPage> it = c.iterator();
            while (it.hasNext()) {
                arrayList.addAll(((GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite")).gifts);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            com.bytedance.android.livesdk.gift.model.c cVar2 = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            longSparseArray.append(cVar2.d(), cVar2);
        }
    }

    private void loadLocal() {
        Flowable.create(new FlowableOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.core.-$$Lambda$AirdropGiftManager$wuPklZSi-oYw7GNo0auIPToFsOM
            public final void subscribe(FlowableEmitter flowableEmitter) {
                AirdropGiftManager.this.lambda$loadLocal$7$AirdropGiftManager(flowableEmitter);
            }
        }, BackpressureStrategy.BUFFER).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.core.-$$Lambda$AirdropGiftManager$PnkzcduUCQxenbT7dXMpiKVopoc
            public final void accept(Object obj) {
                AirdropGiftManager.this.lambda$loadLocal$9$AirdropGiftManager((Map) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.core.-$$Lambda$AirdropGiftManager$1Htq43m2wtbSagxOxSHJiXJSIZA
            public final void accept(Object obj) {
                Logger.e("AIRDROP_GIFT_MANAGER", ((Throwable) obj).getMessage());
            }
        });
    }

    public /* synthetic */ void lambda$loadLocal$7$AirdropGiftManager(FlowableEmitter flowableEmitter) throws Exception {
        FlowableEmitter flowableEmitter2 = (FlowableEmitter) ZeusTransformUtils.wrapperContextForParams(flowableEmitter, FlowableEmitter.class, "com.byted.broadcast.lite");
        Set set = (Set) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.b.getValue(), Set.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap(4);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int intValue = Integer.valueOf((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")).intValue();
            String str = (String) ZeusTransformUtils.preCheckCast(getPropertyByLiveType(intValue).getValue(), String.class, "com.byted.broadcast.lite");
            if (!StringUtils.isEmpty(str)) {
                hashMap.put(Integer.valueOf(intValue), (c) ZeusTransformUtils.preCheckCast(this.gson.fromJson(str, c.class), c.class, "com.byted.broadcast.lite"));
            }
        }
        flowableEmitter2.onNext(hashMap);
        flowableEmitter2.onComplete();
    }

    public /* synthetic */ void lambda$loadLocal$9$AirdropGiftManager(Map map) throws Exception {
        final Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.core.-$$Lambda$AirdropGiftManager$RpQeb8kUHmMfU2Uj4T6O15QxVHc
            public final void subscribe(SingleEmitter singleEmitter) {
                AirdropGiftManager.this.lambda$null$8$AirdropGiftManager(map2, singleEmitter);
            }
        }).subscribeOn(Schedulers.io()).subscribe(new g());
    }

    public /* synthetic */ void lambda$null$8$AirdropGiftManager(Map map, SingleEmitter singleEmitter) throws Exception {
        Map<Integer, c> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        handleLocalData(map2);
    }

    private void handleLocalData(Map<Integer, c> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite");
            c cVar = (c) ZeusTransformUtils.preCheckCast(map2.get(num), c.class, "com.byted.broadcast.lite");
            if (cVar != null) {
                addGiftMap(cVar, num.intValue());
            }
        }
        updateGiftsInfo((c) ZeusTransformUtils.preCheckCast(this.mGiftsMap.get(0), c.class, "com.byted.broadcast.lite"), false, true);
    }

    public static void filterNotSupportGift(Collection<? extends com.bytedance.android.livesdk.gift.model.c> collection, boolean z) {
        Collection collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, "com.byted.broadcast.lite");
        if (collection2 == null) {
            return;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (cVar.d() == 998) {
                it.remove();
            } else if (cVar.getType() == 2 || cVar.getType() == 8 || cVar.getType() == 11) {
                if (!d.a("effects").a(cVar.q())) {
                    it.remove();
                }
            }
        }
    }

    public static void filterInteractNotSupportGift(Collection<? extends com.bytedance.android.livesdk.gift.model.c> collection, boolean z) {
        Collection collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, "com.byted.broadcast.lite");
        if (collection2 == null) {
            return;
        }
        filterNotSupportGift(collection2, z);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).k()) {
                it.remove();
            }
        }
    }

    public static void filterNotDisplayedOnPanel(Collection<? extends com.bytedance.android.livesdk.gift.model.c> collection) {
        Collection collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, "com.byted.broadcast.lite");
        if (collection2 == null) {
            return;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).p()) {
                it.remove();
            }
        }
    }

    private com.bytedance.android.livesdk.ao.c<String> getPropertyByLiveType(int i) {
        return new com.bytedance.android.livesdk.ao.c<>("gift_list_response_" + i, "");
    }
}

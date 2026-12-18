package com.bytedance.android.livesdk.gift.platform.core.manager;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.collection.LongSparseArray;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.FansClubMember;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.SendGiftErrorEvent;
import com.bytedance.android.livesdk.gift.model.DoodleTemplate;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.platform.core.api.GiftRetrofitApi;
import com.bytedance.android.livesdk.gift.platform.core.api.PropApi;
import com.bytedance.android.livesdk.gift.platform.core.model.i;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.m;
import com.bytedance.android.livesdk.user.g;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.Gson;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.SingleSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class GiftManager {
    private static final int DEFAULT_LIVE_TYPE = 0;
    public static final long DOODLE_GIFT_ID = 998;
    public static final int GIFT_LIST_AIRDROP_SCENE = 2;
    public static final int GIFT_LIST_DEFAULT_SCENE = 1;
    public static final int GIFT_LIST_OTHER_ANCHOR_SCENE = 4;
    private static GiftManager sInst;
    private List<DoodleTemplate> mDoodleTemplates;
    private List<com.bytedance.android.livesdk.gift.model.b> mGameGiftItemList;
    private List<com.bytedance.android.livesdk.gift.b.a.b> mGiftRelayInfoList;
    private ImageModel mToolbarIconAnimation;
    private com.bytedance.android.livesdk.gift.model.c temporaryFastGift;
    private long mXgCoinCache = 0;
    private final HashMap<Long, com.bytedance.android.livesdk.gift.model.c> mSaveFastGiftMap = new HashMap<>();
    private boolean isAllowSendToGuest = true;
    private final HashMap<String, Long> mCommentGiftGuideMap = new HashMap<>();
    private long mCacheRoomId = 0;
    Gson gson = GsonHelper.get();
    private long mNewGiftId = -1;
    private String mNewGiftTip = "";
    private boolean mHasNewGift = false;
    private Map<Integer, com.bytedance.android.livesdk.gift.platform.core.model.c> mGiftsMap = new HashMap();
    private Map<Long, com.bytedance.android.livesdk.gift.platform.core.model.c> mGiftsMapByRoomId = new HashMap();
    private SparseArray<LongSparseArray<com.bytedance.android.livesdk.gift.model.c>> mGiftsMapByFind = new SparseArray<>();
    private List<Long> mFansClubIds = new ArrayList();
    private List<Long> mHonorLevelIds = new ArrayList();
    private List<Long> mNobleIds = new ArrayList();
    private final List<com.bytedance.android.livesdk.gift.platform.core.model.b> mGroupCountInfo = new ArrayList();
    private final List<com.bytedance.android.livesdk.gift.platform.core.model.a> mGiftComboInfo = new ArrayList();
    private com.ss.ugc.live.a.a.b mGetResourceListener = new com.ss.ugc.live.a.a.b() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager.1
        public void a(long j, com.ss.ugc.live.a.a.c cVar) {
            long j2;
            int i;
            JSONObject jSONObject = new JSONObject();
            long f = cVar != null ? cVar.f() : -1L;
            AssetsModel c = com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a("effects").c((int) j);
            if (c != null) {
                i = c.getResourceType();
                j2 = c.getSize();
            } else {
                j2 = -1;
                i = -1;
            }
            try {
                jSONObject.put("gift_id", j);
                jSONObject.put("gift_type", i);
                jSONObject.put("size", j2);
                jSONObject.put("download_assets_from", f);
            } catch (JSONException e) {
                Logger.e(e.toString());
            }
            new m().a(jSONObject).a("hotsoon_live_gift_resource_download_rate", 0);
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.gift.a(j));
            HashMap hashMap = new HashMap(1);
            hashMap.put("resource_id", String.valueOf(j));
            h.a().a("hotsoon_live_gift_resource_download_success", hashMap, new Object[0]);
            com.bytedance.android.livesdk.gift.platform.core.h.a(j, i, f);
        }

        public void a(com.ss.ugc.live.a.a.c_.a aVar) {
            int i;
            try {
                JSONObject jSONObject = new JSONObject();
                int i2 = -1;
                if (ZeusTransformUtils.instanceOf(aVar, com.ss.ugc.live.a.a.c_.c.class)) {
                    jSONObject.put("response_code", ((com.ss.ugc.live.a.a.c_.c) ZeusTransformUtils.preCheckCast(aVar, com.ss.ugc.live.a.a.c_.c.class, "com.byted.broadcast.lite")).a());
                    i = 1;
                } else if (ZeusTransformUtils.instanceOf(aVar, com.ss.ugc.live.a.a.c_.e.class)) {
                    i = 2;
                } else if (ZeusTransformUtils.instanceOf(aVar, com.ss.ugc.live.a.a.c_.b.class)) {
                    i = 3;
                } else if (ZeusTransformUtils.instanceOf(aVar, com.ss.ugc.live.a.a.c_.d.class)) {
                    i = 4;
                } else if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.gift.platform.core.a_.a.class)) {
                    i = 5;
                    jSONObject.put("downloader_error_code", ((com.bytedance.android.livesdk.gift.platform.core.a_.a) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.gift.platform.core.a_.a.class, "com.byted.broadcast.lite")).a());
                } else {
                    i = -1;
                }
                long j = -1;
                long f = aVar.c() != null ? aVar.c().f() : -1L;
                AssetsModel c = com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a("effects").c((int) aVar.b());
                if (c != null) {
                    i2 = c.getResourceType();
                    j = c.getSize();
                }
                jSONObject.put("gift_id", aVar.b());
                jSONObject.put("gift_type", i2);
                jSONObject.put("size", j);
                jSONObject.put("error_code", i);
                jSONObject.put("error_desc", aVar.toString());
                jSONObject.put("download_assets_from", f);
                new m().a(jSONObject).a("hotsoon_live_gift_resource_download_rate", 1);
                HashMap hashMap = new HashMap(1);
                hashMap.put("info", jSONObject.toString());
                h.a().a("hotsoon_live_gift_resource_download_failed", hashMap, new Object[0]);
                if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.gift.platform.core.a_.a.class)) {
                    i = ((com.bytedance.android.livesdk.gift.platform.core.a_.a) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.gift.platform.core.a_.a.class, "com.byted.broadcast.lite")).a();
                }
                com.bytedance.android.livesdk.gift.platform.core.h.a(aVar.b(), i2, f, i, aVar.toString());
            } catch (JSONException e) {
                Logger.e(e.toString());
            }
        }
    };
    private final com.bytedance.android.livesdk.gift.platform.business.effect.assets.f mAssetsManager = com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a("effects");

    @FunctionalInterface
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void onSuccess(long j);
    }

    private GiftManager() {
        ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).initImageLib();
        loadLocal();
        try {
            ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).initGiftResourceManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        } catch (Exception unused) {
        }
        com.ss.ugc.live.a.a.f.a().a(this.mGetResourceListener);
    }

    public static synchronized GiftManager inst() {
        GiftManager giftManager;
        synchronized (GiftManager.class) {
            if (sInst == null) {
                sInst = new GiftManager();
            }
            giftManager = sInst;
        }
        return giftManager;
    }

    public com.bytedance.android.livesdk.gift.model.c findGiftById(long j) {
        LongSparseArray longSparseArray = (LongSparseArray) ZeusTransformUtils.preCheckCast(this.mGiftsMapByFind.get(0), LongSparseArray.class, "com.byted.broadcast.lite");
        if (longSparseArray == null) {
            return null;
        }
        try {
            return (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(longSparseArray.get(j), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.b("GiftManager", "findGiftById LongSparseArray exception: " + e.getMessage());
            return null;
        }
    }

    public com.bytedance.android.livesdk.gift.model.c findGiftByComment(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator<String> it = this.mCommentGiftGuideMap.keySet().iterator();
        while (it.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            if (str.equalsIgnoreCase(str2)) {
                Long l = (Long) ZeusTransformUtils.preCheckCast(this.mCommentGiftGuideMap.get(str2), Long.class, "com.byted.broadcast.lite");
                if (l != null) {
                    return findGiftById(l.longValue());
                }
                return null;
            }
        }
        return null;
    }

    public com.bytedance.android.livesdk.gift.model.c getRedEnvelopeGift() {
        ArrayList arrayList = new ArrayList();
        List<GiftPage> giftPageList = getGiftPageList();
        if (giftPageList != null) {
            Iterator<GiftPage> it = giftPageList.iterator();
            while (it.hasNext()) {
                arrayList.addAll(((GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite")).gifts);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (cVar != null && 3 == cVar.getType()) {
                return cVar;
            }
        }
        return null;
    }

    public void updateAnchorGiftList(List<Long> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Iterator<Map.Entry<Long, com.bytedance.android.livesdk.gift.platform.core.model.c>> it = this.mGiftsMapByRoomId.entrySet().iterator();
        while (it.hasNext()) {
            if (!list2.contains(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getKey())) {
                it.remove();
            }
        }
    }

    public void clearAnchorGiftList() {
        Map<Long, com.bytedance.android.livesdk.gift.platform.core.model.c> map = this.mGiftsMapByRoomId;
        if (map != null) {
            map.clear();
        }
    }

    public void getGiftIconBitmap(long j, IHostFrescoHelper.GetBitmapCallBack getBitmapCallBack) {
        IHostFrescoHelper.GetBitmapCallBack getBitmapCallBack2 = (IHostFrescoHelper.GetBitmapCallBack) ZeusTransformUtils.wrapperContextForParams(getBitmapCallBack, IHostFrescoHelper.GetBitmapCallBack.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.model.c findGiftById = findGiftById(j);
        if (findGiftById == null && getBitmapCallBack2 != null) {
            IHostFrescoHelper.BitmapDataSource bitmapDataSource = new IHostFrescoHelper.BitmapDataSource();
            bitmapDataSource.error = new Throwable("can't find gift by id: " + j);
            getBitmapCallBack2.fail(bitmapDataSource);
        }
        ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap(findGiftById.b(), getBitmapCallBack2);
    }

    public boolean isGiftListLoaded() {
        List<GiftPage> giftPageList = getGiftPageList();
        return (giftPageList == null || giftPageList.isEmpty()) ? false : true;
    }

    public List<GiftPage> getGiftPageList() {
        com.bytedance.android.livesdk.gift.platform.core.model.c cVar = (com.bytedance.android.livesdk.gift.platform.core.model.c) ZeusTransformUtils.preCheckCast(this.mGiftsMap.get(0), com.bytedance.android.livesdk.gift.platform.core.model.c.class, "com.byted.broadcast.lite");
        if (cVar != null && !Lists.isEmpty(cVar.c())) {
            return new ArrayList(cVar.c());
        }
        return new ArrayList();
    }

    public List<GiftPage> getGiftPageList(Long l) {
        com.bytedance.android.livesdk.gift.platform.core.model.c cVar = (com.bytedance.android.livesdk.gift.platform.core.model.c) ZeusTransformUtils.preCheckCast(this.mGiftsMapByRoomId.get(l), com.bytedance.android.livesdk.gift.platform.core.model.c.class, "com.byted.broadcast.lite");
        if (cVar != null && !Lists.isEmpty(cVar.c())) {
            return new ArrayList(cVar.c());
        }
        return new ArrayList();
    }

    public String getNewGiftTip() {
        if (!this.mHasNewGift) {
            return null;
        }
        this.mHasNewGift = false;
        this.mNewGiftId = -1L;
        return this.mNewGiftTip;
    }

    public boolean isAllowSendToGuest() {
        return this.isAllowSendToGuest;
    }

    public void setAllowSendToGuest(boolean z) {
        this.isAllowSendToGuest = z;
    }

    public boolean getAllowSendToGuest() {
        return this.isAllowSendToGuest;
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

    public List<com.bytedance.android.livesdk.gift.model.c> getStickerGifts() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<GiftPage> giftPageList = getGiftPageList();
        if (giftPageList != null) {
            Iterator<GiftPage> it = giftPageList.iterator();
            while (it.hasNext()) {
                arrayList2.addAll(((GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite")).gifts);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (cVar.getType() == 4) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    public List<com.bytedance.android.livesdk.gift.platform.core.model.b> getGroupCountInfo() {
        return new ArrayList(this.mGroupCountInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ int lambda$getGiftComboInfo$0(com.bytedance.android.livesdk.gift.platform.core.model.a aVar, com.bytedance.android.livesdk.gift.platform.core.model.a aVar2) {
        return aVar.a - aVar2.a;
    }

    public List<com.bytedance.android.livesdk.gift.platform.core.model.a> getGiftComboInfo() {
        Collections.sort(this.mGiftComboInfo, new Comparator() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$0olVSJrhVkwScBBFpIDUTTEDbRg
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return GiftManager.lambda$getGiftComboInfo$0((com.bytedance.android.livesdk.gift.platform.core.model.a) obj, (com.bytedance.android.livesdk.gift.platform.core.model.a) obj2);
            }
        });
        return new ArrayList(this.mGiftComboInfo);
    }

    public void syncGiftList(int i) {
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        syncGiftList(null, 0L, i, false, (currentRoom == null || currentRoom.getOwner() == null) ? "" : currentRoom.getOwner().getId());
    }

    public void syncGiftList(com.bytedance.android.live.gift.e eVar, long j, int i, boolean z, String str) {
        syncGiftList(eVar, j, j, 1, i, z, str, str);
    }

    public void syncGiftList(com.bytedance.android.live.gift.e eVar, final long j, final long j2, int i, final int i2, final boolean z, String str, String str2) {
        if (NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            this.mAssetsManager.a(i2, z);
            final WeakReference weakReference = new WeakReference(eVar);
            boolean z2 = j != 0;
            final long uptimeMillis = SystemClock.uptimeMillis();
            final boolean equals = TextUtils.equals(str2, str);
            Observable<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.gift.platform.core.model.c>> observable = null;
            try {
                observable = ((GiftRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GiftRetrofitApi.class), GiftRetrofitApi.class, "com.byted.broadcast.lite")).syncGiftList(String.valueOf(j), j2, i, str2 != null ? str2 : "", i2, str != null ? str : "");
            } catch (Throwable th) {
                th.printStackTrace();
                com.bytedance.android.live.core.b_.a.b("GiftManager", "message: " + th.getMessage());
            }
            Observable<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.gift.platform.core.model.c>> observable2 = observable;
            if (observable2 != null) {
                final boolean z3 = z2;
                ((com.bytedance.android.livesdk.utils.c.b) ZeusTransformUtils.preCheckCast(observable2.compose(j.a()).as(com.bytedance.android.livesdk.utils.c.c.a()), com.bytedance.android.livesdk.utils.c.b.class, "com.byted.broadcast.lite")).a(j.a(3)).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$IUvYEVhQw2TkD9mdU9PvBUgSGlE
                    public final void accept(Object obj) {
                        GiftManager.this.lambda$syncGiftList$2$GiftManager(i2, z, j, weakReference, j2, equals, uptimeMillis, z3, (com.bytedance.android.live.network.response.d) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$IsrmWj49BDEECvAJczThkkALRw0
                    public final void accept(Object obj) {
                        GiftManager.lambda$syncGiftList$3(z3, weakReference, (Throwable) obj);
                    }
                });
            }
        }
    }

    public /* synthetic */ void lambda$syncGiftList$2$GiftManager(int i, final boolean z, final long j, final WeakReference weakReference, final long j2, final boolean z2, long j3, boolean z3, final com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (dVar == null || dVar.data == 0) {
            if (z3) {
                com.bytedance.android.livesdk.gift.platform.core.h.a(dVar == null ? "response is empty" : "response.data is empty");
                return;
            }
            return;
        }
        if (i == 1) {
            Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$1Imi7vUrRCLFPKJKImG_Ey48hPc
                public final void subscribe(SingleEmitter singleEmitter) {
                    GiftManager.this.lambda$null$1$GiftManager(dVar, z, j, weakReference, j2, z2, singleEmitter);
                }
            }).subscribeOn(Schedulers.io()).subscribe(new g());
            asyncCall((com.bytedance.android.livesdk.gift.platform.core.model.c) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.gift.platform.core.model.c.class, "com.byted.broadcast.lite"), ((Extra) dVar.extra).now, z, Long.valueOf(j), (com.bytedance.android.live.gift.e) ZeusTransformUtils.preCheckCast(weakReference.get(), com.bytedance.android.live.gift.e.class, "com.byted.broadcast.lite"), Long.valueOf(j2), z2, dVar.logId, i);
        } else {
            onSyncGiftListSuccess((com.bytedance.android.livesdk.gift.platform.core.model.c) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.gift.platform.core.model.c.class, "com.byted.broadcast.lite"), ((Extra) dVar.extra).now, z, Long.valueOf(j), (com.bytedance.android.live.gift.e) ZeusTransformUtils.preCheckCast(weakReference.get(), com.bytedance.android.live.gift.e.class, "com.byted.broadcast.lite"), Long.valueOf(j2), z2);
            asyncCall((com.bytedance.android.livesdk.gift.platform.core.model.c) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.gift.platform.core.model.c.class, "com.byted.broadcast.lite"), ((Extra) dVar.extra).now, z, Long.valueOf(j), (com.bytedance.android.live.gift.e) ZeusTransformUtils.preCheckCast(weakReference.get(), com.bytedance.android.live.gift.e.class, "com.byted.broadcast.lite"), Long.valueOf(j2), z2, dVar.logId, i);
        }
        long uptimeMillis = SystemClock.uptimeMillis() - j3;
        if (z3) {
            com.bytedance.android.livesdk.gift.platform.core.h.a(uptimeMillis);
        }
    }

    public /* synthetic */ void lambda$null$1$GiftManager(com.bytedance.android.live.network.response.d dVar, boolean z, long j, WeakReference weakReference, long j2, boolean z2, SingleEmitter singleEmitter) throws Exception {
        onSyncGiftListSuccess((com.bytedance.android.livesdk.gift.platform.core.model.c) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.gift.platform.core.model.c.class, "com.byted.broadcast.lite"), ((Extra) dVar.extra).now, z, Long.valueOf(j), (com.bytedance.android.live.gift.e) ZeusTransformUtils.preCheckCast(weakReference.get(), com.bytedance.android.live.gift.e.class, "com.byted.broadcast.lite"), Long.valueOf(j2), z2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$syncGiftList$3(boolean z, WeakReference weakReference, Throwable th) throws Exception {
        Exception exc = new Exception(th);
        exc.printStackTrace();
        com.bytedance.android.live.core.b_.a.e("GIFT_MANAGER", "syncgiftlist error! " + exc.getMessage());
        if (z) {
            com.bytedance.android.livesdk.gift.platform.core.h.a(exc.getMessage());
        }
        if (weakReference.get() != null) {
            ((com.bytedance.android.live.gift.e) ZeusTransformUtils.preCheckCast(weakReference.get(), com.bytedance.android.live.gift.e.class, "com.byted.broadcast.lite")).a();
        }
    }

    private void asyncCall(com.bytedance.android.livesdk.gift.platform.core.model.c cVar, long j, boolean z, Long l, com.bytedance.android.live.gift.e eVar, Long l2, boolean z2, String str, int i) {
        if (com.bytedance.android.livesdk.gift.util.a.a() != null) {
            if (com.bytedance.android.livesdk.gift.util.a.a().u().a() == null || !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.a().u().a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || com.bytedance.android.livesdk.gift.util.a.a().t().a() == null) {
                com.bytedance.android.livesdk.gift.util.a.a().t().a(str);
            }
        }
    }

    public void syncXgCoin(a aVar) {
        final a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (aVar2 == null) {
            return;
        }
        ((com.bytedance.android.livesdk.utils.c.b) ZeusTransformUtils.preCheckCast(((GiftRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GiftRetrofitApi.class), GiftRetrofitApi.class, "com.byted.broadcast.lite")).syncXgCoin().compose(j.a()).as(com.bytedance.android.livesdk.utils.c.c.a()), com.bytedance.android.livesdk.utils.c.b.class, "com.byted.broadcast.lite")).a(3L).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$OFNMlGcmRlvsC9sgrATIhplMQ24
            public final void accept(Object obj) {
                GiftManager.this.lambda$syncXgCoin$4$GiftManager(aVar2, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$EM22t71QLtONDh3qV7qJq6Pgi9o
            public final void accept(Object obj) {
                GiftManager.lambda$syncXgCoin$5((Throwable) obj);
            }
        });
    }

    public /* synthetic */ void lambda$syncXgCoin$4$GiftManager(a aVar, com.bytedance.android.live.network.response.d dVar) throws Exception {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (dVar == null || dVar.data == 0) {
            return;
        }
        long j = ((i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite")).a;
        this.mXgCoinCache = j;
        aVar2.onSuccess(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$syncXgCoin$5(Throwable th) throws Exception {
        Exception exc = new Exception(th);
        exc.printStackTrace();
        com.bytedance.android.live.core.b_.a.e("GIFT_MANAGER", "sync xg coin error! " + exc.getMessage());
    }

    public long getXgCoinCache() {
        return this.mXgCoinCache;
    }

    private void onCurrentAnchorSyncGiftListSuccess(final com.bytedance.android.livesdk.gift.platform.core.model.c cVar, List<GiftPage> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        addGiftMap(cVar, 0);
        if (!Lists.isEmpty(list2)) {
            Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$IEae9etNa2AkYpGz-pb_FCQr8hk
                public final void subscribe(SingleEmitter singleEmitter) {
                    GiftManager.this.lambda$onCurrentAnchorSyncGiftListSuccess$6$GiftManager(cVar, singleEmitter);
                }
            }).subscribeOn(Schedulers.io()).subscribe(new g());
        }
    }

    public /* synthetic */ void lambda$onCurrentAnchorSyncGiftListSuccess$6$GiftManager(com.bytedance.android.livesdk.gift.platform.core.model.c cVar, SingleEmitter singleEmitter) throws Exception {
        updateCache(cVar, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$onSyncGiftListSuccess$7(com.bytedance.android.live.gift.e eVar, SingleEmitter singleEmitter) throws Exception {
        eVar.a(new ArrayList());
    }

    private void onSyncGiftListSuccess(com.bytedance.android.livesdk.gift.platform.core.model.c cVar, long j, boolean z, Long l, final com.bytedance.android.live.gift.e eVar, Long l2, boolean z2) {
        if (cVar == null) {
            if (eVar != null) {
                Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$RTyoVCqANZdGbmbQYlQcaisWSDk
                    public final void subscribe(SingleEmitter singleEmitter) {
                        GiftManager.lambda$onSyncGiftListSuccess$7(eVar, singleEmitter);
                    }
                }).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new g());
                return;
            }
            return;
        }
        this.mCacheRoomId = l.longValue();
        this.mGiftsMapByRoomId.put(l2, cVar);
        final ArrayList arrayList = new ArrayList();
        long currentTimeMillis = System.currentTimeMillis() - j;
        if (cVar.c() != null) {
            Iterator<GiftPage> it = cVar.c().iterator();
            while (it.hasNext()) {
                GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
                Iterator<com.bytedance.android.livesdk.gift.model.c> it2 = giftPage.gifts.iterator();
                while (it2.hasNext()) {
                    com.bytedance.android.livesdk.gift.model.c cVar2 = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                    cVar2.R = currentTimeMillis;
                    com.bytedance.android.livesdk.gift.util.a.a(cVar2.d(), cVar2.P);
                }
                arrayList.add(new GiftPage(giftPage));
            }
        }
        GiftPage.updatePageNameMap(arrayList);
        if (z2) {
            onCurrentAnchorSyncGiftListSuccess(cVar, arrayList);
        }
        if (!Lists.isEmpty(arrayList)) {
            Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$6CFcPYcM_UxtSt2qXkx9HMAK76g
                public final void subscribe(SingleEmitter singleEmitter) {
                    GiftManager.this.lambda$onSyncGiftListSuccess$8$GiftManager(arrayList, singleEmitter);
                }
            }).subscribeOn(Schedulers.io()).subscribe(new g());
        }
        if (eVar != null) {
            Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$Cs2BRhdnvvnilnTaTFVU4YcmFWY
                public final void subscribe(SingleEmitter singleEmitter) {
                    GiftManager.this.lambda$onSyncGiftListSuccess$9$GiftManager(eVar, arrayList, singleEmitter);
                }
            }).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new g());
        }
        updateGiftsInfo(cVar, z, z2);
    }

    public /* synthetic */ void lambda$onSyncGiftListSuccess$8$GiftManager(List list, SingleEmitter singleEmitter) throws Exception {
        List<GiftPage> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        tryDownloadLoadGiftImage(list2);
    }

    public /* synthetic */ void lambda$onSyncGiftListSuccess$9$GiftManager(com.bytedance.android.live.gift.e eVar, List list, SingleEmitter singleEmitter) throws Exception {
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

    private void updateCache(com.bytedance.android.livesdk.gift.platform.core.model.c cVar, int i) {
        getPropertyByLiveType(i).setValue(this.gson.toJson(cVar));
        Set<String> set = (Set) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.b.getValue(), Set.class, "com.byted.broadcast.lite");
        set.add(String.valueOf(i));
        com.bytedance.android.livesdk.ao.b.b.setValue(set);
    }

    private void updateCurrentAnchorGiftsInfo(com.bytedance.android.livesdk.gift.platform.core.model.c cVar, com.bytedance.android.livesdk.gift.platform.core.model.d dVar, boolean z) {
        this.mGiftRelayInfoList = dVar.f;
        this.mGameGiftItemList = dVar.g;
        this.mDoodleTemplates = cVar.d();
        if (dVar.d > 0 && !TextUtils.isEmpty(dVar.e)) {
            updateNewGiftTip(cVar.a(), dVar.d, dVar.e);
        }
        notifyFastGiftModule(dVar.a(), z);
        if (dVar.b() != null) {
            this.mGroupCountInfo.clear();
            this.mGroupCountInfo.addAll(dVar.b());
        }
        if (dVar.l != null) {
            this.mGiftComboInfo.clear();
            this.mGiftComboInfo.addAll(dVar.l);
        } else {
            this.mGiftComboInfo.clear();
        }
        this.mToolbarIconAnimation = dVar.k;
    }

    private void updateGiftsInfo(com.bytedance.android.livesdk.gift.platform.core.model.c cVar, boolean z, boolean z2) {
        com.bytedance.android.livesdk.gift.platform.core.model.d b;
        if (cVar == null || (b = cVar.b()) == null) {
            return;
        }
        if (z2) {
            updateCurrentAnchorGiftsInfo(cVar, b, z);
        }
        if (b.c() != null) {
            this.mFansClubIds = b.c();
        }
        if (b.h != null) {
            this.mHonorLevelIds = b.h;
        }
        if (b.i != null) {
            this.mNobleIds = b.i;
        }
    }

    private void updateNewGiftTip(List<com.bytedance.android.livesdk.gift.model.c> list, long j, String str) {
        com.bytedance.android.livesdk.gift.model.c cVar;
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                cVar = null;
                break;
            } else {
                cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                if (cVar.d() == j) {
                    break;
                }
            }
        }
        if (cVar == null) {
            return;
        }
        this.mNewGiftId = j;
        this.mNewGiftTip = str;
        if (((Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.L.getValue(), Long.class, "com.byted.broadcast.lite")).longValue() == this.mNewGiftId) {
            this.mHasNewGift = false;
        } else {
            this.mHasNewGift = true;
        }
    }

    private void addGiftMap(com.bytedance.android.livesdk.gift.platform.core.model.c cVar, int i) {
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
        String id = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getId();
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        filterNotSupportGift(arrayList, TextUtils.equals(id, currentRoom != null ? currentRoom.getOwnerUserId() : ""));
        filterNotDisplayedOnPanel(arrayList);
        this.mCommentGiftGuideMap.clear();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            com.bytedance.android.livesdk.gift.model.c cVar3 = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (!Lists.isEmpty(cVar3.L())) {
                Iterator<String> it4 = cVar3.L().iterator();
                while (it4.hasNext()) {
                    this.mCommentGiftGuideMap.put((String) ZeusTransformUtils.preCheckCast(it4.next(), String.class, "com.byted.broadcast.lite"), Long.valueOf(cVar3.d()));
                }
            }
        }
    }

    private void loadLocal() {
        Flowable.create(new FlowableOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$4fa7_4KUXuJRrbZ67AOYrYqL1I4
            public final void subscribe(FlowableEmitter flowableEmitter) {
                GiftManager.this.lambda$loadLocal$10$GiftManager(flowableEmitter);
            }
        }, BackpressureStrategy.BUFFER).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$fpUVdlC5M8boWGG-gXhpqjP-d80
            public final void accept(Object obj) {
                GiftManager.this.lambda$loadLocal$12$GiftManager((Map) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$1uJzJt7Wtdja3Dk9sAAThI0_3-U
            public final void accept(Object obj) {
                Logger.e("GIFT_MANAGER", ((Throwable) obj).getMessage());
            }
        });
    }

    public /* synthetic */ void lambda$loadLocal$10$GiftManager(FlowableEmitter flowableEmitter) throws Exception {
        FlowableEmitter flowableEmitter2 = (FlowableEmitter) ZeusTransformUtils.wrapperContextForParams(flowableEmitter, FlowableEmitter.class, "com.byted.broadcast.lite");
        Set set = (Set) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.b.getValue(), Set.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap(4);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int intValue = Integer.valueOf((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")).intValue();
            String str = (String) ZeusTransformUtils.preCheckCast(getPropertyByLiveType(intValue).getValue(), String.class, "com.byted.broadcast.lite");
            if (!StringUtils.isEmpty(str)) {
                hashMap.put(Integer.valueOf(intValue), (com.bytedance.android.livesdk.gift.platform.core.model.c) ZeusTransformUtils.preCheckCast(this.gson.fromJson(str, com.bytedance.android.livesdk.gift.platform.core.model.c.class), com.bytedance.android.livesdk.gift.platform.core.model.c.class, "com.byted.broadcast.lite"));
            }
        }
        flowableEmitter2.onNext(hashMap);
        flowableEmitter2.onComplete();
    }

    public /* synthetic */ void lambda$loadLocal$12$GiftManager(Map map) throws Exception {
        final Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$qHI25Nh6spHSnSwIvJYFQqyeDEY
            public final void subscribe(SingleEmitter singleEmitter) {
                GiftManager.this.lambda$null$11$GiftManager(map2, singleEmitter);
            }
        }).subscribeOn(Schedulers.io()).subscribe(new g());
    }

    public /* synthetic */ void lambda$null$11$GiftManager(Map map, SingleEmitter singleEmitter) throws Exception {
        Map<Integer, com.bytedance.android.livesdk.gift.platform.core.model.c> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        handleLocalData(map2);
    }

    private void handleLocalData(Map<Integer, com.bytedance.android.livesdk.gift.platform.core.model.c> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.gift.platform.core.model.c cVar = (com.bytedance.android.livesdk.gift.platform.core.model.c) ZeusTransformUtils.preCheckCast(map2.get(num), com.bytedance.android.livesdk.gift.platform.core.model.c.class, "com.byted.broadcast.lite");
            if (cVar != null) {
                addGiftMap(cVar, num.intValue());
            }
        }
        updateGiftsInfo((com.bytedance.android.livesdk.gift.platform.core.model.c) ZeusTransformUtils.preCheckCast(this.mGiftsMap.get(0), com.bytedance.android.livesdk.gift.platform.core.model.c.class, "com.byted.broadcast.lite"), false, true);
    }

    private void notifyFastGiftModule(long j, boolean z) {
        if (0 == j) {
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.m(null));
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<GiftPage> giftPageList = getGiftPageList();
        if (giftPageList != null) {
            Iterator<GiftPage> it = giftPageList.iterator();
            while (it.hasNext()) {
                arrayList.addAll(((GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite")).gifts);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        filterNotSupportGift(arrayList2, z);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (cVar.d() == j) {
                setFastGift(cVar);
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.m(cVar, 3));
                return;
            }
        }
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.m(null));
    }

    public com.bytedance.android.livesdk.gift.model.c getFastGift() {
        com.bytedance.android.livesdk.gift.model.c fastGiftWithoutTemporary = getFastGiftWithoutTemporary();
        com.bytedance.android.livesdk.gift.model.c cVar = this.temporaryFastGift;
        return cVar != null ? cVar : fastGiftWithoutTemporary;
    }

    private com.bytedance.android.livesdk.gift.model.c getFastGiftWithoutTemporary() {
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            return (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.mSaveFastGiftMap.get(Long.valueOf(currentRoom.getId())), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public void setFastGift(com.bytedance.android.livesdk.gift.model.c cVar) {
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            this.mSaveFastGiftMap.put(Long.valueOf(currentRoom.getId()), cVar);
        }
    }

    public void removeFastGiftByRoomId(Long l) {
        this.mSaveFastGiftMap.remove(l);
    }

    public com.bytedance.android.livesdk.gift.b.a.b getGiftRelayInfo(long j) {
        List<com.bytedance.android.livesdk.gift.b.a.b> list = this.mGiftRelayInfoList;
        if (list == null) {
            return null;
        }
        Iterator<com.bytedance.android.livesdk.gift.b.a.b> it = list.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.b.a.b bVar = (com.bytedance.android.livesdk.gift.b.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.b.a.b.class, "com.byted.broadcast.lite");
            if (bVar.c == j) {
                return bVar;
            }
        }
        return null;
    }

    public List<DoodleTemplate> getDoodleTemplates() {
        List<DoodleTemplate> list = this.mDoodleTemplates;
        return (list == null || list.isEmpty()) ? new ArrayList() : new ArrayList(this.mDoodleTemplates);
    }

    public void setTemporaryFastGift(long j) {
        List<GiftPage> giftPageList = getGiftPageList();
        if (Lists.isEmpty(giftPageList)) {
            return;
        }
        GiftPage giftPage = null;
        Iterator<GiftPage> it = giftPageList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            GiftPage giftPage2 = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
            if (giftPage2.pageType == 1) {
                giftPage = giftPage2;
                break;
            }
        }
        if (giftPage == null) {
            return;
        }
        List<com.bytedance.android.livesdk.gift.model.c> list = giftPage.gifts;
        if (Lists.isEmpty(list)) {
            return;
        }
        Iterator it2 = new ArrayList(list).iterator();
        while (it2.hasNext()) {
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (cVar.d() == j) {
                this.temporaryFastGift = cVar;
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.m(cVar, 1));
                return;
            }
        }
    }

    public void removeTemporaryFastGift(long j) {
        com.bytedance.android.livesdk.gift.model.c cVar = this.temporaryFastGift;
        if (cVar != null && cVar.d() == j) {
            this.temporaryFastGift = null;
        }
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.m(getFastGiftWithoutTemporary(), 1));
    }

    public boolean isTemporaryFastGiftPresent() {
        return this.temporaryFastGift != null;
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
            } else if ((cVar.getType() == 2 || cVar.getType() == 8 || cVar.getType() == 11) && !com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a("effects").a(cVar.q())) {
                it.remove();
            } else if (cVar.getType() == 4 && z && !com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a("effects").a(cVar.q())) {
                it.remove();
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

    public List<com.bytedance.android.livesdk.gift.model.c> filterFansClubGifts(Collection<? extends com.bytedance.android.livesdk.gift.model.c> collection) {
        return filterGiftsForType((Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, "com.byted.broadcast.lite"), this.mFansClubIds);
    }

    public List<com.bytedance.android.livesdk.gift.model.c> filterHonorLevelGifts(Collection<? extends com.bytedance.android.livesdk.gift.model.c> collection) {
        List<com.bytedance.android.livesdk.gift.model.c> filterGiftsForType = filterGiftsForType((Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, "com.byted.broadcast.lite"), this.mHonorLevelIds);
        ArrayList arrayList = new ArrayList();
        Iterator<Long> it = this.mHonorLevelIds.iterator();
        while (it.hasNext()) {
            long longValue = ((Long) ZeusTransformUtils.preCheckCast(it.next(), Long.class, "com.byted.broadcast.lite")).longValue();
            Iterator<com.bytedance.android.livesdk.gift.model.c> it2 = filterGiftsForType.iterator();
            while (it2.hasNext()) {
                com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                if (cVar.d() == longValue) {
                    arrayList.add(cVar);
                }
            }
        }
        return arrayList;
    }

    public List<com.bytedance.android.livesdk.gift.model.c> filterNobleGifts(Collection<? extends com.bytedance.android.livesdk.gift.model.c> collection) {
        return filterGiftsForType((Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, "com.byted.broadcast.lite"), this.mNobleIds);
    }

    private static List<com.bytedance.android.livesdk.gift.model.c> filterGiftsForType(Collection<? extends com.bytedance.android.livesdk.gift.model.c> collection, List<Long> list) {
        Collection collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, "com.byted.broadcast.lite");
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (collection2 == null || collection2.isEmpty() || list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (list2.contains(Long.valueOf(cVar.d()))) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    public String findGameGiftRuleUrl(long j) {
        List<com.bytedance.android.livesdk.gift.model.b> list = this.mGameGiftItemList;
        if (list == null) {
            return null;
        }
        Iterator<com.bytedance.android.livesdk.gift.model.b> it = list.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.model.b bVar = (com.bytedance.android.livesdk.gift.model.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.model.b.class, "com.byted.broadcast.lite");
            if (bVar != null && bVar.a == j) {
                return bVar.b;
            }
        }
        return null;
    }

    public boolean canSendHonorGift(User user, com.bytedance.android.livesdk.gift.model.c cVar) {
        return (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d() || cVar == null || user == null || user.getUserHonor() == null || ((long) user.getUserHonor().f()) < cVar.v()) ? false : true;
    }

    public boolean canSendNobleGift(User user, com.bytedance.android.livesdk.gift.model.c cVar) {
        return (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d() || cVar == null || user == null || user.getNobleLevelInfo() == null || user.getNobleLevelInfo().getNobleLevel() < cVar.z()) ? false : true;
    }

    public boolean canSendFansClubGift(User user, User user2, com.bytedance.android.livesdk.gift.model.c cVar) {
        FansClubMember fansClub;
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d() || user == null || user2 == null || cVar == null || !cVar.x() || cVar.y() == null || (fansClub = user2.getFansClub()) == null) {
            return false;
        }
        FansClubData data = fansClub.getData();
        return FansClubData.isValid(data) && data.userFansClubStatus > 0 && data.level >= cVar.y().a();
    }

    public Single<com.bytedance.android.livesdk.gift.model.j> sendGiftInternal(long j, int i, int i2) {
        return sendGiftInternal(j, i, i2, "");
    }

    public Single<com.bytedance.android.livesdk.gift.model.j> sendGiftInternal(final long j, int i, final int i2, String str) {
        final SingleSubject create = SingleSubject.create();
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom == null || currentRoom.getOwner() == null) {
            return Single.error(new IllegalStateException());
        }
        if (currentRoom.getRoomAuthStatus() != null && !currentRoom.getRoomAuthStatus().enableGift) {
            if (currentRoom.getRoomAuthStatus().offReason != null && !TextUtils.isEmpty(currentRoom.getRoomAuthStatus().offReason.gift)) {
                au.a(currentRoom.getRoomAuthStatus().offReason.gift);
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_disable_send_gift, "string", "ttlive_disable_send_gift"));
            }
            return Single.error(new IllegalStateException());
        }
        if (com.bytedance.android.live.network.impl.utils.f.a().c()) {
            return Single.error(new IllegalStateException());
        }
        if (((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).isNeedProtectUnderage()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_protect_underage, "string", "ttlive_live_protect_underage"));
            return Single.error(new IllegalStateException());
        }
        if (findGiftById(j) == null) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_gift_not_online_yet, "string", "ttlive_gift_not_online_yet"));
            return Single.error(new IllegalStateException());
        }
        final User owner = currentRoom.getOwner();
        final long id = currentRoom.getId();
        final long uptimeMillis = SystemClock.uptimeMillis();
        ((GiftRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GiftRetrofitApi.class), GiftRetrofitApi.class, "com.byted.broadcast.lite")).sendWithComment(j, currentRoom.getId(), owner.getId(), i, 0, com.bytedance.android.livesdk.gift.util.a.b() != null ? com.bytedance.android.livesdk.gift.util.a.b().d() : 1, currentRoom.getId(), str).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$KyxqSSJ5FOruCTgUcm01DZtj1qI
            public final void accept(Object obj) {
                GiftManager.lambda$sendGiftInternal$14(create, id, owner, j, uptimeMillis, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$p7q7B-RkBi84m0b1wEqA8xotCO0
            public final void accept(Object obj) {
                GiftManager.lambda$sendGiftInternal$15(create, i2, j, id, (Throwable) obj);
            }
        });
        return create;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$sendGiftInternal$14(SingleSubject singleSubject, long j, User user, long j2, long j3, com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (dVar != null) {
            com.bytedance.android.livesdk.gift.model.j jVar = (com.bytedance.android.livesdk.gift.model.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.gift.model.j.class, "com.byted.broadcast.lite");
            jVar.a = dVar.logId;
            singleSubject.onSuccess(jVar);
            Iterator<bb> it = com.bytedance.android.livesdk.gift.platform.core.utils.d.b(j, jVar, user, User.from(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a())).iterator();
            while (it.hasNext()) {
                ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).messageManagerHelper().a().a((bb) ZeusTransformUtils.preCheckCast(it.next(), bb.class, "com.byted.broadcast.lite"));
            }
            IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            if (iWalletService != null) {
                iWalletService.walletCenter().a(jVar.c());
            }
            com.bytedance.android.livesdk.gift.platform.core.h.a(j2, j, dVar.logId, SystemClock.uptimeMillis() - j3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$sendGiftInternal$15(SingleSubject singleSubject, int i, long j, long j2, Throwable th) throws Exception {
        singleSubject.onError(th);
        com.bytedance.android.livesdk.ak.a.a().a(new SendGiftErrorEvent(th, null, i));
        com.bytedance.android.livesdk.gift.platform.core.h.a(j, j2, th);
    }

    public Single<com.bytedance.android.livesdk.gift.model.j> sendPropInternal(final long j, int i) {
        final SingleSubject create = SingleSubject.create();
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom == null || currentRoom.getOwner() == null) {
            return Single.error(new IllegalStateException());
        }
        if (currentRoom.getRoomAuthStatus() != null && !currentRoom.getRoomAuthStatus().enableGift) {
            if (currentRoom.getRoomAuthStatus().offReason != null && !TextUtils.isEmpty(currentRoom.getRoomAuthStatus().offReason.gift)) {
                au.a(currentRoom.getRoomAuthStatus().offReason.gift);
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_disable_send_gift, "string", "ttlive_disable_send_gift"));
            }
            return Single.error(new IllegalStateException());
        }
        final User owner = currentRoom.getOwner();
        final long id = currentRoom.getId();
        final long uptimeMillis = SystemClock.uptimeMillis();
        ((PropApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(PropApi.class), PropApi.class, "com.byted.broadcast.lite")).sendProp(j, currentRoom.getId(), i, owner.getId(), 0, com.bytedance.android.livesdk.gift.util.a.b() != null ? com.bytedance.android.livesdk.gift.util.a.b().d() : 1, 0).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$UVfZdEN-OI6a-KqBISTsk0HQU5Y
            public final void accept(Object obj) {
                GiftManager.lambda$sendPropInternal$16(create, id, owner, j, uptimeMillis, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$GiftManager$qB39tJQ3Z9tqo95NrcNV9xeiETs
            public final void accept(Object obj) {
                GiftManager.lambda$sendPropInternal$17(create, j, id, (Throwable) obj);
            }
        });
        return create;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$sendPropInternal$16(SingleSubject singleSubject, long j, User user, long j2, long j3, com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (dVar != null) {
            com.bytedance.android.livesdk.gift.model.j jVar = (com.bytedance.android.livesdk.gift.model.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.gift.model.j.class, "com.byted.broadcast.lite");
            jVar.a = dVar.logId;
            singleSubject.onSuccess(jVar);
            ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).messageManagerHelper().a().a(com.bytedance.android.livesdk.gift.platform.core.utils.d.a(j, jVar, user, User.from(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a())));
            com.bytedance.android.livesdk.gift.platform.core.h.c(j2, j, dVar.logId, SystemClock.uptimeMillis() - j3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$sendPropInternal$17(SingleSubject singleSubject, long j, long j2, Throwable th) throws Exception {
        singleSubject.onError(th);
        com.bytedance.android.livesdk.ak.a.a().a(new SendGiftErrorEvent(th, null));
        com.bytedance.android.livesdk.gift.platform.core.h.c(j, j2, th);
    }

    public void filterEffectGift(Collection<? extends com.bytedance.android.livesdk.gift.model.c> collection) {
        Collection collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, "com.byted.broadcast.lite");
        RoomContext a2 = RoomContext.b.a(null, 0L);
        if ((a2 != null ? (Room) ZeusTransformUtils.preCheckCast(a2.a().a(), Room.class, "com.byted.broadcast.lite") : null) == null) {
            Iterator it = collection2.iterator();
            while (it.hasNext()) {
                if (isEffectGift(((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).d())) {
                    it.remove();
                }
            }
        }
    }

    public boolean isEffectGift(long j) {
        com.bytedance.android.livesdk.gift.model.c findGiftById = findGiftById(j);
        if (findGiftById == null) {
            return false;
        }
        if (findGiftById.getType() == 2 || findGiftById.getType() == 8 || findGiftById.getType() == 11 || findGiftById.getType() == 13) {
            Iterator<Long> it = findGiftById.T().iterator();
            boolean z = false;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                long longValue = ((Long) ZeusTransformUtils.preCheckCast(it.next(), Long.class, "com.byted.broadcast.lite")).longValue();
                if (!com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a("effects").a(longValue)) {
                    z = false;
                    break;
                }
                AssetsModel c = this.mAssetsManager.c(longValue);
                if (c != null && c.getResourceType() == 8) {
                    return true;
                }
                z = true;
            }
            if (!z) {
            }
        }
        return false;
    }

    public com.bytedance.android.live.gift.b getGiftType(com.bytedance.android.livesdk.gift.model.c cVar) {
        if (cVar == null) {
            return com.bytedance.android.live.gift.b_.a;
        }
        if (cVar.getType() == 10) {
            return com.bytedance.android.live.gift.b_.h;
        }
        if (cVar.getType() == 9) {
            return com.bytedance.android.live.gift.b_.g;
        }
        if (cVar.getType() == 1) {
            return com.bytedance.android.live.gift.b_.b;
        }
        if (cVar.getType() == 5) {
            return com.bytedance.android.live.gift.b_.c;
        }
        if (cVar.getType() == 4) {
            return com.bytedance.android.live.gift.b_.d;
        }
        if (cVar.getType() == 8) {
            return com.bytedance.android.live.gift.b_.e;
        }
        if (cVar.getType() == 2) {
            return com.bytedance.android.live.gift.b_.f;
        }
        if (cVar.getType() == 11) {
            return com.bytedance.android.live.gift.b_.i;
        }
        if (cVar.getType() == 12) {
            return com.bytedance.android.live.gift.b_.j;
        }
        return com.bytedance.android.live.gift.b_.a;
    }

    private com.bytedance.android.livesdk.ao.c<String> getPropertyByLiveType(int i) {
        return new com.bytedance.android.livesdk.ao.c<>("gift_list_response_ttlite_" + i, "");
    }

    public ImageModel getToolbarIconAnimation() {
        return this.mToolbarIconAnimation;
    }

    public boolean curRoomGiftListLoaded() {
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(com.bytedance.live.datacontext.DataContexts.a(RoomContext.class, RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
        return roomContext != null && this.mCacheRoomId == ((Room) ZeusTransformUtils.preCheckCast(roomContext.a().a(), Room.class, "com.byted.broadcast.lite")).getId() && isGiftListLoaded();
    }

    public boolean targetRoomGiftListLoaded(long j) {
        return !af.a(getGiftPageList(Long.valueOf(j)));
    }
}

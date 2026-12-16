package com.bytedance.android.livesdk.gift.platform.business.effect.assets;

import androidx.collection.LongSparseArray;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.f;
import com.bytedance.android.livesdk.gift.platform.core.h;
import com.bytedance.android.livesdk.utils.v;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: AssetsManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c implements f {
    private final String a;
    private final List<f.a> b = new ArrayList();
    private final List<Object> c = new ArrayList();
    private final LongSparseArray<Long> d = new LongSparseArray<>();
    private List<AssetsModel> e = new ArrayList();
    private Disposable f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(String str) {
        this.a = str;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.f
    public void a(int i) {
        a(i, false);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.f
    public void a(final int i, final boolean z) {
        this.f = ((AssetsApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(AssetsApi.class), AssetsApi.class, "com.byted.broadcast.lite")).getAssets(this.a, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.assets.-$$Lambda$c$J071Y7QWl2BYH-EtATw-0grvKm4
            public final void accept(Object obj) {
                c.this.a(i, z, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.assets.-$$Lambda$c$_XboqK3YR09PS65BbhMlm7dC7KY
            public final void accept(Object obj) {
                c.this.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, boolean z, com.bytedance.android.live.network.response.d dVar) throws Exception {
        List<AssetsModel> a = ((b) ZeusTransformUtils.preCheckCast(dVar.data, b.class, "com.byted.broadcast.lite")).a();
        this.e = a;
        a(a, i);
        a(this.e, i, z);
        if (z) {
            b(this.e, i);
        }
        a(this.e);
        c(this.e, i);
        for (int size = this.b.size() - 1; size >= 0; size--) {
            ((f.a) ZeusTransformUtils.preCheckCast(this.b.get(size), f.a.class, "com.byted.broadcast.lite")).a(this.e);
        }
        Disposable disposable = this.f;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.f.dispose();
        this.f = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        Logger.e(c.class.getSimpleName(), th.getMessage());
        Disposable disposable = this.f;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.f.dispose();
        this.f = null;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.f
    public void a(f.a aVar) {
        f.a aVar2 = (f.a) ZeusTransformUtils.wrapperContextForParams(aVar, f.a.class, "com.byted.broadcast.lite");
        if (aVar2 == null || this.b.contains(aVar2)) {
            return;
        }
        this.b.add(aVar2);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.f
    public void b(f.a aVar) {
        f.a aVar2 = (f.a) ZeusTransformUtils.wrapperContextForParams(aVar, f.a.class, "com.byted.broadcast.lite");
        if (aVar2 == null || !this.b.contains(aVar2)) {
            return;
        }
        this.b.remove(aVar2);
    }

    public void a(AssetsModel assetsModel, int i) {
        a(assetsModel, (e) null, i);
    }

    public void a(AssetsModel assetsModel, e eVar, int i) {
        a(assetsModel, (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite"), i, null);
    }

    private void a(AssetsModel assetsModel, e eVar, int i, com.bytedance.android.livesdk.gift.platform.core.a aVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        com.ss.ugc.live.a.a.c a = com.bytedance.android.livesdk.gift.platform.business.effect.c.c.a(assetsModel, i);
        if (a == null) {
            if (aVar != null) {
                aVar.b();
            }
            if (eVar2 != null) {
                eVar2.a(new Exception("AssetsManager.downloadAssets: GetResourceRequest is null"));
                return;
            }
            return;
        }
        boolean b = com.ss.ugc.live.a.a.f.a().b(a);
        if (b && aVar != null) {
            aVar.b();
        }
        a.a(i == 4);
        com.ss.ugc.live.a.a.f.a().a(a, new com.ss.ugc.live.a.a.d(this, eVar2, aVar, b) { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.assets.c.1
            final /* synthetic */ e a;
            final /* synthetic */ com.bytedance.android.livesdk.gift.platform.core.a b;
            final /* synthetic */ boolean c;
            final /* synthetic */ c d;

            {
                e eVar3 = (e) ZeusTransformUtils.wrapperContextForParams(eVar2, e.class, "com.byted.broadcast.lite");
                this.d = this;
                this.a = eVar3;
                this.b = aVar;
                this.c = b;
            }

            public void a(long j, String str) {
                e eVar3 = this.a;
                if (eVar3 != null) {
                    eVar3.a(j, str);
                }
                com.bytedance.android.livesdk.gift.platform.core.a aVar2 = this.b;
                if (aVar2 == null || this.c) {
                    return;
                }
                aVar2.a(j);
            }

            public void a(long j) {
                e eVar3 = this.a;
                if (eVar3 != null) {
                    eVar3.a(j);
                }
                com.bytedance.android.livesdk.gift.platform.core.a aVar2 = this.b;
                if (aVar2 == null || this.c) {
                    return;
                }
                aVar2.b();
            }

            public void a(Throwable th) {
                e eVar3 = this.a;
                if (eVar3 != null) {
                    eVar3.a(th);
                }
                com.bytedance.android.livesdk.gift.platform.core.a aVar2 = this.b;
                if (aVar2 == null || this.c) {
                    return;
                }
                aVar2.b();
            }

            public void a(int i2) {
                e eVar3 = this.a;
                if (eVar3 != null) {
                    eVar3.a(i2);
                }
            }
        });
        if (com.ss.ugc.live.a.a.f.a().b(a)) {
            return;
        }
        h.a(assetsModel.getId(), i);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.f
    public void a(long j, e eVar, int i) {
        a(c(j), (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite"), i);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.f
    public boolean a(AssetsModel assetsModel) {
        com.ss.ugc.live.a.a.c a = com.bytedance.android.livesdk.gift.platform.business.effect.c.c.a(assetsModel);
        boolean z = a != null && com.ss.ugc.live.a.a.f.a().b(a);
        if (assetsModel == null || assetsModel.getResourceType() != 5 || assetsModel.modelRequirements == null || assetsModel.modelRequirements.isEmpty()) {
            return z;
        }
        return z && ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isRequirementsDownloaded(assetsModel.modelRequirements);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.f
    public boolean a(long j) {
        return a(c(j));
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.f
    public String b(long j) {
        com.ss.ugc.live.a.a.c a = com.bytedance.android.livesdk.gift.platform.business.effect.c.c.a(c(j));
        if (a == null) {
            return null;
        }
        return com.ss.ugc.live.a.a.f.a().a(a);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.f
    public AssetsModel c(long j) {
        Iterator<AssetsModel> it = this.e.iterator();
        while (it.hasNext()) {
            AssetsModel assetsModel = (AssetsModel) ZeusTransformUtils.preCheckCast(it.next(), AssetsModel.class, "com.byted.broadcast.lite");
            if (assetsModel.getId() == j) {
                return assetsModel;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.f
    public void a() {
        com.ss.ugc.live.a.a.f.a().b();
    }

    private void a(List<AssetsModel> list, int i) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        long currentTimeMillis = System.currentTimeMillis();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            AssetsModel assetsModel = (AssetsModel) ZeusTransformUtils.preCheckCast(it.next(), AssetsModel.class, "com.byted.broadcast.lite");
            if ((((double) (currentTimeMillis - ((Long) ZeusTransformUtils.preCheckCast(this.d.get(assetsModel.getId(), 0L), Long.class, "com.byted.broadcast.lite")).longValue())) > 150000.0d) && (assetsModel.getResourceType() == 1 || assetsModel.getResourceType() == 2)) {
                a(assetsModel, i);
                this.d.put(assetsModel.getId(), Long.valueOf(currentTimeMillis));
            }
        }
    }

    private void a(List<AssetsModel> list, int i, boolean z) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        long currentTimeMillis = System.currentTimeMillis();
        com.bytedance.android.livesdk.gift.platform.core.a aVar = new com.bytedance.android.livesdk.gift.platform.core.a();
        aVar.a();
        aVar.a(list2.size());
        for (int i2 = 0; i2 < list2.size(); i2++) {
            AssetsModel assetsModel = (AssetsModel) ZeusTransformUtils.preCheckCast(list2.get(i2), AssetsModel.class, "com.byted.broadcast.lite");
            if (!(((double) (currentTimeMillis - ((Long) ZeusTransformUtils.preCheckCast(this.d.get(assetsModel.getId(), 0L), Long.class, "com.byted.broadcast.lite")).longValue())) > 150000.0d)) {
                aVar.b();
            } else if (assetsModel.getDownloadType() == 2 && !z) {
                aVar.b();
            } else if (assetsModel.getResourceType() == 5) {
                aVar.b();
            } else {
                a(assetsModel, null, i, aVar);
                this.d.put(assetsModel.getId(), Long.valueOf(currentTimeMillis));
            }
        }
    }

    private void b(List<AssetsModel> list, int i) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        long currentTimeMillis = System.currentTimeMillis();
        com.bytedance.android.livesdk.gift.platform.core.a aVar = new com.bytedance.android.livesdk.gift.platform.core.a();
        aVar.a();
        aVar.a(list2.size());
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            AssetsModel assetsModel = (AssetsModel) ZeusTransformUtils.preCheckCast(it.next(), AssetsModel.class, "com.byted.broadcast.lite");
            if (!(((double) (currentTimeMillis - ((Long) ZeusTransformUtils.preCheckCast(this.d.get(assetsModel.getId(), 0L), Long.class, "com.byted.broadcast.lite")).longValue())) > 150000.0d)) {
                aVar.b();
            } else if (assetsModel.getResourceType() != 5) {
                aVar.b();
            } else {
                a(assetsModel, null, i, aVar);
                this.d.put(assetsModel.getId(), Long.valueOf(currentTimeMillis));
                if (assetsModel.modelRequirements != null && !assetsModel.modelRequirements.isEmpty()) {
                    ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).downloadRequirements(assetsModel.modelRequirements);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [com.bytedance.android.livesdk.gift.platform.business.effect.assets.c$3] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.bytedance.android.livesdk.gift.platform.business.effect.assets.c$2] */
    private void a(List<AssetsModel> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list2)) {
            return;
        }
        long longValue = ((Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.e.getValue(), Long.class, "com.byted.broadcast.lite")).longValue();
        String str = (String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.d.getValue(), String.class, "com.byted.broadcast.lite");
        if (System.currentTimeMillis() - longValue < 86400000) {
            return;
        }
        Gson gson = GsonHelper.get();
        if (longValue == 0 || StringUtils.isEmpty(str)) {
            com.bytedance.android.livesdk.ao.b.e.setValue(Long.valueOf(System.currentTimeMillis()));
            com.bytedance.android.livesdk.ao.b.d.setValue(gson.toJson(list2));
            return;
        }
        List list3 = (List) ZeusTransformUtils.preCheckCast(gson.fromJson(str, new TypeToken<List<AssetsModel>>() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.assets.c.2
        }.getType()), List.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            AssetsModel assetsModel = (AssetsModel) ZeusTransformUtils.preCheckCast(it.next(), AssetsModel.class, "com.byted.broadcast.lite");
            if (!list2.contains(assetsModel)) {
                arrayList.add(assetsModel);
            }
        }
        com.bytedance.android.livesdk.ao.b.e.setValue(Long.valueOf(System.currentTimeMillis()));
        com.bytedance.android.livesdk.ao.b.d.setValue(gson.toJson(list2));
        if (Lists.isEmpty(arrayList)) {
            return;
        }
        new ThreadPlus(this, arrayList, list2, gson) { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.assets.c.3
            final /* synthetic */ List a;
            final /* synthetic */ List b;
            final /* synthetic */ Gson c;
            final /* synthetic */ c d;

            {
                List list4 = (List) ZeusTransformUtils.wrapperContextForParams(arrayList, List.class, "com.byted.broadcast.lite");
                List list5 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
                this.d = this;
                this.a = list4;
                this.b = list5;
                this.c = gson;
            }

            public void run() {
                Iterator it2 = this.a.iterator();
                while (it2.hasNext()) {
                    com.ss.ugc.live.a.a.c a = com.bytedance.android.livesdk.gift.platform.business.effect.c.c.a((AssetsModel) ZeusTransformUtils.preCheckCast(it2.next(), AssetsModel.class, "com.byted.broadcast.lite"));
                    if (a != null) {
                        File file = new File(com.ss.ugc.live.a.a.f.a().c().a(a));
                        if (file.exists()) {
                            if (v.a(file)) {
                                it2.remove();
                            }
                        } else {
                            it2.remove();
                        }
                    }
                }
                if (this.a.isEmpty()) {
                    return;
                }
                this.b.addAll(this.a);
                com.bytedance.android.livesdk.ao.b.d.setValue(this.c.toJson(this.b));
            }
        }.start();
    }

    private void c(List<AssetsModel> list, int i) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (i == 1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            AssetsModel assetsModel = (AssetsModel) ZeusTransformUtils.preCheckCast(it.next(), AssetsModel.class, "com.byted.broadcast.lite");
            if (assetsModel.getDownloadType() == 2) {
                arrayList.add(Long.valueOf(assetsModel.getId()));
            }
        }
        if (Lists.isEmpty(arrayList)) {
            h.a(i);
        } else {
            h.a(arrayList.toString(), i);
        }
    }
}

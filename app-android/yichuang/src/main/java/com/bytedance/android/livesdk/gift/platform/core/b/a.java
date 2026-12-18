package com.bytedance.android.livesdk.gift.platform.core.b;

import android.text.TextUtils;
import androidx.collection.LongSparseArray;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.f;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.common.utility.Lists;
import com.ss.ugc.live.b.a.c_.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: AssetsInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements com.bytedance.android.livesdk.message.c {
    private f a;
    private final boolean b;
    private LongSparseArray<List<i>> c = new LongSparseArray<>();
    private List<Long> d = new ArrayList();
    private glide.a e = new glide.a() { // from class: com.bytedance.android.livesdk.gift.platform.core.b.a.1
        @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.f.a
        public void a(List<AssetsModel> list) {
            Iterator it = a.this.d.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) ZeusTransformUtils.preCheckCast(it.next(), Long.class, "com.byted.broadcast.lite")).longValue();
                if (a.this.a.c(longValue) != null) {
                    List a = a.this.a(longValue);
                    if (!Lists.isEmpty(a) && a.this.f != null) {
                        Iterator it2 = a.iterator();
                        while (it2.hasNext()) {
                            a.this.f.a((i) ZeusTransformUtils.preCheckCast(it2.next(), i.class, "com.byted.broadcast.lite"), true);
                        }
                    }
                } else {
                    com.bytedance.android.live.core.b_.a.e("AssetsInterceptor", "拉不到该特效资源  assetId = " + longValue);
                }
                a.this.b(longValue);
                it.remove();
            }
        }
    };
    private d f;
    private String g;

    public a(boolean z) {
        f a = com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a("effects");
        this.a = a;
        a.a(this.e);
        this.b = z;
    }

    @Override // com.bytedance.android.livesdk.message.c
    public void a(d dVar) {
        this.f = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<i> a(long j) {
        return (List) ZeusTransformUtils.preCheckCast(this.c.get(j), List.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j) {
        List list = (List) ZeusTransformUtils.preCheckCast(this.c.get(j), List.class, "com.byted.broadcast.lite");
        if (list != null) {
            list.clear();
        }
    }

    public boolean a(com.ss.ugc.live.b.a.a_.b bVar) {
        com.bytedance.android.livesdk.gift.model.c findGiftById;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(this.g)) {
            this.g = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        }
        if (!TextUtils.isEmpty(this.g) && ZeusTransformUtils.instanceOf(bVar2, bb.class)) {
            bb bbVar = (bb) ZeusTransformUtils.preCheckCast(bVar2, bb.class, "com.byted.broadcast.lite");
            if (!bbVar.m && bbVar.i() != null && TextUtils.equals(this.g, bbVar.i().getId()) && bbVar.l() != 1) {
                return true;
            }
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bb.class)) {
            bb bbVar2 = (bb) ZeusTransformUtils.preCheckCast(bVar2, bb.class, "com.byted.broadcast.lite");
            if (bbVar2.s() != null) {
                findGiftById = bbVar2.s();
            } else {
                findGiftById = GiftManager.inst().findGiftById(bbVar2.g());
            }
            if (findGiftById == null) {
                this.f.a(bVar2);
                return true;
            }
            if ((findGiftById.getType() == 2 || findGiftById.getType() == 8) && findGiftById.d() == 998) {
                return false;
            }
        } else if (ZeusTransformUtils.instanceOf(bVar2, com.bytedance.android.livesdk.message.model.c.class)) {
            return this.a.c(((com.bytedance.android.livesdk.message.model.c) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.c.class, "com.byted.broadcast.lite")).e()) == null;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.c
    public void a() {
        f fVar = this.a;
        if (fVar != null) {
            fVar.b(this.e);
        }
        this.f = null;
    }
}

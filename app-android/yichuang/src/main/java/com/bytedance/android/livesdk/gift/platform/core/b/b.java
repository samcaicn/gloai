package com.bytedance.android.livesdk.gift.platform.core.b;

import android.text.TextUtils;
import androidx.collection.LongSparseArray;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.gift.platform.core.h;
import com.bytedance.android.livesdk.gift.platform.core.manager.d;
import com.bytedance.android.livesdk.message.model.ar;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.message.model.l;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* compiled from: GiftInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements com.bytedance.android.livesdk.message.c {

    @Inject
    Map<Class<?>, com.bytedance.android.livesdk.message.c> a;
    private long b;
    private boolean c;
    private d d;
    private LongSparseArray<List<bb>> e = new LongSparseArray<>();
    private d.a f = new d.a() { // from class: com.bytedance.android.livesdk.gift.platform.core.b.b.1
        @Override // com.bytedance.android.livesdk.gift.platform.core.manager.d.a
        public void a(com.bytedance.android.livesdk.gift.model.c cVar) {
            List a = b.this.a(cVar.d());
            if (Lists.isEmpty(a)) {
                return;
            }
            if (b.this.g != null) {
                Iterator it = a.iterator();
                while (it.hasNext()) {
                    b.this.g.a((bb) ZeusTransformUtils.preCheckCast(it.next(), bb.class, "com.byted.broadcast.lite"), true);
                }
            }
            b.this.b(cVar.d());
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.manager.d.a
        public void a(long j) {
            b.this.b(j);
            com.bytedance.android.live.core.b_.a.e("GiftInterceptor", "can't find giftId = " + j);
        }
    };
    private com.ss.ugc.live.b.a.c_.d g;
    private String h;

    @Override // com.bytedance.android.livesdk.message.c
    public void a() {
    }

    public b(long j, boolean z) {
        this.c = false;
        this.b = j;
        this.c = z;
        this.d = new d(z);
        com.bytedance.android.livesdk.gift.platform.business.di.a.a().a(this);
    }

    @Override // com.bytedance.android.livesdk.message.c
    public void a(com.ss.ugc.live.b.a.c_.d dVar) {
        this.g = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<bb> a(long j) {
        return (List) ZeusTransformUtils.preCheckCast(this.e.get(j), List.class, "com.byted.broadcast.lite");
    }

    private void a(bb bbVar) {
        List list = (List) ZeusTransformUtils.preCheckCast(this.e.get(bbVar.g()), List.class, "com.byted.broadcast.lite");
        if (list == null) {
            list = new ArrayList();
            this.e.put(bbVar.g(), list);
        }
        list.add(bbVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j) {
        List list = (List) ZeusTransformUtils.preCheckCast(this.e.get(j), List.class, "com.byted.broadcast.lite");
        if (list != null) {
            list.clear();
        }
    }

    public boolean a(com.ss.ugc.live.b.a.a_.b bVar) {
        com.bytedance.android.livesdk.message.c cVar;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(this.h)) {
            this.h = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        }
        if (ZeusTransformUtils.instanceOf(bVar2, l.class)) {
            bVar2 = ((l) ZeusTransformUtils.preCheckCast(bVar2, l.class, "com.byted.broadcast.lite")).a;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ar.class) && !TextUtils.isEmpty(this.h)) {
            ar arVar = (ar) ZeusTransformUtils.preCheckCast(bVar2, ar.class, "com.byted.broadcast.lite");
            if (!arVar.j && arVar.g != null && TextUtils.equals(arVar.g.getId(), this.h)) {
                return true;
            }
        }
        if (!TextUtils.isEmpty(this.h) && ZeusTransformUtils.instanceOf(bVar2, bb.class)) {
            bb bbVar = (bb) ZeusTransformUtils.preCheckCast(bVar2, bb.class, "com.byted.broadcast.lite");
            if (!bbVar.m && bbVar.i() != null && this.h.equals(bbVar.i().getId()) && bbVar.l() != 1) {
                return true;
            }
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bb.class)) {
            bb bbVar2 = (bb) ZeusTransformUtils.preCheckCast(bVar2, bb.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.core.b_.a.c("GiftInterceptor", "收到 GiftMessage: " + bbVar2.toString());
            if (bbVar2.i() == null) {
                com.bytedance.android.live.core.b_.a.e("GiftInterceptor", "giftMessage#fromUser is null! messageId = " + bbVar2.getMessageId());
                return true;
            }
            if (bbVar2.s() != null || e.a(IGiftService.class) == null || ((IGiftService) ZeusTransformUtils.preCheckCast(e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).findGiftById(bbVar2.g()) != null) {
                return false;
            }
            h.c(bbVar2.g());
            a(bbVar2);
            this.d.a(new com.bytedance.android.livesdk.gift.platform.core.manager.c(bbVar2.g(), this.b, this.f));
            return true;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ar.class)) {
            ar arVar2 = (ar) ZeusTransformUtils.preCheckCast(bVar2, ar.class, "com.byted.broadcast.lite");
            if (arVar2.g == null) {
                com.bytedance.android.live.core.b_.a.e("GiftInterceptor", "freeCellGiftMessage#mUser is null! messageId = " + arVar2.getMessageId());
                return true;
            }
        } else if (bVar2 != null && this.a.containsKey(bVar2.getClass()) && (cVar = (com.bytedance.android.livesdk.message.c) ZeusTransformUtils.preCheckCast(this.a.get(bVar2.getClass()), com.bytedance.android.livesdk.message.c.class, "com.byted.broadcast.lite")) != null) {
            return cVar.a(bVar2);
        }
        return false;
    }
}

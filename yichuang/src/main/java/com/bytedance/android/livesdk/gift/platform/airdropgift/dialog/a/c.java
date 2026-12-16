package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a;

import android.util.Log;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: AirdropGiftDialogState.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    private int a;
    private com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b b;
    private Map<GiftPage, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b>> f;
    private com.bytedance.android.livesdk.gift.platform.core.model.b h;
    private j i;
    private boolean j;
    private boolean m;
    private com.bytedance.android.livesdk.gift.model.c n;
    private com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b r;
    private final List<GiftPage> c = new ArrayList();
    private final List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> d = new ArrayList();
    private final List<com.bytedance.android.livesdk.gift.platform.core.model.b> e = new ArrayList();
    private int g = 1;
    private final Map<Long, Integer> k = new HashMap();
    private final Map<Long, Integer> l = new HashMap();
    private boolean o = false;
    private boolean p = false;
    private boolean q = false;

    public int g() {
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i) {
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.b;
        if (bVar2 != null) {
            bVar2.a(b.a.IDLE);
            this.b.b(false);
        }
        this.b = bVar;
        if (bVar != null) {
            bVar.a(b.a.NORMAL_SELECTED);
        }
    }

    public com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b b() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(List<GiftPage> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.c.clear();
        this.c.addAll(list2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.d.clear();
        this.d.addAll(list2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        if (ZeusTransformUtils.instanceOf(this.b, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class)) {
            long s = this.b.s();
            Iterator<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> it = this.d.iterator();
            while (it.hasNext()) {
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g gVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class, "com.byted.broadcast.lite");
                if (gVar != null && gVar.s() == s) {
                    this.b = gVar;
                    gVar.a(b.a.NORMAL_SELECTED);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(List<com.bytedance.android.livesdk.gift.platform.core.model.b> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.e.clear();
        this.e.addAll(list2);
        d(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_GROUP_DESC, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? this.e.size() - 1 : 0);
    }

    private void d(int i) {
        if (Lists.isEmpty(this.e)) {
            return;
        }
        if (this.h == null) {
            if (i < 0 || i >= this.e.size()) {
                return;
            }
            com.bytedance.android.livesdk.gift.platform.core.model.b bVar = (com.bytedance.android.livesdk.gift.platform.core.model.b) ZeusTransformUtils.preCheckCast(this.e.get(i), com.bytedance.android.livesdk.gift.platform.core.model.b.class, "com.byted.broadcast.lite");
            this.h = bVar;
            if (bVar != null) {
                bVar.a(true);
                return;
            }
            return;
        }
        Iterator<com.bytedance.android.livesdk.gift.platform.core.model.b> it = this.e.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.core.model.b bVar2 = (com.bytedance.android.livesdk.gift.platform.core.model.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.core.model.b.class, "com.byted.broadcast.lite");
            if (this.h.equals(bVar2)) {
                this.h = bVar2;
                bVar2.a(true);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Map<GiftPage, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b>> map) {
        this.f = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i) {
        this.g = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return this.g;
    }

    public List<? extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> e() {
        if (this.g == 5) {
            return this.d;
        }
        Iterator<GiftPage> it = this.c.iterator();
        while (it.hasNext()) {
            GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
            if (giftPage != null && this.g == giftPage.pageType) {
                return (List) ZeusTransformUtils.preCheckCast(this.f.get(giftPage), List.class, "com.byted.broadcast.lite");
            }
        }
        return new ArrayList();
    }

    public GiftPage f() {
        Iterator<GiftPage> it = this.c.iterator();
        while (it.hasNext()) {
            GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
            if (giftPage.pageType == this.g) {
                return giftPage;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.bytedance.android.livesdk.gift.platform.core.model.b bVar) {
        if (bVar == null) {
            return;
        }
        com.bytedance.android.livesdk.gift.platform.core.model.b bVar2 = this.h;
        if (bVar2 != null) {
            bVar2.a(false);
        }
        this.h = bVar;
        bVar.a(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(j jVar) {
        this.i = jVar;
    }

    public j h() {
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        this.j = z;
    }

    public boolean i() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(int i) {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.b;
        if (bVar == null) {
            return;
        }
        if (this.k.containsKey(Long.valueOf(bVar.s()))) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.k.get(Long.valueOf(this.b.s())), Integer.class, "com.byted.broadcast.lite");
            if ((num != null ? num.intValue() : 0) >= i) {
                this.l.put(Long.valueOf(this.b.s()), 0);
            }
        }
        this.k.put(Long.valueOf(this.b.s()), Integer.valueOf(i));
        Log.d("test_combo_count2", " " + this.k + " send: " + this.l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(long j) {
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.k.get(Long.valueOf(j)), Integer.class, "com.byted.broadcast.lite");
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j, int i) {
        this.l.put(Long.valueOf(j), Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(long j) {
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.l.get(Long.valueOf(j)), Integer.class, "com.byted.broadcast.lite");
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z) {
        this.m = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j() {
        return this.m;
    }

    public void a(com.bytedance.android.livesdk.gift.model.c cVar) {
        this.n = cVar;
    }

    public com.bytedance.android.livesdk.gift.model.c k() {
        return this.n;
    }

    public List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g> l() {
        return this.d;
    }

    public Map<GiftPage, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b>> m() {
        return this.f;
    }

    public boolean n() {
        return this.o && this.p && this.q;
    }

    public void c(boolean z) {
        this.o = z;
    }

    public void d(boolean z) {
        this.p = z;
    }

    public void e(boolean z) {
        this.q = z;
    }

    public void b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        this.r = bVar;
    }

    public boolean o() {
        return (this.n == null || this.r == null) ? false : true;
    }

    public void p() {
        this.n = null;
        this.r = null;
    }

    public void q() {
        a((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) null);
        b(1);
        a(false);
        this.o = false;
        this.p = false;
        this.q = false;
        this.n = null;
        this.r = null;
    }
}

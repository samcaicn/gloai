package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import android.util.Log;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g;
import com.bytedance.android.livesdk.gift.util.a;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: GiftDialogState.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e {
    private int a;
    private b b;
    private Map<GiftPage, List<b>> f;
    private com.bytedance.android.livesdk.gift.platform.core.model.b h;
    private long i;
    private j j;
    private boolean k;
    private boolean n;
    private c o;
    private b s;
    private final List<GiftPage> c = new ArrayList();
    private final List<g> d = new ArrayList();
    private final List<com.bytedance.android.livesdk.gift.platform.core.model.b> e = new ArrayList();
    private int g = 1;
    private final Map<Long, Integer> l = new HashMap();
    private final Map<Long, Integer> m = new HashMap();
    private boolean p = false;
    private boolean q = false;
    private boolean r = false;

    public int i() {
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
    public void a(b bVar) {
        b bVar2 = this.b;
        if (bVar2 != null) {
            bVar2.a(b.a.IDLE);
            this.b.b(false);
        }
        this.b = bVar;
        if (bVar != null) {
            bVar.a(b.a.NORMAL_SELECTED);
        }
    }

    public b b() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(List<GiftPage> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.c.clear();
        this.c.addAll(list2);
    }

    public List<GiftPage> c() {
        return this.c;
    }

    public c d() {
        List<c> list;
        if (this.c.isEmpty() || this.c.get(0) == null || (list = ((GiftPage) ZeusTransformUtils.preCheckCast(this.c.get(0), GiftPage.class, "com.byted.broadcast.lite")).gifts) == null || list.isEmpty()) {
            return null;
        }
        return (c) ZeusTransformUtils.preCheckCast(list.get(0), c.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(List<g> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.d.clear();
        this.d.addAll(list2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        if (ZeusTransformUtils.instanceOf(this.b, g.class)) {
            long s = this.b.s();
            Iterator<g> it = this.d.iterator();
            while (it.hasNext()) {
                g gVar = (g) ZeusTransformUtils.preCheckCast(it.next(), g.class, "com.byted.broadcast.lite");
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
        d(((Boolean) ZeusTransformUtils.preCheckCast(a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_GROUP_DESC, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? this.e.size() - 1 : 0);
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
    public void a(Map<GiftPage, List<b>> map) {
        this.f = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i) {
        this.g = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.g;
    }

    public List<? extends b> g() {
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

    public GiftPage h() {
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
    public void a(long j) {
        this.i = j;
    }

    public long j() {
        return this.i;
    }

    public boolean k() {
        b bVar = this.b;
        if (bVar == null || !ZeusTransformUtils.instanceOf(bVar.y(), c.class)) {
            return false;
        }
        return ((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).a((c) ZeusTransformUtils.preCheckCast(this.b.y(), c.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(j jVar) {
        this.j = jVar;
    }

    public j l() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        this.k = z;
    }

    public boolean m() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(int i) {
        b bVar = this.b;
        if (bVar == null) {
            return;
        }
        if (this.l.containsKey(Long.valueOf(bVar.s()))) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.l.get(Long.valueOf(this.b.s())), Integer.class, "com.byted.broadcast.lite");
            if ((num != null ? num.intValue() : 0) >= i) {
                this.m.put(Long.valueOf(this.b.s()), 0);
            }
        }
        this.l.put(Long.valueOf(this.b.s()), Integer.valueOf(i));
        Log.d("test_combo_count2", " " + this.l + " send: " + this.m);
    }

    public int b(long j) {
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.l.get(Long.valueOf(j)), Integer.class, "com.byted.broadcast.lite");
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j, int i) {
        this.m.put(Long.valueOf(j), Integer.valueOf(i));
    }

    public int c(long j) {
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.m.get(Long.valueOf(j)), Integer.class, "com.byted.broadcast.lite");
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z) {
        this.n = z;
    }

    public boolean n() {
        return this.n;
    }

    public void a(c cVar) {
        this.o = cVar;
    }

    public c o() {
        return this.o;
    }

    public List<g> p() {
        return this.d;
    }

    public Map<GiftPage, List<b>> q() {
        return this.f;
    }

    public boolean r() {
        return this.p && this.q;
    }

    public void c(boolean z) {
        this.p = z;
    }

    public void d(boolean z) {
        this.q = z;
    }

    public void e(boolean z) {
        this.r = z;
    }

    public b s() {
        return this.s;
    }

    public void b(b bVar) {
        this.s = bVar;
    }

    public boolean t() {
        return (this.o == null || this.s == null) ? false : true;
    }

    public void u() {
        this.o = null;
        this.s = null;
    }

    public void v() {
        a((b) null);
        b(1);
        a(false);
        this.p = false;
        this.q = false;
        this.r = false;
        this.o = null;
        this.s = null;
    }
}

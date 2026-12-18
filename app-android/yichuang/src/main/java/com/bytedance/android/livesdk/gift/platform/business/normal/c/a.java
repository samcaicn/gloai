package com.bytedance.android.livesdk.gift.platform.business.normal.c;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveGiftQueueConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.normal.e.b;
import com.bytedance.android.livesdk.gift.platform.business.normal.listener.GiftPlayListener;
import com.bytedance.android.livesdk.gift.platform.business.normal.listener.d;
import com.bytedance.android.livesdk.gift.platform.business.normal.utils.GiftDanmakuUtils;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.BaseNormalGiftCombView;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.strategy.c;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.log.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: GiftController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private static final String a = "com.bytedance.android.livesdk.gift.platform.business.normal.c.a";
    private b b;
    private boolean c;
    private boolean d;
    private boolean e;
    private FrameLayout f;
    private BaseNormalGiftCombView g;
    private int h;
    private int i;
    private int j;
    private Context k;
    private com.bytedance.android.livesdk.gift.platform.business.normal.listener.b l;
    private d m;
    private int n;
    private Map<String, Object> o;
    private final List<Integer> p;
    private c q;
    private boolean r;
    private boolean s;
    private boolean t;
    private GiftPlayListener u;
    private com.bytedance.android.livesdk.gift.platform.business.normal.listener.a v;

    public a(Context context, FrameLayout frameLayout, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = null;
        this.c = true;
        this.d = false;
        this.e = false;
        this.g = null;
        this.l = null;
        this.m = null;
        this.o = new HashMap();
        this.p = new ArrayList();
        this.q = c.CC.a();
        this.r = false;
        this.t = false;
        this.u = new GiftPlayListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.normal.c.a.1
            @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.GiftPlayListener
            public void a() {
                if (a.this.l != null) {
                    a.this.l.a();
                }
            }
        };
        this.v = new com.bytedance.android.livesdk.gift.platform.business.normal.listener.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.normal.c.a.2
            @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.a
            public void a() {
                if (a.this.g == null || a.this.b == null || a.this.b.d() <= 0) {
                    a.this.d = true;
                    return;
                }
                a.this.b.t();
                a.this.g.b();
                a.this.j();
            }

            @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.a
            public void b() {
                a.this.d = false;
            }

            @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.a
            public void c() {
                if (a.this.g != null) {
                    a.this.f.removeView(a.this.g);
                    a.this.g.d();
                    a.this.g = null;
                }
                if (a.this.b == null || a.this.b.d() <= 0) {
                    if (a.this.b != null && a.this.b.f()) {
                        a.this.b();
                    }
                    a.this.d = false;
                    a.this.c = true;
                    if (a.this.l != null) {
                        a.this.l.b();
                    }
                    if (com.bytedance.android.livesdk.utils.b.b.b(a.this.r) && a.this.s) {
                        GiftDanmakuUtils.c(a.this.b, a.this.q);
                        return;
                    }
                    return;
                }
                a.this.b.t();
                a.this.i();
            }
        };
        this.k = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f = frameLayout;
        this.h = i;
        this.s = !k();
        this.o.put("desc", "播放小礼物动画");
        a(context2);
    }

    public void a(boolean z, boolean z2) {
        this.r = z;
        this.t = z2;
        a(this.k);
    }

    private boolean f() {
        return this.s && com.bytedance.android.livesdk.utils.b.b.a(this.r, this.t);
    }

    private boolean g() {
        return ((LiveGiftQueueConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_GIFT_QUEUE_CONFIG.getValue(), LiveGiftQueueConfig.class, "com.byted.broadcast.lite")).getA() || (this.s && !com.bytedance.android.livesdk.utils.b.b.a());
    }

    private void a(Context context) {
        int i;
        String str;
        int i2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        String str2 = "ttlive_gift_anim_gift_padding";
        if (!f()) {
            float dimension = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_gift_padding, "dimen", "ttlive_gift_anim_gift_padding"));
            if (l.b(((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getLinkMode(), 4)) {
                this.i = (int) (ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_bg_height_pk, "dimen", "ttlive_gift_anim_bg_height_pk")) + dimension);
                this.j = (int) ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_gift_padding_pk_bottom, "dimen", "ttlive_gift_anim_gift_padding_pk_bottom"));
            } else {
                Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
                if (g()) {
                    i = R.dimen.ttlive_gift_anim_bg_height_v2;
                    str = "ttlive_gift_anim_bg_height_v2";
                } else {
                    i = R.dimen.ttlive_gift_anim_bg_height;
                    str = "ttlive_gift_anim_bg_height";
                }
                this.i = (int) (resources.getDimension(ZeusTransformUtils.mapRes(i, "dimen", str)) + dimension);
                Resources resources2 = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
                if (g()) {
                    i2 = R.dimen.ttlive_gift_anim_gift_padding;
                } else {
                    i2 = R.dimen.ttlive_gift_anim_gift_padding_bottom;
                    str2 = "ttlive_gift_anim_gift_padding_bottom";
                }
                this.j = (int) resources2.getDimension(ZeusTransformUtils.mapRes(i2, "dimen", str2));
            }
            this.j = (int) (this.j + dimension);
            return;
        }
        float dimension2 = ZeusTransformUtils.getResources(this.k, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_gift_padding, "dimen", "ttlive_gift_anim_gift_padding"));
        this.i = (int) (ZeusTransformUtils.getResources(this.k, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_bg_height_v2_landscape_spilt, "dimen", "ttlive_gift_anim_bg_height_v2_landscape_spilt")) + dimension2);
        this.j = 0;
        this.j = (int) (0 + dimension2);
    }

    public void a(d dVar) {
        this.m = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
    }

    public void a(com.bytedance.android.livesdk.gift.platform.business.normal.listener.b bVar) {
        this.l = (com.bytedance.android.livesdk.gift.platform.business.normal.listener.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.gift.platform.business.normal.listener.b.class, "com.byted.broadcast.lite");
    }

    public void a(boolean z) {
        this.e = z;
    }

    public void a(int i) {
        this.n = i;
    }

    public void a() {
        if (this.l != null) {
            this.l = null;
        }
        if (this.m != null) {
            this.m = null;
        }
    }

    private boolean c(b bVar) {
        b bVar2;
        if (this.c) {
            return false;
        }
        com.bytedance.android.livesdk.gift.model.c findGiftById = GiftManager.inst().findGiftById(bVar.i());
        return (findGiftById == null || findGiftById.getType() != 11) && (bVar2 = this.b) != null && bVar2.s().equals(bVar.s()) && !this.b.f() && this.b.a(bVar) && !bVar.f();
    }

    private boolean h() {
        return this.s && com.bytedance.android.livesdk.utils.b.b.a(this.r, this.t);
    }

    private boolean d(b bVar) {
        b bVar2;
        return !this.c && (bVar2 = this.b) != null && bVar2.s().equals(bVar.s()) && !this.b.f() && bVar.f() && this.b.c() + this.b.d() == bVar.c();
    }

    public boolean a(b bVar) {
        BaseNormalGiftCombView baseNormalGiftCombView;
        b bVar2 = this.b;
        if (bVar2 != null && bVar != null && (!bVar2.s().equals(bVar.s()) || bVar.c() == 1)) {
            this.p.clear();
        }
        if (this.b == null) {
            return false;
        }
        if (c(bVar)) {
            this.b.b(bVar);
        } else {
            if (!d(bVar)) {
                return false;
            }
            this.b.b(true);
            this.b.b(bVar.g());
            this.b.a(bVar.q());
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_NORMAL_GIFT_NEED_HAND_SHOW, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && bVar.q() != null && bVar.q().m && this.b.d() > 0 && (baseNormalGiftCombView = this.g) != null) {
            baseNormalGiftCombView.c();
        }
        if (this.d && this.b.d() > 0) {
            this.b.t();
            BaseNormalGiftCombView baseNormalGiftCombView2 = this.g;
            if (baseNormalGiftCombView2 != null) {
                baseNormalGiftCombView2.b();
            }
            j();
            this.d = false;
        }
        return true;
    }

    public void b() {
        b bVar;
        d dVar = this.m;
        if (dVar == null || (bVar = this.b) == null) {
            return;
        }
        dVar.a(bVar.k(), this.b.g(), this.b.i(), this.b.q(), this.b.c());
    }

    public void b(b bVar) {
        this.b = bVar;
        i();
        b bVar2 = this.b;
        if (bVar2 != null) {
            this.o.put("gift_msg_id", String.valueOf(bVar2.h()));
            this.o.put("gift_id", String.valueOf(this.b.i()));
        }
        j.b().a("ttlive_gift", this.o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        com.bytedance.android.livesdk.gift.model.c findGiftById;
        boolean z = false;
        this.c = false;
        this.d = false;
        BaseNormalGiftCombView baseNormalGiftCombView = this.g;
        if (baseNormalGiftCombView == null) {
            this.g = new NormalGiftCombViewV2(this.k, null, 0, h());
        } else {
            baseNormalGiftCombView.a();
        }
        a(this.k);
        if (this.g.getParent() != null && ZeusTransformUtils.instanceOf(this.g.getParent(), ViewGroup.class)) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(this.g.getParent(), ViewGroup.class, "com.byted.broadcast.lite")).removeView(this.g);
        }
        if (this.b == null || (findGiftById = GiftManager.inst().findGiftById(this.b.i())) == null || (findGiftById.getType() != 11 && findGiftById.getType() != 2 && findGiftById.getType() != 8)) {
            z = true;
        }
        this.g.setShowCombo(z);
        this.g.setRoomOrientation(this.n);
        this.g.a(this.b, this.e);
        this.g.a(-this.f.getWidth(), (this.f.getHeight() - this.j) - (this.h * this.i));
        this.g.setClickListener(this.m);
        this.g.setGiftPlayListener(this.u);
        this.f.addView(this.g);
        this.g.a(this.v, this.e);
        j();
    }

    public boolean c() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        b bVar = this.b;
        if (bVar == null) {
            return;
        }
        bb q = bVar.q();
        boolean z = q != null && q.m;
        Map<String, Long> p = this.b.p();
        int c = this.b.c() * this.b.a();
        if (!z || p == null) {
            return;
        }
        Set<String> keySet = p.keySet();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = keySet.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))));
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        Collections.sort(arrayList);
        Iterator it2 = arrayList.iterator();
        long j = -1;
        while (it2.hasNext()) {
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(it2.next(), Integer.class, "com.byted.broadcast.lite")).intValue();
            Iterator<Integer> it3 = this.p.iterator();
            boolean z2 = false;
            while (it3.hasNext()) {
                if (((Integer) ZeusTransformUtils.preCheckCast(it3.next(), Integer.class, "com.byted.broadcast.lite")).intValue() == intValue) {
                    z2 = true;
                }
            }
            if (c >= intValue && !z2) {
                this.p.add(Integer.valueOf(intValue));
                Long l = (Long) ZeusTransformUtils.preCheckCast(p.get(String.valueOf(intValue)), Long.class, "com.byted.broadcast.lite");
                j = l != null ? l.longValue() : 0L;
            }
        }
        if (j != -1) {
            com.bytedance.android.live.core.b_.a.c(a, "触发连发特效， 原giftId=" + this.b.i() + ", 触发giftId=" + j);
            bb bbVar = new bb();
            bbVar.setBaseMessage(this.b.q().getBaseMessage());
            bbVar.a(this.b.q().i());
            bbVar.b(this.b.q().n());
            bbVar.a(j);
            bbVar.e(1);
            d dVar = this.m;
            if (dVar != null) {
                dVar.b(bbVar);
            }
        }
    }

    public void d() {
        BaseNormalGiftCombView baseNormalGiftCombView = this.g;
        if (baseNormalGiftCombView != null) {
            baseNormalGiftCombView.e();
        }
    }

    private boolean k() {
        return (ZeusTransformUtils.getResources(this.k, "com.byted.broadcast.lite") == null || ZeusTransformUtils.getResources(this.k, "com.byted.broadcast.lite").getConfiguration() == null || ZeusTransformUtils.getResources(this.k, "com.byted.broadcast.lite").getConfiguration().orientation != 1) ? false : true;
    }

    public void e() {
        BaseNormalGiftCombView baseNormalGiftCombView = this.g;
        if (baseNormalGiftCombView != null) {
            this.f.removeView(baseNormalGiftCombView);
            this.g.d();
            this.g = null;
        }
        this.c = true;
    }
}

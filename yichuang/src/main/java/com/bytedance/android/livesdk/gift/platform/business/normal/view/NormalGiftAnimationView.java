package com.bytedance.android.livesdk.gift.platform.business.normal.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.gift.platform.business.normal.listener.d;
import com.bytedance.android.livesdk.message.model.bb;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class NormalGiftAnimationView extends FrameLayout {
    private Context a;
    private List<com.bytedance.android.livesdk.gift.platform.business.normal.c.a> b;
    private Map<String, com.bytedance.android.livesdk.gift.platform.business.normal.e.b> c;
    private List<com.bytedance.android.livesdk.gift.platform.business.normal.e.b> d;
    private d e;
    private int f;
    private com.bytedance.android.livesdk.gift.platform.business.normal.listener.b g;

    public NormalGiftAnimationView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NormalGiftAnimationView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Integer> r4 = com.bytedance.android.livesdk.config.LiveSettingKeys.LIVE_MESSAGE_QUEUE_MAX_LENGTH
            java.lang.Object r4 = r4.getValue()
            java.lang.Class<java.lang.Integer> r5 = java.lang.Integer.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            r2.f = r4
            com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftAnimationView$1 r4 = new com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftAnimationView$1
            r4.<init>()
            r2.g = r4
            android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
            r2.a = r3
            r2.c()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftAnimationView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void c() {
        this.b = new ArrayList();
        int i = 0;
        while (i < 2) {
            i++;
            com.bytedance.android.livesdk.gift.platform.business.normal.c.a aVar = new com.bytedance.android.livesdk.gift.platform.business.normal.c.a(this.a, this, i);
            aVar.a(this.g);
            this.b.add(aVar);
        }
        this.c = new LinkedHashMap();
        this.d = new ArrayList();
    }

    public void setNormalGiftEventListener(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        this.e = dVar2;
        Iterator<com.bytedance.android.livesdk.gift.platform.business.normal.c.a> it = this.b.iterator();
        while (it.hasNext()) {
            ((com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite")).a(dVar2);
        }
    }

    public void a() {
        boolean a = com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        Iterator<com.bytedance.android.livesdk.gift.platform.business.normal.c.a> it = this.b.iterator();
        while (it.hasNext()) {
            ((com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite")).a(a);
        }
    }

    public void setOrientation(int i) {
        Iterator<com.bytedance.android.livesdk.gift.platform.business.normal.c.a> it = this.b.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.normal.c.a aVar = (com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite");
            if (aVar != null) {
                aVar.a(i);
            }
        }
    }

    public void a(com.bytedance.android.livesdk.gift.platform.business.normal.a.a aVar, Object... objArr) {
        d dVar;
        com.bytedance.android.livesdk.gift.platform.business.normal.e.b a = aVar.a(objArr);
        bb bbVar = (bb) ZeusTransformUtils.preCheckCast(objArr[0], bb.class, "com.byted.broadcast.lite");
        if (bbVar.u()) {
            if (bbVar.t() || (dVar = this.e) == null) {
                return;
            }
            dVar.a(a.k(), a.g(), a.i(), a.q(), a.c());
            return;
        }
        if (af.a(this.d) || !a((com.bytedance.android.livesdk.gift.platform.business.normal.e.b) ZeusTransformUtils.preCheckCast(this.d.get(0), com.bytedance.android.livesdk.gift.platform.business.normal.e.b.class, "com.byted.broadcast.lite"))) {
            Iterator<com.bytedance.android.livesdk.gift.platform.business.normal.c.a> it = this.b.iterator();
            while (it.hasNext()) {
                com.bytedance.android.livesdk.gift.platform.business.normal.c.a aVar2 = (com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite");
                if (aVar2 != null && aVar2.a(a)) {
                    return;
                }
            }
        }
        if (this.c.containsKey(a.s())) {
            com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar = (com.bytedance.android.livesdk.gift.platform.business.normal.e.b) ZeusTransformUtils.preCheckCast(this.c.get(a.s()), com.bytedance.android.livesdk.gift.platform.business.normal.e.b.class, "com.byted.broadcast.lite");
            if (!bVar.f()) {
                if (a.f()) {
                    bVar.b(true);
                    bVar.b(a.g());
                    bVar.a(a.q());
                } else {
                    bVar.b(a);
                }
            } else {
                this.c.remove(bVar.s());
                if (!a.f() && a.b() != bVar.b()) {
                    b(a);
                }
            }
        } else if (!a.f()) {
            b(a);
        } else if (this.e != null && !bbVar.t()) {
            this.e.a(a.k(), a.g(), a.i(), a.q(), a.c());
        }
        e();
    }

    private boolean a(com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar) {
        return bVar.k() != null && TextUtils.equals(bVar.k().getId(), ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
    }

    private void b(com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar) {
        if (a(bVar)) {
            this.d.add(0, bVar);
        } else {
            this.d.add(bVar);
        }
        this.c.put(bVar.s(), bVar);
        d();
    }

    private void d() {
        com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar;
        if (this.d.size() > this.f) {
            bVar = (com.bytedance.android.livesdk.gift.platform.business.normal.e.b) ZeusTransformUtils.preCheckCast(this.d.get(0), com.bytedance.android.livesdk.gift.platform.business.normal.e.b.class, "com.byted.broadcast.lite");
            Iterator<com.bytedance.android.livesdk.gift.platform.business.normal.e.b> it = this.d.iterator();
            while (it.hasNext()) {
                com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar2 = (com.bytedance.android.livesdk.gift.platform.business.normal.e.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.e.b.class, "com.byted.broadcast.lite");
                if (bVar2.k() == null || !TextUtils.equals(bVar2.k().getId(), ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
                    bVar = bVar2;
                    break;
                }
            }
        } else {
            bVar = null;
        }
        if (bVar == null || !this.d.contains(bVar)) {
            return;
        }
        this.c.remove(bVar.s());
        this.d.remove(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.d.isEmpty()) {
            Iterator<com.bytedance.android.livesdk.gift.platform.business.normal.c.a> it = this.b.iterator();
            while (it.hasNext()) {
                com.bytedance.android.livesdk.gift.platform.business.normal.c.a aVar = (com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite");
                if (aVar.c()) {
                    aVar.e();
                }
            }
            return;
        }
        com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar = (com.bytedance.android.livesdk.gift.platform.business.normal.e.b) ZeusTransformUtils.preCheckCast(this.d.get(0), com.bytedance.android.livesdk.gift.platform.business.normal.e.b.class, "com.byted.broadcast.lite");
        Iterator<com.bytedance.android.livesdk.gift.platform.business.normal.c.a> it2 = this.b.iterator();
        while (it2.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.normal.c.a aVar2 = (com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite");
            if (aVar2.c()) {
                this.d.remove(bVar);
                this.c.remove(bVar.s());
                aVar2.b(bVar);
                return;
            }
        }
    }

    public void b() {
        Map<String, com.bytedance.android.livesdk.gift.platform.business.normal.e.b> map = this.c;
        if (map != null) {
            map.clear();
        }
        List<com.bytedance.android.livesdk.gift.platform.business.normal.e.b> list = this.d;
        if (list != null) {
            list.clear();
        }
        List<com.bytedance.android.livesdk.gift.platform.business.normal.c.a> list2 = this.b;
        if (list2 != null) {
            Iterator<com.bytedance.android.livesdk.gift.platform.business.normal.c.a> it = list2.iterator();
            while (it.hasNext()) {
                ((com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite")).e();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.clear();
        this.d.clear();
        Iterator<com.bytedance.android.livesdk.gift.platform.business.normal.c.a> it = this.b.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.normal.c.a aVar = (com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite");
            aVar.a();
            aVar.e();
        }
    }
}

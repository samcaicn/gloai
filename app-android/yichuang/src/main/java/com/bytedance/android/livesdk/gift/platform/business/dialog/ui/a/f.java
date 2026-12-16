package com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Set;

/* compiled from: GiftPanel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f extends a<com.bytedance.android.livesdk.gift.model.c> {
    public f(com.bytedance.android.livesdk.gift.model.c cVar) {
        super(1, cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(int i, com.bytedance.android.livesdk.gift.model.c cVar) {
        super(i, cVar);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public long s() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).d();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public int a() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).e();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public long b() {
        if (g()) {
            return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).u();
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public boolean c() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).f();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public boolean d() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).g();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public boolean e() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).h();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public boolean f() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).j();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public boolean g() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).getType() == 10 && ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).u() > 0;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public String m() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).a();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public int n() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).l();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public String o() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).c();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public int p() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).m();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public ImageModel q() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).n();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public ImageModel r() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).b();
    }

    public com.bytedance.android.livesdk.gift.model.c E() {
        return (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public boolean h() {
        return (((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).getType() == 1 || ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).getType() == 5 || ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).getType() == 10 || ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).getType() == 12) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public boolean i() {
        return (TextUtils.isEmpty(((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).s()) || ((Set) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.J.getValue(), Set.class, "com.byted.broadcast.lite")).contains(Long.valueOf(((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).d()))) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public String j() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).s();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public boolean k() {
        return (TextUtils.isEmpty(((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).t()) || ((Set) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.K.getValue(), Set.class, "com.byted.broadcast.lite")).contains(String.valueOf(((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).d()))) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public String l() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).t();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public boolean u() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).G();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public String v() {
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).H();
    }
}

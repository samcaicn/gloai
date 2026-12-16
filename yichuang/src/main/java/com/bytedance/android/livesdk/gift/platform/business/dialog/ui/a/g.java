package com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Set;

/* compiled from: PropPanel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g extends a<Prop> {
    private static int a(long j) {
        if (j == 4) {
            return 9;
        }
        return j == 9 ? 14 : 2;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public boolean f() {
        return false;
    }

    public g(Prop prop) {
        super(a(prop.propType), prop);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public int a() {
        return ((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).diamond;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public long s() {
        return ((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).id;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public String m() {
        return ((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).name;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public String o() {
        return ((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).description;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public ImageModel r() {
        return ((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).icon;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public ImageModel q() {
        return ((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).labelIcon;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public int n() {
        if (((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).gift == null) {
            return super.n();
        }
        return ((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).gift.l();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public int p() {
        if (((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).gift == null) {
            return super.p();
        }
        return ((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).gift.m();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public boolean h() {
        if (((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).gift != null) {
            return (((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).gift.getType() == 1 || ((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).gift.getType() == 5) ? false : true;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public boolean c() {
        if (((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).gift == null) {
            return false;
        }
        return ((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).gift.f();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public boolean d() {
        if (((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).gift == null) {
            return false;
        }
        return ((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).gift.g();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public boolean e() {
        return c();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public ImageModel t() {
        return ((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).diamondLabel;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public boolean i() {
        return (TextUtils.isEmpty(((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).manual) || ((Set) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.J.getValue(), Set.class, "com.byted.broadcast.lite")).contains(Long.valueOf(((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).id))) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public String j() {
        return ((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).manual;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public boolean k() {
        return (TextUtils.isEmpty(((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).guideUrl) || ((Set) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.K.getValue(), Set.class, "com.byted.broadcast.lite")).contains(String.valueOf(((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).id))) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a
    public String l() {
        return ((Prop) ZeusTransformUtils.preCheckCast(y(), Prop.class, "com.byted.broadcast.lite")).guideUrl;
    }
}

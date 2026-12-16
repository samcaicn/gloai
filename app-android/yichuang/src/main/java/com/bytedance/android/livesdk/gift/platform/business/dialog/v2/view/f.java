package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.ab;
import kotlin.jvm.functions.Function0;

/* compiled from: DefaultPropViewHolderNew.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f extends c {
    private Prop l;
    private TextView m;

    public f(View view, r rVar) {
        super(view, rVar);
        this.m = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.prop_count, "id", "prop_count")), TextView.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        if (ZeusTransformUtils.instanceOf(bVar.y(), Prop.class)) {
            this.l = (Prop) ZeusTransformUtils.preCheckCast(bVar.y(), Prop.class, "com.byted.broadcast.lite");
            if (com.bytedance.android.livesdk.gift.util.a.a().q() != null && ((Map) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.a().q().c(), Map.class, "com.byted.broadcast.lite")).containsKey(Long.valueOf(this.l.id))) {
                this.l.nextExpire = ((Long) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.a().q().c(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(this.l.id)), Long.class, "com.byted.broadcast.lite")).longValue();
            }
        }
        super.a(bVar);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c
    boolean c() {
        Prop prop = this.l;
        return (prop == null || prop.gift == null || !this.l.gift.f()) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c
    int f() {
        Prop prop = this.l;
        if (prop == null) {
            return 0;
        }
        a(prop);
        return this.l.diamond;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c
    public void c(boolean z) {
        super.c(z);
        UIUtils.setViewVisibility(this.m, z ? 8 : 0);
    }

    private void a(Prop prop) {
        boolean z;
        this.m.setText(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_num, "string", "ttlive_live_gift_prop_num"), Integer.valueOf(prop.count)));
        this.m.setVisibility(0);
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (this.l.nextExpire > 0) {
            z = this.l.nextExpire - ((System.currentTimeMillis() / 1000) + this.l.getNowTimeDiff()) <= 0;
            this.f.b(this.l.nextExpire, this.l.getNowTimeDiff(), new Function0() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$f$U9pkLXarnprAkekIdvNzbZsdQ_E
                public final Object invoke() {
                    ab q;
                    q = f.this.q();
                    return q;
                }
            });
            this.f.setVisibility(0);
        } else {
            this.f.setVisibility(8);
            z = false;
        }
        if (prop.count <= 0 || z) {
            this.b.setAlpha(0.32f);
            this.e = false;
        } else {
            this.b.setAlpha(1.0f);
            this.e = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ab q() {
        this.b.setAlpha(0.32f);
        this.e = false;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c
    public void l() {
        if (this.c.c()) {
            super.l();
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_prop_count_error_title, "string", "ttlive_live_prop_count_error_title"));
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c
    boolean k() {
        return i() && !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.al.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c
    public void h() {
        super.h();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c
    boolean m() {
        return this.e;
    }

    public void b(int i) {
        Prop prop = this.l;
        if (prop != null) {
            prop.count = i;
            this.m.setText(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_num, "string", "ttlive_live_gift_prop_num"), Integer.valueOf(this.l.count)));
            this.m.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c
    public void o() {
        Prop prop = this.l;
        if (prop != null) {
            if (prop.count > 0) {
                this.l.count--;
            }
            this.m.setText(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_num, "string", "ttlive_live_gift_prop_num"), Integer.valueOf(this.l.count)));
            this.m.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c
    void j() {
        com.bytedance.android.livesdk.ao.b.al.setValue(true);
    }
}

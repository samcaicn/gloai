package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AirdropDefaultPropViewHolderNew.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends b {
    private TextView j;

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b
    boolean g() {
        return false;
    }

    public c(View view, com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i iVar) {
        super(view, iVar);
        this.j = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.prop_count, "id", "prop_count")), TextView.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b
    boolean a() {
        return ZeusTransformUtils.instanceOf(this.h.y(), Prop.class) && ((Prop) ZeusTransformUtils.preCheckCast(this.h.y(), Prop.class, "com.byted.broadcast.lite")).gift != null && ((Prop) ZeusTransformUtils.preCheckCast(this.h.y(), Prop.class, "com.byted.broadcast.lite")).gift.f();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b
    int d() {
        if (!ZeusTransformUtils.instanceOf(this.h.y(), Prop.class)) {
            return 0;
        }
        Prop prop = (Prop) ZeusTransformUtils.preCheckCast(this.h.y(), Prop.class, "com.byted.broadcast.lite");
        a(prop);
        return prop.diamond;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b
    public void c(boolean z) {
        super.c(z);
        UIUtils.setViewVisibility(this.j, z ? 8 : 0);
    }

    private void a(Prop prop) {
        boolean z;
        String quantityString;
        this.j.setText(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_num, "string", "ttlive_live_gift_prop_num"), Integer.valueOf(prop.count)));
        this.j.setVisibility(0);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return;
        }
        if (prop.nextExpire > 0) {
            long currentTimeMillis = prop.nextExpire - ((System.currentTimeMillis() / 1000) + prop.getNowTimeDiff());
            if (currentTimeMillis <= 0) {
                quantityString = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_tip_count_down, "string", "ttlive_live_gift_prop_tip_count_down"), "00:00");
                z = true;
            } else {
                if (currentTimeMillis < 3600) {
                    quantityString = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_tip_count_down, "string", "ttlive_live_gift_prop_tip_count_down"), br.a(currentTimeMillis));
                    this.f.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_tip_count_down, "string", "ttlive_live_gift_prop_tip_count_down"), currentTimeMillis, 0L);
                } else if (currentTimeMillis < 86400) {
                    int i = (int) (currentTimeMillis / 3600);
                    quantityString = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getQuantityString(ZeusTransformUtils.mapRes(R.plurals.ttlive_live_gift_prop_tip_hour, "plurals", "ttlive_live_gift_prop_tip_hour"), i, Integer.valueOf(i));
                } else {
                    int i2 = (int) (currentTimeMillis / 86400);
                    quantityString = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getQuantityString(ZeusTransformUtils.mapRes(R.plurals.ttlive_live_gift_prop_tip_day, "plurals", "ttlive_live_gift_prop_tip_day"), i2, Integer.valueOf(i2));
                }
                z = false;
            }
            this.f.setText(quantityString);
            this.f.setVisibility(0);
        } else {
            this.f.setVisibility(8);
            z = false;
        }
        if (prop.count <= 0 || z) {
            this.e.setAlpha(0.32f);
            this.g = false;
        } else {
            this.e.setAlpha(1.0f);
            this.g = true;
        }
    }

    private void m() {
        if (ZeusTransformUtils.instanceOf(this.h.y(), Prop.class)) {
            Prop prop = (Prop) ZeusTransformUtils.preCheckCast(this.h.y(), Prop.class, "com.byted.broadcast.lite");
            int k = this.c.k();
            if (prop.count - k >= 0) {
                prop.count -= k;
            }
            a(prop);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b
    public void h() {
        super.h();
        m();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b
    void a(View view) {
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_not_support_prop_toast, "string", "ttlive_live_not_support_prop_toast"));
        this.d.setVisibility(8);
        this.e.setVisibility(0);
        ObjectAnimator.ofPropertyValuesHolder(this.e, PropertyValuesHolder.ofKeyframe(View.TRANSLATION_X, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, -20.0f), Keyframe.ofFloat(0.26f, 20.0f), Keyframe.ofFloat(0.42f, -20.0f), Keyframe.ofFloat(0.58f, 20.0f), Keyframe.ofFloat(0.74f, -20.0f), Keyframe.ofFloat(0.9f, 20.0f), Keyframe.ofFloat(1.0f, 0.0f))).setDuration(500L).start();
        this.c.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(18, null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b
    public void f() {
        super.f();
        m();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b
    boolean i() {
        return this.g;
    }
}

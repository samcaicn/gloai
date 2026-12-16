package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.ComboTarget;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.core.ui.SpecialCombView;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BaseGiftPanelViewHolderV1.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a<T extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a> extends b<T> {
    private HSImageView k;
    private ImageView l;
    private View m;
    private View n;
    private View o;
    private SpecialCombView p;
    private ComboTarget q;

    public a(View view, r rVar) {
        super(view, rVar);
        this.m = view.findViewById(ZeusTransformUtils.mapRes(R.id.select, "id", "select"));
        this.n = view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_layout, "id", "gift_layout"));
        this.l = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.diamond_iv, "id", "diamond_iv")), ImageView.class, "com.byted.broadcast.lite");
        this.k = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.diamond_label, "id", "diamond_label")), HSImageView.class, "com.byted.broadcast.lite");
        this.o = view.findViewById(ZeusTransformUtils.mapRes(R.id.base_gift_layout, "id", "base_gift_layout"));
        DiamondConfig diamondConfig = (DiamondConfig) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND_V1, DiamondConfig.h()), DiamondConfig.class, "com.byted.broadcast.lite");
        if (diamondConfig.getB() == 2) {
            l.a(this.l, diamondConfig.getD());
        } else if (diamondConfig.getC() != 0) {
            this.l.setImageResource(diamondConfig.getC());
        }
        ((ImageView) ZeusTransformUtils.preCheckCast(this.o, ImageView.class, "com.byted.broadcast.lite")).setImageResource(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_SELECTED_IMAGE_BG, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_gift_selected, "drawable", "ttlive_bg_gift_selected"))), Integer.class, "com.byted.broadcast.lite")).intValue());
        this.p = (SpecialCombView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.send_repeat_special_comb_view, "id", "send_repeat_special_comb_view")), SpecialCombView.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.b, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        String str;
        super.a(bVar);
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a aVar = ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class) ? (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite") : null;
        if (aVar == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(aVar.y(), com.bytedance.android.livesdk.gift.model.c.class) && ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(aVar.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).getType() == 9) {
            this.d.setVisibility(8);
            this.e.setVisibility(8);
        } else if (((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).b()) {
            this.e.setVisibility(0);
            if (aVar.g()) {
                this.d.setText(String.valueOf(aVar.b()));
                this.e.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_golden_bean, "drawable", "ttlive_ic_golden_bean"));
            } else {
                this.d.setText(String.valueOf(aVar.a()));
            }
        } else {
            DiamondConfig diamondConfig = (DiamondConfig) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND_V1, DiamondConfig.h()), DiamondConfig.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(aVar.y(), com.bytedance.android.livesdk.gift.model.c.class) && ((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).a((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(aVar.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite"))) {
                str = aVar.a() + diamondConfig.getG();
            } else {
                str = aVar.a() + diamondConfig.getE();
            }
            this.d.setText(str);
            this.e.setVisibility(8);
        }
        this.k.setVisibility(8);
        if (aVar.t() != null && Lists.notEmpty(aVar.t().getUrls())) {
            this.k.setVisibility(0);
            x.a(this.k, aVar.t(), new z.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.a.1
                public void a(ImageModel imageModel) {
                }

                public void a(ImageModel imageModel, int i, int i2, boolean z) {
                    ViewGroup.LayoutParams layoutParams = a.this.k.getLayoutParams();
                    layoutParams.width = (int) (layoutParams.height * (i / i2));
                    a.this.k.setLayoutParams(layoutParams);
                    a.this.k.setVisibility(0);
                }

                public void a(ImageModel imageModel, Exception exc) {
                    a.this.k.setVisibility(8);
                }
            });
        }
        this.m.setVisibility(8);
        if (aVar.c() && ((aVar.q() == null || TextUtils.isEmpty(aVar.q().getUri())) && ((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).a())) {
            this.m.setVisibility(0);
            this.m.setBackgroundResource(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_CONTINUED_ICON, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_gift_continued_i18n, "drawable", "ttlive_bg_gift_continued_i18n"))), Integer.class, "com.byted.broadcast.lite")).intValue());
        }
        if (!aVar.u()) {
            a(aVar.w());
        }
        if (aVar.x() && !aVar.f() && ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).isDownloaded(aVar.r())) {
            this.g.setAlpha(0.32f);
        } else {
            this.g.setAlpha(1.0f);
        }
        if (this.q == null) {
            this.q = new ComboTarget(this.p, this.o);
        }
        this.q.hideAll();
        if (aVar.u()) {
            this.itemView.setAlpha(0.4f);
        } else {
            this.itemView.setAlpha(1.0f);
        }
    }

    public void a(boolean z) {
        if (this.n == null) {
            return;
        }
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_SELECTED_IMAGE_BG, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_gift_selected, "drawable", "ttlive_bg_gift_selected"))), Integer.class, "com.byted.broadcast.lite")).intValue();
        View view = this.n;
        if (!z) {
            intValue = 0;
        }
        view.setBackgroundResource(intValue);
    }
}

package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SimpleGiftViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class n extends b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> {
    protected com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b g;
    protected HSImageView h;
    protected TextView k;

    public n(View view) {
        super(view);
        this.h = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_image, "id", "gift_image")), HSImageView.class, "com.byted.broadcast.lite");
        this.k = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_name, "id", "gift_name")), TextView.class, "com.byted.broadcast.lite");
        view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$0SVC2pm7mqQD3h4uMz627Xnu7qE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                n.this.a(view2);
            }
        });
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void a(final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        if (bVar == null) {
            return;
        }
        this.g = bVar;
        HSImageView hSImageView = this.h;
        if (hSImageView != null) {
            com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DEFAULT_ICON, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_gift, "drawable", "ttlive_ic_default_gift"))), Integer.class, "com.byted.broadcast.lite")).intValue();
            aVar.b(intValue);
            aVar.c(intValue);
            x.a(this.h, bVar.r(), new z.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n.1
                public void a(ImageModel imageModel) {
                }

                public void a(ImageModel imageModel, int i, int i2, boolean z) {
                    if (bVar.a == 1) {
                        com.bytedance.android.livesdk.gift.platform.core.h.a(bVar.s(), imageModel.getUri());
                    }
                }

                public void a(ImageModel imageModel, Exception exc) {
                    if (bVar.a == 1) {
                        com.bytedance.android.livesdk.gift.platform.core.h.a(bVar.s(), imageModel.getUri(), exc.getMessage());
                    }
                }
            });
        }
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(bVar.m());
        }
    }

    public void a(View view) {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
        if (bVar == null || bVar.w()) {
            return;
        }
        if (this.j != null) {
            this.j.a(this.g);
        } else {
            com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.l(this.g, b.a.NORMAL_SELECTED, false, false));
        }
    }
}

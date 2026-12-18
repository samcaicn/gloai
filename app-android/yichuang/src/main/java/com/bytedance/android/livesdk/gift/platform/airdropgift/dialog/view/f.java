package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view;

import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AirdropSimpleGiftViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f extends g<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> {
    private HSImageView a;
    private TextView b;
    protected com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b h;

    public f(View view) {
        super(view);
        this.a = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_image, "id", "gift_image")), HSImageView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_name, "id", "gift_name")), TextView.class, "com.byted.broadcast.lite");
        view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.-$$Lambda$7nx7QXayujAcL2Qh7eXHWTQs8o8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                glide.this.b(view2);
            }
        });
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.g
    public void a(final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        if (bVar == null) {
            return;
        }
        this.h = bVar;
        HSImageView hSImageView = this.a;
        if (hSImageView != null) {
            com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DEFAULT_ICON, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_gift, "drawable", "ttlive_ic_default_gift"))), Integer.class, "com.byted.broadcast.lite")).intValue();
            aVar.b(intValue);
            aVar.c(intValue);
            x.a(this.a, bVar.r(), new z.a() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.f.1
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
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(bVar.m());
        }
    }

    public void b(View view) {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.h;
        if (bVar == null || bVar.w() || this.i == null) {
            return;
        }
        this.i.a(this.h);
    }
}

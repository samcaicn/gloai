package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.action.ActionManager;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.core.utils.h;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BasePanelViewHolderV1.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class b<T extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> extends com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> {
    protected final Context a;
    protected r b;
    protected TextView c;
    protected TextView d;
    protected ImageView e;
    HSImageView f;
    View g;
    ImageView h;
    private final float k;

    public b(View view, r rVar) {
        super(view);
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.a = wrapperContext;
        this.g = view;
        this.c = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name")), TextView.class, "com.byted.broadcast.lite");
        this.f = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.cover, "id", "cover")), HSImageView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.diamond, "id", "diamond")), TextView.class, "com.byted.broadcast.lite");
        this.e = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.diamond_iv, "id", "diamond_iv")), ImageView.class, "com.byted.broadcast.lite");
        this.h = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.left_logo, "id", "left_logo")), ImageView.class, "com.byted.broadcast.lite");
        this.b = rVar;
        this.k = UIUtils.dip2Px(wrapperContext, 13.0f);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void a(final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        this.e.setVisibility(8);
        this.c.setTextColor(((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).a(bVar.n()));
        this.c.setText(bVar.m());
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_SPLIT_NAME, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            h.a(this.c, bVar.m());
        }
        this.d.setTextColor(((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).b(bVar.p()));
        if (bVar != null && !TextUtils.isEmpty(bVar.o())) {
            this.d.setText(bVar.o());
        }
        if (bVar.q() != null && !TextUtils.isEmpty(bVar.q().getUri())) {
            this.h.setVisibility(0);
            l.a(this.h, bVar.q(), new z.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.b.1
                public void a(ImageModel imageModel) {
                }

                public void a(ImageModel imageModel, Exception exc) {
                }

                public void a(ImageModel imageModel, int i, int i2, boolean z) {
                    if (i == 0 || i2 == 0) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams = b.this.h.getLayoutParams();
                    layoutParams.width = (int) (i * (b.this.k / i2));
                    b.this.h.setLayoutParams(layoutParams);
                }
            });
        } else {
            this.h.setVisibility(8);
        }
        com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(this.f.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DEFAULT_ICON, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_gift, "drawable", "ttlive_ic_default_gift"))), Integer.class, "com.byted.broadcast.lite")).intValue();
        aVar.b(intValue);
        aVar.c(intValue);
        x.a(this.f, bVar.r(), new z.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.b.2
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
        if (bVar.x()) {
            this.g.setAlpha(0.32f);
        } else {
            this.g.setAlpha(1.0f);
        }
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.-$$Lambda$b$oMFq7eXV0c1g1gSHPVdNKoGsbdM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.this.a(bVar, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar, View view) {
        if (bVar.u()) {
            if (TextUtils.isEmpty(bVar.v())) {
                return;
            }
            ActionManager.getInstance().action(bVar.v());
            return;
        }
        r rVar = this.b;
        if (rVar != null) {
            if (rVar.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(6, bVar)) && ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom(), (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        if (this.j != null) {
            this.j.a(bVar);
        }
    }
}

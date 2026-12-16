package com.bytedance.android.livesdk.gift.banner;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdk.widget.CountDownTextView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PopularCardViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends n {
    private TextView a;
    private TextView b;
    private LiveSendGiftAnimationView c;
    private View d;
    private CountDownTextView e;

    public d(View view) {
        super(view);
        this.a = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.diamond, "id", "diamond")), TextView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.prop_count, "id", "prop_count")), TextView.class, "com.byted.broadcast.lite");
        this.d = view.findViewById(ZeusTransformUtils.mapRes(R.id.container_view, "id", "container_view"));
        this.c = (LiveSendGiftAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.send_gift_animation_view, "id", "send_gift_animation_view")), LiveSendGiftAnimationView.class, "com.byted.broadcast.lite");
        this.e = (CountDownTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_operation, "id", "gift_operation")), CountDownTextView.class, "com.byted.broadcast.lite");
        view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.banner.-$$Lambda$PEbZ-mlPUFXUHw7iX-PLJL5kJAI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d.this.a(view2);
            }
        });
        this.c.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.banner.-$$Lambda$d$AKVz9K1N4PR6rxMbUaSODsqozJA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d.this.b(view2);
            }
        });
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        Context context;
        String str;
        int i;
        String str2;
        int color;
        super.a(bVar);
        if (bVar == null || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar.y(), Prop.class)) {
            a((Prop) ZeusTransformUtils.preCheckCast(bVar.y(), Prop.class, "com.byted.broadcast.lite"));
        }
        int color2 = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_base_gift_panel_diamond, "color", "ttlive_base_gift_panel_diamond"));
        if (ZeusTransformUtils.instanceOf(bVar.y(), Prop.class)) {
            Prop prop = (Prop) ZeusTransformUtils.preCheckCast(bVar.y(), Prop.class, "com.byted.broadcast.lite");
            if (prop.count <= 0) {
                str2 = context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_try_get_prop, "string", "ttlive_try_get_prop"));
                color = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_prop_try_to_get_tip_color, "color", "ttlive_prop_try_to_get_tip_color"));
            } else {
                str2 = prop.description;
                color = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_base_gift_panel_diamond, "color", "ttlive_base_gift_panel_diamond"));
            }
            i = color;
            str = str2;
        } else {
            str = "";
            i = color2;
        }
        this.a.setText(str);
        this.a.setTextColor(i);
        this.c.a(bVar.r(), str, i, context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_use, "string", "ttlive_use")), false);
        a(bVar.w());
    }

    private void a(Prop prop) {
        String quantityString;
        this.b.setText(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_num, "string", "ttlive_live_gift_prop_num"), Integer.valueOf(prop.count)));
        this.b.setVisibility(0);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return;
        }
        if (prop.nextExpire > 0) {
            long currentTimeMillis = prop.nextExpire - ((System.currentTimeMillis() / 1000) + prop.getNowTimeDiff());
            if (currentTimeMillis <= 0) {
                quantityString = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_tip_count_down, "string", "ttlive_live_gift_prop_tip_count_down"), "00:00");
            } else if (currentTimeMillis < 3600) {
                String string = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_tip_count_down, "string", "ttlive_live_gift_prop_tip_count_down"), br.a(currentTimeMillis));
                this.e.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_tip_count_down, "string", "ttlive_live_gift_prop_tip_count_down"), currentTimeMillis, 0L);
                quantityString = string;
            } else if (currentTimeMillis < 86400) {
                int i = (int) (currentTimeMillis / 3600);
                quantityString = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getQuantityString(ZeusTransformUtils.mapRes(R.plurals.ttlive_live_gift_prop_tip_hour, "plurals", "ttlive_live_gift_prop_tip_hour"), i, Integer.valueOf(i));
            } else {
                int i2 = (int) (currentTimeMillis / 86400);
                quantityString = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getQuantityString(ZeusTransformUtils.mapRes(R.plurals.ttlive_live_gift_prop_tip_day, "plurals", "ttlive_live_gift_prop_tip_day"), i2, Integer.valueOf(i2));
            }
            this.e.setText(quantityString);
            this.e.setVisibility(0);
        } else {
            this.e.setVisibility(8);
        }
        this.d.setAlpha(1.0f);
    }

    void a(boolean z) {
        if (z) {
            this.c.setVisibility(0);
            this.c.a(1.06f);
            this.d.setVisibility(8);
        } else {
            this.c.setVisibility(8);
            this.d.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(View view) {
        if (this.j != null) {
            this.j.b(this.g);
        } else {
            com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.m(this.g, 1, 0, 0));
        }
    }
}

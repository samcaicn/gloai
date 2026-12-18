package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g;
import com.bytedance.android.livesdk.gift.platform.core.manager.f;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdk.widget.CountDownTextView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.n;

/* compiled from: DefaultPropViewHolderV1.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends a<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a> {
    private final CountDownTextView k;
    private final TextView l;
    private View m;

    public d(View view) {
        super(view, null);
        this.l = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_gift_num, "id", "tv_gift_num")), TextView.class, "com.byted.broadcast.lite");
        CountDownTextView countDownTextView = (CountDownTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_time_tip_view, "id", "tv_time_tip_view")), CountDownTextView.class, "com.byted.broadcast.lite");
        this.k = countDownTextView;
        countDownTextView.setCountDownListener(new CountDownTextView.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.d.1
            public void a(TextView textView) {
                Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                glide.a().b(currentRoom != null ? currentRoom.getId() : 0L);
            }
        });
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.a, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.b, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        String quantityString;
        super.a(bVar);
        g gVar = ZeusTransformUtils.instanceOf(bVar, g.class) ? (g) ZeusTransformUtils.preCheckCast(bVar, g.class, "com.byted.broadcast.lite") : null;
        if (gVar == null) {
            return;
        }
        this.m = this.g.findViewById(ZeusTransformUtils.mapRes(R.id.content_container, "id", "content_container"));
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_PROP_SHOW_NUM, true), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.l.setVisibility(0);
            TextView textView = this.l;
            int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_num, "string", "ttlive_live_gift_prop_num");
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(((Prop) ZeusTransformUtils.preCheckCast(gVar.y(), Prop.class, "com.byted.broadcast.lite")).count < 0 ? 0 : ((Prop) ZeusTransformUtils.preCheckCast(gVar.y(), Prop.class, "com.byted.broadcast.lite")).count);
            textView.setText(an.a(mapRes, objArr));
        } else {
            this.l.setVisibility(8);
        }
        if (((Prop) ZeusTransformUtils.preCheckCast(gVar.y(), Prop.class, "com.byted.broadcast.lite")).nextExpire > 0) {
            long currentTimeMillis = ((Prop) ZeusTransformUtils.preCheckCast(gVar.y(), Prop.class, "com.byted.broadcast.lite")).nextExpire - ((System.currentTimeMillis() / 1000) + ((Prop) ZeusTransformUtils.preCheckCast(gVar.y(), Prop.class, "com.byted.broadcast.lite")).getNowTimeDiff());
            if (currentTimeMillis <= 0) {
                quantityString = ZeusTransformUtils.getResources(this.a, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_tip_count_down, "string", "ttlive_live_gift_prop_tip_count_down"), "00:00");
            } else if (currentTimeMillis < 3600) {
                String string = ZeusTransformUtils.getResources(this.a, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_tip_count_down, "string", "ttlive_live_gift_prop_tip_count_down"), br.a(currentTimeMillis));
                this.k.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_tip_count_down, "string", "ttlive_live_gift_prop_tip_count_down"), currentTimeMillis, 0L);
                quantityString = string;
            } else if (currentTimeMillis < 86400) {
                int i = (int) (currentTimeMillis / 3600);
                quantityString = ZeusTransformUtils.getResources(this.a, "com.byted.broadcast.lite").getQuantityString(ZeusTransformUtils.mapRes(R.plurals.ttlive_live_gift_prop_tip_hour, "plurals", "ttlive_live_gift_prop_tip_hour"), i, Integer.valueOf(i));
            } else {
                int i2 = (int) (currentTimeMillis / 86400);
                quantityString = ZeusTransformUtils.getResources(this.a, "com.byted.broadcast.lite").getQuantityString(ZeusTransformUtils.mapRes(R.plurals.ttlive_live_gift_prop_tip_day, "plurals", "ttlive_live_gift_prop_tip_day"), i2, Integer.valueOf(i2));
            }
            this.k.setText(quantityString);
            if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_PROP_FIX_TEXT, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                a(quantityString);
            }
            this.k.setVisibility(0);
        } else {
            this.k.setVisibility(4);
        }
        this.d.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_hs_s5_60, "color", "ttlive_hs_s5_60")));
        if (((Prop) ZeusTransformUtils.preCheckCast(gVar.y(), Prop.class, "com.byted.broadcast.lite")).propType == 4) {
            if (((Prop) ZeusTransformUtils.preCheckCast(gVar.y(), Prop.class, "com.byted.broadcast.lite")).count <= 0) {
                this.d.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_try_get_prop, "string", "ttlive_try_get_prop")));
                this.d.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_prop_try_to_get_tip_color, "color", "ttlive_prop_try_to_get_tip_color")));
            } else {
                this.d.setText(gVar.o());
            }
            this.e.setVisibility(8);
        } else {
            n<String, Boolean> a = ((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).a(gVar);
            if (((Boolean) ZeusTransformUtils.preCheckCast(a.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.d.setText((CharSequence) ZeusTransformUtils.preCheckCast(a.a(), CharSequence.class, "com.byted.broadcast.lite"));
                this.e.setVisibility(8);
            }
        }
        if (((Prop) ZeusTransformUtils.preCheckCast(gVar.y(), Prop.class, "com.byted.broadcast.lite")).propType != 4 && ((Prop) ZeusTransformUtils.preCheckCast(gVar.y(), Prop.class, "com.byted.broadcast.lite")).count <= 0) {
            this.m.setAlpha(0.32f);
            this.g.setEnabled(false);
        } else {
            this.m.setAlpha(1.0f);
            this.g.setEnabled(true);
        }
        a(gVar);
    }

    private void a(g gVar) {
        if (((Prop) ZeusTransformUtils.preCheckCast(gVar.y(), Prop.class, "com.byted.broadcast.lite")).propType == 4) {
            HashMap hashMap = new HashMap();
            hashMap.put("cards_left", String.valueOf(((Prop) ZeusTransformUtils.preCheckCast(gVar.y(), Prop.class, "com.byted.broadcast.lite")).count));
            h.a().a("popular_card_show", hashMap, new Object[]{Room.class});
        }
    }

    private void a(String str) {
        if (this.g.getWidth() <= 0) {
            return;
        }
        int width = (this.g.getWidth() - this.k.getPaddingLeft()) - this.k.getPaddingRight();
        float textSize = this.k.getTextSize();
        TextPaint paint = this.k.getPaint();
        while (paint.measureText(str) > width) {
            textSize -= 1.0f;
            paint.setTextSize(textSize);
        }
        this.k.setTextSize(textSize / ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.k.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDisplayMetrics().scaledDensity);
    }

    public void a(int i) {
        this.l.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_num, "string", "ttlive_live_gift_prop_num"), new Object[]{Integer.valueOf(Math.max(i, 0))}));
    }
}

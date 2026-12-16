package com.bytedance.android.livesdk.gift.effect.entry.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ag;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: EcomEnterTrayView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends LinearLayout {
    private TextView a;
    private HSImageView b;

    public c(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    public c(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    public c(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        a();
    }

    private void a() {
        inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_ecom_tray_view, "layout", "ttlive_ecom_tray_view"), this);
        this.a = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_ecom_content, "id", "tv_ecom_content")), TextView.class, "com.byted.broadcast.lite");
        this.b = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_ecom_icon, "id", "iv_ecom_icon")), HSImageView.class, "com.byted.broadcast.lite");
        setGravity(16);
    }

    public void a(com.bytedance.android.livesdk.gift.effect.entry.e.b bVar) {
        if (bVar == null) {
            return;
        }
        setTextContent(bVar);
        setEcomIcon(bVar);
        setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_ecom_barrage, "drawable", "ttlive_bg_ecom_barrage"));
    }

    private void setTextContent(com.bytedance.android.livesdk.gift.effect.entry.e.b bVar) {
        String string;
        String string2 = TextUtils.isEmpty(bVar.g()) ? ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_ecom_go_shopping, "string", "ttlive_ecom_go_shopping")) : bVar.g();
        if (bVar.p() == 1) {
            string = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_ecom_shopping_barrage_simple, "string", "ttlive_ecom_shopping_barrage_simple"), bVar.b(), string2);
        } else {
            string = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_ecom_shopping_barrage, "string", "ttlive_ecom_shopping_barrage"), bVar.b(), ag.a(bVar.p()), string2);
        }
        this.a.setText(string);
    }

    private void setEcomIcon(com.bytedance.android.livesdk.gift.effect.entry.e.b bVar) {
        if (TextUtils.isEmpty(bVar.q())) {
            this.b.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_ecom_barrage, "drawable", "ttlive_icon_ecom_barrage"));
        } else {
            l.a(this.b, bVar.q());
        }
    }
}

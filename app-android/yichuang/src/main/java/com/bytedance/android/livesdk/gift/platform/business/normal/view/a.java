package com.bytedance.android.livesdk.gift.platform.business.normal.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.core.strategy.c;
import com.bytedance.android.livesdk.widget.GradientTextView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BaseGiftView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends ConstraintLayout {
    private View a;
    private ImageView b;
    private ImageView c;
    private ImageView d;
    private ImageView e;
    private TextView f;
    private TextView g;
    private TextView h;
    private int i;
    private com.bytedance.android.livesdk.gift.effect.a.a j;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r0 = r2.getLayoutResource()
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r0, r2, r1)
            r2.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.normal.view.a.<init>(android.content.Context):void");
    }

    private int getLayoutResource() {
        int i;
        String str;
        if (com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            i = R.layout.ttlive_view_base_gift_rtl;
            str = "ttlive_view_base_gift_rtl";
        } else {
            i = R.layout.ttlive_view_base_gift;
            str = "ttlive_view_base_gift";
        }
        return ZeusTransformUtils.mapRes(i, "layout", str);
    }

    private void b() {
        this.a = findViewById(ZeusTransformUtils.mapRes(R.id.base_gift_body, "id", "base_gift_body"));
        this.b = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.user_avatar_iv, "id", "user_avatar_iv")), ImageView.class, "com.byted.broadcast.lite");
        this.c = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.user_avatar_board_iv, "id", "user_avatar_board_iv")), ImageView.class, "com.byted.broadcast.lite");
        this.d = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.honor_icon_iv, "id", "honor_icon_iv")), ImageView.class, "com.byted.broadcast.lite");
        this.e = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.gift_icon_iv, "id", "gift_icon_iv")), ImageView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.user_name_tv, "id", "user_name_tv")), TextView.class, "com.byted.broadcast.lite");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.gift_description_tv, "id", "gift_description_tv")), TextView.class, "com.byted.broadcast.lite");
        this.h = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.group_count_tv, "id", "group_count_tv")), TextView.class, "com.byted.broadcast.lite");
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_NORMAL_GIFT_ENABLE_TRAY_GRADIENT, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && ZeusTransformUtils.instanceOf(this.h, GradientTextView.class)) {
            ((GradientTextView) ZeusTransformUtils.preCheckCast(this.h, GradientTextView.class, "com.byted.broadcast.lite")).setColorList(new int[]{ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_comb_text_start_color, "color", "ttlive_gift_anim_comb_text_start_color")), ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_comb_text_end_color, "color", "ttlive_gift_anim_comb_text_end_color"))});
        }
    }

    public void setDrawingCacheListener(com.bytedance.android.livesdk.gift.effect.a.a aVar) {
        this.j = (com.bytedance.android.livesdk.gift.effect.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.gift.effect.a.a.class, "com.byted.broadcast.lite");
    }

    public void setOrientation(int i) {
        this.i = i;
    }

    public void setUI(com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar) {
        String nickName;
        int a;
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_VIDEO_GIFT_ENABLE_DISPLAY_USER_NAME, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            nickName = bVar.k().displayId;
        } else {
            nickName = bVar.k().getNickName();
        }
        TextView textView = this.f;
        if (TextUtils.isEmpty(nickName)) {
            nickName = "";
        }
        textView.setText(nickName);
        if (bVar.q() != null && bVar.q().m() != null) {
            this.g.setText(e.a(bVar.q().m(), bVar.j()));
        } else {
            this.g.setText(TextUtils.isEmpty(bVar.j()) ? "" : bVar.j());
        }
        if (bVar.a() > 1) {
            this.h.setText(String.valueOf(bVar.a()));
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        if (bVar.k() != null && bVar.k().getAvatarThumb() != null) {
            a(this.b, bVar.k().getAvatarThumb());
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_SHOW_HONOR_ICON, true), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && bVar.k() != null && bVar.k().getUserHonor() != null) {
            a(this.d, bVar.k().getUserHonor().e());
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_SHOW_AVATAR_BORDER, true), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && bVar.k() != null && bVar.k().getBorder() != null && bVar.k().getBorder().a() != null) {
            a(this.c, bVar.k().getBorder().a());
        }
        if (bVar.e() != null) {
            a(this.e, bVar.e(), false);
        }
        if (com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            a = c.CC.a().b(bVar.o() * bVar.a());
        } else {
            a = c.CC.a().a(bVar.o() * bVar.a());
        }
        this.a.setBackgroundResource(a);
        invalidate();
    }

    public void a() {
        this.f.setText("");
        this.g.setText("");
        this.h.setVisibility(8);
        this.b.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
        this.d.setImageResource(0);
        this.c.setImageResource(0);
        this.e.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_gift, "drawable", "ttlive_ic_default_gift"));
    }

    private void a(ImageView imageView, ImageModel imageModel) {
        a(imageView, imageModel, true);
    }

    private void a(final ImageView imageView, ImageModel imageModel, final boolean z) {
        ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap(imageModel, new IHostFrescoHelper.GetBitmapCallBack() { // from class: com.bytedance.android.livesdk.gift.platform.business.normal.view.a.1
            @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
            public void fail(IHostFrescoHelper.BitmapDataSource bitmapDataSource) {
            }

            @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
            public void onNewResultImpl(Bitmap bitmap) {
                if (bitmap == null) {
                    return;
                }
                Bitmap a = z ? com.bytedance.android.livesdk.gift.effect.c.a.a.a(bitmap) : com.bytedance.android.livesdk.gift.effect.c.a.a.b(bitmap);
                if (a == null || a.isRecycled()) {
                    return;
                }
                imageView.setImageBitmap(a);
                a.this.invalidate();
                if (a.this.j != null) {
                    a.this.j.updateDrawingCache(a.this);
                }
            }
        });
    }
}

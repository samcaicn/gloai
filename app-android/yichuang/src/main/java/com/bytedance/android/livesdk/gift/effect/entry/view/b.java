package com.bytedance.android.livesdk.gift.effect.entry.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.utils.g;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BaseEnterView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends LinearLayout {
    private HSImageView a;
    private TextView b;
    private TextView c;
    private ImageView d;
    private View e;
    private com.bytedance.android.livesdk.gift.effect.a.a f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(android.content.Context r3) {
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
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.effect.entry.view.b.<init>(android.content.Context):void");
    }

    private int getLayoutResource() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_base_enter, "layout", "ttlive_view_base_enter");
    }

    private void a() {
        this.e = findViewById(ZeusTransformUtils.mapRes(R.id.base_enter_body, "id", "base_enter_body"));
        this.a = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.honor_iv, "id", "honor_iv")), HSImageView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.user_name_tv, "id", "user_name_tv")), TextView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.description_tv, "id", "description_tv")), TextView.class, "com.byted.broadcast.lite");
        this.d = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.star_iv, "id", "star_iv")), ImageView.class, "com.byted.broadcast.lite");
    }

    public void setDrawingCacheListener(com.bytedance.android.livesdk.gift.effect.a.a aVar) {
        this.f = (com.bytedance.android.livesdk.gift.effect.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.gift.effect.a.a.class, "com.byted.broadcast.lite");
    }

    public void setUI(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        int i = aVar.i();
        a(i, aVar.b());
        if (i == 0) {
            this.e.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_user_entry_level_top, "drawable", "ttlive_bg_user_entry_level_top"));
            this.d.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_star_white, "drawable", "ttlive_ic_star_white"));
        } else if (i == 2) {
            this.e.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_user_entry_level_high, "drawable", "ttlive_bg_user_entry_level_high"));
            this.d.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_star_gold, "drawable", "ttlive_ic_star_gold"));
        } else {
            this.e.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_user_entry_level_mid, "drawable", "ttlive_bg_user_entry_level_mid"));
            this.d.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_star_white, "drawable", "ttlive_ic_star_white"));
        }
        if (i == 0) {
            this.a.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_user_entry_top_10_cn, "drawable", "ttlive_ic_user_entry_top_10_cn"));
        } else {
            x.a(aVar.h(), 0, 0, new z.b() { // from class: com.bytedance.android.livesdk.gift.effect.entry.view.b.1
                public void a(Exception exc) {
                }

                public void a(Bitmap bitmap) {
                    if (bitmap != null) {
                        b.this.a.setImageBitmap(bitmap);
                        b.this.invalidate();
                        if (b.this.f != null) {
                            b.this.f.updateDrawingCache(b.this);
                        }
                    }
                }
            });
        }
    }

    private void a(int i, String str) {
        this.b.setText(str);
        if (i == 2) {
            this.c.setText(ZeusTransformUtils.mapRes(R.string.ttlive_entry_description_level_high, "string", "ttlive_entry_description_level_high"));
            this.b.setTextColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_text_color_gold, "color", "ttlive_user_enter_text_color_gold")));
            this.c.setTextColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_text_color_gold, "color", "ttlive_user_enter_text_color_gold")));
        } else {
            this.c.setText(ZeusTransformUtils.mapRes(R.string.ttlive_entry_description_level_mid, "string", "ttlive_entry_description_level_mid"));
            this.b.setTextColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_text_color_normal, "color", "ttlive_user_enter_text_color_normal")));
            this.c.setTextColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_text_color_normal, "color", "ttlive_user_enter_text_color_normal")));
        }
    }

    public void a(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar, int i, int i2, CharSequence charSequence, int i3, int i4) {
        View view;
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        if (aVar == null || (view = this.e) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        this.e.setLayoutParams(layoutParams);
        if (i2 != -1) {
            this.e.setBackgroundResource(i2);
        }
        this.d.setVisibility(8);
        if (!TextUtils.isEmpty(charSequence2)) {
            this.c.setText(charSequence2);
        } else {
            this.c.setText(ZeusTransformUtils.mapRes(R.string.ttlive_entry_description_level_mid, "string", "ttlive_entry_description_level_mid"));
        }
        this.b.setText(aVar.b());
        if (i3 != -1) {
            this.b.setTextColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(i3));
        }
        if (i4 != -1) {
            this.c.setTextColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(i4));
        }
        x.a(aVar.h(), 0, 0, new z.b() { // from class: com.bytedance.android.livesdk.gift.effect.entry.view.b.2
            public void a(Exception exc) {
            }

            public void a(Bitmap bitmap) {
                if (bitmap != null) {
                    b.this.a.setImageBitmap(bitmap);
                    b.this.invalidate();
                    if (b.this.f != null) {
                        b.this.f.updateDrawingCache(b.this);
                    }
                }
            }
        });
    }

    public void a(CharSequence charSequence, final ImageModel imageModel, ImageModel imageModel2) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        if (this.e == null || TextUtils.isEmpty(charSequence2) || imageModel2 == null) {
            return;
        }
        b();
        this.b.setText(charSequence2);
        l.a(this.e, imageModel2, com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), new l.a() { // from class: com.bytedance.android.livesdk.gift.effect.entry.view.b.3
            @Override // com.bytedance.android.livesdk.chatroom.n.l.a
            public void a(Bitmap bitmap) {
                an.a(b.this.e, l.a(bitmap, ZeusTransformUtils.getResources(b.this, "com.byted.broadcast.lite").getDisplayMetrics().density / 3.0f));
                if (b.this.f != null) {
                    b.this.f.updateDrawingCache(b.this);
                }
            }

            @Override // com.bytedance.android.livesdk.chatroom.n.l.a
            public void a(Exception exc) {
                com.bytedance.android.live.core.b.a.b("BaseEnterView", "error load nine patch");
            }
        });
        if (imageModel != null && !CollectionUtils.isEmpty(imageModel.getUrls()) && imageModel.isAnimated()) {
            z.a(this.a, imageModel, -1, -1, true, 0, new z.a() { // from class: com.bytedance.android.livesdk.gift.effect.entry.view.b.4
                public void a(ImageModel imageModel3) {
                }

                public void a(ImageModel imageModel3, Exception exc) {
                }

                public void a(ImageModel imageModel3, int i, int i2, boolean z) {
                    ViewGroup.LayoutParams layoutParams = b.this.a.getLayoutParams();
                    int height = b.this.a.getHeight();
                    layoutParams.height = height;
                    layoutParams.width = (i * height) / i2;
                    b.this.a.setLayoutParams(layoutParams);
                }
            });
        } else {
            x.a(imageModel, 0, 0, false, new z.b() { // from class: com.bytedance.android.livesdk.gift.effect.entry.view.b.5
                public void a(Exception exc) {
                }

                public void a(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                    ImageModel imageModel3 = imageModel;
                    if (imageModel3 != null && imageModel3.getImageType() == 7 && ImageModel.a.a(imageModel.getImageContent())) {
                        g.a(imageModel.getImageContent().a(), Color.parseColor(imageModel.getImageContent().b()), bitmap, copy);
                    }
                    if (b.this.a == null || copy.getHeight() <= 0 || copy.getWidth() <= 0) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams = b.this.a.getLayoutParams();
                    int height = b.this.a.getHeight();
                    layoutParams.height = height;
                    layoutParams.width = (copy.getWidth() * height) / copy.getHeight();
                    b.this.a.setLayoutParams(layoutParams);
                    b.this.a.setScaleType(ImageView.ScaleType.FIT_XY);
                    b.this.a.setImageBitmap(copy);
                    b.this.invalidate();
                    if (b.this.f != null) {
                        b.this.f.updateDrawingCache(b.this);
                    }
                }
            });
        }
    }

    private void b() {
        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
        layoutParams.height = -2;
        this.e.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
        layoutParams2.height = an.a(16.0f);
        this.a.setLayoutParams(layoutParams2);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(this.b.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams.rightMargin = an.a(4.0f);
        this.b.setLayoutParams(marginLayoutParams);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.b.setEllipsize(null);
        this.b.setMaxWidth(this.e.getWidth());
    }
}

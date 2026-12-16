package com.bytedance.android.livesdk.chatroom.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class AvatarIconView extends FrameLayout {
    private ImageView a;
    private ImageView b;
    private ImageView c;
    private int d;
    private int e;
    private int f;

    public AvatarIconView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AvatarIconView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            r5 = 1120403456(0x42c80000, float:100.0)
            float r5 = com.bytedance.common.utility.UIUtils.dip2Px(r3, r5)
            int r5 = (int) r5
            r2.d = r5
            r5 = 1109917696(0x42280000, float:42.0)
            float r5 = com.bytedance.common.utility.UIUtils.dip2Px(r3, r5)
            int r5 = (int) r5
            r2.f = r5
            if (r4 == 0) goto L63
            int[] r5 = com.byted.broadcast.lite.R.styleable.AvatarIconView
            android.content.res.TypedArray r4 = r3.obtainStyledAttributes(r4, r5)
            int r5 = com.byted.broadcast.lite.R.styleable.AvatarIconView_ttlive_avatar_size
            java.lang.String r0 = "styleable"
            java.lang.String r1 = "AvatarIconView_ttlive_avatar_size"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r1)
            int r1 = r2.d
            int r5 = r4.getDimensionPixelSize(r5, r1)
            r2.d = r5
            int r5 = com.byted.broadcast.lite.R.styleable.AvatarIconView_ttlive_avatar_border_size
            java.lang.String r1 = "AvatarIconView_ttlive_avatar_border_size"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r1)
            r1 = 0
            int r5 = r4.getDimensionPixelSize(r5, r1)
            r2.e = r5
            int r5 = com.byted.broadcast.lite.R.styleable.AvatarIconView_ttlive_icon_size
            java.lang.String r1 = "AvatarIconView_ttlive_icon_size"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r1)
            int r0 = r2.f
            int r5 = r4.getDimensionPixelSize(r5, r0)
            r2.f = r5
            r4.recycle()
        L63:
            android.widget.ImageView r4 = new android.widget.ImageView
            r4.<init>(r3)
            r2.a = r4
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            int r5 = r2.d
            r4.<init>(r5, r5)
            r5 = 17
            r4.gravity = r5
            android.widget.ImageView r0 = r2.a
            r0.setLayoutParams(r4)
            android.widget.ImageView r4 = r2.a
            r2.addView(r4)
            android.widget.ImageView r4 = new android.widget.ImageView
            r4.<init>(r3)
            r2.b = r4
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            int r0 = r2.e
            r4.<init>(r0, r0)
            r4.gravity = r5
            android.widget.ImageView r5 = r2.b
            r5.setLayoutParams(r4)
            android.widget.ImageView r4 = r2.b
            r2.addView(r4)
            android.widget.ImageView r4 = new android.widget.ImageView
            r4.<init>(r3)
            r2.c = r4
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            int r5 = r2.f
            r4.<init>(r5, r5)
            r5 = 1077936128(0x40400000, float:3.0)
            float r5 = com.bytedance.common.utility.UIUtils.dip2Px(r3, r5)
            int r5 = (int) r5
            r4.bottomMargin = r5
            r5 = 1073741824(0x40000000, float:2.0)
            float r3 = com.bytedance.common.utility.UIUtils.dip2Px(r3, r5)
            int r3 = (int) r3
            r4.rightMargin = r3
            r3 = 8388693(0x800055, float:1.1755063E-38)
            r4.gravity = r3
            android.widget.ImageView r3 = r2.c
            r3.setLayoutParams(r4)
            android.widget.ImageView r3 = r2.c
            r2.addView(r3)
            android.widget.ImageView r3 = r2.c
            r4 = 4
            r3.setVisibility(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.AvatarIconView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setAvatar(ImageModel imageModel) {
        if (imageModel != null) {
            ImageView imageView = this.a;
            int i = this.d;
            com.bytedance.android.livesdk.chatroom.utils.l.b(imageView, imageModel, i, i, ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
        }
    }

    public void setAvatarBorder(ImageModel imageModel) {
        if (imageModel != null) {
            this.b.setVisibility(0);
            ImageView imageView = this.b;
            int i = this.e;
            com.bytedance.android.livesdk.chatroom.utils.l.a(imageView, imageModel, i, i);
            return;
        }
        this.b.setVisibility(8);
    }

    public void setAvatar(int i) {
        com.bytedance.android.livesdk.chatroom.utils.l.a(this.a, i);
    }

    public void setIcon(ImageModel imageModel) {
        if (imageModel != null) {
            this.c.setVisibility(0);
            ImageView imageView = this.c;
            int i = this.f;
            com.bytedance.android.livesdk.chatroom.utils.l.a(imageView, imageModel, i, i, -1);
            return;
        }
        this.c.setVisibility(4);
    }
}

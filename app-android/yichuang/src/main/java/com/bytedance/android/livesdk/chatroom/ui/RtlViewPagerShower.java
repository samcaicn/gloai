package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RtlViewPagerShower extends LinearLayout {
    private ArrayList<ImageView> a;
    private int b;
    private Drawable c;
    private Drawable d;
    private final LinearLayout.LayoutParams e;
    private int f;

    public RtlViewPagerShower(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.a = new ArrayList<>();
        this.b = -1;
        this.e = new LinearLayout.LayoutParams(-2, -2);
        this.f = -1;
    }

    public void a(Drawable drawable, Drawable drawable2) {
        this.c = drawable;
        this.d = drawable2;
    }

    public void setMargin(int i) {
        this.f = i;
    }

    public void a(int i, int i2) {
        removeAllViews();
        this.a.clear();
        for (int i3 = 0; i3 < i; i3++) {
            ImageView imageView = new ImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            Drawable drawable = this.c;
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            } else {
                imageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_dot_gray, "drawable", "ttlive_dot_gray"));
            }
            if (i3 < i - 1) {
                int i4 = this.f;
                if (i4 == -1) {
                    i4 = (int) ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_pager_shower_margin, "dimen", "ttlive_gift_pager_shower_margin"));
                }
                this.e.setMargins(0, 0, i4, 0);
                if (Build.VERSION.SDK_INT >= 17) {
                    this.e.setMarginStart(0);
                    this.e.setMarginEnd(i4);
                }
                addView(imageView, this.e);
            } else {
                addView(imageView);
            }
            this.a.add(imageView);
        }
        a(i2);
    }

    public void a(int i) {
        ArrayList<ImageView> arrayList = this.a;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int i2 = this.b;
        if (i2 >= 0 && i2 < this.a.size()) {
            if (this.c != null) {
                ((ImageView) ZeusTransformUtils.preCheckCast(this.a.get(this.b), ImageView.class, "com.byted.broadcast.lite")).setImageDrawable(this.c);
            } else {
                ((ImageView) ZeusTransformUtils.preCheckCast(this.a.get(this.b), ImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_dot_gray, "drawable", "ttlive_dot_gray"));
            }
        }
        if (i < 0 || i >= this.a.size()) {
            return;
        }
        if (this.d != null) {
            ((ImageView) ZeusTransformUtils.preCheckCast(this.a.get(i), ImageView.class, "com.byted.broadcast.lite")).setImageDrawable(this.d);
        } else {
            ((ImageView) ZeusTransformUtils.preCheckCast(this.a.get(i), ImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_dot_colour, "drawable", "ttlive_dot_colour"));
        }
        this.b = i;
    }
}

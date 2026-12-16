package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AirdropGiftToolbarView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e extends FrameLayout {
    private int a;
    private ImageView b;

    public e(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    public e(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        this.a = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 26.0f);
    }

    public void a() {
        this.b = new AutoRTLImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 5.0f);
        int i = this.a;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        layoutParams.topMargin = dip2Px;
        layoutParams.leftMargin = dip2Px;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.setMarginStart(dip2Px);
        }
        this.b.setLayoutParams(layoutParams);
        addView(this.b);
        setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_live_selector_toolbar_common_gift, "drawable", "ttlive_live_selector_toolbar_common_gift"));
    }

    public void a(int i, com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar) {
        if (i == 2) {
            setVisibility(0);
            String str = aVar.l;
            if (TextUtils.isEmpty(str)) {
                ImageView imageView = this.b;
                int mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_airdrop_toolbar_disable, "drawable", "ttlive_airdrop_toolbar_disable");
                int i2 = this.a;
                l.a(imageView, mapRes, i2, i2);
                return;
            }
            l.b(this.b, ImageModel.genBy(str), ZeusTransformUtils.mapRes(R.drawable.ttlive_airdrop_toolbar_disable, "drawable", "ttlive_airdrop_toolbar_disable"));
            return;
        }
        if (i == 3) {
            setVisibility(0);
            String str2 = aVar.k;
            if (TextUtils.isEmpty(str2)) {
                ImageView imageView2 = this.b;
                int mapRes2 = ZeusTransformUtils.mapRes(R.drawable.ttlive_airdrop_toolbar_enable, "drawable", "ttlive_airdrop_toolbar_enable");
                int i3 = this.a;
                l.a(imageView2, mapRes2, i3, i3);
                return;
            }
            l.b(this.b, ImageModel.genBy(str2), ZeusTransformUtils.mapRes(R.drawable.ttlive_airdrop_toolbar_enable, "drawable", "ttlive_airdrop_toolbar_enable"));
            return;
        }
        setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }
}

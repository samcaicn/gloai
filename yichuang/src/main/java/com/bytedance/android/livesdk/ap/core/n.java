package com.bytedance.android.livesdk.ap.core;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.Spannable;
import android.text.style.ForegroundColorSpan;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.widget.b_;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SpannableUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class n {
    public static void a(Spannable spannable, Bitmap bitmap, int i, int i2) {
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
        if (bitmap == null || bitmap.isRecycled() || spannable2 == null || spannable2.length() == 0 || i < 0 || i > spannable2.length() || i > i2) {
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite"), bitmap);
        bitmapDrawable.setBounds(0, 0, dip2Px, dip2Px);
        spannable2.setSpan(new b(bitmapDrawable), i, i2, 33);
    }

    public static Spannable a(Spannable spannable, Bitmap bitmap, int i, int i2, int i3, int i4) {
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
        if (bitmap != null && !bitmap.isRecycled() && spannable2 != null && spannable2.length() != 0 && i >= 0 && i <= spannable2.length() && i <= i2) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite"), bitmap);
            bitmapDrawable.setBounds(0, 0, i3, i4);
            spannable2.setSpan(new b(bitmapDrawable), i, i2, 33);
        }
        return spannable2;
    }

    public static void a(Spannable spannable, int i, int i2, int i3) {
        ((Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite")).setSpan(new ForegroundColorSpan(i), i2, i3, 17);
    }
}

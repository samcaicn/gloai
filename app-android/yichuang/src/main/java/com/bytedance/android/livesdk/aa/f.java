package com.bytedance.android.livesdk.aa;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OverScrollDecoratorHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f {
    public static g a(FrameLayout frameLayout, LiveVerticalViewPager liveVerticalViewPager) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(frameLayout.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return null;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        View a = a(1, context);
        frameLayout.addView(a, layoutParams);
        return new g(new com.bytedance.android.livesdk.aa.a.b(liveVerticalViewPager), null, a);
    }

    private static View a(int i, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        int b = ((int) bs.b(context2, 160.0f)) + 5;
        TextView textView = new TextView(context2);
        textView.setBackgroundColor(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.black, "color", "black")));
        textView.setHeight(b);
        textView.setTextSize(13.0f);
        textView.setTextColor(Color.parseColor("#57ffffff"));
        if (i == 0) {
            textView.setText(context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_cur_no_more, "string", "ttlive_cur_no_more")));
            textView.setTranslationY(-b);
            textView.setGravity(81);
            textView.setPadding(0, 0, 0, (int) bs.b(context2, 16.0f));
        } else {
            textView.setText(context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_no_more_live, "string", "ttlive_no_more_live")));
            textView.setTranslationY(bs.b(context2));
            textView.setGravity(49);
            textView.setPadding(0, (int) bs.b(context2, 16.0f), 0, 0);
        }
        return textView;
    }
}

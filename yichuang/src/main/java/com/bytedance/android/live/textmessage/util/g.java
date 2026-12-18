package com.bytedance.android.live.textmessage.util;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: TextMessageContainerPositionController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g {
    private static final int a = an.a(195.0f);
    private static final int b = an.a(165.0f);
    private static final int c = an.a(180.0f);
    private ValueAnimator d;

    public int a() {
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_TEXT_MSG_AREA_ADAPTER_ADAPTER.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
            return a;
        }
        double b2 = (an.b() * 1.0f) / an.a();
        if (b2 >= 0.56d) {
            return b;
        }
        if (b2 >= 0.5d) {
            return c;
        }
        return a;
    }

    public void a(Widget widget) {
        RelativeLayout.LayoutParams layoutParams;
        ViewGroup viewGroup = widget.containerView;
        if (viewGroup == null || (layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(viewGroup.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite"), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        layoutParams.height = a();
        viewGroup.setLayoutParams(layoutParams);
    }

    public RelativeLayout.LayoutParams a(View view) {
        if (view == null) {
            return null;
        }
        return new RelativeLayout.LayoutParams((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite"));
    }

    public void a(a aVar, Context context, RelativeLayout.LayoutParams layoutParams) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || layoutParams == null || aVar == null) {
            return;
        }
        layoutParams.height = a(aVar, layoutParams, context2);
        Integer b2 = b(aVar, layoutParams, context2);
        if (b2 != null) {
            layoutParams.rightMargin = b2.intValue();
            layoutParams.width = -1;
        }
    }

    public int a(a aVar, RelativeLayout.LayoutParams layoutParams, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (aVar.h && aVar.i && aVar.j >= 90 && aVar.j < UIUtils.getScreenHeight(context2) / 2) {
            return aVar.j;
        }
        if (aVar.n) {
            int i = aVar.k == 0 ? aVar.l : aVar.m - layoutParams.bottomMargin;
            return i < ((int) UIUtils.dip2Px(context2, 90.0f)) ? (int) UIUtils.dip2Px(context2, 90.0f) : i;
        }
        return layoutParams.height;
    }

    private Integer b(a aVar, RelativeLayout.LayoutParams layoutParams, Context context) {
        int i;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_COMMENT_SCROLL_INTERACTION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0 || aVar.a || !aVar.b) {
            return null;
        }
        int d = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_message_container_margin_right, "dimen", "ttlive_message_container_margin_right"));
        if (d == 0) {
            d = (int) UIUtils.dip2Px(context2, 12.0f);
        }
        int dip2Px = (int) UIUtils.dip2Px(context2, 8.0f);
        if (aVar.c) {
            int i2 = aVar.d;
            if (i2 <= 0) {
                i2 = ((int) UIUtils.dip2Px(context2, 100.0f)) + d;
            }
            i = Math.max(d, i2 + dip2Px);
        } else {
            i = d;
        }
        if (aVar.e) {
            i = (int) Math.max(i, dip2Px + UIUtils.dip2Px(context2, 112.0f) + d);
        }
        if (aVar.f) {
            i = (int) Math.max(i, dip2Px + UIUtils.dip2Px(context2, 112.0f) + d);
        }
        if (!CollectionUtils.isEmpty(aVar.g)) {
            Iterator<b> it = aVar.g.iterator();
            while (it.hasNext()) {
                b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite");
                int i3 = 0;
                int i4 = bVar.b + (bVar.d ? dip2Px : 0);
                if (bVar.c) {
                    i3 = d;
                }
                i = Math.max(i, i4 + i3);
            }
        }
        int a2 = a(context2, i, d);
        if (a2 == d) {
            a2 = (int) UIUtils.dip2Px(context2, 60.0f);
        }
        return Integer.valueOf(a2);
    }

    public void a(a aVar, View view, RelativeLayout.LayoutParams layoutParams) {
        if (view == null || view.getLayoutParams() == null || aVar == null || layoutParams == null) {
            return;
        }
        a(layoutParams, aVar);
        if (layoutParams.height == 0) {
            layoutParams.height = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 90.0f);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams2.height = layoutParams.height;
        layoutParams2.width = layoutParams.width;
        layoutParams2.leftMargin = layoutParams.leftMargin;
        layoutParams2.topMargin = layoutParams.topMargin;
        layoutParams2.rightMargin = layoutParams.rightMargin;
        layoutParams2.bottomMargin = layoutParams.bottomMargin;
        view.setLayoutParams(layoutParams2);
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.live.textmessage.b.b());
    }

    public void a(RelativeLayout.LayoutParams layoutParams, a aVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_name", "on_adjust_text_message_widget");
        hashMap.put("adjust_reason", "container_extend");
        if (layoutParams != null) {
            hashMap.put("adjust_param", "height:" + layoutParams.height + ", width:" + layoutParams.width + ", rightMargin:" + layoutParams.rightMargin);
        }
        if (aVar != null) {
            StringBuilder sb = new StringBuilder();
            if (!CollectionUtils.isEmpty(aVar.g)) {
                Iterator<b> it = aVar.g.iterator();
                while (it.hasNext()) {
                    b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite");
                    sb.append(", ");
                    sb.append(bVar.a);
                    sb.append(": ");
                    sb.append(bVar.b);
                    sb.append(bVar.c);
                    sb.append(bVar.d);
                }
            }
            hashMap.put("adjust_decision_info", "isLink:" + aVar.c + ", isBanner:" + aVar.e + ", isGoodsCard:" + aVar.f + sb.toString());
        }
        if (layoutParams == null || layoutParams.height == 0) {
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("on text widget illegal lp : ");
                sb2.append(layoutParams == null ? " null" : "height == 0");
                com.bytedance.android.live.core.b_.a.a("ttlive_comment_error", sb2.toString(), new IllegalStateException());
                return;
            } catch (Exception unused) {
                return;
            }
        }
        j.b().a("ttlive_room", hashMap);
    }

    private int a(Context context, int i, int i2) {
        return (b() && i == i2) ? i + ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), 48.0f)) : i;
    }

    /* compiled from: TextMessageContainerPositionController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        boolean a;
        boolean b;
        boolean c;
        int d;
        boolean e;
        boolean f;
        boolean h;
        boolean i;
        int j;
        int k;
        int l;
        int m;
        boolean n = false;
        List<b> g = new ArrayList();

        public a(boolean z, boolean z2, boolean z3, int i, boolean z4, boolean z5) {
            this.a = z;
            this.b = z2;
            this.c = z3;
            this.d = i;
            this.e = z4;
            this.f = z5;
        }

        public void a(b bVar) {
            this.g.add(bVar);
        }

        public void a(int i) {
            this.l = i;
            this.k = 0;
            this.n = true;
        }

        public void a(int i, int i2, int i3) {
            this.m = (i - i2) - i3;
            this.k = 1;
            this.n = true;
        }

        public void a(boolean z) {
            this.h = z;
        }

        public void a(boolean z, int i) {
            this.i = z;
            this.j = i;
        }
    }

    /* compiled from: TextMessageContainerPositionController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class b {
        String a;
        int b;
        boolean c = true;
        boolean d = true;

        public b(String str, int i) {
            this.a = str;
            this.b = i;
        }
    }

    private boolean b() {
        return ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1 || ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2;
    }
}

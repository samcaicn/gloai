package com.bytedance.android.livesdk.fansclub;

import android.content.Context;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class JoinFansPortraitNotifyView extends RelativeLayout {
    private static final Interpolator k = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
    private View a;
    private View b;
    private VHeadView c;
    private TextView d;
    private View e;
    private View f;
    private e g;
    private d h;
    private float i;
    private int j;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public JoinFansPortraitNotifyView(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4)
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.fansclub.JoinFansPortraitNotifyView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.i = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 20.0f);
        this.j = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 40.0f);
        ZeusTransformUtils.inflate(context2, ZeusTransformUtils.mapRes(R.layout.ttlive_fans_join_notify_layout, "layout", "ttlive_fans_join_notify_layout"), this, "com.byted.broadcast.lite");
        this.a = findViewById(ZeusTransformUtils.mapRes(R.id.join_fans_notify_bg, "id", "join_fans_notify_bg"));
        this.b = findViewById(ZeusTransformUtils.mapRes(R.id.join_fans_info_area, "id", "join_fans_info_area"));
        this.c = (VHeadView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), VHeadView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_username, "id", "tv_username")), TextView.class, "com.byted.broadcast.lite");
        this.e = findViewById(ZeusTransformUtils.mapRes(R.id.join_fans_info_are_bg, "id", "join_fans_info_are_bg"));
        this.f = findViewById(ZeusTransformUtils.mapRes(R.id.join_fans_text, "id", "join_fans_text"));
        UIUtils.setViewVisibility(this, 4);
    }

    public void setAnchorView(d dVar) {
        this.h = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
    }

    public void setJoinMessagePresenter(e eVar) {
        this.g = eVar;
    }
}

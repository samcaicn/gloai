package com.bytedance.android.live.liveinteract.multianchor.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class AnchorLinkInfoView extends FrameLayout {
    private VHeadView a;
    private VHeadView b;
    private VHeadView c;
    private TextView d;

    public AnchorLinkInfoView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        a();
    }

    private void a() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_anchor_link_info, "layout", "ttlive_view_anchor_link_info"), this, true, "com.byted.broadcast.lite");
        this.a = (VHeadView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_anchor_link_info_1, "id", "iv_anchor_link_info_1")), VHeadView.class, "com.byted.broadcast.lite");
        this.b = (VHeadView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_anchor_link_info_2, "id", "iv_anchor_link_info_2")), VHeadView.class, "com.byted.broadcast.lite");
        this.c = (VHeadView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_anchor_link_info_3, "id", "iv_anchor_link_info_3")), VHeadView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_anchor_link_info, "id", "tv_anchor_link_info")), TextView.class, "com.byted.broadcast.lite");
    }

    public VHeadView getIvAnchorAvatar1() {
        return this.a;
    }

    public VHeadView getIvAnchorAvatar2() {
        return this.b;
    }

    public VHeadView getIvAnchorAvatar3() {
        return this.c;
    }

    public TextView getTvAnchorLinkInfo() {
        return this.d;
    }
}

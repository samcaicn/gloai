package com.bytedance.android.live.liveinteract.multianchor.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class AnchorLinkInfoInviteView extends FrameLayout {
    private VHeadView a;
    private View b;
    private View c;
    private VHeadView d;
    private TextView e;
    private TextView f;
    private TextView g;
    private ImageView h;
    private TextView i;

    public AnchorLinkInfoInviteView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        a();
    }

    private void a() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_anchor_link_info_invite, "layout", "ttlive_view_anchor_link_info_invite"), this, true, "com.byted.broadcast.lite");
        this.a = (VHeadView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), VHeadView.class, "com.byted.broadcast.lite");
        this.b = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.anim_wave, "id", "anim_wave"));
        this.c = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.view_wave, "id", "view_wave"));
        this.d = (VHeadView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_gender, "id", "iv_gender")), VHeadView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_label_top, "id", "tv_label_top")), TextView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nickname, "id", "tv_nickname")), TextView.class, "com.byted.broadcast.lite");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_label_bottom, "id", "tv_label_bottom")), TextView.class, "com.byted.broadcast.lite");
        this.h = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_location, "id", "iv_location")), ImageView.class, "com.byted.broadcast.lite");
        this.i = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_distance, "id", "tv_distance")), TextView.class, "com.byted.broadcast.lite");
    }

    public VHeadView getIvAvatar() {
        return this.a;
    }

    public View getAnimWave() {
        return this.b;
    }

    public View getViewWave() {
        return this.c;
    }

    public VHeadView getIvGender() {
        return this.d;
    }

    public TextView getTvLabelTop() {
        return this.e;
    }

    public TextView getTvNickname() {
        return this.f;
    }

    public TextView getTvLabelBottom() {
        return this.g;
    }

    public ImageView getIvLocation() {
        return this.h;
    }

    public TextView getTvDistance() {
        return this.i;
    }
}

package com.luxin.yichuang.pop;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.ui.act.VipActivity;
import razerdp.basepopup.BasePopupWindow;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NoVipVideoTipPop extends BasePopupWindow {
    public IMediaPlayer k;
    public SurfaceTexture l;
    public Surface m;

    @BindView(2131363853)
    public CardView rlContent;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;

    @BindView(2131365529)
    public TextView tvTipTitle;

    @BindView(R.id.tv_user_phone)
    public TextView tvUserPhone;

    @BindView(R.id.tv_user_type)
    public TextView tvUserType;

    public View b() {
        View e = e(R.layout.pop_no_vip_video_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0() {
        IMediaPlayer iMediaPlayer = this.k;
        if (iMediaPlayer != null) {
            iMediaPlayer.stop();
            this.k.release();
            this.k = null;
        }
        Surface surface = this.m;
        if (surface != null) {
            surface.release();
            this.m = null;
        }
        SurfaceTexture surfaceTexture = this.l;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.l = null;
        }
        RelativeLayout relativeLayout = this.rlSurface;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    public void f() {
        super.f();
        e0();
    }

    @OnClick({R.id.iv_skip_vip, 2131362404})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362404) {
            f();
        } else {
            if (id != 2131362750) {
                return;
            }
            VipActivity.W0(i());
            f();
        }
    }
}

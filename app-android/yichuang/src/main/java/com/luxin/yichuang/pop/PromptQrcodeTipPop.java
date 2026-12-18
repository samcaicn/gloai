package com.luxin.yichuang.pop;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.wifi.WifiManager;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import butterknife.BindBitmap;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.meicam.sdk.NvsMakeupEffectInfo;
import glide.m_.c.n.a;
import glide.w_.a.b.b;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PromptQrcodeTipPop extends BasePopupWindow {

    @BindView(R.id.iv_qr_code)
    public ImageView ivQrCode;

    @BindView(R.id.iv_scan_tip)
    public ImageView ivScan;
    public int k;
    public int l;
    public int m;

    @BindBitmap(R.drawable.icon_login_logo)
    public Bitmap qrcodeLogo;

    public PromptQrcodeTipPop(Context context, int i, int i2, int i3) {
        super(context);
        W(80);
        P(true);
        T(true);
        this.k = i;
        this.l = i2;
        this.m = i3;
    }

    public void I() {
        super.I();
        int i = this.k;
        if (i == 1) {
            this.ivQrCode.setImageBitmap(a.b("易创相机遥控器提词UID:" + b.i() + ";Ip:" + e0() + ";Type:" + this.l + ";TaibenId:" + this.m, 450, 450, this.qrcodeLogo));
            this.ivScan.setBackgroundResource(R.drawable.icon_qr_scan_tip_1);
            return;
        }
        if (i == 0) {
            this.ivQrCode.setImageBitmap(a.b("易创相机纯提词UID:" + b.i() + ";Type:" + this.l + ";TaibenId:" + this.m, 450, 450, this.qrcodeLogo));
            this.ivScan.setBackgroundResource(R.drawable.icon_qr_scan_tip_0);
            return;
        }
        if (i == 2) {
            this.ivQrCode.setImageBitmap(a.b("易创相机遥控器提词UID:" + b.i() + ";Ip:" + e0() + ";Type:" + this.l + ";TaibenId:" + this.m + ";djw", 450, 450, this.qrcodeLogo));
            this.ivScan.setBackgroundResource(R.drawable.icon_qr_scan_tip_1);
        }
    }

    public View b() {
        View e = e(R.layout.pop_prompt_qrcode);
        ButterKnife.bind(this, e);
        return e;
    }

    public final String e0() {
        int ipAddress = ((WifiManager) i().getApplicationContext().getSystemService("wifi")).getConnectionInfo().getIpAddress();
        return (ipAddress & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL) + "." + ((ipAddress >> 8) & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL) + "." + ((ipAddress >> 16) & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL) + "." + ((ipAddress >> 24) & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL);
    }

    @OnClick({2131364579})
    public void onViewClicked(View view) {
        f();
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}

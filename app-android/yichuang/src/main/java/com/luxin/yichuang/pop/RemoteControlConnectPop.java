package com.luxin.yichuang.pop;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.location.LocationManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.meicam.sdk.NvsMakeupEffectInfo;
import com.meicam.sdk.NvsStreamingContext;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import glide.r_.a.d.n;
import glide.r_.a.d.y0;
import glide.r_.a.m.d;
import glide.r_.a.p.g;
import glide.w_.a.g.e;
import glide.w_.a.m.i;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.c;
import q.a.a.l;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RemoteControlConnectPop extends BasePopupWindow {

    @BindView(2131362404)
    public ImageView ivClose;

    @BindView(R.id.iv_qr_code)
    public ImageView ivQrCode;
    public Context k;
    public int l;

    @BindView(R.id.ll_qr_code)
    public LinearLayout llQrCode;
    public int m;

    @BindView(R.id.tv_btn_ip)
    public TextView tvBtnIp;

    @BindView(R.id.tv_btn_scan)
    public TextView tvBtnSan;

    @BindView(2131364696)
    public TextView tvDesc;

    @BindView(R.id.tv_help)
    public TextView tvHelp;

    @BindView(R.id.tv_ip)
    public TextView tvIp;

    @BindView(R.id.tv_qr_code_desc)
    public TextView tvQrCodeDesc;

    @BindView(R.id.tv_qr_code_text)
    public TextView tvQrCodeText;

    @BindView(R.id.tv_titie)
    public TextView tvTitie;

    @BindView(R.id.tv_wifi_name_tip)
    public TextView tvWifiNameTip;

    @BindView(R.id.tv_wifi_ssid)
    public TextView tvWifiSsid;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.w_.a.i.b.a {
        public a() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            RemoteControlConnectPop.this.i().startActivityForResult(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 201);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends e {
        public b() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            RemoteControlConnectPop.this.h0(true);
        }
    }

    public RemoteControlConnectPop(Context context, int i, int i2) {
        super(context);
        this.l = 0;
        this.m = 0;
        W(17);
        P(true);
        T(true);
        this.k = context;
        this.m = i2;
        this.l = i;
        Q(context.getResources().getColor(2131099698));
        if (!c.c().j(this)) {
            c.c().p(this);
        }
        i0();
        if (i2 == 1) {
            this.tvHelp.setVisibility(8);
            this.tvTitie.setText("等待多机位投屏连接中");
            this.tvQrCodeText.setText("请用多机位投屏手机扫码\n投屏手机->首页-多机位->本机当多机位->扫码");
            this.tvWifiNameTip.setText("多机位手机与当前手机 需链接同一WIFI");
        } else {
            g.a(this.tvHelp);
            this.tvHelp.setText(glide.r_.a.b.a.a("control_use_course"));
            this.tvTitie.setText("等待遥控连接中");
            this.tvQrCodeText.setText("请用遥控手机扫码\n遥控手机->首页-遥控->本机当遥控器->扫码");
            this.tvWifiNameTip.setText("遥控手机与当前手机 需链接同一WIFI");
        }
        h0(false);
    }

    public void I() {
        super.I();
    }

    public View b() {
        View e = e(R.layout.pop_remote_control_connect);
        ButterKnife.bind(this, e);
        return e;
    }

    @l(threadMode = ThreadMode.MAIN)
    public void djwConnectOkEvent(n nVar) {
        f();
    }

    public void f() {
        super.f();
        c.c().r(this);
    }

    public final boolean f0() {
        return ((LocationManager) i().getSystemService(NvsStreamingContext.COMPILE_LOCATION)).isProviderEnabled("gps");
    }

    public final String g0() {
        int ipAddress = ((WifiManager) i().getApplicationContext().getSystemService("wifi")).getConnectionInfo().getIpAddress();
        return (ipAddress & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL) + "." + ((ipAddress >> 8) & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL) + "." + ((ipAddress >> 16) & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL) + "." + ((ipAddress >> 24) & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL);
    }

    public final void h0(boolean z) {
        WifiInfo connectionInfo = ((WifiManager) i().getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        String ssid = connectionInfo != null ? connectionInfo.getSSID() : "";
        if (TextUtils.isEmpty(ssid) || "<unknown ssid>".equalsIgnoreCase(ssid)) {
            this.tvWifiSsid.setText("WIFI名称：点击刷新获取");
            if (z) {
                glide.w_.a.m.b.f("刷新失败");
                return;
            }
            return;
        }
        String replace = ssid.replace("\"", "");
        String str = "WIFI名称：" + replace;
        SpannableString spannableString = new SpannableString(str);
        int indexOf = str.indexOf(replace);
        spannableString.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099838)), indexOf, replace.length() + indexOf, 17);
        this.tvWifiSsid.setText(spannableString);
        if (z) {
            glide.w_.a.m.b.f("刷新成功");
        }
    }

    public void i0() {
        Bitmap b2;
        if (!TextUtils.isEmpty(g0())) {
            String g0 = g0();
            this.tvIp.setText(g0);
            String str = "IP地址：" + g0;
            SpannableString spannableString = new SpannableString(str);
            int indexOf = str.indexOf(g0);
            spannableString.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099838)), indexOf, g0.length() + indexOf, 17);
        }
        if (this.m == 0) {
            b2 = glide.m_.c.n.a.b("易创相机遥控器提词UID:" + glide.w_.a.b.b.i() + ";Ip:" + g0() + ";Type:1;TaibenId:" + i.d("taiben_recently_edit_id", 1), 450, 450, null);
        } else {
            b2 = glide.m_.c.n.a.b("易创相机遥控器提词UID:" + glide.w_.a.b.b.i() + ";Ip:" + g0() + ";Type:1;TaibenId:" + i.d("taiben_recently_edit_id", 1) + ";djw", 450, 450, null);
        }
        this.ivQrCode.setImageBitmap(b2);
        if (this.l == 0) {
            k0(1);
        } else {
            k0(0);
        }
        int h = d.e().h();
        int f2 = d.e().f();
        ControllerService g = d.e().g();
        if (f2 == 2 && h != 3 && g != null) {
            g.s();
        }
        d e = d.e();
        e.m((BaseActivity) this.k);
        e.p(1);
        e.s(1, 1);
        MyApp.q().o();
    }

    public final void j0() {
        TipPop tipPop = new TipPop(i());
        tipPop.l0("获取wifi名字需要开启手机位置信息，是否跳转手机设置去开启？");
        tipPop.i0("去开启");
        tipPop.p0(new a());
        tipPop.a0();
    }

    public void k0(int i) {
        if (i == 0) {
            this.tvBtnIp.setBackgroundResource(R.drawable.shape_bff_r18);
            this.tvBtnIp.setTextColor(Color.parseColor("#359FFD"));
            this.tvBtnSan.setBackgroundResource(0);
            this.tvBtnSan.setTextColor(Color.parseColor("#8D91A0"));
            this.llQrCode.setVisibility(8);
            String replace = this.m == 1 ? "第一步：请确保直播手机、遥控手机在同一wifi网络\n第二步：遥控手机安装【易创相机】\n第三步：在遥控手机打开【易创相机】点击右边的【遥控器】>【本机作为直播遥控器】>输入这个窗口展示的IP地址后，在遥控器端点击【IP连接】".replace("本机作为直播遥控器", "多机位").replace("遥控手机", "多机位手机") : "第一步：请确保直播手机、遥控手机在同一wifi网络\n第二步：遥控手机安装【易创相机】\n第三步：在遥控手机打开【易创相机】点击右边的【遥控器】>【本机作为直播遥控器】>输入这个窗口展示的IP地址后，在遥控器端点击【IP连接】";
            SpannableString spannableString = new SpannableString(replace);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF7777")), replace.indexOf("【"), replace.indexOf("】") + 1, 33);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF7777")), replace.indexOf("开【") + 1, replace.indexOf("】点") + 1, 33);
            this.tvDesc.setText(spannableString);
            this.tvQrCodeDesc.setVisibility(8);
            return;
        }
        this.tvBtnSan.setBackgroundResource(R.drawable.shape_bff_r18);
        this.tvBtnSan.setTextColor(Color.parseColor("#359FFD"));
        this.tvBtnIp.setBackgroundResource(0);
        this.tvBtnIp.setTextColor(Color.parseColor("#8D91A0"));
        this.llQrCode.setVisibility(0);
        String replace2 = this.m == 1 ? "第一步：请确保直播手机、遥控手机在同一wifi网络\n第二步：遥控手机安装【易创相机】\n第三步：在遥控手机打开【易创相机】点击屏幕右边的【遥控器】>【本机作为直播遥控器】>【扫二维码连接】（注意不使用微信扫码）".replace("本机作为直播遥控器", "多机位").replace("遥控手机", "多机位手机") : "第一步：请确保直播手机、遥控手机在同一wifi网络\n第二步：遥控手机安装【易创相机】\n第三步：在遥控手机打开【易创相机】点击屏幕右边的【遥控器】>【本机作为直播遥控器】>【扫二维码连接】（注意不使用微信扫码）";
        SpannableString spannableString2 = new SpannableString(replace2);
        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF7777")), replace2.indexOf("【"), replace2.indexOf("】") + 1, 33);
        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF7777")), replace2.indexOf("开【") + 1, replace2.indexOf("】点") + 1, 33);
        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF7777")), replace2.indexOf("（"), replace2.length(), 33);
        this.tvDesc.setText(spannableString2);
    }

    @OnClick({R.id.tv_btn_ip, R.id.tv_btn_scan, R.id.tv_help, 2131362404, R.id.tv_referrer})
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131362404:
                f();
                return;
            case R.id.tv_btn_ip /* 2131364468 */:
                k0(0);
                return;
            case R.id.tv_btn_scan /* 2131364532 */:
                k0(1);
                return;
            case R.id.tv_help /* 2131364870 */:
                glide.r_.a.p.h0.a.b(i(), "control_use_course");
                f();
                return;
            case R.id.tv_referrer /* 2131365244 */:
                if (Build.VERSION.SDK_INT < 28) {
                    h0(true);
                    return;
                } else if (f0()) {
                    new glide.w_.a.g.c(i()).b(new b(), "android.permission.ACCESS_FINE_LOCATION");
                    return;
                } else {
                    j0();
                    return;
                }
            default:
                return;
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void sifiNameSetEvent(y0 y0Var) {
        TextView textView = this.tvWifiSsid;
        if (textView == null) {
            return;
        }
        String charSequence = textView.getText().toString();
        h0(false);
        if (TextUtils.equals(charSequence, this.tvWifiSsid.getText().toString())) {
            return;
        }
        i0();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void soketConnectState(glide.r_.a.d.l lVar) {
        lVar.a();
        if (lVar.a() != 3) {
            return;
        }
        f();
        glide.w_.a.m.b.f("连接成功!");
    }
}

package com.luxin.yichuang.pop;

import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.ui.act.CameraActivity;
import com.meicam.sdk.NvsStreamingContext;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import glide.r_.a.d.y0;
import glide.r_.a.p.g;
import glide.r_.a.p.n;
import glide.r_.a.p.s;
import glide.w_.a.g.e;
import glide.w_.a.m.i;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerConnectPop extends BasePopupWindow {
    public static int n = 201;

    @BindView(R.id.et_ip)
    public EditText etIp;
    public d k;
    public Context l;

    @BindView(R.id.ll_connect_type)
    public LinearLayout llConnectType;

    @BindView(R.id.ll_connect_type_select)
    public LinearLayout llConnectTypeSelect;

    @BindView(R.id.ll_start_zb)
    public LinearLayout ll_start_zb;
    public int m;

    @BindView(R.id.tv_btn_connect)
    public TextView tvBtnConnect;

    @BindView(R.id.tv_btn_help)
    public TextView tvBtnHelp;

    @BindView(R.id.tv_connect_title)
    public TextView tvConnectTitle;

    @BindView(R.id.tv_djw_is_link)
    public TextView tvDjwIsLink;

    @BindView(R.id.tv_wifi_ssid)
    public TextView tvWifiSsid;

    @BindView(R.id.tv_ykq_is_link)
    public TextView tvYkqIsLink;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.w_.a.i.b.a {
        public a() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            ControllerConnectPop.this.i().startActivityForResult(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), ControllerConnectPop.n);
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
            ControllerConnectPop.this.h0(true);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.o_.a.a {
        public c() {
        }

        @Override // glide.o_.a.a
        public void a(List<String> list, boolean z) {
            glide.w_.a.m.b.f("请先开启悬浮窗权限");
            if (z) {
                glide.o_.a.e.e(ControllerConnectPop.this.i(), list);
            }
        }

        @Override // glide.o_.a.a
        public void b(List<String> list, boolean z) {
            if (z) {
                ControllerConnectPop.this.m = 0;
                ControllerConnectPop.this.llConnectTypeSelect.setVisibility(8);
                ControllerConnectPop.this.ll_start_zb.setVisibility(8);
                ControllerConnectPop.this.llConnectType.setVisibility(0);
                ControllerConnectPop.this.tvConnectTitle.setText("把这台手机\n当成遥控手机");
                ControllerConnectPop.this.tvBtnHelp.setText(glide.r_.a.b.a.a("control_use_course"));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface d {
        void a();

        void b(String str, int i);

        void c(int i);
    }

    public ControllerConnectPop(Context context) {
        super(context);
        this.m = 0;
        W(17);
        P(true);
        T(true);
        if (!TextUtils.isEmpty(i.h("live_ip"))) {
            this.etIp.setText(i.h("live_ip"));
        }
        this.l = context;
        Q(context.getResources().getColor(2131099698));
        h0(false);
        g.a(this.tvBtnHelp);
        this.tvYkqIsLink.setVisibility(8);
        ControllerService g = glide.r_.a.m.d.e().g();
        if (g != null && g.v() == 2 && g.x() == 3) {
            this.tvYkqIsLink.setVisibility(0);
        }
        this.tvDjwIsLink.setVisibility(8);
        CameraActivity cameraActivity = (CameraActivity) glide.w_.a.b.c.i().h(CameraActivity.class);
        if (cameraActivity == null || !cameraActivity.m1()) {
            return;
        }
        this.tvDjwIsLink.setVisibility(0);
    }

    public void I() {
        super.I();
    }

    public View b() {
        View e = e(R.layout.pop_controller_connect);
        ButterKnife.bind(this, e);
        if (!q.a.a.c.c().j(this)) {
            q.a.a.c.c().p(this);
        }
        return e;
    }

    public void f() {
        super.f();
        q.a.a.c.c().r(this);
    }

    public final boolean g0() {
        return ((LocationManager) i().getSystemService(NvsStreamingContext.COMPILE_LOCATION)).isProviderEnabled("gps");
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

    public boolean i0(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(1).isConnected();
    }

    public void j0(d dVar) {
        this.k = dVar;
    }

    public final void k0() {
        TipPop tipPop = new TipPop(i());
        tipPop.l0("获取wifi名字需要开启手机位置信息，是否跳转手机设置去开启？");
        tipPop.i0("去开启");
        tipPop.p0(new a());
        tipPop.a0();
    }

    @OnClick({2131362404, R.id.ll_btn_kzq, R.id.ll_btn_kzq_lan_ya, R.id.ll_btn_djw, R.id.tv_btn_connect, R.id.ll_btn_scan_connect, R.id.tv_btn_help, R.id.ll_start_zb, R.id.tv_referrer})
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131362404:
                f();
                return;
            case R.id.ll_btn_djw /* 2131362999 */:
                if (glide.w_.a.b.c.i().b(CameraActivity.class)) {
                    CameraActivity.y1(i());
                    f();
                    return;
                }
                this.m = 1;
                this.llConnectTypeSelect.setVisibility(8);
                this.ll_start_zb.setVisibility(8);
                this.llConnectType.setVisibility(0);
                this.tvConnectTitle.setText("把这台手机\n当成多机位手机投屏");
                this.tvBtnHelp.setText(glide.r_.a.b.a.a("djw_use_course"));
                return;
            case R.id.ll_btn_kzq /* 2131363015 */:
                ControllerService g = glide.r_.a.m.d.e().g();
                if (g == null || g.v() != 2 || g.x() != 3) {
                    s.f((BaseActivity) i(), new c());
                    return;
                } else {
                    n.W().O0();
                    f();
                    return;
                }
            case R.id.ll_btn_kzq_lan_ya /* 2131363016 */:
                f();
                new LanYaYkqHelpPop(i()).a0();
                return;
            case R.id.ll_btn_scan_connect /* 2131363049 */:
                if (!i0(this.l)) {
                    glide.w_.a.m.b.g("请先连接WIFI");
                    return;
                }
                f();
                d dVar = this.k;
                if (dVar != null) {
                    dVar.c(this.m);
                    return;
                }
                return;
            case R.id.ll_start_zb /* 2131363463 */:
                d dVar2 = this.k;
                if (dVar2 != null) {
                    dVar2.a();
                }
                f();
                return;
            case R.id.tv_btn_connect /* 2131364442 */:
                if (TextUtils.isEmpty(this.etIp.getText().toString())) {
                    glide.w_.a.m.b.g("IP地址不能为空!");
                    return;
                }
                if (!i0(this.l)) {
                    glide.w_.a.m.b.g("请先连接WIFI");
                    return;
                }
                d dVar3 = this.k;
                if (dVar3 != null) {
                    dVar3.b(this.etIp.getText().toString(), this.m);
                }
                f();
                return;
            case R.id.tv_btn_help /* 2131364467 */:
                if (this.m == 0) {
                    glide.r_.a.p.h0.a.b(i(), "control_use_course");
                } else {
                    glide.r_.a.p.h0.a.b(i(), "djw_use_course");
                }
                f();
                return;
            case R.id.tv_referrer /* 2131365244 */:
                if (Build.VERSION.SDK_INT < 28) {
                    h0(true);
                    return;
                } else if (g0()) {
                    new glide.w_.a.g.c(i()).b(new b(), "android.permission.ACCESS_FINE_LOCATION");
                    return;
                } else {
                    k0();
                    return;
                }
            default:
                return;
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void sifiNameSetEvent(y0 y0Var) {
        h0(false);
    }
}

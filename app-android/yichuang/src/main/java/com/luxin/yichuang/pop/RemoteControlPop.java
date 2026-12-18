package com.luxin.yichuang.pop;

import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.meicam.sdk.NvsStreamingContext;
import com.six.common.app.CommonApp;
import com.six.common.pop.TipPop;
import glide.r_.a.m.d;
import glide.w_.a.g.e;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RemoteControlPop extends BasePopupWindow implements d.InterfaceC0193d {
    public boolean k;
    public int l;

    @BindView(R.id.ll_yet_connect)
    public LinearLayout llYetConnect;
    public c m;

    @BindView(R.id.tv_wifi_ssid)
    public TextView tvWifiSsid;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends e {
        public a() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            RemoteControlPop.this.g0(true);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.w_.a.i.b.a {
        public b() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            RemoteControlPop.this.i().startActivityForResult(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 201);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a();

        void b(boolean z);
    }

    public RemoteControlPop(Context context, boolean z, int i) {
        super(context);
        this.l = 3;
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        this.k = z;
        this.l = i;
        d e = d.e();
        e.n(this);
        if (e.h() == 3 && d.e().f() == 1) {
            this.llYetConnect.setVisibility(0);
        } else {
            this.llYetConnect.setVisibility(8);
        }
    }

    @Override // glide.r_.a.m.d.InterfaceC0193d
    public void a(int i) {
        ControllerService s;
        c cVar = this.m;
        if (cVar != null) {
            cVar.b(i == 3);
        }
        if (i != 3) {
            this.llYetConnect.setVisibility(8);
            return;
        }
        f();
        this.llYetConnect.setVisibility(0);
        if (!this.k || (s = ((MyApp) CommonApp.e()).s()) == null) {
            return;
        }
        int i2 = this.l;
        if (i2 == 1) {
            s.C(500);
        } else if (i2 == 2) {
            s.C(501);
        } else {
            if (i2 != 3) {
                return;
            }
            s.C(502);
        }
    }

    public void a0() {
        super.a0();
        g0(false);
    }

    public View b() {
        View e = e(R.layout.pop_remote_control);
        ButterKnife.bind(this, e);
        return e;
    }

    public final boolean f0() {
        return ((LocationManager) i().getSystemService(NvsStreamingContext.COMPILE_LOCATION)).isProviderEnabled("gps");
    }

    public final void g0(boolean z) {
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
        this.tvWifiSsid.setText("WIFI名称：" + ssid.replace("\"", ""));
        if (z) {
            glide.w_.a.m.b.f("刷新成功");
        }
    }

    public void h0(boolean z, int i) {
        this.k = z;
        this.l = i;
    }

    public void i0(c cVar) {
        this.m = cVar;
    }

    public final void j0() {
        TipPop tipPop = new TipPop(i());
        tipPop.l0("获取wifi名字需要开启手机位置信息，是否跳转手机设置去开启？");
        tipPop.i0("去开启");
        tipPop.p0(new b());
        tipPop.a0();
    }

    @OnClick({R.id.tv_close, R.id.tv_referrer, R.id.ll_connect_off})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131363073) {
            c cVar = this.m;
            if (cVar != null) {
                cVar.a();
                return;
            }
            return;
        }
        if (id == 2131364615) {
            f();
            return;
        }
        if (id != 2131365244) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            g0(true);
        } else if (f0()) {
            new glide.w_.a.g.c(i()).b(new a(), "android.permission.ACCESS_FINE_LOCATION");
        } else {
            j0();
        }
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}

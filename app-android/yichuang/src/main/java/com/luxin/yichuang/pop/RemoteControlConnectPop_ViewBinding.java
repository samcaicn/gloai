package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RemoteControlConnectPop_ViewBinding implements Unbinder {
    public RemoteControlConnectPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f61f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ RemoteControlConnectPop a;

        public a(RemoteControlConnectPop_ViewBinding remoteControlConnectPop_ViewBinding, RemoteControlConnectPop remoteControlConnectPop) {
            this.a = remoteControlConnectPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ RemoteControlConnectPop a;

        public b(RemoteControlConnectPop_ViewBinding remoteControlConnectPop_ViewBinding, RemoteControlConnectPop remoteControlConnectPop) {
            this.a = remoteControlConnectPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ RemoteControlConnectPop a;

        public c(RemoteControlConnectPop_ViewBinding remoteControlConnectPop_ViewBinding, RemoteControlConnectPop remoteControlConnectPop) {
            this.a = remoteControlConnectPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ RemoteControlConnectPop a;

        public d(RemoteControlConnectPop_ViewBinding remoteControlConnectPop_ViewBinding, RemoteControlConnectPop remoteControlConnectPop) {
            this.a = remoteControlConnectPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ RemoteControlConnectPop a;

        public e(RemoteControlConnectPop_ViewBinding remoteControlConnectPop_ViewBinding, RemoteControlConnectPop remoteControlConnectPop) {
            this.a = remoteControlConnectPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public RemoteControlConnectPop_ViewBinding(RemoteControlConnectPop remoteControlConnectPop, View view) {
        this.a = remoteControlConnectPop;
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_btn_ip, "field 'tvBtnIp' and method 'onClick'");
        remoteControlConnectPop.tvBtnIp = (TextView) Utils.castView(findRequiredView, R.id.tv_btn_ip, "field 'tvBtnIp'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, remoteControlConnectPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_btn_scan, "field 'tvBtnSan' and method 'onClick'");
        remoteControlConnectPop.tvBtnSan = (TextView) Utils.castView(findRequiredView2, R.id.tv_btn_scan, "field 'tvBtnSan'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, remoteControlConnectPop));
        remoteControlConnectPop.tvIp = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ip, "field 'tvIp'", TextView.class);
        remoteControlConnectPop.ivQrCode = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_qr_code, "field 'ivQrCode'", ImageView.class);
        remoteControlConnectPop.tvDesc = (TextView) Utils.findRequiredViewAsType(view, 2131364696, "field 'tvDesc'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_help, "field 'tvHelp' and method 'onClick'");
        remoteControlConnectPop.tvHelp = (TextView) Utils.castView(findRequiredView3, R.id.tv_help, "field 'tvHelp'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, remoteControlConnectPop));
        View findRequiredView4 = Utils.findRequiredView(view, 2131362404, "field 'ivClose' and method 'onClick'");
        remoteControlConnectPop.ivClose = (ImageView) Utils.castView(findRequiredView4, 2131362404, "field 'ivClose'", ImageView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, remoteControlConnectPop));
        remoteControlConnectPop.tvQrCodeDesc = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_qr_code_desc, "field 'tvQrCodeDesc'", TextView.class);
        remoteControlConnectPop.tvWifiSsid = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_wifi_ssid, "field 'tvWifiSsid'", TextView.class);
        remoteControlConnectPop.llQrCode = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_qr_code, "field 'llQrCode'", LinearLayout.class);
        remoteControlConnectPop.tvQrCodeText = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_qr_code_text, "field 'tvQrCodeText'", TextView.class);
        remoteControlConnectPop.tvWifiNameTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_wifi_name_tip, "field 'tvWifiNameTip'", TextView.class);
        remoteControlConnectPop.tvTitie = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_titie, "field 'tvTitie'", TextView.class);
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_referrer, "method 'onClick'");
        this.f61f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, remoteControlConnectPop));
    }

    @CallSuper
    public void unbind() {
        RemoteControlConnectPop remoteControlConnectPop = this.a;
        if (remoteControlConnectPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        remoteControlConnectPop.tvBtnIp = null;
        remoteControlConnectPop.tvBtnSan = null;
        remoteControlConnectPop.tvIp = null;
        remoteControlConnectPop.ivQrCode = null;
        remoteControlConnectPop.tvDesc = null;
        remoteControlConnectPop.tvHelp = null;
        remoteControlConnectPop.ivClose = null;
        remoteControlConnectPop.tvQrCodeDesc = null;
        remoteControlConnectPop.tvWifiSsid = null;
        remoteControlConnectPop.llQrCode = null;
        remoteControlConnectPop.tvQrCodeText = null;
        remoteControlConnectPop.tvWifiNameTip = null;
        remoteControlConnectPop.tvTitie = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f61f.setOnClickListener(null);
        this.f61f = null;
    }
}

package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerConnectPop_ViewBinding implements Unbinder {
    public ControllerConnectPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f29f;
    public View g;
    public View h;
    public View i;
    public View j;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerConnectPop a;

        public a(ControllerConnectPop_ViewBinding controllerConnectPop_ViewBinding, ControllerConnectPop controllerConnectPop) {
            this.a = controllerConnectPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerConnectPop a;

        public b(ControllerConnectPop_ViewBinding controllerConnectPop_ViewBinding, ControllerConnectPop controllerConnectPop) {
            this.a = controllerConnectPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerConnectPop a;

        public c(ControllerConnectPop_ViewBinding controllerConnectPop_ViewBinding, ControllerConnectPop controllerConnectPop) {
            this.a = controllerConnectPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerConnectPop a;

        public d(ControllerConnectPop_ViewBinding controllerConnectPop_ViewBinding, ControllerConnectPop controllerConnectPop) {
            this.a = controllerConnectPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerConnectPop a;

        public e(ControllerConnectPop_ViewBinding controllerConnectPop_ViewBinding, ControllerConnectPop controllerConnectPop) {
            this.a = controllerConnectPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerConnectPop a;

        public f(ControllerConnectPop_ViewBinding controllerConnectPop_ViewBinding, ControllerConnectPop controllerConnectPop) {
            this.a = controllerConnectPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerConnectPop a;

        public g(ControllerConnectPop_ViewBinding controllerConnectPop_ViewBinding, ControllerConnectPop controllerConnectPop) {
            this.a = controllerConnectPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerConnectPop a;

        public h(ControllerConnectPop_ViewBinding controllerConnectPop_ViewBinding, ControllerConnectPop controllerConnectPop) {
            this.a = controllerConnectPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerConnectPop a;

        public i(ControllerConnectPop_ViewBinding controllerConnectPop_ViewBinding, ControllerConnectPop controllerConnectPop) {
            this.a = controllerConnectPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ControllerConnectPop_ViewBinding(ControllerConnectPop controllerConnectPop, View view) {
        this.a = controllerConnectPop;
        controllerConnectPop.etIp = (EditText) Utils.findRequiredViewAsType(view, R.id.et_ip, "field 'etIp'", EditText.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_btn_connect, "field 'tvBtnConnect' and method 'onClick'");
        controllerConnectPop.tvBtnConnect = (TextView) Utils.castView(findRequiredView, R.id.tv_btn_connect, "field 'tvBtnConnect'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, controllerConnectPop));
        controllerConnectPop.tvWifiSsid = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_wifi_ssid, "field 'tvWifiSsid'", TextView.class);
        controllerConnectPop.tvConnectTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_connect_title, "field 'tvConnectTitle'", TextView.class);
        controllerConnectPop.llConnectTypeSelect = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_connect_type_select, "field 'llConnectTypeSelect'", LinearLayout.class);
        controllerConnectPop.llConnectType = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_connect_type, "field 'llConnectType'", LinearLayout.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_start_zb, "field 'll_start_zb' and method 'onClick'");
        controllerConnectPop.ll_start_zb = (LinearLayout) Utils.castView(findRequiredView2, R.id.ll_start_zb, "field 'll_start_zb'", LinearLayout.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, controllerConnectPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_btn_help, "field 'tvBtnHelp' and method 'onClick'");
        controllerConnectPop.tvBtnHelp = (TextView) Utils.castView(findRequiredView3, R.id.tv_btn_help, "field 'tvBtnHelp'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, controllerConnectPop));
        controllerConnectPop.tvYkqIsLink = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ykq_is_link, "field 'tvYkqIsLink'", TextView.class);
        controllerConnectPop.tvDjwIsLink = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_djw_is_link, "field 'tvDjwIsLink'", TextView.class);
        View findRequiredView4 = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, controllerConnectPop));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.ll_btn_kzq, "method 'onClick'");
        this.f29f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, controllerConnectPop));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.ll_btn_kzq_lan_ya, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, controllerConnectPop));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.ll_btn_djw, "method 'onClick'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, controllerConnectPop));
        View findRequiredView8 = Utils.findRequiredView(view, R.id.ll_btn_scan_connect, "method 'onClick'");
        this.i = findRequiredView8;
        findRequiredView8.setOnClickListener(new h(this, controllerConnectPop));
        View findRequiredView9 = Utils.findRequiredView(view, R.id.tv_referrer, "method 'onClick'");
        this.j = findRequiredView9;
        findRequiredView9.setOnClickListener(new i(this, controllerConnectPop));
    }

    @CallSuper
    public void unbind() {
        ControllerConnectPop controllerConnectPop = this.a;
        if (controllerConnectPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        controllerConnectPop.etIp = null;
        controllerConnectPop.tvBtnConnect = null;
        controllerConnectPop.tvWifiSsid = null;
        controllerConnectPop.tvConnectTitle = null;
        controllerConnectPop.llConnectTypeSelect = null;
        controllerConnectPop.llConnectType = null;
        controllerConnectPop.ll_start_zb = null;
        controllerConnectPop.tvBtnHelp = null;
        controllerConnectPop.tvYkqIsLink = null;
        controllerConnectPop.tvDjwIsLink = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f29f.setOnClickListener(null);
        this.f29f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
        this.i.setOnClickListener(null);
        this.i = null;
        this.j.setOnClickListener(null);
        this.j = null;
    }
}

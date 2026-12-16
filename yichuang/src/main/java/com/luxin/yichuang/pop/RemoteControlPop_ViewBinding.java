package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RemoteControlPop_ViewBinding implements Unbinder {
    public RemoteControlPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ RemoteControlPop a;

        public a(RemoteControlPop_ViewBinding remoteControlPop_ViewBinding, RemoteControlPop remoteControlPop) {
            this.a = remoteControlPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ RemoteControlPop a;

        public b(RemoteControlPop_ViewBinding remoteControlPop_ViewBinding, RemoteControlPop remoteControlPop) {
            this.a = remoteControlPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ RemoteControlPop a;

        public c(RemoteControlPop_ViewBinding remoteControlPop_ViewBinding, RemoteControlPop remoteControlPop) {
            this.a = remoteControlPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public RemoteControlPop_ViewBinding(RemoteControlPop remoteControlPop, View view) {
        this.a = remoteControlPop;
        remoteControlPop.llYetConnect = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_yet_connect, "field 'llYetConnect'", LinearLayout.class);
        remoteControlPop.tvWifiSsid = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_wifi_ssid, "field 'tvWifiSsid'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_close, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, remoteControlPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_referrer, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, remoteControlPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.ll_connect_off, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, remoteControlPop));
    }

    @CallSuper
    public void unbind() {
        RemoteControlPop remoteControlPop = this.a;
        if (remoteControlPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        remoteControlPop.llYetConnect = null;
        remoteControlPop.tvWifiSsid = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

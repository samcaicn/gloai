package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class EwmPop_ViewBinding implements Unbinder {
    public EwmPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ EwmPop a;

        public a(EwmPop_ViewBinding ewmPop_ViewBinding, EwmPop ewmPop) {
            this.a = ewmPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ EwmPop a;

        public b(EwmPop_ViewBinding ewmPop_ViewBinding, EwmPop ewmPop) {
            this.a = ewmPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ EwmPop a;

        public c(EwmPop_ViewBinding ewmPop_ViewBinding, EwmPop ewmPop) {
            this.a = ewmPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ EwmPop a;

        public d(EwmPop_ViewBinding ewmPop_ViewBinding, EwmPop ewmPop) {
            this.a = ewmPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public EwmPop_ViewBinding(EwmPop ewmPop, View view) {
        this.a = ewmPop;
        ewmPop.rlContentQrCode = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_content_qr_code, "field 'rlContentQrCode'", RelativeLayout.class);
        ewmPop.ivUserHeadQrCode = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_user_head_qr_code, "field 'ivUserHeadQrCode'", ImageView.class);
        ewmPop.tvWxNameQrCode = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_wx_name_qr_code, "field 'tvWxNameQrCode'", TextView.class);
        ewmPop.tvQrCodeText = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_qr_code_text, "field 'tvQrCodeText'", TextView.class);
        ewmPop.tvQrCodeTextTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_qr_code_text_tip, "field 'tvQrCodeTextTip'", TextView.class);
        ewmPop.ivQrCode = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_qr_code, "field 'ivQrCode'", ImageView.class);
        ewmPop.llHelp = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_help, "field 'llHelp'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.iv_close_qr_code, "field 'ivCloseQrCode' and method 'onClick'");
        ewmPop.ivCloseQrCode = (ImageView) Utils.castView(findRequiredView, R.id.iv_close_qr_code, "field 'ivCloseQrCode'", ImageView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, ewmPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_bc_qr_code, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, ewmPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_bz_tx, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, ewmPop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_wzd, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, ewmPop));
    }

    @CallSuper
    public void unbind() {
        EwmPop ewmPop = this.a;
        if (ewmPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        ewmPop.rlContentQrCode = null;
        ewmPop.ivUserHeadQrCode = null;
        ewmPop.tvWxNameQrCode = null;
        ewmPop.tvQrCodeText = null;
        ewmPop.tvQrCodeTextTip = null;
        ewmPop.ivQrCode = null;
        ewmPop.llHelp = null;
        ewmPop.ivCloseQrCode = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
    }
}

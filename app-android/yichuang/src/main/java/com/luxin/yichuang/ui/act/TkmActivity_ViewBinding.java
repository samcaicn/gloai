package com.luxin.yichuang.ui.act;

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
public class TkmActivity_ViewBinding implements Unbinder {
    public TkmActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TkmActivity a;

        public a(TkmActivity_ViewBinding tkmActivity_ViewBinding, TkmActivity tkmActivity) {
            this.a = tkmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TkmActivity a;

        public b(TkmActivity_ViewBinding tkmActivity_ViewBinding, TkmActivity tkmActivity) {
            this.a = tkmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ TkmActivity a;

        public c(TkmActivity_ViewBinding tkmActivity_ViewBinding, TkmActivity tkmActivity) {
            this.a = tkmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ TkmActivity a;

        public d(TkmActivity_ViewBinding tkmActivity_ViewBinding, TkmActivity tkmActivity) {
            this.a = tkmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TkmActivity_ViewBinding(TkmActivity tkmActivity, View view) {
        this.a = tkmActivity;
        tkmActivity.llDls = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_dls, "field 'llDls'", LinearLayout.class);
        tkmActivity.tvDlsTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_dls_title, "field 'tvDlsTitle'", TextView.class);
        tkmActivity.ivDlsQrCode = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_dls_qr_code, "field 'ivDlsQrCode'", ImageView.class);
        tkmActivity.llGf = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_gf, "field 'llGf'", LinearLayout.class);
        tkmActivity.tvGfTkmTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_gf_tkm_title, "field 'tvGfTkmTitle'", TextView.class);
        tkmActivity.ivGfQrCode = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_gf_qr_code, "field 'ivGfQrCode'", ImageView.class);
        tkmActivity.llQrCodeDls = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_qr_code_dls, "field 'llQrCodeDls'", LinearLayout.class);
        tkmActivity.llQrCodeGf = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_qr_code_gf, "field 'llQrCodeGf'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_save_dls_tkm, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tkmActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_copy_dls_tkm, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, tkmActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_save_gf_tkm, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, tkmActivity));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_copy_gf_tkm, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, tkmActivity));
    }

    @CallSuper
    public void unbind() {
        TkmActivity tkmActivity = this.a;
        if (tkmActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tkmActivity.llDls = null;
        tkmActivity.tvDlsTitle = null;
        tkmActivity.ivDlsQrCode = null;
        tkmActivity.llGf = null;
        tkmActivity.tvGfTkmTitle = null;
        tkmActivity.ivGfQrCode = null;
        tkmActivity.llQrCodeDls = null;
        tkmActivity.llQrCodeGf = null;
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

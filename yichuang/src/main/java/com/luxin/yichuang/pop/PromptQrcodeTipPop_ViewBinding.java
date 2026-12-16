package com.luxin.yichuang.pop;

import android.graphics.BitmapFactory;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PromptQrcodeTipPop_ViewBinding implements Unbinder {
    public PromptQrcodeTipPop a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ PromptQrcodeTipPop a;

        public a(PromptQrcodeTipPop_ViewBinding promptQrcodeTipPop_ViewBinding, PromptQrcodeTipPop promptQrcodeTipPop) {
            this.a = promptQrcodeTipPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public PromptQrcodeTipPop_ViewBinding(PromptQrcodeTipPop promptQrcodeTipPop, View view) {
        this.a = promptQrcodeTipPop;
        promptQrcodeTipPop.ivQrCode = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_qr_code, "field 'ivQrCode'", ImageView.class);
        promptQrcodeTipPop.ivScan = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_scan_tip, "field 'ivScan'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364579, "method 'onViewClicked'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, promptQrcodeTipPop));
        promptQrcodeTipPop.qrcodeLogo = BitmapFactory.decodeResource(view.getContext().getResources(), R.drawable.icon_login_logo);
    }

    @CallSuper
    public void unbind() {
        PromptQrcodeTipPop promptQrcodeTipPop = this.a;
        if (promptQrcodeTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        promptQrcodeTipPop.ivQrCode = null;
        promptQrcodeTipPop.ivScan = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}

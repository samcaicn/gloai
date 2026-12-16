package com.luxin.yichuang.ui.act;

import android.graphics.BitmapFactory;
import android.view.View;
import android.widget.FrameLayout;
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
public class QrCodeSaveActivity_ViewBinding implements Unbinder {
    public QrCodeSaveActivity a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ QrCodeSaveActivity a;

        public a(QrCodeSaveActivity_ViewBinding qrCodeSaveActivity_ViewBinding, QrCodeSaveActivity qrCodeSaveActivity) {
            this.a = qrCodeSaveActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ QrCodeSaveActivity a;

        public b(QrCodeSaveActivity_ViewBinding qrCodeSaveActivity_ViewBinding, QrCodeSaveActivity qrCodeSaveActivity) {
            this.a = qrCodeSaveActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ QrCodeSaveActivity a;

        public c(QrCodeSaveActivity_ViewBinding qrCodeSaveActivity_ViewBinding, QrCodeSaveActivity qrCodeSaveActivity) {
            this.a = qrCodeSaveActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public QrCodeSaveActivity_ViewBinding(QrCodeSaveActivity qrCodeSaveActivity, View view) {
        this.a = qrCodeSaveActivity;
        qrCodeSaveActivity.ivUserHead = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_user_head, "field 'ivUserHead'", ImageView.class);
        qrCodeSaveActivity.tvUserName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_name, "field 'tvUserName'", TextView.class);
        qrCodeSaveActivity.tvYqm = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_yqm, "field 'tvYqm'", TextView.class);
        qrCodeSaveActivity.tvSmfs = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_smfs, "field 'tvSmfs'", TextView.class);
        qrCodeSaveActivity.llBtn = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_btn, "field 'llBtn'", LinearLayout.class);
        qrCodeSaveActivity.tvTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365531, "field 'tvTitle'", TextView.class);
        qrCodeSaveActivity.ivQrCode = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_qr_code, "field 'ivQrCode'", ImageView.class);
        qrCodeSaveActivity.llImg = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_img, "field 'llImg'", LinearLayout.class);
        qrCodeSaveActivity.flTitle = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_title, "field 'flTitle'", FrameLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_share, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, qrCodeSaveActivity));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, qrCodeSaveActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_copy_link, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, qrCodeSaveActivity));
        qrCodeSaveActivity.qrcodeLogo = BitmapFactory.decodeResource(view.getContext().getResources(), R.drawable.icon_login_logo);
    }

    @CallSuper
    public void unbind() {
        QrCodeSaveActivity qrCodeSaveActivity = this.a;
        if (qrCodeSaveActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        qrCodeSaveActivity.ivUserHead = null;
        qrCodeSaveActivity.tvUserName = null;
        qrCodeSaveActivity.tvYqm = null;
        qrCodeSaveActivity.tvSmfs = null;
        qrCodeSaveActivity.llBtn = null;
        qrCodeSaveActivity.tvTitle = null;
        qrCodeSaveActivity.ivQrCode = null;
        qrCodeSaveActivity.llImg = null;
        qrCodeSaveActivity.flTitle = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ThemePermissionTipPop_ViewBinding implements Unbinder {
    public ThemePermissionTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ThemePermissionTipPop a;

        public a(ThemePermissionTipPop_ViewBinding themePermissionTipPop_ViewBinding, ThemePermissionTipPop themePermissionTipPop) {
            this.a = themePermissionTipPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ThemePermissionTipPop a;

        public b(ThemePermissionTipPop_ViewBinding themePermissionTipPop_ViewBinding, ThemePermissionTipPop themePermissionTipPop) {
            this.a = themePermissionTipPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public ThemePermissionTipPop_ViewBinding(ThemePermissionTipPop themePermissionTipPop, View view) {
        this.a = themePermissionTipPop;
        themePermissionTipPop.ivQrCode = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_qr_code, "field 'ivQrCode'", ImageView.class);
        themePermissionTipPop.tvUid = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_uid, "field 'tvUid'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "method 'onViewClicked'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, themePermissionTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "method 'onViewClicked'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, themePermissionTipPop));
    }

    @CallSuper
    public void unbind() {
        ThemePermissionTipPop themePermissionTipPop = this.a;
        if (themePermissionTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        themePermissionTipPop.ivQrCode = null;
        themePermissionTipPop.tvUid = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}

package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.EditText;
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
public class ShouQuanTdScPop_ViewBinding implements Unbinder {
    public ShouQuanTdScPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ShouQuanTdScPop a;

        public a(ShouQuanTdScPop_ViewBinding shouQuanTdScPop_ViewBinding, ShouQuanTdScPop shouQuanTdScPop) {
            this.a = shouQuanTdScPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ShouQuanTdScPop a;

        public b(ShouQuanTdScPop_ViewBinding shouQuanTdScPop_ViewBinding, ShouQuanTdScPop shouQuanTdScPop) {
            this.a = shouQuanTdScPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ShouQuanTdScPop a;

        public c(ShouQuanTdScPop_ViewBinding shouQuanTdScPop_ViewBinding, ShouQuanTdScPop shouQuanTdScPop) {
            this.a = shouQuanTdScPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ShouQuanTdScPop_ViewBinding(ShouQuanTdScPop shouQuanTdScPop, View view) {
        this.a = shouQuanTdScPop;
        shouQuanTdScPop.tvTipTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365529, "field 'tvTipTitle'", TextView.class);
        shouQuanTdScPop.flEdit = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_edit, "field 'flEdit'", FrameLayout.class);
        shouQuanTdScPop.editPhone = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_phone, "field 'editPhone'", EditText.class);
        shouQuanTdScPop.llShouQuanInfo = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_shou_quan_info, "field 'llShouQuanInfo'", LinearLayout.class);
        shouQuanTdScPop.tvTip = (TextView) Utils.findRequiredViewAsType(view, 2131365523, "field 'tvTip'", TextView.class);
        shouQuanTdScPop.ivUserHead = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_user_head, "field 'ivUserHead'", ImageView.class);
        shouQuanTdScPop.tvUserName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_name, "field 'tvUserName'", TextView.class);
        shouQuanTdScPop.ivVipType = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_vip_type, "field 'ivVipType'", ImageView.class);
        shouQuanTdScPop.tvUserLaoShi = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_lao_shi, "field 'tvUserLaoShi'", TextView.class);
        shouQuanTdScPop.tvPhoneNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_phone_num, "field 'tvPhoneNum'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "field 'tvAffirm' and method 'onClick'");
        shouQuanTdScPop.tvAffirm = (TextView) Utils.castView(findRequiredView, 2131364299, "field 'tvAffirm'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, shouQuanTdScPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "field 'tvCancel' and method 'onClick'");
        shouQuanTdScPop.tvCancel = (TextView) Utils.castView(findRequiredView2, 2131364579, "field 'tvCancel'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, shouQuanTdScPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_zt, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, shouQuanTdScPop));
    }

    @CallSuper
    public void unbind() {
        ShouQuanTdScPop shouQuanTdScPop = this.a;
        if (shouQuanTdScPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        shouQuanTdScPop.tvTipTitle = null;
        shouQuanTdScPop.flEdit = null;
        shouQuanTdScPop.editPhone = null;
        shouQuanTdScPop.llShouQuanInfo = null;
        shouQuanTdScPop.tvTip = null;
        shouQuanTdScPop.ivUserHead = null;
        shouQuanTdScPop.tvUserName = null;
        shouQuanTdScPop.ivVipType = null;
        shouQuanTdScPop.tvUserLaoShi = null;
        shouQuanTdScPop.tvPhoneNum = null;
        shouQuanTdScPop.tvAffirm = null;
        shouQuanTdScPop.tvCancel = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

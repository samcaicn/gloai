package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DzYqmActivity_ViewBinding implements Unbinder {
    public DzYqmActivity a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ DzYqmActivity a;

        public a(DzYqmActivity_ViewBinding dzYqmActivity_ViewBinding, DzYqmActivity dzYqmActivity) {
            this.a = dzYqmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ DzYqmActivity a;

        public b(DzYqmActivity_ViewBinding dzYqmActivity_ViewBinding, DzYqmActivity dzYqmActivity) {
            this.a = dzYqmActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public DzYqmActivity_ViewBinding(DzYqmActivity dzYqmActivity, View view) {
        this.a = dzYqmActivity;
        dzYqmActivity.ivUserHead = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_user_head, "field 'ivUserHead'", ImageView.class);
        dzYqmActivity.ivVipType = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_vip_type, "field 'ivVipType'", ImageView.class);
        dzYqmActivity.tvUserName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_name, "field 'tvUserName'", TextView.class);
        dzYqmActivity.tvSpecialCode = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_special_code, "field 'tvSpecialCode'", TextView.class);
        dzYqmActivity.editInputYqmJp = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_input_yqm_jp, "field 'editInputYqmJp'", EditText.class);
        dzYqmActivity.editInputYqmPt = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_input_yqm_pt, "field 'editInputYqmPt'", EditText.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_cx_jp, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, dzYqmActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_cx_pt, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, dzYqmActivity));
    }

    @CallSuper
    public void unbind() {
        DzYqmActivity dzYqmActivity = this.a;
        if (dzYqmActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        dzYqmActivity.ivUserHead = null;
        dzYqmActivity.ivVipType = null;
        dzYqmActivity.tvUserName = null;
        dzYqmActivity.tvSpecialCode = null;
        dzYqmActivity.editInputYqmJp = null;
        dzYqmActivity.editInputYqmPt = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}

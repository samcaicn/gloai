package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VipPop_ViewBinding implements Unbinder {
    public VipPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ VipPop a;

        public a(VipPop_ViewBinding vipPop_ViewBinding, VipPop vipPop) {
            this.a = vipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ VipPop a;

        public b(VipPop_ViewBinding vipPop_ViewBinding, VipPop vipPop) {
            this.a = vipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ VipPop a;

        public c(VipPop_ViewBinding vipPop_ViewBinding, VipPop vipPop) {
            this.a = vipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public VipPop_ViewBinding(VipPop vipPop, View view) {
        this.a = vipPop;
        vipPop.ivUserHead = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_user_head, "field 'ivUserHead'", ImageView.class);
        vipPop.ivVipType = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_vip_type, "field 'ivVipType'", ImageView.class);
        vipPop.tvUserName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_name, "field 'tvUserName'", TextView.class);
        vipPop.rvVipInfo = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_vip_info, "field 'rvVipInfo'", RecyclerView.class);
        vipPop.tvVipTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_tip, "field 'tvVipTip'", TextView.class);
        vipPop.ivLeftMore = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_left_more, "field 'ivLeftMore'", ImageView.class);
        vipPop.tvLeftMore = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_left_more, "field 'tvLeftMore'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_look_vip_qy, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, vipPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_look_vip_type, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, vipPop));
        View findRequiredView3 = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, vipPop));
    }

    @CallSuper
    public void unbind() {
        VipPop vipPop = this.a;
        if (vipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        vipPop.ivUserHead = null;
        vipPop.ivVipType = null;
        vipPop.tvUserName = null;
        vipPop.rvVipInfo = null;
        vipPop.tvVipTip = null;
        vipPop.ivLeftMore = null;
        vipPop.tvLeftMore = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

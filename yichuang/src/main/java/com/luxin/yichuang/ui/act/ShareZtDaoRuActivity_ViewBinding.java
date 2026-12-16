package com.luxin.yichuang.ui.act;

import android.view.View;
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
public class ShareZtDaoRuActivity_ViewBinding implements Unbinder {
    public ShareZtDaoRuActivity a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ShareZtDaoRuActivity a;

        public a(ShareZtDaoRuActivity_ViewBinding shareZtDaoRuActivity_ViewBinding, ShareZtDaoRuActivity shareZtDaoRuActivity) {
            this.a = shareZtDaoRuActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ShareZtDaoRuActivity a;

        public b(ShareZtDaoRuActivity_ViewBinding shareZtDaoRuActivity_ViewBinding, ShareZtDaoRuActivity shareZtDaoRuActivity) {
            this.a = shareZtDaoRuActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ShareZtDaoRuActivity a;

        public c(ShareZtDaoRuActivity_ViewBinding shareZtDaoRuActivity_ViewBinding, ShareZtDaoRuActivity shareZtDaoRuActivity) {
            this.a = shareZtDaoRuActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ShareZtDaoRuActivity_ViewBinding(ShareZtDaoRuActivity shareZtDaoRuActivity, View view) {
        this.a = shareZtDaoRuActivity;
        shareZtDaoRuActivity.rlLogin = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_login, "field 'rlLogin'", RelativeLayout.class);
        shareZtDaoRuActivity.llDaoRu = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_dao_ru, "field 'llDaoRu'", LinearLayout.class);
        shareZtDaoRuActivity.tvVipInfo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_info, "field 'tvVipInfo'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_dao_ru, "field 'tvDaoRu' and method 'onClick'");
        shareZtDaoRuActivity.tvDaoRu = (TextView) Utils.castView(findRequiredView, R.id.tv_dao_ru, "field 'tvDaoRu'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, shareZtDaoRuActivity));
        shareZtDaoRuActivity.tvDaoRuZipName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_dao_ru_zip_name, "field 'tvDaoRuZipName'", TextView.class);
        shareZtDaoRuActivity.tvDaoRuRule = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_dao_ru_rule, "field 'tvDaoRuRule'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_login, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, shareZtDaoRuActivity));
        View findRequiredView3 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, shareZtDaoRuActivity));
    }

    @CallSuper
    public void unbind() {
        ShareZtDaoRuActivity shareZtDaoRuActivity = this.a;
        if (shareZtDaoRuActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        shareZtDaoRuActivity.rlLogin = null;
        shareZtDaoRuActivity.llDaoRu = null;
        shareZtDaoRuActivity.tvVipInfo = null;
        shareZtDaoRuActivity.tvDaoRu = null;
        shareZtDaoRuActivity.tvDaoRuZipName = null;
        shareZtDaoRuActivity.tvDaoRuRule = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

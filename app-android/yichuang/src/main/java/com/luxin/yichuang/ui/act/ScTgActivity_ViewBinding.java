package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.cardview.widget.CardView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.six.common.view.NiceImageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgActivity_ViewBinding implements Unbinder {
    public ScTgActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f136f;
    public View g;
    public View h;
    public View i;
    public View j;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgActivity a;

        public a(ScTgActivity_ViewBinding scTgActivity_ViewBinding, ScTgActivity scTgActivity) {
            this.a = scTgActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgActivity a;

        public b(ScTgActivity_ViewBinding scTgActivity_ViewBinding, ScTgActivity scTgActivity) {
            this.a = scTgActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgActivity a;

        public c(ScTgActivity_ViewBinding scTgActivity_ViewBinding, ScTgActivity scTgActivity) {
            this.a = scTgActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgActivity a;

        public d(ScTgActivity_ViewBinding scTgActivity_ViewBinding, ScTgActivity scTgActivity) {
            this.a = scTgActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgActivity a;

        public e(ScTgActivity_ViewBinding scTgActivity_ViewBinding, ScTgActivity scTgActivity) {
            this.a = scTgActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgActivity a;

        public f(ScTgActivity_ViewBinding scTgActivity_ViewBinding, ScTgActivity scTgActivity) {
            this.a = scTgActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgActivity a;

        public g(ScTgActivity_ViewBinding scTgActivity_ViewBinding, ScTgActivity scTgActivity) {
            this.a = scTgActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgActivity a;

        public h(ScTgActivity_ViewBinding scTgActivity_ViewBinding, ScTgActivity scTgActivity) {
            this.a = scTgActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgActivity a;

        public i(ScTgActivity_ViewBinding scTgActivity_ViewBinding, ScTgActivity scTgActivity) {
            this.a = scTgActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public ScTgActivity_ViewBinding(ScTgActivity scTgActivity, View view) {
        this.a = scTgActivity;
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_sel_tg_sc, "field 'llSelTgSc' and method 'onViewClicked'");
        scTgActivity.llSelTgSc = (LinearLayout) Utils.castView(findRequiredView, R.id.ll_sel_tg_sc, "field 'llSelTgSc'", LinearLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, scTgActivity));
        scTgActivity.tvSelScType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sel_sc_type, "field 'tvSelScType'", TextView.class);
        scTgActivity.rlYetSelTgSc = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_yet_sel_tg_sc, "field 'rlYetSelTgSc'", RelativeLayout.class);
        scTgActivity.cardScRoot = (CardView) Utils.findRequiredViewAsType(view, R.id.card_sc_root, "field 'cardScRoot'", CardView.class);
        scTgActivity.ivTgCjz1 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_tg_cjz1, "field 'ivTgCjz1'", NiceImageView.class);
        scTgActivity.ivTgCjz2 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_tg_cjz2, "field 'ivTgCjz2'", NiceImageView.class);
        scTgActivity.ivTgCjz3 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_tg_cjz3, "field 'ivTgCjz3'", NiceImageView.class);
        scTgActivity.ivTgCjz4 = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_tg_cjz4, "field 'ivTgCjz4'", NiceImageView.class);
        scTgActivity.ivTgCjGj = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_tg_cj_gj, "field 'ivTgCjGj'", NiceImageView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_delete, "field 'ivDelete' and method 'onViewClicked'");
        scTgActivity.ivDelete = (ImageView) Utils.castView(findRequiredView2, R.id.iv_delete, "field 'ivDelete'", ImageView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, scTgActivity));
        scTgActivity.tvTgScName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sc_name, "field 'tvTgScName'", TextView.class);
        scTgActivity.tvScTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sc_title, "field 'tvScTitle'", TextView.class);
        scTgActivity.editScTitle = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_sc_title, "field 'editScTitle'", EditText.class);
        scTgActivity.tvInputTitleCunt = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_input_title_cunt, "field 'tvInputTitleCunt'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.fl_click_upload, "field 'flClickUpload' and method 'onViewClicked'");
        scTgActivity.flClickUpload = (FrameLayout) Utils.castView(findRequiredView3, R.id.fl_click_upload, "field 'flClickUpload'", FrameLayout.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, scTgActivity));
        scTgActivity.flSelXg = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_sel_xg, "field 'flSelXg'", FrameLayout.class);
        scTgActivity.ivXgCover = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_xg_cover, "field 'ivXgCover'", ImageView.class);
        scTgActivity.editScMs = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_sc_ms, "field 'editScMs'", EditText.class);
        scTgActivity.tvScMsTextCunt = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sc_ms_text_cunt, "field 'tvScMsTextCunt'", TextView.class);
        scTgActivity.editScPrice = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_sc_price, "field 'editScPrice'", EditText.class);
        scTgActivity.tvIosPrice = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ios_price, "field 'tvIosPrice'", TextView.class);
        scTgActivity.llNoPass = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_no_pass, "field 'llNoPass'", LinearLayout.class);
        scTgActivity.tvNoPassContent = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_no_pass_content, "field 'tvNoPassContent'", TextView.class);
        scTgActivity.checkboxXy = (CheckBox) Utils.findRequiredViewAsType(view, R.id.checkbox_xy, "field 'checkboxXy'", CheckBox.class);
        scTgActivity.tvXy = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_xy, "field 'tvXy'", TextView.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_tg, "field 'tvTg' and method 'onViewClicked'");
        scTgActivity.tvTg = (TextView) Utils.castView(findRequiredView4, R.id.tv_tg, "field 'tvTg'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, scTgActivity));
        scTgActivity.llOpenProtect = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_open_protect, "field 'llOpenProtect'", LinearLayout.class);
        scTgActivity.switchOpenProtect = (Switch) Utils.findRequiredViewAsType(view, R.id.switch_open_protect, "field 'switchOpenProtect'", Switch.class);
        scTgActivity.llSelGjKtType = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_sel_gj_kt_type, "field 'llSelGjKtType'", LinearLayout.class);
        scTgActivity.ivSelGjTypeKl = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_sel_gj_type_kl, "field 'ivSelGjTypeKl'", ImageView.class);
        scTgActivity.ivSelGjTypeKlan = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_sel_gj_type_klan, "field 'ivSelGjTypeKlan'", ImageView.class);
        scTgActivity.ivSelGjTypeBk = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_sel_gj_type_bk, "field 'ivSelGjTypeBk'", ImageView.class);
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_help, "method 'onViewClicked'");
        this.f136f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, scTgActivity));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_click_change_xg, "method 'onViewClicked'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, scTgActivity));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.ll_sel_gj_type_kl, "method 'onViewClicked'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, scTgActivity));
        View findRequiredView8 = Utils.findRequiredView(view, R.id.ll_sel_gj_type_klan, "method 'onViewClicked'");
        this.i = findRequiredView8;
        findRequiredView8.setOnClickListener(new h(this, scTgActivity));
        View findRequiredView9 = Utils.findRequiredView(view, R.id.ll_sel_gj_type_bk, "method 'onViewClicked'");
        this.j = findRequiredView9;
        findRequiredView9.setOnClickListener(new i(this, scTgActivity));
    }

    @CallSuper
    public void unbind() {
        ScTgActivity scTgActivity = this.a;
        if (scTgActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        scTgActivity.llSelTgSc = null;
        scTgActivity.tvSelScType = null;
        scTgActivity.rlYetSelTgSc = null;
        scTgActivity.cardScRoot = null;
        scTgActivity.ivTgCjz1 = null;
        scTgActivity.ivTgCjz2 = null;
        scTgActivity.ivTgCjz3 = null;
        scTgActivity.ivTgCjz4 = null;
        scTgActivity.ivTgCjGj = null;
        scTgActivity.ivDelete = null;
        scTgActivity.tvTgScName = null;
        scTgActivity.tvScTitle = null;
        scTgActivity.editScTitle = null;
        scTgActivity.tvInputTitleCunt = null;
        scTgActivity.flClickUpload = null;
        scTgActivity.flSelXg = null;
        scTgActivity.ivXgCover = null;
        scTgActivity.editScMs = null;
        scTgActivity.tvScMsTextCunt = null;
        scTgActivity.editScPrice = null;
        scTgActivity.tvIosPrice = null;
        scTgActivity.llNoPass = null;
        scTgActivity.tvNoPassContent = null;
        scTgActivity.checkboxXy = null;
        scTgActivity.tvXy = null;
        scTgActivity.tvTg = null;
        scTgActivity.llOpenProtect = null;
        scTgActivity.switchOpenProtect = null;
        scTgActivity.llSelGjKtType = null;
        scTgActivity.ivSelGjTypeKl = null;
        scTgActivity.ivSelGjTypeKlan = null;
        scTgActivity.ivSelGjTypeBk = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f136f.setOnClickListener(null);
        this.f136f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
        this.i.setOnClickListener(null);
        this.i = null;
        this.j.setOnClickListener(null);
        this.j = null;
    }
}

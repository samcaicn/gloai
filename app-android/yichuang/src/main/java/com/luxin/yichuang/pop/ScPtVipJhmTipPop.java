package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import glide.w_.a.i.b.a;
import glide.w_.a.m.b;
import glide.w_.a.m.c;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScPtVipJhmTipPop extends BasePopupWindow {

    @BindView(R.id.edit_jhm)
    public EditText editJhm;

    @BindView(R.id.fl_edit)
    public FrameLayout flEdit;

    @BindView(2131362404)
    public ImageView ivClose;
    public a k;
    public boolean l;

    @BindView(2131364299)
    public TextView tvAffirm;

    @BindView(2131364579)
    public TextView tvCancel;

    @BindView(R.id.tv_jhm)
    public TextView tvJhm;

    @BindView(2131365528)
    public TextView tvTipContent;

    @BindView(2131365529)
    public TextView tvTipTitle;

    public ScPtVipJhmTipPop(Context context) {
        super(context);
        this.l = true;
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099698));
        this.flEdit.setVisibility(8);
        this.editJhm.setVisibility(8);
    }

    public View b() {
        View e = e(R.layout.pop_sc_pt_jhm_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    public String e0() {
        return this.editJhm.getText().toString();
    }

    public void f0(boolean z) {
        this.l = z;
    }

    public void g0(String str) {
        this.tvJhm.setText(str);
    }

    public void h0(a aVar) {
        this.k = aVar;
    }

    public void i0(String str) {
        this.tvTipContent.setText(str);
    }

    public void j0(String str) {
        this.tvTipTitle.setText(str);
    }

    public void k0(String str) {
        this.tvAffirm.setText(str);
    }

    public void l0(String str) {
        this.tvCancel.setText(str);
    }

    public void m0() {
        this.flEdit.setVisibility(0);
        this.editJhm.setVisibility(0);
    }

    public void n0() {
        this.ivClose.setVisibility(0);
    }

    @OnClick({2131364299, 2131364579, 2131362404, R.id.tv_zt})
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131362404:
                f();
                return;
            case 2131364299:
                a aVar = this.k;
                if (aVar != null) {
                    aVar.affirm();
                }
                if (this.l) {
                    f();
                    return;
                }
                return;
            case 2131364579:
                a aVar2 = this.k;
                if (aVar2 != null) {
                    aVar2.cancel();
                }
                f();
                return;
            case R.id.tv_zt /* 2131365718 */:
                String o = c.o(i());
                if (TextUtils.isEmpty(o)) {
                    b.f("剪切板内容为空!");
                    return;
                } else {
                    this.editJhm.setText(o);
                    b.f("粘贴成功!");
                    return;
                }
            default:
                return;
        }
    }
}

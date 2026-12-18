package com.luxin.yichuang.pop;

import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.net.requestBean.PhoneLoginRequest;
import glide.w_.a.f.e_;
import glide.w_.a.f.f_;
import glide.w_.a.m.c;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScPtVipJhmMoreTipPop extends BasePopupWindow {

    @BindView(R.id.edit_tag)
    public EditText editTag;

    @BindView(R.id.edit_dz_jhm)
    public EditText edit_dz_jhm;

    @BindView(R.id.fl_edit)
    public FrameLayout flEdit;

    @BindView(2131362404)
    public ImageView ivClose;

    @BindView(R.id.iv_dz_ok)
    public ImageView iv_dz_ok;
    public boolean k;
    public boolean l;

    @BindView(R.id.ll_dz_view)
    public LinearLayout ll_dz_view;
    public glide.w_.a.i.b.a m;
    public boolean n;
    public String o;

    @BindView(2131364299)
    public TextView tvAffirm;

    @BindView(2131364579)
    public TextView tvCancel;

    @BindView(R.id.tv_jhm)
    public TextView tvJhm;

    @BindView(2131365523)
    public TextView tvTip;

    @BindView(2131365528)
    public TextView tvTipContent;

    @BindView(2131365529)
    public TextView tvTipTitle;

    @BindView(R.id.tv_affirm_use)
    public TextView tv_affirm_use;

    @BindView(R.id.tv_dz_yqm_tip)
    public TextView tv_dz_yqm_tip;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String obj = editable.toString();
            if (!TextUtils.isEmpty(obj)) {
                String lowerCase = obj.toLowerCase();
                ScPtVipJhmMoreTipPop.this.edit_dz_jhm.removeTextChangedListener(this);
                ScPtVipJhmMoreTipPop.this.edit_dz_jhm.setText(lowerCase);
                ScPtVipJhmMoreTipPop.this.edit_dz_jhm.setSelection(lowerCase.length());
                ScPtVipJhmMoreTipPop.this.edit_dz_jhm.addTextChangedListener(this);
                glide.w_.a.m.a.b("aaat", "转小写");
            }
            if (TextUtils.isEmpty(ScPtVipJhmMoreTipPop.this.o)) {
                return;
            }
            if (TextUtils.equals(editable.toString(), ScPtVipJhmMoreTipPop.this.o)) {
                ScPtVipJhmMoreTipPop.this.tv_dz_yqm_tip.setText("提示：此激活码可以使用");
                ScPtVipJhmMoreTipPop.this.tv_dz_yqm_tip.setTextColor(Color.parseColor("#00BF49"));
                ScPtVipJhmMoreTipPop.this.tv_affirm_use.setVisibility(8);
                ScPtVipJhmMoreTipPop.this.iv_dz_ok.setVisibility(0);
                ScPtVipJhmMoreTipPop.this.k = true;
                ScPtVipJhmMoreTipPop.this.tvAffirm.setBackgroundResource(2131232576);
                return;
            }
            ScPtVipJhmMoreTipPop.this.tv_dz_yqm_tip.setText("激活码为6位，需同时包数字和字母(小写)");
            ScPtVipJhmMoreTipPop.this.tv_dz_yqm_tip.setTextColor(Color.parseColor("#FF3D3D"));
            ScPtVipJhmMoreTipPop.this.tv_affirm_use.setVisibility(0);
            ScPtVipJhmMoreTipPop.this.iv_dz_ok.setVisibility(8);
            ScPtVipJhmMoreTipPop.this.k = false;
            ScPtVipJhmMoreTipPop.this.tvAffirm.setBackgroundResource(R.drawable.sel_login_btn_un);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<Boolean>> {
        public final /* synthetic */ String d;

        public b(String str) {
            this.d = str;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
            ScPtVipJhmMoreTipPop.this.tv_dz_yqm_tip.setText(str);
            ScPtVipJhmMoreTipPop.this.tv_dz_yqm_tip.setTextColor(Color.parseColor("#FF3D3D"));
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Boolean> baseObjectResponse) {
            if (!baseObjectResponse.getData().booleanValue()) {
                ScPtVipJhmMoreTipPop.this.tv_dz_yqm_tip.setText("提示：此激活码已被他人占用，请重新输入");
                ScPtVipJhmMoreTipPop.this.tv_dz_yqm_tip.setTextColor(Color.parseColor("#FF3D3D"));
                return;
            }
            ScPtVipJhmMoreTipPop.this.k = true;
            ScPtVipJhmMoreTipPop.this.tvAffirm.setBackgroundResource(2131232576);
            ScPtVipJhmMoreTipPop.this.o = this.d;
            ScPtVipJhmMoreTipPop.this.tv_dz_yqm_tip.setText("提示：此激活码可以使用");
            ScPtVipJhmMoreTipPop.this.tv_dz_yqm_tip.setTextColor(Color.parseColor("#00BF49"));
            ScPtVipJhmMoreTipPop.this.tv_affirm_use.setVisibility(8);
            ScPtVipJhmMoreTipPop.this.iv_dz_ok.setVisibility(0);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public ScPtVipJhmMoreTipPop(Context context) {
        super(context);
        this.l = true;
        this.n = true;
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099698));
        N(false);
        this.tvJhm.setVisibility(8);
        this.iv_dz_ok.setVisibility(8);
        this.edit_dz_jhm.addTextChangedListener(new a());
    }

    public View b() {
        View e = e(R.layout.pop_sc_pt_jhm_more_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    public String h0() {
        return this.editTag.getText().toString();
    }

    public String i0() {
        return this.o;
    }

    public void j0(boolean z) {
        this.n = z;
    }

    public void k0(String str) {
        this.tvJhm.setText(str);
    }

    public void l0(glide.w_.a.i.b.a aVar) {
        this.m = aVar;
    }

    public void m0(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.editTag.setText(str);
    }

    public void n0() {
        this.ivClose.setVisibility(0);
    }

    public void o0(String str, boolean z) {
        N(true);
        this.l = false;
        this.tvTipTitle.setText("这是能不限次数激活的普通VIP激活码");
        this.ll_dz_view.setVisibility(8);
        this.tvJhm.setText("当前激活码：" + str);
        this.tvJhm.setVisibility(0);
        this.tvAffirm.setBackgroundResource(2131232576);
        this.tvAffirm.setText("确定修改");
        this.tvTipTitle.setText("修改激活码备注");
        if (z) {
            this.tvTip.setText("请在下方填写 此渠道普通VIP激活码 备注说明，比如：“抖音直播获客“、“快手直播获客“、 “抖音短视频获客“ 、“9月21日获客”我们会帮你分类统计获客情况。");
        } else {
            this.editTag.setHint("在此填写 该激活码的备注说明");
            this.tvTip.setText("请在下方填写激活备注，备注内容可以是 对方的 微信或抖音或快手的 呢称或其他方便自己识别与管理的名称。");
        }
    }

    @OnClick({R.id.tv_affirm_use, 2131364299, 2131364579, 2131362404, R.id.tv_zt})
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131362404:
            case 2131364579:
                glide.w_.a.i.b.a aVar = this.m;
                if (aVar != null) {
                    aVar.cancel();
                }
                f();
                return;
            case 2131364299:
                if (!this.l && TextUtils.isEmpty(h0())) {
                    glide.w_.a.m.b.f("请输入备注说明！");
                    return;
                }
                if (this.l && !this.k) {
                    glide.w_.a.m.b.f("请先验证普通会员激活码是否可以使用");
                    return;
                }
                glide.w_.a.i.b.a aVar2 = this.m;
                if (aVar2 != null) {
                    aVar2.affirm();
                }
                if (this.n) {
                    f();
                    return;
                }
                return;
            case R.id.tv_affirm_use /* 2131364301 */:
                String obj = this.edit_dz_jhm.getText().toString();
                if (c.G(obj)) {
                    PhoneLoginRequest phoneLoginRequest = new PhoneLoginRequest();
                    phoneLoginRequest.setCdk(obj);
                    glide.a(((glide.r_.a.h.d.a) e.a().b(glide.r_.a.h.d.a_.class)).y(phoneLoginRequest), new b(obj));
                    return;
                }
                return;
            case R.id.tv_zt /* 2131365718 */:
                String o = c.o(i());
                if (TextUtils.isEmpty(o)) {
                    glide.w_.a.m.b.f("剪切板内容为空!");
                    return;
                } else {
                    this.editTag.setText(o);
                    glide.w_.a.m.b.f("粘贴成功!");
                    return;
                }
            default:
                return;
        }
    }
}

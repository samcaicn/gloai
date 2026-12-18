package com.luxin.yichuang.pop;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.google.gson.Gson;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.app.CommonApp;
import com.six.common.pop.TipPop;
import glide.r_.a.d.p;
import glide.r_.a.n.g.s;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PromptDialog extends Dialog {
    public Context a;
    public String b;
    public int c;
    public BgBean d;
    public e e;

    @BindView(R.id.et_text)
    public EditText etText;

    @BindView(R.id.tv_btn_close)
    public TextView tvBtnClose;

    @BindView(R.id.tv_btn_next_line)
    public TextView tvBtnNextLine;

    @BindView(R.id.tv_btn_paste)
    public TextView tvBtnPaste;

    @BindView(R.id.tv_btn_save)
    public TextView tvBtnSave;

    @BindView(R.id.tv_btn_text_size_bigger)
    public TextView tvBtnTextSizeBigger;

    @BindView(R.id.tv_btn_text_size_nomal)
    public TextView tvBtnTextSizeNomal;

    @BindView(R.id.tv_text_num)
    public TextView tvTextNum;

    @BindView(R.id.tv_ty)
    public TextView tvTy;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((InputMethodManager) PromptDialog.this.a.getSystemService("input_method")).toggleSoftInput(0, 2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(PromptDialog.this.etText.getText())) {
                return;
            }
            PromptDialog.this.tvTextNum.setText(PromptDialog.this.etText.getText().length() + "/5000");
            if (PromptDialog.this.etText.getText().length() > 5000) {
                EditText editText = PromptDialog.this.etText;
                editText.setText(editText.getText().toString().substring(0, 5000));
                EditText editText2 = PromptDialog.this.etText;
                editText2.setSelection(editText2.getText().toString().length());
                glide.w_.a.m.b.f("最多只能输入5000字");
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements TextView.OnEditorActionListener {
        public c(PromptDialog promptDialog) {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.w_.a.i.b.a {
        public d() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            PromptDialog.this.dismiss();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            PromptDialog.this.show();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface e {
        void a(TemplateEntity templateEntity);
    }

    public PromptDialog(@NonNull Context context, int i) {
        super(context, i);
        this.b = "";
        this.c = 0;
    }

    public PromptDialog(Context context, BgBean bgBean) {
        this(context, R.style.Dialog);
        this.a = context;
        this.b = bgBean.getPromptContent();
        this.c = bgBean.getPromptTextSizeType();
        this.d = bgBean;
    }

    public void b() {
        this.etText.setFocusable(true);
        this.etText.setFocusableInTouchMode(true);
        this.etText.requestFocus();
        this.etText.postDelayed(new a(), 200L);
        this.tvTextNum.setText("0/5000");
        if (!TextUtils.isEmpty(this.b)) {
            this.etText.setText(this.b);
            this.tvTextNum.setText(this.b.length() + "/5000");
        }
        this.etText.addTextChangedListener(new b());
        this.etText.setOnEditorActionListener(new c(this));
        e(this.c);
        this.tvTy.setVisibility(0);
        if (glide.w_.a.b.b.x()) {
            this.tvTy.setVisibility(8);
        }
    }

    public synchronized void c(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    public void d(e eVar) {
        this.e = eVar;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        glide.r_.a.n.d.r = false;
        super.dismiss();
    }

    public void e(int i) {
        if (i == 0) {
            this.etText.setTextSize(13.0f);
            this.etText.setTypeface(Typeface.defaultFromStyle(0));
            this.tvBtnTextSizeNomal.setTextColor(Color.parseColor("#ff7e51ff"));
            this.tvBtnTextSizeBigger.setTextColor(Color.parseColor("#6F6C7D"));
            this.tvBtnTextSizeNomal.setBackgroundResource(R.drawable.shape_prompt_sel);
            this.tvBtnTextSizeBigger.setBackgroundResource(R.drawable.shape_prompt_nomal);
        } else {
            this.etText.setTextSize(16.0f);
            this.etText.setTypeface(Typeface.defaultFromStyle(1));
            this.tvBtnTextSizeNomal.setTextColor(Color.parseColor("#6F6C7D"));
            this.tvBtnTextSizeBigger.setTextColor(Color.parseColor("#ff7e51ff"));
            this.tvBtnTextSizeNomal.setBackgroundResource(R.drawable.shape_prompt_nomal);
            this.tvBtnTextSizeBigger.setBackgroundResource(R.drawable.shape_prompt_sel);
        }
        this.c = i;
    }

    @OnClick({R.id.tv_btn_text_size_nomal, R.id.tv_btn_text_size_bigger, R.id.tv_btn_next_line, R.id.tv_btn_paste, R.id.tv_btn_close, R.id.tv_btn_save})
    public void onClick(View view) {
        String str;
        switch (view.getId()) {
            case R.id.tv_btn_close /* 2131364440 */:
                if ((this.b == null && !TextUtils.isEmpty(this.etText.getText().toString())) || ((str = this.b) != null && !TextUtils.equals(str, this.etText.getText().toString()))) {
                    TipPop tipPop = new TipPop(this.a);
                    tipPop.q0("温馨提示");
                    tipPop.l0("修改的内容未保存，是否退出？");
                    tipPop.i0("确定");
                    tipPop.j0("取消");
                    tipPop.p0(new d());
                    tipPop.a0();
                }
                dismiss();
                return;
            case R.id.tv_btn_next_line /* 2131364484 */:
                if (TextUtils.isEmpty(this.etText.getText())) {
                    this.etText.setText("\n");
                    return;
                } else {
                    this.etText.getText().insert(this.etText.getSelectionStart(), "\n");
                    return;
                }
            case R.id.tv_btn_paste /* 2131364490 */:
                String str2 = this.etText.getText().toString() + glide.w_.a.m.c.o(getContext());
                if (str2.length() > 5000) {
                    this.etText.setText(str2.substring(0, 5000));
                    glide.w_.a.m.b.f("最多只能输入5000字");
                } else {
                    this.etText.setText(str2);
                }
                EditText editText = this.etText;
                editText.setSelection(editText.getText().length());
                return;
            case R.id.tv_btn_save /* 2131364531 */:
                this.d.setPromptContent(this.etText.getText().toString());
                this.d.setPromptTextSizeType(this.c);
                TemplateEntity F = s.i().F(this.d);
                e eVar = this.e;
                if (eVar == null) {
                    q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
                } else if (F != null) {
                    eVar.a(F);
                }
                glide.w_.a.m.b.f("场景提词保存成功!");
                dismiss();
                c('c' + new Gson().toJson(s.i().m()));
                return;
            case R.id.tv_btn_text_size_bigger /* 2131364544 */:
                e(1);
                return;
            case R.id.tv_btn_text_size_nomal /* 2131364545 */:
                e(0);
                return;
            default:
                return;
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = View.inflate(getContext(), R.layout.pop_prompt, null);
        ButterKnife.bind(this, inflate);
        setContentView(inflate);
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = glide.w_.a.m.c.y() - glide.w_.a.m.c.i(60.0f);
        window.setAttributes(attributes);
        b();
    }

    @Override // android.app.Dialog
    public void show() {
        glide.r_.a.n.d.r = true;
        super.show();
    }
}

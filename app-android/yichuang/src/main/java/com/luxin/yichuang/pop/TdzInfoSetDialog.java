package com.luxin.yichuang.pop;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import glide.w_.a.m.b;
import glide.w_.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdzInfoSetDialog extends Dialog implements View.OnClickListener {
    public EditText a;
    public TextView b;
    public TextView c;
    public TextView d;
    public String e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnClickListener f71f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(TdzInfoSetDialog.this.a.getText())) {
                return;
            }
            TdzInfoSetDialog.this.b.setText(TdzInfoSetDialog.this.a.getText().length() + "/225");
            if (TdzInfoSetDialog.this.a.getText().length() > 225) {
                EditText editText = TdzInfoSetDialog.this.a;
                editText.setText(editText.getText().toString().substring(0, 225));
                EditText editText2 = TdzInfoSetDialog.this.a;
                editText2.setSelection(editText2.getText().toString().length());
                b.f("最多只能输入225个字");
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public TdzInfoSetDialog(@NonNull Context context) {
        this(context, R.style.Dialog);
    }

    public TdzInfoSetDialog(@NonNull Context context, int i) {
        super(context, i);
    }

    public String a() {
        return this.e;
    }

    public void b(View.OnClickListener onClickListener) {
        this.f71f = onClickListener;
    }

    public void c(String str) {
        this.e = str;
        this.a.setText(str);
        EditText editText = this.a;
        editText.setSelection(editText.getText().length());
        this.a.requestFocus();
    }

    @Override // android.view.View.OnClickListener
    @OnClick({2131364579, 2131364299})
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131364299) {
            if (id != 2131364579) {
                return;
            }
            dismiss();
        } else {
            this.e = this.a.getText().toString();
            View.OnClickListener onClickListener = this.f71f;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = View.inflate(getContext(), R.layout.pop_tdz_info_set, null);
        this.a = (EditText) inflate.findViewById(R.id.edit_template_name);
        this.b = (TextView) inflate.findViewById(R.id.tv_text_num);
        this.c = (TextView) inflate.findViewById(2131364579);
        this.d = (TextView) inflate.findViewById(2131364299);
        this.c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        setContentView(inflate);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = c.y() - c.i(60.0f);
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(false);
        this.b.setText(this.a.getText().length() + "/225");
        this.a.addTextChangedListener(new a());
    }
}

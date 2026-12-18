package com.luxin.yichuang.pop;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import glide.w_.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class InputMsgDialog extends Dialog implements View.OnClickListener {
    public EditText a;
    public TextView b;

    public InputMsgDialog(@NonNull Context context) {
        this(context, R.style.Dialog2);
    }

    public InputMsgDialog(@NonNull Context context, int i) {
        super(context, i);
    }

    public String a() {
        String obj = this.a.getText().toString();
        this.a.setText("");
        return obj;
    }

    public void b() {
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.a.getWindowToken(), 0);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        b();
        super.dismiss();
    }

    @Override // android.view.View.OnClickListener
    @OnClick({R.id.tv_send_msg})
    public void onClick(View view) {
        if (view.getId() != 2131365336) {
            return;
        }
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = View.inflate(getContext(), R.layout.pop_input_msg, null);
        this.a = (EditText) inflate.findViewById(R.id.edit_send_msg);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_send_msg);
        this.b = textView;
        textView.setOnClickListener(this);
        setContentView(inflate);
        Window window = getWindow();
        window.setGravity(80);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = c.y();
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
        window.setSoftInputMode(4);
        this.a.setFocusable(true);
        this.a.setFocusableInTouchMode(true);
        this.a.requestFocus();
    }
}

package com.luxin.yichuang.pop;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import glide.w_.a.i.b.a;
import glide.w_.a.m.b;
import glide.w_.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusSaveAsPop extends Dialog implements View.OnClickListener {
    public a a;
    public boolean b;

    @BindView(R.id.edit_locus_name)
    public EditText editLocusName;

    @BindView(2131365529)
    public TextView tvTipTitle;

    public LocusSaveAsPop(@NonNull Context context) {
        this(context, R.style.Dialog);
    }

    public String a() {
        return this.editLocusName.getText().toString();
    }

    public void b(String str) {
        this.editLocusName.setText(str);
    }

    public void c(a aVar) {
        this.a = aVar;
    }

    @Override // android.view.View.OnClickListener
    @OnClick({2131364299, 2131364579, 2131362404})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362404) {
            dismiss();
            return;
        }
        if (id != 2131364299) {
            if (id != 2131364579) {
                return;
            }
            a aVar = this.a;
            if (aVar != null) {
                aVar.cancel();
            }
            dismiss();
            return;
        }
        if (TextUtils.isEmpty(a())) {
            b.f("请输入轨迹模板名称");
            return;
        }
        a aVar2 = this.a;
        if (aVar2 != null) {
            aVar2.affirm();
        }
        if (this.b) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = View.inflate(getContext(), R.layout.pop_locus_save_as, null);
        this.editLocusName = (EditText) inflate.findViewById(R.id.edit_locus_name);
        TextView textView = (TextView) inflate.findViewById(2131364299);
        TextView textView2 = (TextView) inflate.findViewById(2131364579);
        ImageView imageView = (ImageView) inflate.findViewById(2131362404);
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
        imageView.setOnClickListener(this);
        setContentView(inflate);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = c.y() - c.i(100.0f);
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(false);
    }

    public LocusSaveAsPop(@NonNull Context context, int i) {
        super(context, i);
        this.b = false;
    }
}

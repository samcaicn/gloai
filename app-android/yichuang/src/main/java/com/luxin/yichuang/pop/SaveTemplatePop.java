package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.luxin.yichuang.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SaveTemplatePop extends BasePopupWindow {
    public TextView k;
    public EditText l;
    public TextView m;
    public TextView n;
    public glide.w_.a.i.b.a o;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SaveTemplatePop.this.o != null) {
                SaveTemplatePop.this.o.cancel();
            }
            SaveTemplatePop.this.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SaveTemplatePop.this.o != null) {
                SaveTemplatePop.this.o.affirm();
            }
        }
    }

    public SaveTemplatePop(Context context) {
        super(context);
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
    }

    public View b() {
        View e = e(R.layout.pop_template_save);
        this.k = (TextView) e.findViewById(2131365529);
        this.l = (EditText) e.findViewById(R.id.edit_template_name);
        this.m = (TextView) e.findViewById(2131364579);
        this.n = (TextView) e.findViewById(2131364299);
        this.m.setOnClickListener(new a());
        this.n.setOnClickListener(new b());
        return e;
    }

    public String f0() {
        return this.l.getText().toString();
    }

    public void g0(int i) {
        this.l.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
    }

    public void h0(glide.w_.a.i.b.a aVar) {
        this.o = aVar;
    }

    public void i0(String str) {
        this.l.setText(str);
    }

    public SaveTemplatePop j0(String str) {
        this.k.setText(str);
        return this;
    }
}

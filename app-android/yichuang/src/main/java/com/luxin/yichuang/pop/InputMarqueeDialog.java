package com.luxin.yichuang.pop;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import glide.r_.a.p.d0;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class InputMarqueeDialog extends Dialog implements View.OnClickListener {
    public EditText a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;

    /* renamed from: f, reason: collision with root package name */
    public EditText f38f;
    public LinearLayout g;
    public TextView h;
    public TextView i;
    public TextView j;
    public TextView k;
    public TextView l;
    public String m;
    public View.OnClickListener n;
    public int o;
    public int p;
    public TextView q;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.length() < 10) {
                InputMarqueeDialog.this.a.setSelection(this.a.length());
                InputMarqueeDialog.this.a.requestFocus();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends InputFilter.LengthFilter {
        public b(InputMarqueeDialog inputMarqueeDialog, int i) {
            super(i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends InputFilter.LengthFilter {
        public c(InputMarqueeDialog inputMarqueeDialog, int i) {
            super(i);
        }
    }

    public InputMarqueeDialog(@NonNull Context context) {
        this(context, R.style.Dialog);
    }

    public InputMarqueeDialog(@NonNull Context context, int i) {
        super(context, i);
    }

    public String a() {
        return this.m;
    }

    public int b() {
        return this.o;
    }

    public int c() {
        return this.o - 1;
    }

    public void d() {
        this.d.setVisibility(8);
        this.a.setVisibility(8);
    }

    public void e(int i) {
        if (i == 1) {
            this.d.setVisibility(8);
            this.a.setVisibility(8);
            this.g.setVisibility(0);
        } else {
            this.d.setVisibility(0);
            this.a.setVisibility(0);
            this.g.setVisibility(8);
        }
    }

    public void f(int i, int i2) {
        this.p = i2;
        t("场景", i + 1);
    }

    public void g(int i, int i2) {
        this.p = i2;
        t("分类", i + 1);
    }

    public void h(View.OnClickListener onClickListener) {
        this.n = onClickListener;
    }

    public void i(int i, int i2) {
        this.p = i2;
        t("音效", i + 1);
    }

    public void j() {
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        this.a.getLayoutParams().height = glide.w_.a.m.c.i(43.0f);
        this.a.setGravity(17);
        this.a.setInputType(1);
        this.a.setFilters(new InputFilter[]{new b(this, 10)});
    }

    public void k(String str) {
        this.a.setHint(str);
    }

    public void l(int i) {
        this.a.setFilters(new InputFilter[]{new c(this, i)});
    }

    public void m(String str) {
        this.m = str;
        this.a.setText(str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.postDelayed(new a(str), 100L);
    }

    public void n(String str) {
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        this.q.setVisibility(0);
        this.a.setHint(str);
    }

    public void o(int i, int i2) {
        this.p = i2;
        t("轨迹", i);
    }

    @Override // android.view.View.OnClickListener
    @OnClick({2131364579, 2131364299, R.id.tv_cr_hh, R.id.tv_cr_yqm, R.id.tv_paste})
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131364299:
                this.m = this.a.getText().toString();
                String obj = this.f38f.getText().toString();
                if (this.g.getVisibility() == 0) {
                    String str = "请输入1到" + this.p + "之间的指定位置";
                    if (this.a.getVisibility() == 8 && TextUtils.isEmpty(obj)) {
                        glide.w_.a.m.b.f(str);
                        return;
                    } else if (!TextUtils.isEmpty(obj)) {
                        int parseInt = Integer.parseInt(obj);
                        this.o = parseInt;
                        if (parseInt == 0 || parseInt > this.p) {
                            glide.w_.a.m.b.f(str);
                            return;
                        }
                    }
                }
                View.OnClickListener onClickListener = this.n;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2131364579:
                dismiss();
                return;
            case R.id.tv_cr_hh /* 2131364647 */:
                this.m = this.a.getText().toString();
                String str2 = this.m + "\n";
                this.m = str2;
                this.a.setText(str2);
                this.a.setSelection(this.m.length());
                return;
            case R.id.tv_cr_yqm /* 2131364648 */:
                this.m = this.a.getText().toString();
                String str3 = this.m + "\n我的邀请码是：" + glide.w_.a.b.b.j().getDiscountCode() + "\n";
                this.m = str3;
                this.a.setText(str3);
                this.a.setSelection(this.m.length());
                return;
            case R.id.tv_paste /* 2131365125 */:
                String o = glide.w_.a.m.c.o(getContext());
                if (TextUtils.isEmpty(o)) {
                    glide.w_.a.m.b.f("未获取到粘贴板内容");
                    return;
                } else {
                    this.a.setText(o);
                    return;
                }
            default:
                return;
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = View.inflate(getContext(), R.layout.pop_input_marquee, null);
        this.a = (EditText) inflate.findViewById(R.id.edit_template_name);
        this.b = (TextView) inflate.findViewById(2131364579);
        this.c = (TextView) inflate.findViewById(2131364299);
        this.d = (TextView) inflate.findViewById(2131365529);
        this.e = (TextView) inflate.findViewById(R.id.tv_pendant_num);
        this.f38f = (EditText) inflate.findViewById(R.id.edit_position);
        this.g = (LinearLayout) inflate.findViewById(R.id.ll_pendant_order);
        this.h = (TextView) inflate.findViewById(R.id.tv_num_text);
        this.i = (TextView) inflate.findViewById(R.id.tv_change_type);
        this.j = (TextView) inflate.findViewById(R.id.tv_cr_hh);
        this.k = (TextView) inflate.findViewById(R.id.tv_cr_yqm);
        this.q = (TextView) inflate.findViewById(R.id.tv_paste);
        this.l = (TextView) inflate.findViewById(R.id.tv_input_fw);
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.q.setOnClickListener(this);
        setContentView(inflate);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = glide.w_.a.m.c.y() - glide.w_.a.m.c.i(80.0f);
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(false);
    }

    public void p(int i, int i2) {
        this.p = i2;
        t("挂件", i);
    }

    public void q(String str, int i, int i2) {
        this.p = i2;
        if (TextUtils.equals("T1", str)) {
            t("贴纸", i + 1);
            return;
        }
        this.g.setVisibility(0);
        this.i.setText("挂件顺序调整");
        this.e.setText("第" + d0.a(str) + "总共有" + i2 + "个挂件\n你正在调整的：" + ((Object) this.a.getText()));
        StringBuilder sb = new StringBuilder();
        sb.append("排在第");
        sb.append(i + 1);
        sb.append("位，调整到第");
        this.h.setText(sb.toString());
        this.l.setText("位，可填(1-" + i2 + ")");
        this.f38f.setText("");
    }

    public void r(int i, int i2) {
        this.p = i2;
        t("场景组", i);
    }

    public void s(String str) {
        this.d.setText(str);
    }

    public final void t(String str, int i) {
        this.g.setVisibility(0);
        this.i.setText(str + "顺序调整");
        this.e.setText("总共有" + this.p + "个" + str + "\n你正在调整的：" + ((Object) this.a.getText()));
        StringBuilder sb = new StringBuilder();
        sb.append("排在第");
        sb.append(i);
        sb.append("位，调整到第");
        this.h.setText(sb.toString());
        this.l.setText("位，可填(1-" + this.p + ")");
        this.f38f.setText("");
    }

    public void u(int i, int i2) {
        this.p = i2;
        t("运镜", i + 1);
    }
}

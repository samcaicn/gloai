package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PromptDialog_ViewBinding implements Unbinder {
    public PromptDialog a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f60f;
    public View g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ PromptDialog a;

        public a(PromptDialog_ViewBinding promptDialog_ViewBinding, PromptDialog promptDialog) {
            this.a = promptDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ PromptDialog a;

        public b(PromptDialog_ViewBinding promptDialog_ViewBinding, PromptDialog promptDialog) {
            this.a = promptDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ PromptDialog a;

        public c(PromptDialog_ViewBinding promptDialog_ViewBinding, PromptDialog promptDialog) {
            this.a = promptDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ PromptDialog a;

        public d(PromptDialog_ViewBinding promptDialog_ViewBinding, PromptDialog promptDialog) {
            this.a = promptDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ PromptDialog a;

        public e(PromptDialog_ViewBinding promptDialog_ViewBinding, PromptDialog promptDialog) {
            this.a = promptDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ PromptDialog a;

        public f(PromptDialog_ViewBinding promptDialog_ViewBinding, PromptDialog promptDialog) {
            this.a = promptDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public PromptDialog_ViewBinding(PromptDialog promptDialog, View view) {
        this.a = promptDialog;
        promptDialog.etText = (EditText) Utils.findRequiredViewAsType(view, R.id.et_text, "field 'etText'", EditText.class);
        promptDialog.tvTextNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_text_num, "field 'tvTextNum'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_btn_text_size_nomal, "field 'tvBtnTextSizeNomal' and method 'onClick'");
        promptDialog.tvBtnTextSizeNomal = (TextView) Utils.castView(findRequiredView, R.id.tv_btn_text_size_nomal, "field 'tvBtnTextSizeNomal'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, promptDialog));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_btn_text_size_bigger, "field 'tvBtnTextSizeBigger' and method 'onClick'");
        promptDialog.tvBtnTextSizeBigger = (TextView) Utils.castView(findRequiredView2, R.id.tv_btn_text_size_bigger, "field 'tvBtnTextSizeBigger'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, promptDialog));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_btn_next_line, "field 'tvBtnNextLine' and method 'onClick'");
        promptDialog.tvBtnNextLine = (TextView) Utils.castView(findRequiredView3, R.id.tv_btn_next_line, "field 'tvBtnNextLine'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, promptDialog));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_btn_paste, "field 'tvBtnPaste' and method 'onClick'");
        promptDialog.tvBtnPaste = (TextView) Utils.castView(findRequiredView4, R.id.tv_btn_paste, "field 'tvBtnPaste'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, promptDialog));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_btn_close, "field 'tvBtnClose' and method 'onClick'");
        promptDialog.tvBtnClose = (TextView) Utils.castView(findRequiredView5, R.id.tv_btn_close, "field 'tvBtnClose'", TextView.class);
        this.f60f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, promptDialog));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_btn_save, "field 'tvBtnSave' and method 'onClick'");
        promptDialog.tvBtnSave = (TextView) Utils.castView(findRequiredView6, R.id.tv_btn_save, "field 'tvBtnSave'", TextView.class);
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, promptDialog));
        promptDialog.tvTy = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ty, "field 'tvTy'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        PromptDialog promptDialog = this.a;
        if (promptDialog == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        promptDialog.etText = null;
        promptDialog.tvTextNum = null;
        promptDialog.tvBtnTextSizeNomal = null;
        promptDialog.tvBtnTextSizeBigger = null;
        promptDialog.tvBtnNextLine = null;
        promptDialog.tvBtnPaste = null;
        promptDialog.tvBtnClose = null;
        promptDialog.tvBtnSave = null;
        promptDialog.tvTy = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f60f.setOnClickListener(null);
        this.f60f = null;
        this.g.setOnClickListener(null);
        this.g = null;
    }
}

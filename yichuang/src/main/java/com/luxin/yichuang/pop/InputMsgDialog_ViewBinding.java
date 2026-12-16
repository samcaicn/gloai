package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class InputMsgDialog_ViewBinding implements Unbinder {
    public InputMsgDialog a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ InputMsgDialog a;

        public a(InputMsgDialog_ViewBinding inputMsgDialog_ViewBinding, InputMsgDialog inputMsgDialog) {
            this.a = inputMsgDialog;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public InputMsgDialog_ViewBinding(InputMsgDialog inputMsgDialog, View view) {
        this.a = inputMsgDialog;
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_send_msg, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, inputMsgDialog));
    }

    @CallSuper
    public void unbind() {
        if (this.a == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}

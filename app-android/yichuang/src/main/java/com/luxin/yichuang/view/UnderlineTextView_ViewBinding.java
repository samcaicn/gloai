package com.luxin.yichuang.view;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.cardview.widget.CardView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UnderlineTextView_ViewBinding implements Unbinder {
    public UnderlineTextView a;

    @UiThread
    public UnderlineTextView_ViewBinding(UnderlineTextView underlineTextView, View view) {
        this.a = underlineTextView;
        underlineTextView.tvText = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_text, "field 'tvText'", TextView.class);
        underlineTextView.cardLine = (CardView) Utils.findRequiredViewAsType(view, R.id.card_line, "field 'cardLine'", CardView.class);
    }

    @CallSuper
    public void unbind() {
        UnderlineTextView underlineTextView = this.a;
        if (underlineTextView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        underlineTextView.tvText = null;
        underlineTextView.cardLine = null;
    }
}

package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class QsyActivity_ViewBinding implements Unbinder {
    public QsyActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ QsyActivity a;

        public a(QsyActivity_ViewBinding qsyActivity_ViewBinding, QsyActivity qsyActivity) {
            this.a = qsyActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ QsyActivity a;

        public b(QsyActivity_ViewBinding qsyActivity_ViewBinding, QsyActivity qsyActivity) {
            this.a = qsyActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ QsyActivity a;

        public c(QsyActivity_ViewBinding qsyActivity_ViewBinding, QsyActivity qsyActivity) {
            this.a = qsyActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ QsyActivity a;

        public d(QsyActivity_ViewBinding qsyActivity_ViewBinding, QsyActivity qsyActivity) {
            this.a = qsyActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public QsyActivity_ViewBinding(QsyActivity qsyActivity, View view) {
        this.a = qsyActivity;
        qsyActivity.ivUserHead = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_user_head, "field 'ivUserHead'", ImageView.class);
        qsyActivity.tvName = (TextView) Utils.findRequiredViewAsType(view, 2131365057, "field 'tvName'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_skip_vip, "field 'tvSkipVip' and method 'onClick'");
        qsyActivity.tvSkipVip = (TextView) Utils.castView(findRequiredView, R.id.tv_skip_vip, "field 'tvSkipVip'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, qsyActivity));
        qsyActivity.tvCount = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_count, "field 'tvCount'", TextView.class);
        qsyActivity.editLink = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_link, "field 'editLink'", EditText.class);
        qsyActivity.ivExplanation = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_explanation, "field 'ivExplanation'", ImageView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_paste, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, qsyActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_clean, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, qsyActivity));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_qsy, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, qsyActivity));
    }

    @CallSuper
    public void unbind() {
        QsyActivity qsyActivity = this.a;
        if (qsyActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        qsyActivity.ivUserHead = null;
        qsyActivity.tvName = null;
        qsyActivity.tvSkipVip = null;
        qsyActivity.tvCount = null;
        qsyActivity.editLink = null;
        qsyActivity.ivExplanation = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
    }
}

package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TaibenEditActivity_ViewBinding implements Unbinder {
    public TaibenEditActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TaibenEditActivity a;

        public a(TaibenEditActivity_ViewBinding taibenEditActivity_ViewBinding, TaibenEditActivity taibenEditActivity) {
            this.a = taibenEditActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TaibenEditActivity a;

        public b(TaibenEditActivity_ViewBinding taibenEditActivity_ViewBinding, TaibenEditActivity taibenEditActivity) {
            this.a = taibenEditActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ TaibenEditActivity a;

        public c(TaibenEditActivity_ViewBinding taibenEditActivity_ViewBinding, TaibenEditActivity taibenEditActivity) {
            this.a = taibenEditActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ TaibenEditActivity a;

        public d(TaibenEditActivity_ViewBinding taibenEditActivity_ViewBinding, TaibenEditActivity taibenEditActivity) {
            this.a = taibenEditActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TaibenEditActivity_ViewBinding(TaibenEditActivity taibenEditActivity, View view) {
        this.a = taibenEditActivity;
        taibenEditActivity.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_add_script, "field 'rlAddScript' and method 'onClick'");
        taibenEditActivity.rlAddScript = (RelativeLayout) Utils.castView(findRequiredView, R.id.rl_add_script, "field 'rlAddScript'", RelativeLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, taibenEditActivity));
        taibenEditActivity.etTaibenTitle = (EditText) Utils.findRequiredViewAsType(view, R.id.et_taiben_title, "field 'etTaibenTitle'", EditText.class);
        taibenEditActivity.etTaibenContent = (EditText) Utils.findRequiredViewAsType(view, R.id.et_taiben_content, "field 'etTaibenContent'", EditText.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_save_taiben, "field 'tvSaveTaiben' and method 'onClick'");
        taibenEditActivity.tvSaveTaiben = (TextView) Utils.castView(findRequiredView2, R.id.tv_save_taiben, "field 'tvSaveTaiben'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, taibenEditActivity));
        taibenEditActivity.tvContentLenght = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_content_lenght, "field 'tvContentLenght'", TextView.class);
        taibenEditActivity.llPureTaiben = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_pure_taiben, "field 'llPureTaiben'", LinearLayout.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_zt, "field 'tvZt' and method 'onClick'");
        taibenEditActivity.tvZt = (TextView) Utils.castView(findRequiredView3, R.id.tv_zt, "field 'tvZt'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, taibenEditActivity));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_clean, "field 'tvClean' and method 'onClick'");
        taibenEditActivity.tvClean = (TextView) Utils.castView(findRequiredView4, R.id.tv_clean, "field 'tvClean'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, taibenEditActivity));
    }

    @CallSuper
    public void unbind() {
        TaibenEditActivity taibenEditActivity = this.a;
        if (taibenEditActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        taibenEditActivity.recyclerView = null;
        taibenEditActivity.rlAddScript = null;
        taibenEditActivity.etTaibenTitle = null;
        taibenEditActivity.etTaibenContent = null;
        taibenEditActivity.tvSaveTaiben = null;
        taibenEditActivity.tvContentLenght = null;
        taibenEditActivity.llPureTaiben = null;
        taibenEditActivity.tvZt = null;
        taibenEditActivity.tvClean = null;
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

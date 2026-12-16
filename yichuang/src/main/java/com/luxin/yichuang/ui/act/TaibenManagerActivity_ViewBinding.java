package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TaibenManagerActivity_ViewBinding implements Unbinder {
    public TaibenManagerActivity a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TaibenManagerActivity a;

        public a(TaibenManagerActivity_ViewBinding taibenManagerActivity_ViewBinding, TaibenManagerActivity taibenManagerActivity) {
            this.a = taibenManagerActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TaibenManagerActivity a;

        public b(TaibenManagerActivity_ViewBinding taibenManagerActivity_ViewBinding, TaibenManagerActivity taibenManagerActivity) {
            this.a = taibenManagerActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ TaibenManagerActivity a;

        public c(TaibenManagerActivity_ViewBinding taibenManagerActivity_ViewBinding, TaibenManagerActivity taibenManagerActivity) {
            this.a = taibenManagerActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TaibenManagerActivity_ViewBinding(TaibenManagerActivity taibenManagerActivity, View view) {
        this.a = taibenManagerActivity;
        taibenManagerActivity.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        taibenManagerActivity.tvTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365531, "field 'tvTitle'", TextView.class);
        taibenManagerActivity.ivAllSelect = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_all_select, "field 'ivAllSelect'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_delect, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, taibenManagerActivity));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, taibenManagerActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.ll_all_select, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, taibenManagerActivity));
    }

    @CallSuper
    public void unbind() {
        TaibenManagerActivity taibenManagerActivity = this.a;
        if (taibenManagerActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        taibenManagerActivity.recyclerView = null;
        taibenManagerActivity.tvTitle = null;
        taibenManagerActivity.ivAllSelect = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

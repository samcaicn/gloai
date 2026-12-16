package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SceneSelThemePop_ViewBinding implements Unbinder {
    public SceneSelThemePop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SceneSelThemePop a;

        public a(SceneSelThemePop_ViewBinding sceneSelThemePop_ViewBinding, SceneSelThemePop sceneSelThemePop) {
            this.a = sceneSelThemePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ SceneSelThemePop a;

        public b(SceneSelThemePop_ViewBinding sceneSelThemePop_ViewBinding, SceneSelThemePop sceneSelThemePop) {
            this.a = sceneSelThemePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ SceneSelThemePop a;

        public c(SceneSelThemePop_ViewBinding sceneSelThemePop_ViewBinding, SceneSelThemePop sceneSelThemePop) {
            this.a = sceneSelThemePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public SceneSelThemePop_ViewBinding(SceneSelThemePop sceneSelThemePop, View view) {
        this.a = sceneSelThemePop;
        sceneSelThemePop.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_close, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, sceneSelThemePop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_add, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, sceneSelThemePop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.fl_create_new, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, sceneSelThemePop));
    }

    @CallSuper
    public void unbind() {
        SceneSelThemePop sceneSelThemePop = this.a;
        if (sceneSelThemePop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        sceneSelThemePop.recyclerView = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

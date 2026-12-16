package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SelSoundEffectResourcePop_ViewBinding implements Unbinder {
    public SelSoundEffectResourcePop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SelSoundEffectResourcePop a;

        public a(SelSoundEffectResourcePop_ViewBinding selSoundEffectResourcePop_ViewBinding, SelSoundEffectResourcePop selSoundEffectResourcePop) {
            this.a = selSoundEffectResourcePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ SelSoundEffectResourcePop a;

        public b(SelSoundEffectResourcePop_ViewBinding selSoundEffectResourcePop_ViewBinding, SelSoundEffectResourcePop selSoundEffectResourcePop) {
            this.a = selSoundEffectResourcePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ SelSoundEffectResourcePop a;

        public c(SelSoundEffectResourcePop_ViewBinding selSoundEffectResourcePop_ViewBinding, SelSoundEffectResourcePop selSoundEffectResourcePop) {
            this.a = selSoundEffectResourcePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ SelSoundEffectResourcePop a;

        public d(SelSoundEffectResourcePop_ViewBinding selSoundEffectResourcePop_ViewBinding, SelSoundEffectResourcePop selSoundEffectResourcePop) {
            this.a = selSoundEffectResourcePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public SelSoundEffectResourcePop_ViewBinding(SelSoundEffectResourcePop selSoundEffectResourcePop, View view) {
        this.a = selSoundEffectResourcePop;
        View findRequiredView = Utils.findRequiredView(view, R.id.fl_sel_material, "field 'flSelMaterial' and method 'onClick'");
        selSoundEffectResourcePop.flSelMaterial = (FrameLayout) Utils.castView(findRequiredView, R.id.fl_sel_material, "field 'flSelMaterial'", FrameLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, selSoundEffectResourcePop));
        selSoundEffectResourcePop.tvTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365531, "field 'tvTitle'", TextView.class);
        selSoundEffectResourcePop.tvTip = (TextView) Utils.findRequiredViewAsType(view, 2131365523, "field 'tvTip'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, selSoundEffectResourcePop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.fl_sel_video, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, selSoundEffectResourcePop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.fl_sel_mp3, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, selSoundEffectResourcePop));
    }

    @CallSuper
    public void unbind() {
        SelSoundEffectResourcePop selSoundEffectResourcePop = this.a;
        if (selSoundEffectResourcePop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        selSoundEffectResourcePop.flSelMaterial = null;
        selSoundEffectResourcePop.tvTitle = null;
        selSoundEffectResourcePop.tvTip = null;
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

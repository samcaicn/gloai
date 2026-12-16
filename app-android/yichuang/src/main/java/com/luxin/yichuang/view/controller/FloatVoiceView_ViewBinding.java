package com.luxin.yichuang.view.controller;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatVoiceView_ViewBinding implements Unbinder {
    public FloatVoiceView a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ FloatVoiceView a;

        public a(FloatVoiceView_ViewBinding floatVoiceView_ViewBinding, FloatVoiceView floatVoiceView) {
            this.a = floatVoiceView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ FloatVoiceView a;

        public b(FloatVoiceView_ViewBinding floatVoiceView_ViewBinding, FloatVoiceView floatVoiceView) {
            this.a = floatVoiceView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ FloatVoiceView a;

        public c(FloatVoiceView_ViewBinding floatVoiceView_ViewBinding, FloatVoiceView floatVoiceView) {
            this.a = floatVoiceView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public FloatVoiceView_ViewBinding(FloatVoiceView floatVoiceView, View view) {
        this.a = floatVoiceView;
        floatVoiceView.rvVoice = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_View, "field 'rvVoice'", RecyclerView.class);
        floatVoiceView.tvVoiceAll = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_voice_all, "field 'tvVoiceAll'", TextView.class);
        floatVoiceView.switchVoice = (Switch) Utils.findRequiredViewAsType(view, R.id.switch_voice, "field 'switchVoice'", Switch.class);
        floatVoiceView.llIosHide = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_ios_hide, "field 'llIosHide'", LinearLayout.class);
        floatVoiceView.viewIosHide = Utils.findRequiredView(view, R.id.view_ios_hide, "field 'viewIosHide'");
        floatVoiceView.tvIosHide = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ios_hide, "field 'tvIosHide'", TextView.class);
        floatVoiceView.tvAllVoiceNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_all_voice_num, "field 'tvAllVoiceNum'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_close_pmd, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, floatVoiceView));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.fl_all_voice_add, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, floatVoiceView));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.fl_all_voice_sub, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, floatVoiceView));
    }

    @CallSuper
    public void unbind() {
        FloatVoiceView floatVoiceView = this.a;
        if (floatVoiceView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        floatVoiceView.rvVoice = null;
        floatVoiceView.tvVoiceAll = null;
        floatVoiceView.switchVoice = null;
        floatVoiceView.llIosHide = null;
        floatVoiceView.viewIosHide = null;
        floatVoiceView.tvIosHide = null;
        floatVoiceView.tvAllVoiceNum = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

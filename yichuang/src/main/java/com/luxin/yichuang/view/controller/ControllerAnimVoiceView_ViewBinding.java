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
public class ControllerAnimVoiceView_ViewBinding implements Unbinder {
    public ControllerAnimVoiceView a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f205f;
    public View g;
    public View h;
    public View i;
    public View j;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerAnimVoiceView a;

        public a(ControllerAnimVoiceView_ViewBinding controllerAnimVoiceView_ViewBinding, ControllerAnimVoiceView controllerAnimVoiceView) {
            this.a = controllerAnimVoiceView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerAnimVoiceView a;

        public b(ControllerAnimVoiceView_ViewBinding controllerAnimVoiceView_ViewBinding, ControllerAnimVoiceView controllerAnimVoiceView) {
            this.a = controllerAnimVoiceView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerAnimVoiceView a;

        public c(ControllerAnimVoiceView_ViewBinding controllerAnimVoiceView_ViewBinding, ControllerAnimVoiceView controllerAnimVoiceView) {
            this.a = controllerAnimVoiceView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerAnimVoiceView a;

        public d(ControllerAnimVoiceView_ViewBinding controllerAnimVoiceView_ViewBinding, ControllerAnimVoiceView controllerAnimVoiceView) {
            this.a = controllerAnimVoiceView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerAnimVoiceView a;

        public e(ControllerAnimVoiceView_ViewBinding controllerAnimVoiceView_ViewBinding, ControllerAnimVoiceView controllerAnimVoiceView) {
            this.a = controllerAnimVoiceView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerAnimVoiceView a;

        public f(ControllerAnimVoiceView_ViewBinding controllerAnimVoiceView_ViewBinding, ControllerAnimVoiceView controllerAnimVoiceView) {
            this.a = controllerAnimVoiceView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerAnimVoiceView a;

        public g(ControllerAnimVoiceView_ViewBinding controllerAnimVoiceView_ViewBinding, ControllerAnimVoiceView controllerAnimVoiceView) {
            this.a = controllerAnimVoiceView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerAnimVoiceView a;

        public h(ControllerAnimVoiceView_ViewBinding controllerAnimVoiceView_ViewBinding, ControllerAnimVoiceView controllerAnimVoiceView) {
            this.a = controllerAnimVoiceView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends DebouncingOnClickListener {
        public final /* synthetic */ ControllerAnimVoiceView a;

        public i(ControllerAnimVoiceView_ViewBinding controllerAnimVoiceView_ViewBinding, ControllerAnimVoiceView controllerAnimVoiceView) {
            this.a = controllerAnimVoiceView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ControllerAnimVoiceView_ViewBinding(ControllerAnimVoiceView controllerAnimVoiceView, View view) {
        this.a = controllerAnimVoiceView;
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_anim_home_course, "field 'tvAnimHomeCourse' and method 'onClick'");
        controllerAnimVoiceView.tvAnimHomeCourse = (TextView) Utils.castView(findRequiredView, R.id.tv_anim_home_course, "field 'tvAnimHomeCourse'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, controllerAnimVoiceView));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_anim_global, "field 'tvAnimGlobal' and method 'onClick'");
        controllerAnimVoiceView.tvAnimGlobal = (TextView) Utils.castView(findRequiredView2, R.id.tv_anim_global, "field 'tvAnimGlobal'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, controllerAnimVoiceView));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_voice, "field 'tvVoice' and method 'onClick'");
        controllerAnimVoiceView.tvVoice = (TextView) Utils.castView(findRequiredView3, R.id.tv_voice, "field 'tvVoice'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, controllerAnimVoiceView));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_mode_zb, "field 'tvModeZb' and method 'onClick'");
        controllerAnimVoiceView.tvModeZb = (TextView) Utils.castView(findRequiredView4, R.id.tv_mode_zb, "field 'tvModeZb'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, controllerAnimVoiceView));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_mode_edit, "field 'tvModeEdit' and method 'onClick'");
        controllerAnimVoiceView.tvModeEdit = (TextView) Utils.castView(findRequiredView5, R.id.tv_mode_edit, "field 'tvModeEdit'", TextView.class);
        this.f205f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, controllerAnimVoiceView));
        controllerAnimVoiceView.tvModeTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_mode_tip, "field 'tvModeTip'", TextView.class);
        controllerAnimVoiceView.rvModeZb = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_mode_zb, "field 'rvModeZb'", RecyclerView.class);
        controllerAnimVoiceView.rvModeEdit = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_mode_edit, "field 'rvModeEdit'", RecyclerView.class);
        controllerAnimVoiceView.rvModeGlobal = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_mode_global, "field 'rvModeGlobal'", RecyclerView.class);
        controllerAnimVoiceView.llVoice = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_voice, "field 'llVoice'", LinearLayout.class);
        controllerAnimVoiceView.rvVoice = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_voice, "field 'rvVoice'", RecyclerView.class);
        controllerAnimVoiceView.llAnim = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_anim, "field 'llAnim'", LinearLayout.class);
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_change_bg, "field 'tvChangeBg' and method 'onClick'");
        controllerAnimVoiceView.tvChangeBg = (TextView) Utils.castView(findRequiredView6, R.id.tv_change_bg, "field 'tvChangeBg'", TextView.class);
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, controllerAnimVoiceView));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.tv_pendant_adjust, "field 'tvPendantAdjust' and method 'onClick'");
        controllerAnimVoiceView.tvPendantAdjust = (TextView) Utils.castView(findRequiredView7, R.id.tv_pendant_adjust, "field 'tvPendantAdjust'", TextView.class);
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, controllerAnimVoiceView));
        controllerAnimVoiceView.switchAnim = (Switch) Utils.findRequiredViewAsType(view, R.id.switch_anim, "field 'switchAnim'", Switch.class);
        controllerAnimVoiceView.tvVoiceAll = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_voice_all, "field 'tvVoiceAll'", TextView.class);
        controllerAnimVoiceView.switchVoice = (Switch) Utils.findRequiredViewAsType(view, R.id.switch_voice, "field 'switchVoice'", Switch.class);
        controllerAnimVoiceView.llIosHide = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_ios_hide, "field 'llIosHide'", LinearLayout.class);
        controllerAnimVoiceView.viewIosHide = Utils.findRequiredView(view, R.id.view_ios_hide, "field 'viewIosHide'");
        controllerAnimVoiceView.tvIosHide = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ios_hide, "field 'tvIosHide'", TextView.class);
        controllerAnimVoiceView.tvAllVoiceNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_all_voice_num, "field 'tvAllVoiceNum'", TextView.class);
        View findRequiredView8 = Utils.findRequiredView(view, R.id.fl_all_voice_add, "method 'onClick'");
        this.i = findRequiredView8;
        findRequiredView8.setOnClickListener(new h(this, controllerAnimVoiceView));
        View findRequiredView9 = Utils.findRequiredView(view, R.id.fl_all_voice_sub, "method 'onClick'");
        this.j = findRequiredView9;
        findRequiredView9.setOnClickListener(new i(this, controllerAnimVoiceView));
    }

    @CallSuper
    public void unbind() {
        ControllerAnimVoiceView controllerAnimVoiceView = this.a;
        if (controllerAnimVoiceView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        controllerAnimVoiceView.tvAnimHomeCourse = null;
        controllerAnimVoiceView.tvAnimGlobal = null;
        controllerAnimVoiceView.tvVoice = null;
        controllerAnimVoiceView.tvModeZb = null;
        controllerAnimVoiceView.tvModeEdit = null;
        controllerAnimVoiceView.tvModeTip = null;
        controllerAnimVoiceView.rvModeZb = null;
        controllerAnimVoiceView.rvModeEdit = null;
        controllerAnimVoiceView.rvModeGlobal = null;
        controllerAnimVoiceView.llVoice = null;
        controllerAnimVoiceView.rvVoice = null;
        controllerAnimVoiceView.llAnim = null;
        controllerAnimVoiceView.tvChangeBg = null;
        controllerAnimVoiceView.tvPendantAdjust = null;
        controllerAnimVoiceView.switchAnim = null;
        controllerAnimVoiceView.tvVoiceAll = null;
        controllerAnimVoiceView.switchVoice = null;
        controllerAnimVoiceView.llIosHide = null;
        controllerAnimVoiceView.viewIosHide = null;
        controllerAnimVoiceView.tvIosHide = null;
        controllerAnimVoiceView.tvAllVoiceNum = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f205f.setOnClickListener(null);
        this.f205f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
        this.i.setOnClickListener(null);
        this.i = null;
        this.j.setOnClickListener(null);
        this.j = null;
    }
}

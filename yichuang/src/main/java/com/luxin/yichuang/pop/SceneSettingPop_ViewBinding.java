package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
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
public class SceneSettingPop_ViewBinding implements Unbinder {
    public SceneSettingPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f63f;
    public View g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SceneSettingPop a;

        public a(SceneSettingPop_ViewBinding sceneSettingPop_ViewBinding, SceneSettingPop sceneSettingPop) {
            this.a = sceneSettingPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ SceneSettingPop a;

        public b(SceneSettingPop_ViewBinding sceneSettingPop_ViewBinding, SceneSettingPop sceneSettingPop) {
            this.a = sceneSettingPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ SceneSettingPop a;

        public c(SceneSettingPop_ViewBinding sceneSettingPop_ViewBinding, SceneSettingPop sceneSettingPop) {
            this.a = sceneSettingPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ SceneSettingPop a;

        public d(SceneSettingPop_ViewBinding sceneSettingPop_ViewBinding, SceneSettingPop sceneSettingPop) {
            this.a = sceneSettingPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ SceneSettingPop a;

        public e(SceneSettingPop_ViewBinding sceneSettingPop_ViewBinding, SceneSettingPop sceneSettingPop) {
            this.a = sceneSettingPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ SceneSettingPop a;

        public f(SceneSettingPop_ViewBinding sceneSettingPop_ViewBinding, SceneSettingPop sceneSettingPop) {
            this.a = sceneSettingPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public SceneSettingPop_ViewBinding(SceneSettingPop sceneSettingPop, View view) {
        this.a = sceneSettingPop;
        sceneSettingPop.tvSceneName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_scene_name, "field 'tvSceneName'", TextView.class);
        sceneSettingPop.llBgVoiceNum = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_bg_voice_num, "field 'llBgVoiceNum'", LinearLayout.class);
        sceneSettingPop.rgBgPlayEndXg = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_bg_play_end_xg, "field 'rgBgPlayEndXg'", RadioGroup.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_bg_play_end_help, "field 'tvBgPlayEndHelp' and method 'onClick'");
        sceneSettingPop.tvBgPlayEndHelp = (TextView) Utils.castView(findRequiredView, R.id.tv_bg_play_end_help, "field 'tvBgPlayEndHelp'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, sceneSettingPop));
        sceneSettingPop.rbBgPlayEndLoop = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_bg_play_end_loop, "field 'rbBgPlayEndLoop'", RadioButton.class);
        sceneSettingPop.rbBgPlayEndStop = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_bg_play_end_stop, "field 'rbBgPlayEndStop'", RadioButton.class);
        sceneSettingPop.ivPlayEndVipTag = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_play_end_vip_tag, "field 'ivPlayEndVipTag'", ImageView.class);
        sceneSettingPop.switchHideDjw = (Switch) Utils.findRequiredViewAsType(view, R.id.switch_hide_djw, "field 'switchHideDjw'", Switch.class);
        sceneSettingPop.rgDjwTier = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_djw_tier, "field 'rgDjwTier'", RadioGroup.class);
        sceneSettingPop.rbDjwTierTop = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_djw_tier_top, "field 'rbDjwTierTop'", RadioButton.class);
        sceneSettingPop.rbDjwTierBottom = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_djw_tier_bottom, "field 'rbDjwTierBottom'", RadioButton.class);
        sceneSettingPop.switchComparisonMode = (Switch) Utils.findRequiredViewAsType(view, R.id.switch_comparison_mode, "field 'switchComparisonMode'", Switch.class);
        sceneSettingPop.switchDjwFrame = (Switch) Utils.findRequiredViewAsType(view, R.id.switch_djw_frame, "field 'switchDjwFrame'", Switch.class);
        sceneSettingPop.seekBarBgVoiceNum = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar_bg_voice_num, "field 'seekBarBgVoiceNum'", SeekBar.class);
        sceneSettingPop.tvBgVoiceNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bg_voice_num, "field 'tvBgVoiceNum'", TextView.class);
        sceneSettingPop.rgKtSel = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_kt_sel, "field 'rgKtSel'", RadioGroup.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.rb_close_kt, "field 'rbCloseKt' and method 'onClick'");
        sceneSettingPop.rbCloseKt = (RadioButton) Utils.castView(findRequiredView2, R.id.rb_close_kt, "field 'rbCloseKt'", RadioButton.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, sceneSettingPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.rb_lm_kt, "field 'rbLmKt' and method 'onClick'");
        sceneSettingPop.rbLmKt = (RadioButton) Utils.castView(findRequiredView3, R.id.rb_lm_kt, "field 'rbLmKt'", RadioButton.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, sceneSettingPop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.rb_lanm_kt, "field 'rbLanmKt' and method 'onClick'");
        sceneSettingPop.rbLanmKt = (RadioButton) Utils.castView(findRequiredView4, R.id.rb_lanm_kt, "field 'rbLanmKt'", RadioButton.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, sceneSettingPop));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.rb_intelligence_kt, "field 'rbIntelligenceKt' and method 'onClick'");
        sceneSettingPop.rbIntelligenceKt = (RadioButton) Utils.castView(findRequiredView5, R.id.rb_intelligence_kt, "field 'rbIntelligenceKt'", RadioButton.class);
        this.f63f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, sceneSettingPop));
        sceneSettingPop.rvYunJin = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_yun_jin, "field 'rvYunJin'", RecyclerView.class);
        sceneSettingPop.tvYunJinXg = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_yun_jin_xg, "field 'tvYunJinXg'", TextView.class);
        sceneSettingPop.tvSelKtType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sel_kt_type, "field 'tvSelKtType'", TextView.class);
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_back, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, sceneSettingPop));
    }

    @CallSuper
    public void unbind() {
        SceneSettingPop sceneSettingPop = this.a;
        if (sceneSettingPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        sceneSettingPop.tvSceneName = null;
        sceneSettingPop.llBgVoiceNum = null;
        sceneSettingPop.rgBgPlayEndXg = null;
        sceneSettingPop.tvBgPlayEndHelp = null;
        sceneSettingPop.rbBgPlayEndLoop = null;
        sceneSettingPop.rbBgPlayEndStop = null;
        sceneSettingPop.ivPlayEndVipTag = null;
        sceneSettingPop.switchHideDjw = null;
        sceneSettingPop.rgDjwTier = null;
        sceneSettingPop.rbDjwTierTop = null;
        sceneSettingPop.rbDjwTierBottom = null;
        sceneSettingPop.switchComparisonMode = null;
        sceneSettingPop.switchDjwFrame = null;
        sceneSettingPop.seekBarBgVoiceNum = null;
        sceneSettingPop.tvBgVoiceNum = null;
        sceneSettingPop.rgKtSel = null;
        sceneSettingPop.rbCloseKt = null;
        sceneSettingPop.rbLmKt = null;
        sceneSettingPop.rbLanmKt = null;
        sceneSettingPop.rbIntelligenceKt = null;
        sceneSettingPop.rvYunJin = null;
        sceneSettingPop.tvYunJinXg = null;
        sceneSettingPop.tvSelKtType = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f63f.setOnClickListener(null);
        this.f63f = null;
        this.g.setOnClickListener(null);
        this.g = null;
    }
}

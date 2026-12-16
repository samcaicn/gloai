package com.luxin.yichuang.pop;

import android.view.View;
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
import com.luxin.yichuang.view.ColorBarView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SoundEffectSetGcPop_ViewBinding implements Unbinder {
    public SoundEffectSetGcPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SoundEffectSetGcPop a;

        public a(SoundEffectSetGcPop_ViewBinding soundEffectSetGcPop_ViewBinding, SoundEffectSetGcPop soundEffectSetGcPop) {
            this.a = soundEffectSetGcPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ SoundEffectSetGcPop a;

        public b(SoundEffectSetGcPop_ViewBinding soundEffectSetGcPop_ViewBinding, SoundEffectSetGcPop soundEffectSetGcPop) {
            this.a = soundEffectSetGcPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ SoundEffectSetGcPop a;

        public c(SoundEffectSetGcPop_ViewBinding soundEffectSetGcPop_ViewBinding, SoundEffectSetGcPop soundEffectSetGcPop) {
            this.a = soundEffectSetGcPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public SoundEffectSetGcPop_ViewBinding(SoundEffectSetGcPop soundEffectSetGcPop, View view) {
        this.a = soundEffectSetGcPop;
        soundEffectSetGcPop.tvSoundEffecVolumeNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sound_effec_volume_num, "field 'tvSoundEffecVolumeNum'", TextView.class);
        soundEffectSetGcPop.seekBarSoundEffecVolume = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar_sound_effec_volume, "field 'seekBarSoundEffecVolume'", SeekBar.class);
        soundEffectSetGcPop.rgLoopSel = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_loop_sel, "field 'rgLoopSel'", RadioGroup.class);
        soundEffectSetGcPop.switchGc = (Switch) Utils.findRequiredViewAsType(view, R.id.switch_gc, "field 'switchGc'", Switch.class);
        soundEffectSetGcPop.rgGcLine = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_gc_line, "field 'rgGcLine'", RadioGroup.class);
        soundEffectSetGcPop.rgGcShowType = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_gc_show_type, "field 'rgGcShowType'", RadioGroup.class);
        soundEffectSetGcPop.tvGcSize = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_gc_size, "field 'tvGcSize'", TextView.class);
        soundEffectSetGcPop.seekBarGcSize = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar_gc_size, "field 'seekBarGcSize'", SeekBar.class);
        soundEffectSetGcPop.colorBarView = (ColorBarView) Utils.findRequiredViewAsType(view, R.id.colorBarView, "field 'colorBarView'", ColorBarView.class);
        soundEffectSetGcPop.rvGcTextType = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_gc_text_type, "field 'rvGcTextType'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_close, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, soundEffectSetGcPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_sound_effect_sub, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, soundEffectSetGcPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.iv_sound_effect_add, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, soundEffectSetGcPop));
    }

    @CallSuper
    public void unbind() {
        SoundEffectSetGcPop soundEffectSetGcPop = this.a;
        if (soundEffectSetGcPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        soundEffectSetGcPop.tvSoundEffecVolumeNum = null;
        soundEffectSetGcPop.seekBarSoundEffecVolume = null;
        soundEffectSetGcPop.rgLoopSel = null;
        soundEffectSetGcPop.switchGc = null;
        soundEffectSetGcPop.rgGcLine = null;
        soundEffectSetGcPop.rgGcShowType = null;
        soundEffectSetGcPop.tvGcSize = null;
        soundEffectSetGcPop.seekBarGcSize = null;
        soundEffectSetGcPop.colorBarView = null;
        soundEffectSetGcPop.rvGcTextType = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

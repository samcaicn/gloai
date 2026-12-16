package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class BgVoicePop_ViewBinding implements Unbinder {
    public BgVoicePop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ BgVoicePop a;

        public a(BgVoicePop_ViewBinding bgVoicePop_ViewBinding, BgVoicePop bgVoicePop) {
            this.a = bgVoicePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ BgVoicePop a;

        public b(BgVoicePop_ViewBinding bgVoicePop_ViewBinding, BgVoicePop bgVoicePop) {
            this.a = bgVoicePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ BgVoicePop a;

        public c(BgVoicePop_ViewBinding bgVoicePop_ViewBinding, BgVoicePop bgVoicePop) {
            this.a = bgVoicePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public BgVoicePop_ViewBinding(BgVoicePop bgVoicePop, View view) {
        this.a = bgVoicePop;
        bgVoicePop.sBgVoiceOpen = (Switch) Utils.findRequiredViewAsType(view, R.id.s_bg_voice_open, "field 'sBgVoiceOpen'", Switch.class);
        bgVoicePop.tvProgress = (TextView) Utils.findRequiredViewAsType(view, 2131365215, "field 'tvProgress'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.fl_voice_sub, "field 'flVoiceSub' and method 'onClick'");
        bgVoicePop.flVoiceSub = (FrameLayout) Utils.castView(findRequiredView, R.id.fl_voice_sub, "field 'flVoiceSub'", FrameLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, bgVoicePop));
        bgVoicePop.seekBarBgVoice = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar_bg_voice, "field 'seekBarBgVoice'", SeekBar.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.fl_voice_add, "field 'flVoiceAdd' and method 'onClick'");
        bgVoicePop.flVoiceAdd = (FrameLayout) Utils.castView(findRequiredView2, R.id.fl_voice_add, "field 'flVoiceAdd'", FrameLayout.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, bgVoicePop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_btn_comfire, "field 'tvBtnComfire' and method 'onClick'");
        bgVoicePop.tvBtnComfire = (TextView) Utils.castView(findRequiredView3, R.id.tv_btn_comfire, "field 'tvBtnComfire'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, bgVoicePop));
    }

    @CallSuper
    public void unbind() {
        BgVoicePop bgVoicePop = this.a;
        if (bgVoicePop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        bgVoicePop.sBgVoiceOpen = null;
        bgVoicePop.tvProgress = null;
        bgVoicePop.flVoiceSub = null;
        bgVoicePop.seekBarBgVoice = null;
        bgVoicePop.flVoiceAdd = null;
        bgVoicePop.tvBtnComfire = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

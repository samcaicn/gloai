package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.EditText;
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
public class SoundEffectActivity_ViewBinding implements Unbinder {
    public SoundEffectActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SoundEffectActivity a;

        public a(SoundEffectActivity_ViewBinding soundEffectActivity_ViewBinding, SoundEffectActivity soundEffectActivity) {
            this.a = soundEffectActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ SoundEffectActivity a;

        public b(SoundEffectActivity_ViewBinding soundEffectActivity_ViewBinding, SoundEffectActivity soundEffectActivity) {
            this.a = soundEffectActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ SoundEffectActivity a;

        public c(SoundEffectActivity_ViewBinding soundEffectActivity_ViewBinding, SoundEffectActivity soundEffectActivity) {
            this.a = soundEffectActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ SoundEffectActivity a;

        public d(SoundEffectActivity_ViewBinding soundEffectActivity_ViewBinding, SoundEffectActivity soundEffectActivity) {
            this.a = soundEffectActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public SoundEffectActivity_ViewBinding(SoundEffectActivity soundEffectActivity, View view) {
        this.a = soundEffectActivity;
        soundEffectActivity.mTv_tips = (TextView) Utils.findRequiredViewAsType(view, R.id.mTv_tips, "field 'mTv_tips'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_help_desc, "field 'mTv_help_desc' and method 'onClick'");
        soundEffectActivity.mTv_help_desc = (TextView) Utils.castView(findRequiredView, R.id.tv_help_desc, "field 'mTv_help_desc'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, soundEffectActivity));
        soundEffectActivity.tvYy = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_yy, "field 'tvYy'", TextView.class);
        soundEffectActivity.tvYyNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_yy_num, "field 'tvYyNum'", TextView.class);
        soundEffectActivity.ivYyLine = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_yy_line, "field 'ivYyLine'", ImageView.class);
        soundEffectActivity.tvYx = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_yx, "field 'tvYx'", TextView.class);
        soundEffectActivity.tvYxNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_yx_num, "field 'tvYxNum'", TextView.class);
        soundEffectActivity.ivYxLine = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_yx_line, "field 'ivYxLine'", ImageView.class);
        soundEffectActivity.etSearch = (EditText) Utils.findRequiredViewAsType(view, R.id.et_search, "field 'etSearch'", EditText.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.mTv_add_voice, "field 'mTvAddVoice' and method 'onClick'");
        soundEffectActivity.mTvAddVoice = (TextView) Utils.castView(findRequiredView2, R.id.mTv_add_voice, "field 'mTvAddVoice'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, soundEffectActivity));
        soundEffectActivity.mRecycler_my_voice = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.mRecycler_my_sound_effect, "field 'mRecycler_my_voice'", RecyclerView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.rl_yy, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, soundEffectActivity));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.rl_yx, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, soundEffectActivity));
    }

    @CallSuper
    public void unbind() {
        SoundEffectActivity soundEffectActivity = this.a;
        if (soundEffectActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        soundEffectActivity.mTv_tips = null;
        soundEffectActivity.mTv_help_desc = null;
        soundEffectActivity.tvYy = null;
        soundEffectActivity.tvYyNum = null;
        soundEffectActivity.ivYyLine = null;
        soundEffectActivity.tvYx = null;
        soundEffectActivity.tvYxNum = null;
        soundEffectActivity.ivYxLine = null;
        soundEffectActivity.etSearch = null;
        soundEffectActivity.mTvAddVoice = null;
        soundEffectActivity.mRecycler_my_voice = null;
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

package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RecordSaveVideoActivity_ViewBinding implements Unbinder {
    public RecordSaveVideoActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f123f;
    public View g;
    public View h;
    public View i;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ RecordSaveVideoActivity a;

        public a(RecordSaveVideoActivity_ViewBinding recordSaveVideoActivity_ViewBinding, RecordSaveVideoActivity recordSaveVideoActivity) {
            this.a = recordSaveVideoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ RecordSaveVideoActivity a;

        public b(RecordSaveVideoActivity_ViewBinding recordSaveVideoActivity_ViewBinding, RecordSaveVideoActivity recordSaveVideoActivity) {
            this.a = recordSaveVideoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ RecordSaveVideoActivity a;

        public c(RecordSaveVideoActivity_ViewBinding recordSaveVideoActivity_ViewBinding, RecordSaveVideoActivity recordSaveVideoActivity) {
            this.a = recordSaveVideoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ RecordSaveVideoActivity a;

        public d(RecordSaveVideoActivity_ViewBinding recordSaveVideoActivity_ViewBinding, RecordSaveVideoActivity recordSaveVideoActivity) {
            this.a = recordSaveVideoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ RecordSaveVideoActivity a;

        public e(RecordSaveVideoActivity_ViewBinding recordSaveVideoActivity_ViewBinding, RecordSaveVideoActivity recordSaveVideoActivity) {
            this.a = recordSaveVideoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ RecordSaveVideoActivity a;

        public f(RecordSaveVideoActivity_ViewBinding recordSaveVideoActivity_ViewBinding, RecordSaveVideoActivity recordSaveVideoActivity) {
            this.a = recordSaveVideoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ RecordSaveVideoActivity a;

        public g(RecordSaveVideoActivity_ViewBinding recordSaveVideoActivity_ViewBinding, RecordSaveVideoActivity recordSaveVideoActivity) {
            this.a = recordSaveVideoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends DebouncingOnClickListener {
        public final /* synthetic */ RecordSaveVideoActivity a;

        public h(RecordSaveVideoActivity_ViewBinding recordSaveVideoActivity_ViewBinding, RecordSaveVideoActivity recordSaveVideoActivity) {
            this.a = recordSaveVideoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public RecordSaveVideoActivity_ViewBinding(RecordSaveVideoActivity recordSaveVideoActivity, View view) {
        this.a = recordSaveVideoActivity;
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_surface, "field 'rlSurface' and method 'onClick'");
        recordSaveVideoActivity.rlSurface = (RelativeLayout) Utils.castView(findRequiredView, R.id.rl_surface, "field 'rlSurface'", RelativeLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, recordSaveVideoActivity));
        recordSaveVideoActivity.seekBarTime = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar, "field 'seekBarTime'", SeekBar.class);
        recordSaveVideoActivity.tvInitTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_init_time, "field 'tvInitTime'", TextView.class);
        recordSaveVideoActivity.tvEndTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_end_time, "field 'tvEndTime'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_play_or_stop, "field 'tvPlayOrStop' and method 'onClick'");
        recordSaveVideoActivity.tvPlayOrStop = (TextView) Utils.castView(findRequiredView2, R.id.tv_play_or_stop, "field 'tvPlayOrStop'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, recordSaveVideoActivity));
        recordSaveVideoActivity.llBtn = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_btn, "field 'llBtn'", LinearLayout.class);
        recordSaveVideoActivity.llSave = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_save, "field 'llSave'", LinearLayout.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_anew, "field 'tvAnew' and method 'onClick'");
        recordSaveVideoActivity.tvAnew = (TextView) Utils.castView(findRequiredView3, R.id.tv_anew, "field 'tvAnew'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, recordSaveVideoActivity));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_back_5s, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, recordSaveVideoActivity));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_speed_5s, "method 'onClick'");
        this.f123f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, recordSaveVideoActivity));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_save, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, recordSaveVideoActivity));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.iv_finish, "method 'onClick'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, recordSaveVideoActivity));
        View findRequiredView8 = Utils.findRequiredView(view, R.id.tv_share, "method 'onClick'");
        this.i = findRequiredView8;
        findRequiredView8.setOnClickListener(new h(this, recordSaveVideoActivity));
    }

    @CallSuper
    public void unbind() {
        RecordSaveVideoActivity recordSaveVideoActivity = this.a;
        if (recordSaveVideoActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        recordSaveVideoActivity.rlSurface = null;
        recordSaveVideoActivity.seekBarTime = null;
        recordSaveVideoActivity.tvInitTime = null;
        recordSaveVideoActivity.tvEndTime = null;
        recordSaveVideoActivity.tvPlayOrStop = null;
        recordSaveVideoActivity.llBtn = null;
        recordSaveVideoActivity.llSave = null;
        recordSaveVideoActivity.tvAnew = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f123f.setOnClickListener(null);
        this.f123f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
        this.i.setOnClickListener(null);
        this.i = null;
    }
}

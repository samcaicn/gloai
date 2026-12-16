package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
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
public class QsySaveVideoActivity_ViewBinding implements Unbinder {
    public QsySaveVideoActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f122f;
    public View g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ QsySaveVideoActivity a;

        public a(QsySaveVideoActivity_ViewBinding qsySaveVideoActivity_ViewBinding, QsySaveVideoActivity qsySaveVideoActivity) {
            this.a = qsySaveVideoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ QsySaveVideoActivity a;

        public b(QsySaveVideoActivity_ViewBinding qsySaveVideoActivity_ViewBinding, QsySaveVideoActivity qsySaveVideoActivity) {
            this.a = qsySaveVideoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ QsySaveVideoActivity a;

        public c(QsySaveVideoActivity_ViewBinding qsySaveVideoActivity_ViewBinding, QsySaveVideoActivity qsySaveVideoActivity) {
            this.a = qsySaveVideoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ QsySaveVideoActivity a;

        public d(QsySaveVideoActivity_ViewBinding qsySaveVideoActivity_ViewBinding, QsySaveVideoActivity qsySaveVideoActivity) {
            this.a = qsySaveVideoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ QsySaveVideoActivity a;

        public e(QsySaveVideoActivity_ViewBinding qsySaveVideoActivity_ViewBinding, QsySaveVideoActivity qsySaveVideoActivity) {
            this.a = qsySaveVideoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ QsySaveVideoActivity a;

        public f(QsySaveVideoActivity_ViewBinding qsySaveVideoActivity_ViewBinding, QsySaveVideoActivity qsySaveVideoActivity) {
            this.a = qsySaveVideoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public QsySaveVideoActivity_ViewBinding(QsySaveVideoActivity qsySaveVideoActivity, View view) {
        this.a = qsySaveVideoActivity;
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_surface, "field 'rlSurface' and method 'onClick'");
        qsySaveVideoActivity.rlSurface = (RelativeLayout) Utils.castView(findRequiredView, R.id.rl_surface, "field 'rlSurface'", RelativeLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, qsySaveVideoActivity));
        qsySaveVideoActivity.seekBarTime = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar, "field 'seekBarTime'", SeekBar.class);
        qsySaveVideoActivity.tvInitTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_init_time, "field 'tvInitTime'", TextView.class);
        qsySaveVideoActivity.tvEndTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_end_time, "field 'tvEndTime'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_play_or_stop, "field 'ivPlayOrStop' and method 'onClick'");
        qsySaveVideoActivity.ivPlayOrStop = (ImageView) Utils.castView(findRequiredView2, R.id.iv_play_or_stop, "field 'ivPlayOrStop'", ImageView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, qsySaveVideoActivity));
        qsySaveVideoActivity.llBtn = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_btn, "field 'llBtn'", LinearLayout.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_save, "field 'tvSave' and method 'onClick'");
        qsySaveVideoActivity.tvSave = (TextView) Utils.castView(findRequiredView3, R.id.tv_save, "field 'tvSave'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, qsySaveVideoActivity));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_back_5s, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, qsySaveVideoActivity));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_speed_5s, "method 'onClick'");
        this.f122f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, qsySaveVideoActivity));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.iv_finish, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, qsySaveVideoActivity));
    }

    @CallSuper
    public void unbind() {
        QsySaveVideoActivity qsySaveVideoActivity = this.a;
        if (qsySaveVideoActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        qsySaveVideoActivity.rlSurface = null;
        qsySaveVideoActivity.seekBarTime = null;
        qsySaveVideoActivity.tvInitTime = null;
        qsySaveVideoActivity.tvEndTime = null;
        qsySaveVideoActivity.ivPlayOrStop = null;
        qsySaveVideoActivity.llBtn = null;
        qsySaveVideoActivity.tvSave = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f122f.setOnClickListener(null);
        this.f122f = null;
        this.g.setOnClickListener(null);
        this.g = null;
    }
}

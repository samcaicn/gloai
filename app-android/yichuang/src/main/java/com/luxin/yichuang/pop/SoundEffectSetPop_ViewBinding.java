package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SoundEffectSetPop_ViewBinding implements Unbinder {
    public SoundEffectSetPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f69f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SoundEffectSetPop a;

        public a(SoundEffectSetPop_ViewBinding soundEffectSetPop_ViewBinding, SoundEffectSetPop soundEffectSetPop) {
            this.a = soundEffectSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ SoundEffectSetPop a;

        public b(SoundEffectSetPop_ViewBinding soundEffectSetPop_ViewBinding, SoundEffectSetPop soundEffectSetPop) {
            this.a = soundEffectSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ SoundEffectSetPop a;

        public c(SoundEffectSetPop_ViewBinding soundEffectSetPop_ViewBinding, SoundEffectSetPop soundEffectSetPop) {
            this.a = soundEffectSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ SoundEffectSetPop a;

        public d(SoundEffectSetPop_ViewBinding soundEffectSetPop_ViewBinding, SoundEffectSetPop soundEffectSetPop) {
            this.a = soundEffectSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ SoundEffectSetPop a;

        public e(SoundEffectSetPop_ViewBinding soundEffectSetPop_ViewBinding, SoundEffectSetPop soundEffectSetPop) {
            this.a = soundEffectSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public SoundEffectSetPop_ViewBinding(SoundEffectSetPop soundEffectSetPop, View view) {
        this.a = soundEffectSetPop;
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_gc, "field 'tvGc' and method 'onClick'");
        soundEffectSetPop.tvGc = (TextView) Utils.castView(findRequiredView, R.id.tv_gc, "field 'tvGc'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, soundEffectSetPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_delete, "field 'tvDelete' and method 'onClick'");
        soundEffectSetPop.tvDelete = (TextView) Utils.castView(findRequiredView2, R.id.tv_delete, "field 'tvDelete'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, soundEffectSetPop));
        soundEffectSetPop.tvName = (TextView) Utils.findRequiredViewAsType(view, 2131365057, "field 'tvName'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, soundEffectSetPop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_rename, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, soundEffectSetPop));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_change_index, "method 'onClick'");
        this.f69f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, soundEffectSetPop));
    }

    @CallSuper
    public void unbind() {
        SoundEffectSetPop soundEffectSetPop = this.a;
        if (soundEffectSetPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        soundEffectSetPop.tvGc = null;
        soundEffectSetPop.tvDelete = null;
        soundEffectSetPop.tvName = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f69f.setOnClickListener(null);
        this.f69f = null;
    }
}

package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VoiceTextModeDownPop_ViewBinding implements Unbinder {
    public VoiceTextModeDownPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ VoiceTextModeDownPop a;

        public a(VoiceTextModeDownPop_ViewBinding voiceTextModeDownPop_ViewBinding, VoiceTextModeDownPop voiceTextModeDownPop) {
            this.a = voiceTextModeDownPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ VoiceTextModeDownPop a;

        public b(VoiceTextModeDownPop_ViewBinding voiceTextModeDownPop_ViewBinding, VoiceTextModeDownPop voiceTextModeDownPop) {
            this.a = voiceTextModeDownPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ VoiceTextModeDownPop a;

        public c(VoiceTextModeDownPop_ViewBinding voiceTextModeDownPop_ViewBinding, VoiceTextModeDownPop voiceTextModeDownPop) {
            this.a = voiceTextModeDownPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public VoiceTextModeDownPop_ViewBinding(VoiceTextModeDownPop voiceTextModeDownPop, View view) {
        this.a = voiceTextModeDownPop;
        voiceTextModeDownPop.llDownInfo = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_down_info, "field 'llDownInfo'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_download, "field 'tvDownload' and method 'onClick'");
        voiceTextModeDownPop.tvDownload = (TextView) Utils.castView(findRequiredView, R.id.tv_download, "field 'tvDownload'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, voiceTextModeDownPop));
        voiceTextModeDownPop.llDownIng = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_down_ing, "field 'llDownIng'", LinearLayout.class);
        voiceTextModeDownPop.tvJd = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jd, "field 'tvJd'", TextView.class);
        voiceTextModeDownPop.tvProgress = (TextView) Utils.findRequiredViewAsType(view, 2131365215, "field 'tvProgress'", TextView.class);
        voiceTextModeDownPop.viewProgress = Utils.findRequiredView(view, R.id.view_progress, "field 'viewProgress'");
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, voiceTextModeDownPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_cancel_download, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, voiceTextModeDownPop));
    }

    @CallSuper
    public void unbind() {
        VoiceTextModeDownPop voiceTextModeDownPop = this.a;
        if (voiceTextModeDownPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        voiceTextModeDownPop.llDownInfo = null;
        voiceTextModeDownPop.tvDownload = null;
        voiceTextModeDownPop.llDownIng = null;
        voiceTextModeDownPop.tvJd = null;
        voiceTextModeDownPop.tvProgress = null;
        voiceTextModeDownPop.viewProgress = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}

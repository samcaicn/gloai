package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TeacherPop_ViewBinding implements Unbinder {
    public TeacherPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f72f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TeacherPop a;

        public a(TeacherPop_ViewBinding teacherPop_ViewBinding, TeacherPop teacherPop) {
            this.a = teacherPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TeacherPop a;

        public b(TeacherPop_ViewBinding teacherPop_ViewBinding, TeacherPop teacherPop) {
            this.a = teacherPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ TeacherPop a;

        public c(TeacherPop_ViewBinding teacherPop_ViewBinding, TeacherPop teacherPop) {
            this.a = teacherPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ TeacherPop a;

        public d(TeacherPop_ViewBinding teacherPop_ViewBinding, TeacherPop teacherPop) {
            this.a = teacherPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ TeacherPop a;

        public e(TeacherPop_ViewBinding teacherPop_ViewBinding, TeacherPop teacherPop) {
            this.a = teacherPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TeacherPop_ViewBinding(TeacherPop teacherPop, View view) {
        this.a = teacherPop;
        teacherPop.flLsImg = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_ls_img, "field 'flLsImg'", FrameLayout.class);
        teacherPop.ivLsImg = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_ls_img, "field 'ivLsImg'", ImageView.class);
        teacherPop.llLsWxq = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_ls_wxq, "field 'llLsWxq'", LinearLayout.class);
        teacherPop.ivQrCode = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_qr_code, "field 'ivQrCode'", ImageView.class);
        teacherPop.tvContent = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_content, "field 'tvContent'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.iv_add_ls, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, teacherPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_no_tip, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, teacherPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_save_qr_code, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, teacherPop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.iv_no_tip2, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, teacherPop));
        View findRequiredView5 = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.f72f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, teacherPop));
    }

    @CallSuper
    public void unbind() {
        TeacherPop teacherPop = this.a;
        if (teacherPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        teacherPop.flLsImg = null;
        teacherPop.ivLsImg = null;
        teacherPop.llLsWxq = null;
        teacherPop.ivQrCode = null;
        teacherPop.tvContent = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f72f.setOnClickListener(null);
        this.f72f = null;
    }
}

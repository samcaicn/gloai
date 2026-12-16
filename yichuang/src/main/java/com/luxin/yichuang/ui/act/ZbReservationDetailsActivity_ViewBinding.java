package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbReservationDetailsActivity_ViewBinding implements Unbinder {
    public ZbReservationDetailsActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f149f;
    public View g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ZbReservationDetailsActivity a;

        public a(ZbReservationDetailsActivity_ViewBinding zbReservationDetailsActivity_ViewBinding, ZbReservationDetailsActivity zbReservationDetailsActivity) {
            this.a = zbReservationDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ZbReservationDetailsActivity a;

        public b(ZbReservationDetailsActivity_ViewBinding zbReservationDetailsActivity_ViewBinding, ZbReservationDetailsActivity zbReservationDetailsActivity) {
            this.a = zbReservationDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ZbReservationDetailsActivity a;

        public c(ZbReservationDetailsActivity_ViewBinding zbReservationDetailsActivity_ViewBinding, ZbReservationDetailsActivity zbReservationDetailsActivity) {
            this.a = zbReservationDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ZbReservationDetailsActivity a;

        public d(ZbReservationDetailsActivity_ViewBinding zbReservationDetailsActivity_ViewBinding, ZbReservationDetailsActivity zbReservationDetailsActivity) {
            this.a = zbReservationDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ ZbReservationDetailsActivity a;

        public e(ZbReservationDetailsActivity_ViewBinding zbReservationDetailsActivity_ViewBinding, ZbReservationDetailsActivity zbReservationDetailsActivity) {
            this.a = zbReservationDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ ZbReservationDetailsActivity a;

        public f(ZbReservationDetailsActivity_ViewBinding zbReservationDetailsActivity_ViewBinding, ZbReservationDetailsActivity zbReservationDetailsActivity) {
            this.a = zbReservationDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ZbReservationDetailsActivity_ViewBinding(ZbReservationDetailsActivity zbReservationDetailsActivity, View view) {
        this.a = zbReservationDetailsActivity;
        zbReservationDetailsActivity.rlSurface = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_surface, "field 'rlSurface'", RelativeLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.iv_play_or_stop, "field 'ivPlayOrStop' and method 'onClick'");
        zbReservationDetailsActivity.ivPlayOrStop = (ImageView) Utils.castView(findRequiredView, R.id.iv_play_or_stop, "field 'ivPlayOrStop'", ImageView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, zbReservationDetailsActivity));
        zbReservationDetailsActivity.ivTopBg = (ImageView) Utils.findRequiredViewAsType(view, 2131362840, "field 'ivTopBg'", ImageView.class);
        zbReservationDetailsActivity.ivZbIng1 = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_zb_ing1, "field 'ivZbIng1'", ImageView.class);
        zbReservationDetailsActivity.ivUserHead2 = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_user_head2, "field 'ivUserHead2'", ImageView.class);
        zbReservationDetailsActivity.ivUerHead = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_user_head, "field 'ivUerHead'", ImageView.class);
        zbReservationDetailsActivity.tvTime = (TextView) Utils.findRequiredViewAsType(view, 2131365518, "field 'tvTime'", TextView.class);
        zbReservationDetailsActivity.tvTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365531, "field 'tvTitle'", TextView.class);
        zbReservationDetailsActivity.tvName = (TextView) Utils.findRequiredViewAsType(view, 2131365057, "field 'tvName'", TextView.class);
        zbReservationDetailsActivity.tvZbIng2 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_zb_ing2, "field 'tvZbIng2'", TextView.class);
        zbReservationDetailsActivity.tvContent = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_content, "field 'tvContent'", TextView.class);
        zbReservationDetailsActivity.tvVideo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_video, "field 'tvVideo'", TextView.class);
        zbReservationDetailsActivity.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
        zbReservationDetailsActivity.llDjs = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_djs, "field 'llDjs'", LinearLayout.class);
        zbReservationDetailsActivity.tvDay = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_day, "field 'tvDay'", TextView.class);
        zbReservationDetailsActivity.tvDayText = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_day_text, "field 'tvDayText'", TextView.class);
        zbReservationDetailsActivity.tvHour = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_hour, "field 'tvHour'", TextView.class);
        zbReservationDetailsActivity.tvMinute = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_minute, "field 'tvMinute'", TextView.class);
        zbReservationDetailsActivity.tvS = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_s, "field 'tvS'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_immediately_reservation, "field 'tvImmediatelyReservation' and method 'onClick'");
        zbReservationDetailsActivity.tvImmediatelyReservation = (TextView) Utils.castView(findRequiredView2, R.id.tv_immediately_reservation, "field 'tvImmediatelyReservation'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, zbReservationDetailsActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_copy_link, "field 'tvCopyLink' and method 'onClick'");
        zbReservationDetailsActivity.tvCopyLink = (TextView) Utils.castView(findRequiredView3, R.id.tv_copy_link, "field 'tvCopyLink'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, zbReservationDetailsActivity));
        zbReservationDetailsActivity.viewPlaceholder = Utils.findRequiredView(view, R.id.view_placeholder, "field 'viewPlaceholder'");
        zbReservationDetailsActivity.ivBg1 = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_bg1, "field 'ivBg1'", ImageView.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.fl_surface_root, "field 'flSurfaceRoot' and method 'onClick'");
        zbReservationDetailsActivity.flSurfaceRoot = (FrameLayout) Utils.castView(findRequiredView4, R.id.fl_surface_root, "field 'flSurfaceRoot'", FrameLayout.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, zbReservationDetailsActivity));
        zbReservationDetailsActivity.tvRuQunContent1 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ru_qun_content1, "field 'tvRuQunContent1'", TextView.class);
        zbReservationDetailsActivity.tvRuQunContent2 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ru_qun_content2, "field 'tvRuQunContent2'", TextView.class);
        View findRequiredView5 = Utils.findRequiredView(view, R.id.ll_jq, "field 'llJq' and method 'onClick'");
        zbReservationDetailsActivity.llJq = (LinearLayout) Utils.castView(findRequiredView5, R.id.ll_jq, "field 'llJq'", LinearLayout.class);
        this.f149f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, zbReservationDetailsActivity));
        zbReservationDetailsActivity.tvShowRqCode = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_show_rq_code, "field 'tvShowRqCode'", TextView.class);
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_skip_nz, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, zbReservationDetailsActivity));
    }

    @CallSuper
    public void unbind() {
        ZbReservationDetailsActivity zbReservationDetailsActivity = this.a;
        if (zbReservationDetailsActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        zbReservationDetailsActivity.rlSurface = null;
        zbReservationDetailsActivity.ivPlayOrStop = null;
        zbReservationDetailsActivity.ivTopBg = null;
        zbReservationDetailsActivity.ivZbIng1 = null;
        zbReservationDetailsActivity.ivUserHead2 = null;
        zbReservationDetailsActivity.ivUerHead = null;
        zbReservationDetailsActivity.tvTime = null;
        zbReservationDetailsActivity.tvTitle = null;
        zbReservationDetailsActivity.tvName = null;
        zbReservationDetailsActivity.tvZbIng2 = null;
        zbReservationDetailsActivity.tvContent = null;
        zbReservationDetailsActivity.tvVideo = null;
        zbReservationDetailsActivity.recyclerView = null;
        zbReservationDetailsActivity.llDjs = null;
        zbReservationDetailsActivity.tvDay = null;
        zbReservationDetailsActivity.tvDayText = null;
        zbReservationDetailsActivity.tvHour = null;
        zbReservationDetailsActivity.tvMinute = null;
        zbReservationDetailsActivity.tvS = null;
        zbReservationDetailsActivity.tvImmediatelyReservation = null;
        zbReservationDetailsActivity.tvCopyLink = null;
        zbReservationDetailsActivity.viewPlaceholder = null;
        zbReservationDetailsActivity.ivBg1 = null;
        zbReservationDetailsActivity.flSurfaceRoot = null;
        zbReservationDetailsActivity.tvRuQunContent1 = null;
        zbReservationDetailsActivity.tvRuQunContent2 = null;
        zbReservationDetailsActivity.llJq = null;
        zbReservationDetailsActivity.tvShowRqCode = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f149f.setOnClickListener(null);
        this.f149f = null;
        this.g.setOnClickListener(null);
        this.g = null;
    }
}

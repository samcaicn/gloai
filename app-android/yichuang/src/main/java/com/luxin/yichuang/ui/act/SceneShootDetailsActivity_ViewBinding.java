package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.cardview.widget.CardView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SceneShootDetailsActivity_ViewBinding implements Unbinder {
    public SceneShootDetailsActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f141f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SceneShootDetailsActivity a;

        public a(SceneShootDetailsActivity_ViewBinding sceneShootDetailsActivity_ViewBinding, SceneShootDetailsActivity sceneShootDetailsActivity) {
            this.a = sceneShootDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ SceneShootDetailsActivity a;

        public b(SceneShootDetailsActivity_ViewBinding sceneShootDetailsActivity_ViewBinding, SceneShootDetailsActivity sceneShootDetailsActivity) {
            this.a = sceneShootDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ SceneShootDetailsActivity a;

        public c(SceneShootDetailsActivity_ViewBinding sceneShootDetailsActivity_ViewBinding, SceneShootDetailsActivity sceneShootDetailsActivity) {
            this.a = sceneShootDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ SceneShootDetailsActivity a;

        public d(SceneShootDetailsActivity_ViewBinding sceneShootDetailsActivity_ViewBinding, SceneShootDetailsActivity sceneShootDetailsActivity) {
            this.a = sceneShootDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ SceneShootDetailsActivity a;

        public e(SceneShootDetailsActivity_ViewBinding sceneShootDetailsActivity_ViewBinding, SceneShootDetailsActivity sceneShootDetailsActivity) {
            this.a = sceneShootDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public SceneShootDetailsActivity_ViewBinding(SceneShootDetailsActivity sceneShootDetailsActivity, View view) {
        this.a = sceneShootDetailsActivity;
        sceneShootDetailsActivity.ivCover = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_cover, "field 'ivCover'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_surface, "field 'rlSurface' and method 'onClick'");
        sceneShootDetailsActivity.rlSurface = (RelativeLayout) Utils.castView(findRequiredView, R.id.rl_surface, "field 'rlSurface'", RelativeLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, sceneShootDetailsActivity));
        sceneShootDetailsActivity.ivCover2 = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_cover2, "field 'ivCover2'", ImageView.class);
        sceneShootDetailsActivity.ivVipMark = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_vip_mark, "field 'ivVipMark'", ImageView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_play_or_stop, "field 'ivPlayOrStop' and method 'onClick'");
        sceneShootDetailsActivity.ivPlayOrStop = (ImageView) Utils.castView(findRequiredView2, R.id.iv_play_or_stop, "field 'ivPlayOrStop'", ImageView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, sceneShootDetailsActivity));
        sceneShootDetailsActivity.tvName = (TextView) Utils.findRequiredViewAsType(view, 2131365057, "field 'tvName'", TextView.class);
        sceneShootDetailsActivity.tvTime = (TextView) Utils.findRequiredViewAsType(view, 2131365518, "field 'tvTime'", TextView.class);
        sceneShootDetailsActivity.seekBarTime = (SeekBar) Utils.findRequiredViewAsType(view, R.id.seek_bar, "field 'seekBarTime'", SeekBar.class);
        sceneShootDetailsActivity.tvContent = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_content, "field 'tvContent'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_zb, "field 'tvZb' and method 'onClick'");
        sceneShootDetailsActivity.tvZb = (TextView) Utils.castView(findRequiredView3, R.id.tv_zb, "field 'tvZb'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, sceneShootDetailsActivity));
        sceneShootDetailsActivity.cardView = (CardView) Utils.findRequiredViewAsType(view, R.id.card_view, "field 'cardView'", CardView.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_share, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, sceneShootDetailsActivity));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.ll_shoot, "method 'onClick'");
        this.f141f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, sceneShootDetailsActivity));
    }

    @CallSuper
    public void unbind() {
        SceneShootDetailsActivity sceneShootDetailsActivity = this.a;
        if (sceneShootDetailsActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        sceneShootDetailsActivity.ivCover = null;
        sceneShootDetailsActivity.rlSurface = null;
        sceneShootDetailsActivity.ivCover2 = null;
        sceneShootDetailsActivity.ivVipMark = null;
        sceneShootDetailsActivity.ivPlayOrStop = null;
        sceneShootDetailsActivity.tvName = null;
        sceneShootDetailsActivity.tvTime = null;
        sceneShootDetailsActivity.seekBarTime = null;
        sceneShootDetailsActivity.tvContent = null;
        sceneShootDetailsActivity.tvZb = null;
        sceneShootDetailsActivity.cardView = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f141f.setOnClickListener(null);
        this.f141f = null;
    }
}

package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameSelPop_ViewBinding implements Unbinder {
    public GameSelPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f37f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ GameSelPop a;

        public a(GameSelPop_ViewBinding gameSelPop_ViewBinding, GameSelPop gameSelPop) {
            this.a = gameSelPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ GameSelPop a;

        public b(GameSelPop_ViewBinding gameSelPop_ViewBinding, GameSelPop gameSelPop) {
            this.a = gameSelPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ GameSelPop a;

        public c(GameSelPop_ViewBinding gameSelPop_ViewBinding, GameSelPop gameSelPop) {
            this.a = gameSelPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ GameSelPop a;

        public d(GameSelPop_ViewBinding gameSelPop_ViewBinding, GameSelPop gameSelPop) {
            this.a = gameSelPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ GameSelPop a;

        public e(GameSelPop_ViewBinding gameSelPop_ViewBinding, GameSelPop gameSelPop) {
            this.a = gameSelPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public GameSelPop_ViewBinding(GameSelPop gameSelPop, View view) {
        this.a = gameSelPop;
        gameSelPop.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_game_sm, "field 'tv_game_sm' and method 'onClick'");
        gameSelPop.tv_game_sm = (TextView) Utils.castView(findRequiredView, R.id.tv_game_sm, "field 'tv_game_sm'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, gameSelPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_fold, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, gameSelPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_game_help, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, gameSelPop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.iv_help, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, gameSelPop));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_init_poi, "method 'onClick'");
        this.f37f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, gameSelPop));
    }

    @CallSuper
    public void unbind() {
        GameSelPop gameSelPop = this.a;
        if (gameSelPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        gameSelPop.recyclerView = null;
        gameSelPop.tv_game_sm = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f37f.setOnClickListener(null);
        this.f37f = null;
    }
}

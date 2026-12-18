package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.OnTouch;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.FloatMarqueeAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.MarqueeTemplateBean;
import com.luxin.yichuang.service.ControllerService;
import glide.r_.a.d.w;
import glide.r_.a.p.e0;
import glide.r_.a.p.n;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatMarqueeView extends FrameLayout {
    public Context a;
    public List<MarqueeTemplateBean> b;
    public FloatMarqueeAdapter c;
    public Timer d;
    public Timer e;

    /* renamed from: f, reason: collision with root package name */
    public d f178f;

    @BindView(R.id.recycler_View)
    public RecyclerView recyclerView;

    @BindView(R.id.tv_btn_marquee_down)
    public TextView tvBtnMarqueeDown;

    @BindView(R.id.tv_btn_marquee_switch)
    public TextView tvBtnMarqueeSwitch;

    @BindView(R.id.tv_btn_marquee_top)
    public TextView tvBtnMarqueeTop;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131363183) {
                return;
            }
            TextView textView = (TextView) FloatMarqueeView.this.c.getViewByPosition(i, R.id.tv_btn_use);
            if (textView != null) {
                String charSequence = textView.getText().toString();
                if (TextUtils.equals("使用", charSequence)) {
                    FloatMarqueeView.this.k(250);
                }
                if (TextUtils.equals("使用中", charSequence)) {
                    FloatMarqueeView.this.k(251);
                }
            }
            FloatMarqueeView.this.l('u' + ((MarqueeTemplateBean) FloatMarqueeView.this.b.get(i)).getTemplateName());
            if (FloatMarqueeView.this.f178f != null) {
                FloatMarqueeView.this.f178f.a();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<MarqueeTemplateBean>> {
        public b(FloatMarqueeView floatMarqueeView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TimerTask {
        public final /* synthetic */ View a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TimerTask {
            public a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                c cVar = c.this;
                FloatMarqueeView.this.m(cVar.a);
                glide.w_.a.m.a.c("ACTION_DOWN_timer.run");
            }
        }

        public c(View view) {
            this.a = view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            FloatMarqueeView.this.d = new Timer();
            FloatMarqueeView.this.d.schedule(new a(), 0L, 50L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface d {
        void a();
    }

    public FloatMarqueeView(@NonNull Context context) {
        this(context, null);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void LiveCmdEvent(w wVar) {
        List list;
        if (wVar.a() == 252) {
            FloatMarqueeAdapter floatMarqueeAdapter = this.c;
            if (floatMarqueeAdapter != null) {
                floatMarqueeAdapter.b(true);
            }
            this.tvBtnMarqueeSwitch.setText("字幕开");
            this.tvBtnMarqueeSwitch.setTextColor(Color.parseColor("#34C057"));
        }
        if (wVar.a() == 253) {
            FloatMarqueeAdapter floatMarqueeAdapter2 = this.c;
            if (floatMarqueeAdapter2 != null) {
                floatMarqueeAdapter2.b(false);
            }
            this.tvBtnMarqueeSwitch.setText("字幕关");
            this.tvBtnMarqueeSwitch.setTextColor(Color.parseColor("#ffe1e0e4"));
        }
        String c2 = wVar.c();
        if (wVar.d() != 11 || TextUtils.isEmpty(c2) || TextUtils.isEmpty(c2) || (list = (List) glide.c().fromJson(c2, new b(this).getType())) == null || list.size() <= 0) {
            return;
        }
        this.b.clear();
        this.b.addAll(list);
        this.c.notifyDataSetChanged();
    }

    public final void i() {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.a));
        this.b = new ArrayList();
        FloatMarqueeAdapter floatMarqueeAdapter = new FloatMarqueeAdapter(this.b);
        this.c = floatMarqueeAdapter;
        this.recyclerView.setAdapter(floatMarqueeAdapter);
        this.c.addChildClickViewIds(new int[]{R.id.ll_item});
        this.c.setOnItemChildClickListener(new a());
    }

    public final void j() {
        ButterKnife.bind(LayoutInflater.from(getContext()).inflate(R.layout.float_marquee_view, (ViewGroup) this, true));
        i();
    }

    public final void k(int i) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i);
        }
    }

    public final void l(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    public final void m(View view) {
        int id = view.getId();
        if (id == 2131364479) {
            k(219);
        } else {
            if (id != 2131364482) {
                return;
            }
            k(218);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (q.a.a.c.c().j(this)) {
            return;
        }
        q.a.a.c.c().p(this);
    }

    @OnClick({R.id.tv_btn_marquee_switch, R.id.tv_close_pmd, R.id.tv_pendant_adjust})
    public void onClick(View view) {
        e0.a(view.getContext(), 90);
        int id = view.getId();
        if (id == 2131364481) {
            k(217);
            return;
        }
        if (id != 2131364621) {
            if (id != 2131365139) {
                return;
            }
            n.W().V0("场景\n调整");
        } else {
            d dVar = this.f178f;
            if (dVar != null) {
                dVar.a();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q.a.a.c.c().r(this);
    }

    @OnTouch({R.id.tv_btn_marquee_top, R.id.tv_btn_marquee_down})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            e0.a(view.getContext(), 90);
            glide.w_.a.m.a.c("ACTION_DOWN");
            Timer timer = this.d;
            if (timer != null) {
                timer.cancel();
                this.d = null;
                glide.w_.a.m.a.c("ACTION_DOWN_timer.cancel(),timer = null");
            }
            Timer timer2 = this.e;
            if (timer2 != null) {
                timer2.cancel();
                this.e = null;
            }
            Timer timer3 = new Timer();
            this.e = timer3;
            timer3.schedule(new c(view), 200L);
            m(view);
        } else if (action == 1 || action == 3) {
            Timer timer4 = this.e;
            if (timer4 != null) {
                timer4.cancel();
                this.e = null;
            }
            Timer timer5 = this.d;
            if (timer5 != null) {
                timer5.cancel();
                this.d = null;
                glide.w_.a.m.a.c("ACTION_UP_timer.cancel(),timer = null");
            }
        }
        return true;
    }

    public void setOnClosePmdCallback(d dVar) {
        this.f178f = dVar;
    }

    public FloatMarqueeView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FloatMarqueeView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = context;
        j();
    }
}

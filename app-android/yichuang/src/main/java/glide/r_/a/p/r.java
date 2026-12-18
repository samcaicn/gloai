package glide.r_.a.p;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.luxin.yichuang.bean.TcSetBean;
import com.luxin.yichuang.pop.VoiceTextModeDownPop;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.ui.act.MainActivity;
import com.luxin.yichuang.ui.act.TcQxActivity;
import com.luxin.yichuang.view.tcq.VerticalScrollTextView;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import glide.o_.b.d;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: FloatTaibenManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class r implements View.OnClickListener, View.OnTouchListener {
    public static r Q;
    public boolean A;
    public LinearLayout B;
    public View C;
    public View D;
    public ImageView E;
    public TextView F;
    public TextView G;
    public FrameLayout H;
    public Timer I;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public TextView a;
    public LinearLayout b;
    public TextView c;
    public TextView d;
    public VerticalScrollTextView e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f382f;
    public LinearLayout g;
    public TextView h;
    public FrameLayout i;
    public ImageView j;
    public ImageView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public TextView p;
    public glide.o_.b.d q;
    public glide.o_.b.d r;
    public View s;
    public View t;
    public CountDownTimer w;
    public TcSetBean x;
    public boolean y;
    public int z;
    public final List<LiveTaibenBean.WordsBean> u = new ArrayList();
    public LiveTaibenBean v = null;
    public float J = 0.0f;

    /* compiled from: FloatTaibenManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements VerticalScrollTextView.h {

        /* compiled from: FloatTaibenManager.java */
        /* renamed from: glide.r_.a.p.r$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0204a implements Runnable {
            public RunnableC0204a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                r rVar = r.this;
                rVar.M(rVar.v, false);
            }
        }

        public a() {
        }

        @Override // com.luxin.yichuang.view.tcq.VerticalScrollTextView.h
        public void a(String str, int i, boolean z) {
        }

        @Override // com.luxin.yichuang.view.tcq.VerticalScrollTextView.h
        public void b() {
            r.this.w();
        }

        @Override // com.luxin.yichuang.view.tcq.VerticalScrollTextView.h
        public void c() {
            r.this.w();
        }

        @Override // com.luxin.yichuang.view.tcq.VerticalScrollTextView.h
        public void d() {
            r.this.m.post(new RunnableC0204a());
        }

        @Override // com.luxin.yichuang.view.tcq.VerticalScrollTextView.h
        public void onClick() {
        }
    }

    /* compiled from: FloatTaibenManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends CountDownTimer {
        public b(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            r.this.A = true;
            r.this.C.setVisibility(8);
            r.this.D.setVisibility(8);
            r.this.g.setVisibility(8);
            if (!r.this.y) {
                r.this.i.setVisibility(0);
            }
            if (r.this.y) {
                r.this.e.setStartVoice(true);
            } else {
                r.this.e.i0();
            }
            r.this.z = 2;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            if (j <= 3000) {
                r.this.f382f.setVisibility(8);
                r.this.g.setVisibility(0);
                glide.w_.a.m.a.b("aaxx", "millisUntilFinished:" + j);
                r.this.h.setText(String.valueOf((((int) j) / 1000) + 1));
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(r.this.h, "translationY", 0.0f, -50.0f, 0.0f);
                ofFloat.setDuration(300L);
                ofFloat.setInterpolator(new OvershootInterpolator());
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(r.this.h, "scaleX", 0.6f, 1.3f, 1.0f);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(r.this.h, "scaleY", 0.6f, 1.3f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3);
                animatorSet.setDuration(1000L);
                animatorSet.start();
            }
        }
    }

    /* compiled from: FloatTaibenManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements d.a<View> {
        public c() {
        }

        @Override // glide.o_.b.d.a
        public void a(glide.o_.b.d dVar, View view) {
            r.this.P();
            r.this.x();
        }
    }

    /* compiled from: FloatTaibenManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TimerTask {

        /* compiled from: FloatTaibenManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                r.this.p.setVisibility(8);
            }
        }

        public d() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            r.this.p.post(new a());
        }
    }

    /* compiled from: FloatTaibenManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<LiveTaibenBean>> {
        public final /* synthetic */ boolean d;

        public e(boolean z) {
            this.d = z;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveTaibenBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                glide.w_.a.m.a.c("null");
            } else {
                r.this.M(baseObjectResponse.getData(), this.d);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.b.f("台本已删除, 请刷新!");
        }
    }

    /* compiled from: FloatTaibenManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TypeToken<List<TcSetBean>> {
        public f(r rVar) {
        }
    }

    /* compiled from: FloatTaibenManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p.m().w(r.this.v.getId());
            p.m().y(r.this.e, r.this.x);
        }
    }

    /* compiled from: FloatTaibenManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements Runnable {

        /* compiled from: FloatTaibenManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements VoiceTextModeDownPop.f {
            public a() {
            }

            @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
            public void a() {
            }

            @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
            public void b() {
                r.this.P();
                r.this.x();
            }

            @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
            public void c() {
                r.this.P();
                r.this.x();
                r.this.q(0, false);
            }
        }

        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VoiceTextModeDownPop voiceTextModeDownPop = new VoiceTextModeDownPop(r.this.r());
            voiceTextModeDownPop.q0(new a());
            voiceTextModeDownPop.a0();
            r.s().O();
        }
    }

    /* compiled from: FloatTaibenManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements glide.w_.a.i.b.a {
        public i() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            p.m().s();
            r.this.I();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            r.this.P();
            r.this.x();
        }
    }

    /* compiled from: FloatTaibenManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements Runnable {

        /* compiled from: FloatTaibenManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements VoiceTextModeDownPop.f {
            public a() {
            }

            @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
            public void a() {
            }

            @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
            public void b() {
                r.this.P();
                r.this.x();
            }

            @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
            public void c() {
                r.this.P();
                r.this.x();
            }
        }

        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VoiceTextModeDownPop voiceTextModeDownPop = new VoiceTextModeDownPop(r.this.r());
            voiceTextModeDownPop.q0(new a());
            voiceTextModeDownPop.a0();
            r.s().O();
        }
    }

    /* compiled from: FloatTaibenManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements Runnable {

        /* compiled from: FloatTaibenManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public a() {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                TcQxActivity.H(r.this.r());
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
                r.this.P();
                r.this.x();
            }
        }

        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TipPop tipPop = new TipPop(r.this.r());
            tipPop.q0("需开启声音识别");
            tipPop.l0("请授予应用无障碍权限，本功能才能正常使用");
            tipPop.i0("去开启");
            tipPop.p0(new a());
            tipPop.a0();
        }
    }

    public static r s() {
        if (Q == null) {
            Q = new r();
        }
        return Q;
    }

    public final boolean A(Context context) {
        if (!glide.w_.a.b.c.k(CommonApp.e()) && (glide.w_.a.b.c.i().j() instanceof LmZbActivity)) {
            return true;
        }
        Iterator<AccessibilityServiceInfo> it = ((AccessibilityManager) context.getSystemService("accessibility")).getEnabledAccessibilityServiceList(-1).iterator();
        while (it.hasNext()) {
            String id = it.next().getId();
            if (id.contains(context.getPackageName()) && id.contains("AccessibilityKeepAliveService")) {
                return true;
            }
        }
        return false;
    }

    public boolean B() {
        if (!this.y) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r().getFilesDir().getAbsolutePath());
        sb.append(File.separator);
        sb.append("sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20");
        return glide.w_.a.m.e.r(sb.toString());
    }

    public boolean C() {
        glide.o_.b.d dVar = this.q;
        if (dVar != null) {
            return dVar.g();
        }
        return false;
    }

    public boolean D() {
        glide.o_.b.d dVar = this.q;
        return dVar != null && dVar.g() && this.s.getVisibility() == 0;
    }

    public void E() {
        w();
    }

    public void F() {
        this.j.performClick();
    }

    public void G() {
        if (C()) {
            if (this.y) {
                this.e.setScrollMode(VerticalScrollTextView.ScrollMode.SPEECH_RECOGNITION);
                this.e.k0(true);
            } else {
                this.e.setScrollMode(VerticalScrollTextView.ScrollMode.CONSTANT_SPEED);
            }
            this.j.setVisibility(8);
            this.k.setVisibility(8);
        }
    }

    public void H(boolean z) {
        if (C() && z) {
            this.A = true;
            this.C.setVisibility(8);
            this.D.setVisibility(8);
            this.f382f.setVisibility(8);
            this.g.setVisibility(8);
            if (!this.y) {
                this.i.setVisibility(0);
            }
            if (this.y) {
                this.e.setStartVoice(true);
            } else {
                this.e.i0();
            }
            this.z = 2;
        }
    }

    public void I() {
        glide.o_.b.d dVar = this.q;
        if (dVar != null) {
            dVar.a();
            this.q.j();
        }
        glide.o_.b.d dVar2 = this.r;
        if (dVar2 != null) {
            dVar2.a();
            this.r.j();
        }
        CountDownTimer countDownTimer = this.w;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.w = null;
        }
        Timer timer = this.I;
        if (timer != null) {
            timer.cancel();
            this.I = null;
        }
        if (Q != null) {
            Q = null;
        }
        p.m().s();
    }

    public final void J() {
        if (this.H == null) {
            return;
        }
        if (this.J == 0.0f) {
            this.J = 90.0f;
            this.E.setImageResource(R.drawable.icon_tcq_hp);
            this.F.setText("转竖屏");
        } else {
            this.J = 0.0f;
            this.E.setImageResource(R.drawable.icon_tcq_sp);
            this.F.setText("转横屏");
        }
        this.e.setCurrentRotation(this.J);
        this.H.setRotation(this.J);
        glide.o_.b.d dVar = this.q;
        if (dVar != null) {
            WindowManager.LayoutParams e2 = dVar.e();
            glide.w_.a.m.a.b("aatt", "lp.height:" + e2.height);
            glide.w_.a.m.a.b("aatt", "lp.width:" + e2.width);
            float f2 = this.J;
            if (f2 == 0.0f) {
                this.H.getLayoutParams().height = -1;
                this.H.getLayoutParams().width = -1;
            } else if (f2 == 90.0f) {
                this.H.getLayoutParams().height = e2.width;
                this.H.getLayoutParams().width = e2.height;
            }
            this.H.requestLayout();
        }
    }

    public void K(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.G(str);
        }
    }

    public void L(boolean z) {
        this.y = z;
        if (z) {
            this.c.setBackgroundResource(R.drawable.shape_349efd_r6);
            this.d.setBackgroundResource(0);
        } else {
            this.c.setBackgroundResource(0);
            this.d.setBackgroundResource(R.drawable.shape_349efd_r6);
        }
    }

    public void M(LiveTaibenBean liveTaibenBean, boolean z) {
        ControllerService s;
        this.v = liveTaibenBean;
        if (z && (s = MyApp.q().s()) != null && s.v() == 1 && s.x() == 3) {
            s.D("Z16" + this.v.getId());
            s.G("台本切换成功");
        }
        this.x = null;
        this.A = false;
        String z2 = glide.w_.a.m.e.z(r().getExternalFilesDir("data_info") + File.separator + "tc_set.txt");
        if (!TextUtils.isEmpty(z2)) {
            List list = (List) glide.w_.a.m.f.c().fromJson(z2, new f(this).getType());
            if (list.size() > 0) {
                this.x = (TcSetBean) list.get(0);
            }
            glide.w_.a.m.a.b("aaxx", "tcSetBeanList.size():" + list.size());
        }
        if (this.x == null) {
            this.x = new TcSetBean();
        }
        this.u.clear();
        this.u.addAll(this.v.getScriptList());
        this.x.setTcBeanId(0);
        this.x.setUserId(glide.w_.a.b.b.i());
        this.a.setText(this.v.getTitle());
        z();
        StringBuilder sb = new StringBuilder();
        Iterator<LiveTaibenBean.WordsBean> it = this.v.getScriptList().iterator();
        while (it.hasNext()) {
            sb.append(it.next().getContent());
        }
        VerticalScrollTextView verticalScrollTextView = this.e;
        if (verticalScrollTextView != null) {
            verticalScrollTextView.setText(sb.toString());
            this.e.l0();
            this.e.m0();
            this.e.e0();
        }
        this.a.postDelayed(new g(), 100L);
    }

    public final void N(boolean z) {
        this.b.setVisibility(z ? 0 : 8);
        this.F.setVisibility(z ? 0 : 8);
        this.G.setVisibility(z ? 0 : 8);
        this.l.setVisibility(z ? 0 : 8);
        this.m.setVisibility(z ? 0 : 8);
        this.n.setVisibility(z ? 0 : 8);
        this.o.setVisibility(z ? 0 : 8);
    }

    public void O() {
        y();
        glide.o_.b.d dVar = this.r;
        if (dVar != null && dVar.g()) {
            this.t.setVisibility(0);
            return;
        }
        glide.o_.b.d dVar2 = new glide.o_.b.d((Application) MyApp.q());
        dVar2.r(R.layout.float_tc_xfq);
        dVar2.m(8388629);
        dVar2.l(new glide.o_.b.e.b());
        dVar2.p(new c());
        dVar2.y();
        this.r = dVar2;
        dVar2.y();
        this.r.x(glide.w_.a.m.c.i(64.0f));
        this.t = this.r.c();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void P() {
        glide.o_.b.d dVar = this.q;
        if (dVar != null && dVar.g()) {
            this.s.setVisibility(0);
            return;
        }
        glide.o_.b.d dVar2 = new glide.o_.b.d((Application) MyApp.q());
        dVar2.r(R.layout.float_taiben_manager);
        dVar2.m(51);
        dVar2.w(45);
        dVar2.x(75);
        dVar2.l(new w(true));
        this.q = dVar2;
        this.s = dVar2.c();
        this.q.y();
        TextView textView = (TextView) this.s.findViewById(R.id.tv_tc_title);
        this.a = textView;
        textView.setOnClickListener(this);
        this.b = (LinearLayout) this.s.findViewById(R.id.ll_sel_mode);
        TextView textView2 = (TextView) this.s.findViewById(R.id.tv_sel_zn);
        this.c = textView2;
        textView2.setOnClickListener(this);
        this.C = this.s.findViewById(R.id.fl_top_view);
        this.D = this.s.findViewById(R.id.ll_bottom_view);
        TextView textView3 = (TextView) this.s.findViewById(R.id.tv_sel_ys);
        this.d = textView3;
        textView3.setOnClickListener(this);
        ((ImageView) this.s.findViewById(R.id.iv_close_tc)).setOnClickListener(this);
        this.e = (VerticalScrollTextView) this.s.findViewById(R.id.tc_view);
        this.f382f = (TextView) this.s.findViewById(R.id.tv_tc_tip);
        this.g = (LinearLayout) this.s.findViewById(R.id.ll_tc_djs);
        this.h = (TextView) this.s.findViewById(R.id.tv_tc_djs);
        this.i = (FrameLayout) this.s.findViewById(R.id.fl_tc_poi_jt);
        ImageView imageView = (ImageView) this.s.findViewById(R.id.iv_tc_play);
        this.j = imageView;
        imageView.setOnClickListener(this);
        ImageView imageView2 = (ImageView) this.s.findViewById(R.id.iv_tc_cx);
        this.k = imageView2;
        imageView2.setOnClickListener(this);
        this.H = (FrameLayout) this.s.findViewById(R.id.fl_tc_view);
        ((ImageView) this.s.findViewById(R.id.iv_hide_pop)).setOnClickListener(this);
        ((LinearLayout) this.s.findViewById(R.id.ll_tc_stop)).setOnClickListener(this);
        ((LinearLayout) this.s.findViewById(R.id.ll_hide_pop)).setOnClickListener(this);
        this.G = (TextView) this.s.findViewById(R.id.tv_hide_pop);
        ((LinearLayout) this.s.findViewById(R.id.ll_sp_hp)).setOnClickListener(this);
        this.E = (ImageView) this.s.findViewById(R.id.iv_sp_hp);
        this.F = (TextView) this.s.findViewById(R.id.tv_sp_hp);
        this.B = (LinearLayout) this.s.findViewById(R.id.ll_set_tc);
        this.l = (TextView) this.s.findViewById(R.id.tv_set_tc);
        this.B.setOnClickListener(this);
        LinearLayout linearLayout = (LinearLayout) this.s.findViewById(R.id.ll_init_tc);
        this.m = (TextView) this.s.findViewById(R.id.tv_init_tc);
        linearLayout.setOnClickListener(this);
        LinearLayout linearLayout2 = (LinearLayout) this.s.findViewById(R.id.ll_sel_tc);
        this.n = (TextView) this.s.findViewById(R.id.tv_sel_tc);
        linearLayout2.setOnClickListener(this);
        LinearLayout linearLayout3 = (LinearLayout) this.s.findViewById(R.id.ll_pop_size);
        this.o = (TextView) this.s.findViewById(R.id.tv_pop_size);
        this.p = (TextView) this.s.findViewById(R.id.tv_toast_tip);
        linearLayout3.setOnTouchListener(this);
        this.e.setOnClickListener(new a());
        this.e.setScrollMode(VerticalScrollTextView.ScrollMode.PREVIEW);
    }

    public void Q(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Timer timer = this.I;
        if (timer != null) {
            timer.cancel();
            this.I = null;
        }
        this.p.setText(str);
        this.p.setVisibility(0);
        Timer timer2 = new Timer();
        this.I = timer2;
        timer2.schedule(new d(), 3000L);
    }

    public final void R() {
        CountDownTimer countDownTimer = this.w;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.w = null;
        }
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        this.f382f.setVisibility(0);
        if (this.y) {
            this.e.setScrollMode(VerticalScrollTextView.ScrollMode.SPEECH_RECOGNITION);
            this.e.k0(true);
        } else {
            this.e.setScrollMode(VerticalScrollTextView.ScrollMode.CONSTANT_SPEED);
        }
        b bVar = new b(4000L, 1000L);
        this.w = bVar;
        bVar.start();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long j2 = 1000;
        switch (view.getId()) {
            case R.id.iv_close_tc /* 2131362409 */:
                if (glide.w_.a.b.c.k(CommonApp.e())) {
                    Intent intent = new Intent(CommonApp.e().getApplicationContext(), (Class<?>) MainActivity.class);
                    intent.addFlags(268435456);
                    CommonApp.e().startActivity(intent);
                    p.m().s();
                    I();
                    return;
                }
                s().O();
                TipPop tipPop = new TipPop(MyApp.q());
                tipPop.q0("温馨提示");
                tipPop.l0("确定要关闭提词器吗？");
                tipPop.i0("确定");
                tipPop.j0("取消");
                tipPop.p0(new i());
                tipPop.a0();
                return;
            case R.id.iv_hide_pop /* 2131362530 */:
            case R.id.ll_hide_pop /* 2131363165 */:
                w();
                O();
                return;
            case R.id.iv_tc_cx /* 2131362773 */:
                M(this.v, false);
                R();
                return;
            case R.id.iv_tc_play /* 2131362776 */:
                if (this.A) {
                    this.j.setVisibility(8);
                    this.k.setVisibility(8);
                    this.C.setVisibility(8);
                    this.D.setVisibility(8);
                    this.z = 2;
                    this.e.c0();
                    return;
                }
                if (this.y) {
                    if (!glide.w_.a.m.e.r(r().getFilesDir().getAbsolutePath() + File.separator + "sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20")) {
                        if (!glide.w_.a.b.c.k(CommonApp.e())) {
                            j2 = 100;
                        } else if (glide.w_.a.b.c.i().h(MainActivity.class) != null) {
                            MainActivity.C1(r());
                        }
                        this.a.postDelayed(new j(), j2);
                        return;
                    }
                    if (!A(r())) {
                        w();
                        O();
                        if (!glide.w_.a.b.c.k(CommonApp.e())) {
                            j2 = 100;
                        } else if (glide.w_.a.b.c.i().h(MainActivity.class) != null) {
                            MainActivity.C1(r());
                        }
                        this.a.postDelayed(new k(), j2);
                        return;
                    }
                }
                R();
                return;
            case R.id.ll_init_tc /* 2131363175 */:
                M(this.v, false);
                return;
            case R.id.ll_sel_tc /* 2131363426 */:
                boolean o = p.m().o();
                boolean q = p.m().q();
                if (!o) {
                    p.m().x(1);
                    p.m().A();
                    p.m().w(this.v.getId());
                    return;
                } else if (q) {
                    p.m().s();
                    return;
                } else {
                    p.m().x(1);
                    return;
                }
            case R.id.ll_set_tc /* 2131363435 */:
                CountDownTimer countDownTimer = this.w;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                    this.w = null;
                }
                this.f382f.setVisibility(8);
                this.g.setVisibility(8);
                this.j.setVisibility(0);
                if (this.A) {
                    this.j.setImageResource(R.drawable.icon_tcq_xf_jx);
                    this.k.setVisibility(0);
                } else {
                    this.j.setImageResource(R.drawable.icon_tcq_xf_start);
                }
                boolean o2 = p.m().o();
                boolean p = p.m().p();
                if (!o2) {
                    p.m().x(0);
                    p.m().A();
                    if (this.v == null || this.x == null) {
                        return;
                    }
                    p.m().u(this.y);
                    p.m().z(this.e, this.x, this.v.getTitle());
                    return;
                }
                if (p) {
                    p.m().s();
                    return;
                }
                if (this.v != null && this.x != null) {
                    p.m().u(this.y);
                    p.m().z(this.e, this.x, this.v.getTitle());
                }
                p.m().x(0);
                return;
            case R.id.ll_sp_hp /* 2131363456 */:
                M(this.v, false);
                J();
                return;
            case R.id.ll_tc_stop /* 2131363481 */:
                w();
                return;
            case R.id.tv_sel_ys /* 2131365330 */:
                q(1, false);
                return;
            case R.id.tv_sel_zn /* 2131365334 */:
                if (this.v.getStatus() != 3 && !glide.w_.a.b.b.s()) {
                    s().Q("开通SVIP可用非示例提词的智能提词模式");
                    return;
                }
                if (glide.w_.a.m.e.r(r().getFilesDir().getAbsolutePath() + File.separator + "sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20")) {
                    q(0, false);
                    return;
                }
                if (!glide.w_.a.b.c.k(CommonApp.e())) {
                    j2 = 100;
                } else if (glide.w_.a.b.c.i().h(MainActivity.class) != null) {
                    MainActivity.C1(r());
                }
                this.a.postDelayed(new h(), j2);
                return;
            default:
                return;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.L = motionEvent.getRawY();
            this.K = motionEvent.getRawX();
            if (this.M == 0.0f) {
                this.M = glide.w_.a.m.c.x() * 0.76f;
            }
            if (this.N == 0.0f) {
                this.N = glide.w_.a.m.c.x() * 0.3f;
            }
            if (this.O == 0.0f) {
                this.O = glide.w_.a.m.c.y();
            }
            if (this.P == 0.0f) {
                this.P = glide.w_.a.m.c.y() * 0.5f;
            }
            E();
        } else if (action == 2) {
            float rawX = (int) (motionEvent.getRawX() - this.K);
            float rawY = (int) (motionEvent.getRawY() - this.L);
            WindowManager.LayoutParams e2 = this.q.e();
            if (Math.abs(rawX) > 3.0f) {
                int width = (int) (this.s.getWidth() + rawX);
                e2.width = width;
                float f2 = width;
                float f3 = this.P;
                if (f2 < f3) {
                    e2.width = (int) f3;
                }
                float f4 = e2.width;
                float f5 = this.O;
                if (f4 > f5) {
                    e2.width = (int) f5;
                }
                N(((double) e2.width) > ((double) f5) * 0.8d);
            }
            glide.w_.a.m.a.b("aatt", "taibenView.getHeight()：" + this.s.getHeight());
            if (Math.abs(rawY) > 3.0f) {
                int height = (int) (this.s.getHeight() + rawY);
                e2.height = height;
                float f6 = height;
                float f7 = this.N;
                if (f6 < f7) {
                    e2.height = (int) f7;
                }
                float f8 = e2.height;
                float f9 = this.M;
                if (f8 > f9) {
                    e2.height = (int) f9;
                }
            }
            if (this.J == 90.0f) {
                this.H.getLayoutParams().width = e2.height;
                this.H.getLayoutParams().height = e2.width;
            }
            this.q.u(e2);
            this.L = motionEvent.getRawY();
            this.K = motionEvent.getRawX();
        }
        return true;
    }

    public void q(int i2, boolean z) {
        if (this.v == null) {
            return;
        }
        if (i2 == 0) {
            this.y = true;
            this.c.setBackgroundResource(R.drawable.shape_349efd_r6);
            this.d.setBackgroundResource(0);
            if (glide.w_.a.b.c.i().b(LmZbActivity.class)) {
                glide.w_.a.m.i.j("mp_tc_mode", true);
            }
            this.e.setScrollMode(VerticalScrollTextView.ScrollMode.SPEECH_RECOGNITION);
            s().Q("智能模式-识别你的语速自动跟随");
        } else {
            this.y = false;
            this.c.setBackgroundResource(0);
            this.d.setBackgroundResource(R.drawable.shape_349efd_r6);
            if (glide.w_.a.b.c.i().b(LmZbActivity.class)) {
                glide.w_.a.m.i.j("mp_tc_mode", false);
            }
            this.e.setScrollMode(VerticalScrollTextView.ScrollMode.CONSTANT_SPEED);
            s().Q("匀速模式-按设置的固定速度滚动");
        }
        p.m().u(this.y);
        CountDownTimer countDownTimer = this.w;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.w = null;
        }
        this.f382f.setVisibility(8);
        this.g.setVisibility(8);
        M(this.v, false);
        if (z) {
            this.B.performClick();
        }
    }

    public final BaseActivity r() {
        BaseActivity baseActivity = (BaseActivity) glide.w_.a.b.c.i().j();
        return baseActivity == null ? (BaseActivity) glide.w_.a.b.c.i().h(MainActivity.class) : baseActivity;
    }

    public LiveTaibenBean t() {
        return this.v;
    }

    public int u() {
        LiveTaibenBean liveTaibenBean = this.v;
        if (liveTaibenBean == null) {
            return 0;
        }
        return liveTaibenBean.getId();
    }

    public void v(int i2, boolean z) {
        LiveTaibenBean liveTaibenBean;
        if (z && (liveTaibenBean = this.v) != null && liveTaibenBean.getId() == i2) {
            K("台本已经是选择状态");
            return;
        }
        if (glide.w_.a.b.c.i().b(LmZbActivity.class)) {
            this.y = glide.w_.a.m.i.b("mp_tc_mode", true);
            if (!glide.w_.a.m.e.r(r().getFilesDir().getAbsolutePath() + File.separator + "sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20")) {
                this.y = false;
            }
            if (i2 != 2 && this.y && !glide.w_.a.b.b.s()) {
                this.y = false;
            }
        }
        if (i2 != 2 && this.y && !glide.w_.a.b.b.s()) {
            Q("开通SVIP可用非示例提词的智能提词模式");
            return;
        }
        if (this.y) {
            this.c.setBackgroundResource(R.drawable.shape_349efd_r6);
            this.d.setBackgroundResource(0);
        } else {
            this.c.setBackgroundResource(0);
            this.d.setBackgroundResource(R.drawable.shape_349efd_r6);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).Q0(i2), new e(z));
    }

    public final void w() {
        if (this.z != 2) {
            return;
        }
        if (!this.y) {
            this.i.setVisibility(0);
        }
        this.j.setImageResource(R.drawable.icon_tcq_xf_jx);
        this.j.setVisibility(0);
        this.k.setVisibility(0);
        this.C.setVisibility(0);
        this.D.setVisibility(0);
        this.z = 3;
        this.e.l0();
    }

    public void x() {
        if (this.r != null) {
            this.t.setVisibility(8);
        }
    }

    public void y() {
        if (this.q != null) {
            this.s.setVisibility(8);
        }
    }

    public final void z() {
        CountDownTimer countDownTimer = this.w;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.w = null;
        }
        this.f382f.setVisibility(8);
        this.g.setVisibility(8);
        this.i.setVisibility(8);
        this.j.setImageResource(R.drawable.icon_tcq_xf_start);
        this.j.setVisibility(0);
        this.k.setVisibility(8);
        this.C.setVisibility(0);
        this.D.setVisibility(0);
        this.z = 0;
    }
}

package f.r.a.p;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.graphics.Color;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.faceunity.fulivedemo.utils.OnMultiClickListener;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.service.ScreenCaptureService;
import com.luxin.yichuang.ui.act.HelpPlayActivity;
import com.luxin.yichuang.view.AnnotationDrawingView;
import com.luxin.yichuang.view.AnnotationToolbar;
import com.six.common.app.CommonApp;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import f.o.b.d;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.ThreadMode;

/* compiled from: FloatControllerManager2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class o implements AnnotationToolbar.c {
    public static volatile o v;
    public f.o.b.d a;
    public View b;
    public AnnotationDrawingView c;
    public AnnotationToolbar d;
    public TextView e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f379f;
    public View g;
    public View h;
    public View i;
    public f.o.b.d j;
    public View k;
    public ImageView l;
    public TextView m;
    public f.o.b.d n;
    public View o;
    public f.o.b.d p;
    public Timer q;
    public int r;
    public Intent s;
    public Timer t;
    public RelativeLayout u;

    /* compiled from: FloatControllerManager2.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public a(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            if (o.this.e == null) {
                return;
            }
            String value123 = baseObjectResponse.getData().getValue123();
            if (TextUtils.isEmpty(value123)) {
                return;
            }
            o.this.u();
            HelpPlayActivity.a0(f.w.a.b.c.i().j(), value123, "屏幕电子笔功能说明");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* compiled from: FloatControllerManager2.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements d.a<View> {
        public b() {
        }

        @Override // f.o.b.d.a
        public void a(f.o.b.d dVar, View view) {
            if (o.this.p != null) {
                o.this.I();
            } else {
                o.this.u();
            }
        }
    }

    /* compiled from: FloatControllerManager2.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements d.a<View> {
        public c() {
        }

        @Override // f.o.b.d.a
        public void a(f.o.b.d dVar, View view) {
            o.this.v();
            o.this.I();
        }
    }

    /* compiled from: FloatControllerManager2.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (o.this.e != null) {
                o.this.e.setText(this.a);
                o.this.e.setVisibility(0);
            }
        }
    }

    /* compiled from: FloatControllerManager2.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TimerTask {

        /* compiled from: FloatControllerManager2.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (o.this.e != null) {
                    o.this.e.setVisibility(8);
                }
            }
        }

        public e() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            o.this.e.post(new a());
        }
    }

    /* compiled from: FloatControllerManager2.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TimerTask {

        /* compiled from: FloatControllerManager2.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.y();
            }
        }

        public f() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            o.this.b.post(new a());
        }
    }

    /* compiled from: FloatControllerManager2.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends OnMultiClickListener {
        public g() {
        }

        public void onMultiClick(View view) {
            o.this.u.setVisibility(8);
        }
    }

    /* compiled from: FloatControllerManager2.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends OnMultiClickListener {
        public h() {
        }

        public void onMultiClick(View view) {
            o.this.r();
        }
    }

    /* compiled from: FloatControllerManager2.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends OnMultiClickListener {
        public i() {
        }

        public void onMultiClick(View view) {
            o.this.f379f.setVisibility(8);
            o.this.d.setVisibility(0);
        }
    }

    /* compiled from: FloatControllerManager2.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (o.this.e != null) {
                o.this.e.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void C() {
        long longValue = this.c.getTag() instanceof Long ? ((Long) this.c.getTag()).longValue() : 0L;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - longValue < 300) {
            if (this.d.getVisibility() == 0) {
                this.d.setVisibility(8);
                this.f379f.setVisibility(0);
                K("再次双击可显示底部菜单");
            } else {
                this.d.setVisibility(0);
                this.f379f.setVisibility(8);
                K("再次双击可隐藏底部菜单");
            }
        }
        this.c.setTag(Long.valueOf(currentTimeMillis));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ boolean E(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        view.postDelayed(new Runnable() { // from class: f.r.a.p.c
            @Override // java.lang.Runnable
            public final void run() {
                o.this.C();
            }
        }, 0L);
        return false;
    }

    public static o s() {
        if (v == null) {
            v = new o();
            if (!q.a.a.c.c().j(v)) {
                q.a.a.c.c().p(v);
            }
        }
        return v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void A(int i2, int i3) {
        N();
    }

    public final void F() {
        G();
    }

    public void G() {
        Intent intent = this.s;
        if (intent != null) {
            L(this.r, intent);
            return;
        }
        Activity j2 = f.w.a.b.c.i().j();
        if (j2 != null) {
            MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) j2.getSystemService("media_projection");
            if (mediaProjectionManager != null) {
                j2.startActivityForResult(mediaProjectionManager.createScreenCaptureIntent(), 1122);
                return;
            }
            return;
        }
        f.w.a.m.b.f("请求录屏权限出错，请重试");
    }

    public final void H() {
        AnnotationDrawingView annotationDrawingView = this.c;
        if (annotationDrawingView == null) {
            return;
        }
        annotationDrawingView.setOnTouchListener(new View.OnTouchListener() { // from class: f.r.a.p.e
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return o.this.E(view, motionEvent);
            }
        });
    }

    public void I() {
        v();
        f.o.b.d dVar = this.a;
        if (dVar != null && dVar.g()) {
            this.b.setVisibility(0);
            ImageView imageView = this.l;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.icon_pm_bj_suo);
            }
            TextView textView = this.m;
            if (textView != null) {
                textView.setText("已锁屏，不能换页面，当前画笔可用，点击可解锁");
                this.m.setTextColor(Color.parseColor("#FFFFFF"));
            }
            View view = this.o;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        f.o.b.d dVar2 = new f.o.b.d((Application) MyApp.q());
        dVar2.r(R.layout.float_annotation_manager);
        dVar2.m(48);
        dVar2.l(new w(false));
        this.a = dVar2;
        dVar2.b(8);
        this.a.y();
        this.b = this.a.c();
        f.o.b.d dVar3 = new f.o.b.d((Application) MyApp.q());
        dVar3.r(R.layout.float_pm_bj_top_tip);
        dVar3.m(49);
        dVar3.p(new b());
        this.j = dVar3;
        dVar3.y();
        this.k = this.j.c();
        this.l = (ImageView) this.j.c().findViewById(R.id.iv_pm_bj_suo);
        this.m = (TextView) this.j.c().findViewById(R.id.tv_pm_bj_suo);
        this.l.setImageResource(R.drawable.icon_pm_bj_suo);
        this.m.setText("已锁屏，不能换页面，当前画笔可用，点击可解锁");
        this.m.setTextColor(Color.parseColor("#FFFFFF"));
        f.o.b.d dVar4 = new f.o.b.d((Application) MyApp.q());
        dVar4.r(R.layout.float_pm_bj_tool);
        dVar4.m(8388613);
        dVar4.x(f.w.a.m.c.i(50.0f));
        dVar4.l(new y());
        dVar4.y();
        this.n = dVar4;
        this.o = dVar4.c();
        w();
    }

    public void J() {
        ImageView imageView = this.l;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.icon_pm_bj_suo_un);
        }
        TextView textView = this.m;
        if (textView != null) {
            textView.setText("已解锁，可换页面，当前画笔已停用，点击可启用");
            this.m.setTextColor(Color.parseColor("#5DFF4E"));
        }
        f.o.b.d dVar = this.p;
        if (dVar != null && dVar.g()) {
            this.p.c().setVisibility(0);
            return;
        }
        f.o.b.d dVar2 = new f.o.b.d((Application) MyApp.q());
        dVar2.r(R.layout.float_livebox_main2);
        dVar2.m(8388613);
        dVar2.l(new f.o.b.e.b());
        dVar2.p(new c());
        dVar2.y();
        this.p = dVar2;
    }

    public void K(String str) {
        if (TextUtils.isEmpty(str) || this.e == null) {
            return;
        }
        Timer timer = this.t;
        if (timer != null) {
            timer.cancel();
            this.t = null;
        }
        this.e.post(new d(str));
        Timer timer2 = new Timer();
        this.t = timer2;
        timer2.schedule(new e(), 2800L);
    }

    public final void L(int i2, Intent intent) {
        AnnotationToolbar annotationToolbar = this.d;
        if (annotationToolbar != null) {
            annotationToolbar.setVisibility(8);
        }
        View view = this.k;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.o;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.g;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.h;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.i;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        M(i2, intent);
        Timer timer = this.q;
        if (timer != null) {
            timer.cancel();
            this.q = null;
        }
        Timer timer2 = new Timer();
        this.q = timer2;
        timer2.schedule(new f(), 5000L);
    }

    public final void M(int i2, Intent intent) {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Intent intent2 = new Intent(MyApp.q(), (Class<?>) ScreenCaptureService.class);
                intent2.setAction("ACTION_CAPTURE_SCREEN");
                intent2.putExtra("EXTRA_RESULT_CODE", i2);
                intent2.putExtra("EXTRA_DATA", intent);
                MyApp.q().startForegroundService(intent2);
            } else {
                Intent intent3 = new Intent(MyApp.q(), (Class<?>) ScreenCaptureService.class);
                intent3.setAction("ACTION_CAPTURE_SCREEN");
                intent3.putExtra("EXTRA_RESULT_CODE", i2);
                intent3.putExtra("EXTRA_DATA", intent);
                MyApp.q().startService(intent3);
            }
        } catch (Exception unused) {
        }
    }

    public final void N() {
        AnnotationDrawingView annotationDrawingView;
        if (this.d == null || (annotationDrawingView = this.c) == null) {
            return;
        }
        boolean z = annotationDrawingView.getHistoryCount() > 0;
        if (this.c.h()) {
            z = false;
        }
        this.d.x(z, this.c.h() ? true : this.c.getRedoCount() > 0);
    }

    @Override // com.luxin.yichuang.view.AnnotationToolbar.c
    public void a(AnnotationDrawingView.DrawMode drawMode) {
        AnnotationDrawingView annotationDrawingView = this.c;
        if (annotationDrawingView != null) {
            annotationDrawingView.setDrawMode(drawMode);
        }
    }

    @Override // com.luxin.yichuang.view.AnnotationToolbar.c
    public void b() {
        AnnotationDrawingView annotationDrawingView = this.c;
        if (annotationDrawingView != null) {
            annotationDrawingView.l();
            N();
        }
    }

    @Override // com.luxin.yichuang.view.AnnotationToolbar.c
    public void c() {
        AnnotationDrawingView annotationDrawingView = this.c;
        if (annotationDrawingView != null) {
            annotationDrawingView.b();
            N();
        }
    }

    @Override // com.luxin.yichuang.view.AnnotationToolbar.c
    public void d() {
        F();
    }

    @Override // com.luxin.yichuang.view.AnnotationToolbar.c
    public void e() {
        AnnotationDrawingView annotationDrawingView = this.c;
        if (annotationDrawingView != null) {
            annotationDrawingView.j();
            N();
        }
    }

    @Override // com.luxin.yichuang.view.AnnotationToolbar.c
    public void f(int i2) {
        AnnotationDrawingView annotationDrawingView = this.c;
        if (annotationDrawingView != null) {
            annotationDrawingView.setStrokeColor(i2);
        }
    }

    public void m() {
        AnnotationDrawingView annotationDrawingView = this.c;
        if (annotationDrawingView != null) {
            annotationDrawingView.b();
            N();
        }
    }

    public void n() {
        AnnotationDrawingView annotationDrawingView = this.c;
        if (annotationDrawingView != null) {
            annotationDrawingView.b();
            N();
        }
        u();
    }

    public void o() {
        this.u.setVisibility(0);
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void onScreenCaptureResult(f.w.a.d.f fVar) {
        t(fVar.a, fVar.b);
    }

    public void p() {
        if (f.w.a.b.c.k(CommonApp.e())) {
            K("请前往应用内点击观看");
            return;
        }
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("pingmudianzibi");
        f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).h1(ptVipBean), new a(false));
    }

    public void q() {
        this.d.setVisibility(8);
        this.f379f.setVisibility(0);
    }

    public void r() {
        Timer timer = this.t;
        if (timer != null) {
            timer.cancel();
            this.t = null;
        }
        Timer timer2 = this.q;
        if (timer2 != null) {
            timer2.cancel();
            this.q = null;
        }
        f.o.b.d dVar = this.a;
        if (dVar != null) {
            dVar.a();
            this.a = null;
        }
        f.o.b.d dVar2 = this.p;
        if (dVar2 != null) {
            dVar2.a();
            this.p = null;
        }
        f.o.b.d dVar3 = this.j;
        if (dVar3 != null) {
            dVar3.a();
            this.j = null;
        }
        f.o.b.d dVar4 = this.n;
        if (dVar4 != null) {
            dVar4.a();
            this.n = null;
        }
        if (v != null) {
            q.a.a.c.c().r(v);
            v = null;
        }
    }

    public void t(int i2, Intent intent) {
        if (i2 == -1) {
            this.s = intent;
            this.r = i2;
            L(i2, intent);
            return;
        }
        y();
    }

    public void u() {
        if (this.a != null) {
            this.b.setVisibility(8);
        }
        if (this.n != null) {
            this.o.setVisibility(8);
        }
        Timer timer = this.q;
        if (timer != null) {
            timer.cancel();
            this.q = null;
        }
        if (this.t != null) {
            this.e.post(new j());
            this.t.cancel();
            this.t = null;
        }
        J();
    }

    public void v() {
        f.o.b.d dVar = this.p;
        if (dVar != null) {
            dVar.a();
            this.p = null;
        }
    }

    public final void w() {
        View view = this.b;
        if (view == null) {
            return;
        }
        this.c = (AnnotationDrawingView) view.findViewById(R.id.drawing_view);
        this.d = (AnnotationToolbar) this.b.findViewById(R.id.annotation_toolbar);
        this.e = (TextView) this.b.findViewById(2131365523);
        this.u = (RelativeLayout) this.b.findViewById(R.id.rl_tip);
        ImageView imageView = (ImageView) this.b.findViewById(R.id.iv_zk);
        this.f379f = imageView;
        imageView.setVisibility(8);
        this.g = this.b.findViewById(R.id.view_line1);
        this.h = this.b.findViewById(R.id.view_line2);
        this.i = this.b.findViewById(R.id.view_line3);
        ((TextView) this.b.findViewById(R.id.tv_tip_cancel)).setOnClickListener(new g());
        ((TextView) this.b.findViewById(R.id.tv_tip_affirm)).setOnClickListener(new h());
        this.f379f.setOnClickListener(new i());
        AnnotationToolbar annotationToolbar = this.d;
        if (annotationToolbar != null) {
            annotationToolbar.setToolbarListener(this);
            this.d.x(false, false);
        }
        AnnotationDrawingView annotationDrawingView = this.c;
        if (annotationDrawingView != null) {
            annotationDrawingView.setOnHistoryChangeListener(new AnnotationDrawingView.c() { // from class: f.r.a.p.d
                @Override // com.luxin.yichuang.view.AnnotationDrawingView.c
                public final void a(int i2, int i3) {
                    o.this.A(i2, i3);
                }
            });
            N();
            H();
        }
    }

    public boolean x() {
        View view = this.b;
        return view != null && view.getVisibility() == 0;
    }

    public void y() {
        AnnotationToolbar annotationToolbar = this.d;
        if (annotationToolbar != null) {
            annotationToolbar.setVisibility(0);
        }
        View view = this.k;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.o;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.g;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.h;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        View view5 = this.i;
        if (view5 != null) {
            view5.setVisibility(0);
        }
    }
}

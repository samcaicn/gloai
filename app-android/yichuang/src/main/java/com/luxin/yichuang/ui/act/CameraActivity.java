package com.luxin.yichuang.ui.act;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Color;
import android.hardware.Camera;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.CountDownTimer;
import android.os.IBinder;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.LanSongSDK.box.LSOAIMattingType;
import com.LanSongSDK.box.LSOCameraSizeType;
import com.LanSongSDK.box.LSOGreenMattingType;
import com.faceunity.fulivedemo.BeautyConfig;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.DjwConfigBean;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.pop.BeautyPop;
import com.luxin.yichuang.pop.ZbCutoutPop;
import com.luxin.yichuang.service.CaptureScreenService;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.service.NettyClientService;
import com.luxin.yichuang.view.langsong.LSOSegmentLiveTest;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import glide.a_.c_.i0;
import glide.a_.c_.m0;
import glide.a_.c_.n0;
import glide.a_.c_.q0;
import glide.a_.c_.r0;
import glide.a_.c_.x0;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Vector;
import net.ossrs.yasea.IEncoderCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CameraActivity extends BaseActivity implements View.OnTouchListener {
    public int E;
    public int F;
    public int G;
    public ZbCutoutPop H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public boolean M;
    public u N;
    public NettyClientService O;
    public boolean P;
    public String Q;
    public boolean R;
    public BeautyPop S;
    public CountDownTimer T;
    public boolean U;
    public boolean V;
    public glide.w_.b.a W;

    @BindView(R.id.fl_djw_out_in)
    public FrameLayout flDjwOutIn;

    @BindView(R.id.fl_ht_tip)
    public FrameLayout flHtTip;
    public volatile boolean i;

    @BindView(R.id.iv_djw_buckle_green)
    public ImageView ivDjwBuckleGreen;

    @BindView(R.id.iv_djw_close)
    public ImageView ivDjwClose;

    @BindView(R.id.iv_djw_direction)
    public ImageView ivDjwDirection;

    @BindView(R.id.iv_djw_hide)
    public ImageView ivDjwHide;

    @BindView(R.id.iv_djw_sq)
    public ImageView ivDjwSq;

    @BindView(R.id.iv_ht_tip_look_help)
    public TextView ivHtTipLookHelp;

    @BindView(R.id.iv_zb_portrait)
    public ImageView ivZbPortrait;

    @BindView(R.id.iv_zoom_in)
    public ImageView ivZoomIn;

    @BindView(R.id.iv_zoom_out)
    public ImageView ivZoomOut;
    public Runnable j;
    public Timer k;

    @BindView(R.id.ll_connect_state)
    public LinearLayout llConnectState;

    @BindView(R.id.ll_toolbar_left)
    public LinearLayout llToolbarLeft;

    @BindView(R.id.ll_toolbar_right)
    public LinearLayout llToolbarRight;
    public Timer n;
    public boolean o;
    public String p;

    @BindView(R.id.rl_root_view)
    public RelativeLayout rlRootView;
    public t s;

    @BindView(R.id.shoot_video_camera)
    public LSOSegmentLiveTest shootVideoCamera;
    public Intent t;

    @BindView(R.id.tv_connect_state)
    public TextView tvConnectState;

    @BindView(R.id.tv_djw_camera)
    public TextView tvDjwCamera;

    @BindView(R.id.tv_djw_screen)
    public TextView tvDjwScreen;
    public CaptureScreenService u;
    public volatile boolean v;

    @BindView(R.id.view_connect_state)
    public View viewConnectState;
    public boolean w;
    public int g = 0;
    public String h = "192.168.1.182";
    public Vector<byte[]> l = new Vector<>();
    public Vector<byte[]> m = new Vector<>();
    public int q = 3;
    public int r = 3;
    public int x = 1;
    public int y = 30;
    public int z = 70;
    public int A = 30;
    public int B = 70;
    public int C = 30;
    public int D = 70;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraActivity.this.s1();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.w_.a.i.b.a {
        public b() {
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.CameraActivity] */
        @Override // glide.w_.a.i.b.a
        public void affirm() {
            CameraActivity.this.K = true;
            if (CameraActivity.this.q == 1) {
                CameraActivity.this.K = false;
                var r0 = CameraActivity.this;
                r0.l();
                MainActivity.C1(r0);
            }
            CameraActivity.this.g1();
            CameraActivity.this.p1("102");
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements ZbCutoutPop.d {
        public c() {
        }

        @Override // com.luxin.yichuang.pop.ZbCutoutPop.d
        public void a(int i) {
            if (CameraActivity.this.L == 0) {
                if (i != CameraActivity.this.y) {
                    CameraActivity.this.y = i;
                    CameraActivity.this.q1("513", String.valueOf(i));
                    return;
                }
                return;
            }
            if (CameraActivity.this.L == 1) {
                if (i != CameraActivity.this.A) {
                    CameraActivity.this.A = i;
                    CameraActivity.this.q1("517", String.valueOf(i));
                    return;
                }
                return;
            }
            if (CameraActivity.this.L != 2 || i == CameraActivity.this.C) {
                return;
            }
            CameraActivity.this.C = i;
            CameraActivity.this.q1("519", String.valueOf(i));
        }

        @Override // com.luxin.yichuang.pop.ZbCutoutPop.d
        public void b(int i) {
            if (CameraActivity.this.L == 0) {
                if (i != CameraActivity.this.z) {
                    CameraActivity.this.z = i;
                    CameraActivity.this.q1("514", String.valueOf(i));
                    return;
                }
                return;
            }
            if (CameraActivity.this.L == 1) {
                if (i != CameraActivity.this.B) {
                    CameraActivity.this.B = i;
                    CameraActivity.this.q1("518", String.valueOf(i));
                    return;
                }
                return;
            }
            if (CameraActivity.this.L != 2 || i == CameraActivity.this.D) {
                return;
            }
            CameraActivity.this.D = i;
            CameraActivity.this.q1("520", String.valueOf(i));
        }

        @Override // com.luxin.yichuang.pop.ZbCutoutPop.d
        public void c(int i) {
            CameraActivity.this.L = i;
            if (i == 0) {
                CameraActivity.this.p1("107");
                return;
            }
            if (i == 1) {
                CameraActivity.this.p1("108");
            } else if (i == 2) {
                CameraActivity.this.p1("109");
            } else {
                if (i != 3) {
                    return;
                }
                CameraActivity.this.p1("110");
            }
        }

        @Override // com.luxin.yichuang.pop.ZbCutoutPop.d
        public void d(boolean z) {
            CameraActivity.this.J = z;
            if (z) {
                CameraActivity.this.ivDjwBuckleGreen.setImageResource(R.drawable.icon_blucle_green_on);
            } else {
                CameraActivity.this.ivDjwBuckleGreen.setImageResource(R.drawable.icon_blucle_green_off);
            }
            CameraActivity.this.p1("512");
        }

        @Override // com.luxin.yichuang.pop.ZbCutoutPop.d
        public void e(int i) {
            if (CameraActivity.this.G == i) {
                return;
            }
            CameraActivity.this.G = i;
            if (CameraActivity.this.G == 1) {
                CameraActivity.this.E = glide.r_.a.i.a.a;
                CameraActivity.this.F = glide.r_.a.i.a.d;
                return;
            }
            if (CameraActivity.this.G == 2) {
                CameraActivity.this.E = glide.r_.a.i.a.b;
                CameraActivity.this.F = glide.r_.a.i.a.e;
                return;
            }
            if (CameraActivity.this.G == 3) {
                CameraActivity.this.E = glide.r_.a.i.a.c;
                CameraActivity.this.F = glide.r_.a.i.a.f359f;
            }
        }

        @Override // com.luxin.yichuang.pop.ZbCutoutPop.d
        public void init() {
            CameraActivity.this.y = 30;
            CameraActivity.this.z = 70;
            CameraActivity.this.A = 30;
            CameraActivity.this.B = 70;
            CameraActivity.this.C = 30;
            CameraActivity.this.D = 70;
            CameraActivity.this.p1("521");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.w_.a.i.b.a {
        public d() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            CameraActivity.this.x1();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements i0 {
        public e() {
        }

        public void a() {
            if (CameraActivity.this.U) {
                return;
            }
            CameraActivity.this.U = true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = "易创相机遥控器提词UID:" + CameraActivity.this.p + ";Ip:" + glide.w_.a.m.i.h("live_ip") + ";Type:1;TaibenId:" + CameraActivity.this.x;
            glide.w_.a.m.a.b("ddd", str);
            if (TextUtils.isEmpty(CameraActivity.this.p)) {
                CameraActivity.this.p = "1";
            }
            glide.w_.a.b.b.J(CameraActivity.this.p);
            String[] split = str.split(";");
            if (split[0].contains("UID") && split[2].contains("Type") && split[3].contains("TaibenId")) {
                glide.r_.a.p.p.m().v(Integer.parseInt(split[2].substring(split[2].indexOf(":") + 1, split[2].length())), Integer.parseInt(split[3].substring(split[3].indexOf(":") + 1, split[3].length())));
            }
            if (split[1].contains("Ip")) {
                glide.w_.a.m.i.m("live_ip", split[1].substring(split[1].indexOf(":") + 1, split[1].length()));
                glide.r_.a.m.d e = glide.r_.a.m.d.e();
                CameraActivity cameraActivity = CameraActivity.this;
                cameraActivity.l();
                e.m(cameraActivity);
                e.p(2);
                e.o(false);
                if (str.contains("djw")) {
                    e.o(true);
                }
                ((MyApp) CameraActivity.this.getApplication()).n();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.o_.a.a {
        public g() {
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.CameraActivity, android.app.Activity] */
        @Override // glide.o_.a.a
        public void a(List<String> list, boolean z) {
            glide.w_.a.m.a.c("never:" + z);
            glide.w_.a.m.b.f("请先开启悬浮窗权限");
            if (z) {
                var r4 = CameraActivity.this;
                r4.l();
                glide.o_.a.e.e(r4, list);
            }
        }

        @Override // glide.o_.a.a
        public void b(List<String> list, boolean z) {
            if (z) {
                CameraActivity.this.r1();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements GestureDetector.OnDoubleTapListener {
        public h() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (CameraActivity.this.llToolbarRight.getVisibility() == 0) {
                CameraActivity.this.w1(false);
            } else if (CameraActivity.this.llToolbarRight.getVisibility() == 8) {
                CameraActivity.this.w1(true);
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements glide.w_.a.i.b.a {
        public i() {
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.CameraActivity] */
        @Override // glide.w_.a.i.b.a
        public void affirm() {
            Iterator<ActivityManager.AppTask> it = ((ActivityManager) CameraActivity.this.getSystemService("activity")).getAppTasks().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.AppTask next = it.next();
                String recentTaskInfo = next.getTaskInfo().toString();
                if (!TextUtils.isEmpty(recentTaskInfo) && recentTaskInfo.contains("CameraActivity")) {
                    next.finishAndRemoveTask();
                    break;
                }
            }
            var r0 = CameraActivity.this;
            r0.l();
            MainActivity.C1(r0);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends TimerTask {
        public final /* synthetic */ View a;

        public j(View view) {
            this.a = view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            CameraActivity.this.F1(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements Runnable {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements x0 {
            public a() {
            }

            public void onResume() {
                glide.w_.a.m.a.b("aatt", "onResume-startCamera");
                CameraActivity.this.A1();
            }
        }

        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CameraActivity.this.V) {
                LSOSegmentLiveTest lSOSegmentLiveTest = CameraActivity.this.shootVideoCamera;
                if (lSOSegmentLiveTest != null) {
                    lSOSegmentLiveTest.onResumeAsync(new a());
                    return;
                }
                return;
            }
            CameraActivity.this.j1();
            CameraActivity.this.V = true;
            if (CameraActivity.this.W.d()) {
                CameraActivity.this.W.j();
                CameraActivity.this.W.n(new BeautyConfig(), true);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements Runnable {
        public l() {
        }

        /* JADX WARN: Type inference failed for: r0v17, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.CameraActivity] */
        @Override // java.lang.Runnable
        public void run() {
            CameraActivity.this.d1();
            glide.w_.a.m.a.b("aaxx", "publishRunnable_run:");
            if (CameraActivity.this.q == 2 || CameraActivity.this.q == 1 || CameraActivity.this.q != 3) {
                return;
            }
            if (CameraActivity.this.s == null || CameraActivity.this.t == null) {
                CameraActivity.this.u1();
                return;
            }
            CameraActivity.this.u.s(CameraActivity.this.w);
            if (CameraActivity.this.K) {
                var r0 = CameraActivity.this;
                r0.l();
                MainActivity.C1(r0);
                CameraActivity.this.K = false;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public m() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            CameraActivity.this.Q = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("aaat", "后台运行教程_url：" + CameraActivity.this.Q);
            if (TextUtils.isEmpty(CameraActivity.this.Q)) {
                return;
            }
            CameraActivity.this.ivHtTipLookHelp.setVisibility(0);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements n0 {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends CountDownTimer {
            public a(long j, long j2) {
                super(j, j2);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (CameraActivity.this.T != null) {
                    CameraActivity.this.T = null;
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                if (CameraActivity.this.shootVideoCamera.isRunning()) {
                    glide.w_.a.m.a.b("aaat", "sdk已经启动完成");
                    if (CameraActivity.this.T != null) {
                        CameraActivity.this.T.cancel();
                        CameraActivity.this.T = null;
                    }
                    LSOSegmentLiveTest lSOSegmentLiveTest = CameraActivity.this.shootVideoCamera;
                    if (lSOSegmentLiveTest == null || lSOSegmentLiveTest.getCameraLayer() == null) {
                        return;
                    }
                    CameraActivity.this.shootVideoCamera.setAIMattingType(LSOAIMattingType.NONE);
                    CameraActivity.this.shootVideoCamera.setGreenMattingType(LSOGreenMattingType.NONE);
                }
            }
        }

        public n() {
        }

        public void onCreate() {
            CameraActivity.this.A1();
            if (CameraActivity.this.T != null) {
                CameraActivity.this.T.cancel();
                CameraActivity.this.T = null;
            }
            CameraActivity.this.T = new a(2000L, 200L);
            CameraActivity.this.T.start();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements m0 {
        public o() {
        }

        public void a(int i, int i2) {
            glide.w_.a.m.a.b("aaat", "分辨率更改：CameraSize:" + CameraActivity.this.shootVideoCamera.getCameraSize());
            if (CameraActivity.this.S != null) {
                CameraActivity.this.S.k0(0, 90);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements q0 {
        public p(CameraActivity cameraActivity) {
        }

        public void a(int i) {
            glide.t_.a.f.b("执行错误,错误码是:" + i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements r0 {
        public q() {
        }

        public void a() {
            if (CameraActivity.this.S != null) {
                CameraActivity.this.S.n0();
            }
            if (CameraActivity.this.W != null) {
                CameraActivity.this.W.l();
            }
            glide.w_.a.m.a.f("aaam", "onReleaseOnGPU:" + Thread.currentThread().getName());
            glide.w_.a.m.a.f("aaam", "AppToastUtils.isMainThread():" + glide.w_.a.m.b.d());
        }

        public int b(int i, int i2, int i3) {
            if (glide.w_.a.b.b.l) {
                return CameraActivity.this.S != null ? CameraActivity.this.S.o0(i, i2, i3) : i;
            }
            if (CameraActivity.this.S != null) {
                return CameraActivity.this.W.k(i, i2, i3);
            }
            return -1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r extends TimerTask {
        public r() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (CameraActivity.this.O == null || CameraActivity.this.O.a() == null || !CameraActivity.this.i) {
                return;
            }
            CameraActivity.this.v1();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public s(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        /* JADX WARN: Type inference failed for: r0v14, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.CameraActivity] */
        /* JADX WARN: Type inference failed for: r0v155, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.CameraActivity] */
        /* JADX WARN: Type inference failed for: r0v158, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.CameraActivity] */
        /* JADX WARN: Type inference failed for: r0v7, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.CameraActivity] */
        @Override // java.lang.Runnable
        public void run() {
            if (this.a.contains("taiBenId")) {
                CameraActivity.this.x = Integer.parseInt(this.a.replace("taiBenId", ""));
                glide.w_.a.m.a.b("ddd", "taiBenId:" + CameraActivity.this.x);
            }
            String str = this.a;
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case 48625:
                    if (str.equals("100")) {
                        c = 0;
                        break;
                    }
                    break;
                case 48626:
                    if (str.equals("101")) {
                        c = 1;
                        break;
                    }
                    break;
                case 48627:
                    if (str.equals("102")) {
                        c = 2;
                        break;
                    }
                    break;
                case 48628:
                    if (str.equals("103")) {
                        c = 3;
                        break;
                    }
                    break;
                case 48629:
                    if (str.equals("104")) {
                        c = 4;
                        break;
                    }
                    break;
                case 48630:
                    if (str.equals("105")) {
                        c = 5;
                        break;
                    }
                    break;
                case 48631:
                    if (str.equals("106")) {
                        c = 6;
                        break;
                    }
                    break;
                case 48632:
                    if (str.equals("107")) {
                        c = 7;
                        break;
                    }
                    break;
                case 48633:
                    if (str.equals("108")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 48634:
                    if (str.equals("109")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 48656:
                    if (str.equals("110")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 52476:
                    if (str.equals("507")) {
                        c = 11;
                        break;
                    }
                    break;
                case 52477:
                    if (str.equals("508")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 52478:
                    if (str.equals("509")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 52500:
                    if (str.equals("510")) {
                        c = 14;
                        break;
                    }
                    break;
                case 52501:
                    if (str.equals("511")) {
                        c = 15;
                        break;
                    }
                    break;
                case 52503:
                    if (str.equals("513")) {
                        c = 16;
                        break;
                    }
                    break;
                case 52504:
                    if (str.equals("514")) {
                        c = 17;
                        break;
                    }
                    break;
                case 52506:
                    if (str.equals("516")) {
                        c = 18;
                        break;
                    }
                    break;
                case 52507:
                    if (str.equals("517")) {
                        c = 19;
                        break;
                    }
                    break;
                case 52508:
                    if (str.equals("518")) {
                        c = 20;
                        break;
                    }
                    break;
                case 52509:
                    if (str.equals("519")) {
                        c = 21;
                        break;
                    }
                    break;
                case 52531:
                    if (str.equals("520")) {
                        c = 22;
                        break;
                    }
                    break;
                case 52533:
                    if (str.equals("522")) {
                        c = 23;
                        break;
                    }
                    break;
                case 52534:
                    if (str.equals("523")) {
                        c = 24;
                        break;
                    }
                    break;
                case 52535:
                    if (str.equals("524")) {
                        c = 25;
                        break;
                    }
                    break;
                case 52536:
                    if (str.equals("525")) {
                        c = 26;
                        break;
                    }
                    break;
                case 52537:
                    if (str.equals("526")) {
                        c = 27;
                        break;
                    }
                    break;
                case 52538:
                    if (str.equals("527")) {
                        c = 28;
                        break;
                    }
                    break;
                case 52539:
                    if (str.equals("528")) {
                        c = 29;
                        break;
                    }
                    break;
                case 52540:
                    if (str.equals("529")) {
                        c = 30;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    CameraActivity.this.e1();
                    return;
                case 1:
                    if (CameraActivity.this.o) {
                        CameraActivity.this.f1();
                        return;
                    }
                    var r0 = CameraActivity.this;
                    r0.l();
                    CameraActivity.y1(r0);
                    CameraActivity.this.f1();
                    return;
                case 2:
                    if ((CameraActivity.this.s == null || CameraActivity.this.u == null) && !CameraActivity.this.o) {
                        var r02 = CameraActivity.this;
                        r02.l();
                        CameraActivity.y1(r02);
                    }
                    CameraActivity.this.g1();
                    return;
                case 3:
                    CameraActivity.this.I = true;
                    CameraActivity.this.ivZbPortrait.setImageResource(R.drawable.icon_zb_portrait_on);
                    return;
                case 4:
                    CameraActivity.this.I = false;
                    CameraActivity.this.ivZbPortrait.setImageResource(R.drawable.icon_zb_portrait_off);
                    return;
                case 5:
                    CameraActivity.this.J = false;
                    CameraActivity.this.ivDjwBuckleGreen.setImageResource(R.drawable.icon_blucle_green_off);
                    if (CameraActivity.this.H != null) {
                        CameraActivity.this.H.l0(false);
                        return;
                    }
                    return;
                case 6:
                    CameraActivity.this.J = true;
                    CameraActivity.this.ivDjwBuckleGreen.setImageResource(R.drawable.icon_blucle_green_on);
                    if (CameraActivity.this.H != null) {
                        CameraActivity.this.H.l0(true);
                        return;
                    }
                    return;
                case 7:
                    CameraActivity.this.ivDjwBuckleGreen.setImageResource(R.drawable.icon_djw_kt_kl);
                    CameraActivity.this.L = 0;
                    if (CameraActivity.this.H != null) {
                        CameraActivity.this.H.k0(0);
                        return;
                    }
                    return;
                case '\b':
                    CameraActivity.this.ivDjwBuckleGreen.setImageResource(R.drawable.icon_djw_kt_klan);
                    CameraActivity.this.L = 1;
                    if (CameraActivity.this.H != null) {
                        CameraActivity.this.H.k0(1);
                        return;
                    }
                    return;
                case '\t':
                    CameraActivity.this.ivDjwBuckleGreen.setImageResource(R.drawable.icon_djw_kt_kh);
                    CameraActivity.this.L = 2;
                    if (CameraActivity.this.H != null) {
                        CameraActivity.this.H.k0(2);
                        return;
                    }
                    return;
                case '\n':
                    CameraActivity.this.ivDjwBuckleGreen.setImageResource(R.drawable.icon_djw_kt_off);
                    CameraActivity.this.L = 3;
                    if (CameraActivity.this.H != null) {
                        CameraActivity.this.H.k0(3);
                        return;
                    }
                    return;
                case 11:
                    if (CameraActivity.this.o) {
                        CameraActivity.this.b1(true);
                        return;
                    }
                    return;
                case '\f':
                    if (CameraActivity.this.o) {
                        CameraActivity.this.b1(false);
                        return;
                    }
                    return;
                case '\r':
                    if (CameraActivity.this.G != 3) {
                        CameraActivity.this.G = 3;
                        CameraActivity.this.E = glide.r_.a.i.a.c;
                        CameraActivity.this.F = glide.r_.a.i.a.f359f;
                    }
                    if (CameraActivity.this.H != null) {
                        CameraActivity.this.H.p0(CameraActivity.this.G);
                        return;
                    }
                    return;
                case 14:
                    if (CameraActivity.this.G != 2) {
                        CameraActivity.this.G = 2;
                        CameraActivity.this.E = glide.r_.a.i.a.b;
                        CameraActivity.this.F = glide.r_.a.i.a.e;
                    }
                    if (CameraActivity.this.H != null) {
                        CameraActivity.this.H.p0(CameraActivity.this.G);
                        return;
                    }
                    return;
                case 15:
                    if (CameraActivity.this.G != 1) {
                        CameraActivity.this.G = 1;
                        CameraActivity.this.E = glide.r_.a.i.a.a;
                        CameraActivity.this.F = glide.r_.a.i.a.d;
                    }
                    if (CameraActivity.this.H != null) {
                        CameraActivity.this.H.p0(CameraActivity.this.G);
                        return;
                    }
                    return;
                case 16:
                    CameraActivity.this.y = Integer.parseInt(this.b);
                    if (CameraActivity.this.H != null) {
                        CameraActivity.this.H.r0(CameraActivity.this.y, CameraActivity.this.z);
                        return;
                    }
                    return;
                case 17:
                    CameraActivity.this.z = Integer.parseInt(this.b);
                    if (CameraActivity.this.H != null) {
                        CameraActivity.this.H.r0(CameraActivity.this.y, CameraActivity.this.z);
                        return;
                    }
                    return;
                case 18:
                    CameraActivity.this.g = Integer.parseInt(this.b);
                    return;
                case 19:
                    CameraActivity.this.A = Integer.parseInt(this.b);
                    if (CameraActivity.this.H != null) {
                        CameraActivity.this.H.m0(CameraActivity.this.A);
                        return;
                    }
                    return;
                case 20:
                    CameraActivity.this.B = Integer.parseInt(this.b);
                    if (CameraActivity.this.H != null) {
                        CameraActivity.this.H.n0(CameraActivity.this.B);
                        return;
                    }
                    return;
                case 21:
                    CameraActivity.this.C = Integer.parseInt(this.b);
                    if (CameraActivity.this.H != null) {
                        CameraActivity.this.H.i0(CameraActivity.this.C);
                        return;
                    }
                    return;
                case 22:
                    CameraActivity.this.D = Integer.parseInt(this.b);
                    if (CameraActivity.this.H != null) {
                        CameraActivity.this.H.j0(CameraActivity.this.D);
                        return;
                    }
                    return;
                case 23:
                    CameraActivity.this.ivDjwDirection.setImageResource(R.drawable.icon_djw_vertical);
                    return;
                case 24:
                    CameraActivity.this.ivDjwDirection.setImageResource(R.drawable.icon_djw_landscape);
                    return;
                case 25:
                    if (CameraActivity.this.R) {
                        return;
                    }
                    CameraActivity.this.R = true;
                    CameraActivity.this.w = false;
                    CameraActivity.this.p1("522");
                    CameraActivity.this.ivDjwDirection.setImageResource(R.drawable.icon_djw_vertical);
                    if (CameraActivity.this.s != null && CameraActivity.this.u != null) {
                        CameraActivity.this.u.o();
                    }
                    CameraActivity.this.B1(false);
                    return;
                case 26:
                    if (CameraActivity.this.R) {
                        return;
                    }
                    CameraActivity.this.R = true;
                    CameraActivity.this.w = true;
                    CameraActivity.this.p1("523");
                    CameraActivity.this.ivDjwDirection.setImageResource(R.drawable.icon_djw_landscape);
                    if (CameraActivity.this.s != null && CameraActivity.this.u != null) {
                        CameraActivity.this.u.o();
                    }
                    CameraActivity.this.B1(false);
                    return;
                case 27:
                    if (CameraActivity.this.o) {
                        return;
                    }
                    var r03 = CameraActivity.this;
                    r03.l();
                    CameraActivity.y1(r03);
                    return;
                case 28:
                    if (glide.w_.a.b.c.i().h(MainActivity.class) != null) {
                        var r04 = CameraActivity.this;
                        r04.l();
                        MainActivity.C1(r04);
                        return;
                    }
                    return;
                case 29:
                    CameraActivity.this.Z0();
                    return;
                case 30:
                    glide.w_.a.m.b.f("多机位抠像\n已保存到场景中");
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t implements ServiceConnection {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements IEncoderCallback {
            public a() {
            }

            public void onEncodeCallback(byte[] bArr) {
                CameraActivity.this.R = false;
                if (CameraActivity.this.i) {
                    if (glide.r_.a.i.a.g == 1 && CameraActivity.this.m.size() > 0) {
                        CameraActivity.this.l.addAll(new Vector(CameraActivity.this.m));
                        CameraActivity.this.m.clear();
                        glide.w_.a.m.a.b("aaav", "录屏模式_添加了sps跟pps信息：");
                    }
                    CameraActivity.this.l.add(bArr);
                }
            }

            public void onEncodeSpsAndPpsCallback(Vector<byte[]> vector) {
                CameraActivity.this.m.clear();
                CameraActivity.this.m.addAll(vector);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements CaptureScreenService.c {

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class a implements Runnable {
                public final /* synthetic */ String a;

                public a(String str) {
                    this.a = str;
                }

                /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.CameraActivity] */
                @Override // java.lang.Runnable
                public void run() {
                    var r1 = CameraActivity.this;
                    r1.l();
                    TipPop tipPop = new TipPop(r1);
                    tipPop.q0("录屏启动失败");
                    tipPop.l0(this.a);
                    tipPop.g0();
                    tipPop.r0();
                    tipPop.a0();
                    CameraActivity.this.f1();
                    CameraActivity.this.p1("101");
                }
            }

            public b() {
            }

            @Override // com.luxin.yichuang.service.CaptureScreenService.c
            public void a(String str) {
                CameraActivity.this.runOnUiThread(new a(str));
            }
        }

        public t() {
        }

        public /* synthetic */ t(CameraActivity cameraActivity, h hVar) {
            this();
        }

        /* JADX WARN: Type inference failed for: r1v10, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.CameraActivity] */
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            CameraActivity.this.u = ((CaptureScreenService.b) iBinder).a();
            CameraActivity.this.u.s(CameraActivity.this.w);
            if (CameraActivity.this.K) {
                var r1 = CameraActivity.this;
                r1.l();
                MainActivity.C1(r1);
                CameraActivity.this.K = false;
            }
            CameraActivity.this.u.p(new a());
            CameraActivity.this.u.q(new b());
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u implements ServiceConnection {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.r_.a.i.e.a {

            /* renamed from: com.luxin.yichuang.ui.act.CameraActivity$u$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0032a implements Runnable {
                public RunnableC0032a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    CameraActivity.this.i = true;
                    TextView textView = CameraActivity.this.tvConnectState;
                    if (textView == null) {
                        return;
                    }
                    textView.setEnabled(false);
                    CameraActivity.this.viewConnectState.setBackgroundResource(R.drawable.shape_cir_green);
                    CameraActivity.this.tvConnectState.setText("多机位已连接");
                    CameraActivity.this.tvConnectState.setTextColor(Color.parseColor("#3FED6B"));
                    CameraActivity.this.llConnectState.setBackgroundResource(R.drawable.shape_black_40_r13);
                    CameraActivity.this.M = false;
                    glide.r_.a.p.n.W().c0();
                    if (CameraActivity.this.w) {
                        CameraActivity.this.p1("523");
                    } else {
                        CameraActivity.this.p1("522");
                    }
                }
            }

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class b implements Runnable {
                public b() {
                }

                /* JADX WARN: Type inference failed for: r1v10, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.CameraActivity] */
                @Override // java.lang.Runnable
                public void run() {
                    CameraActivity.this.i = false;
                    TextView textView = CameraActivity.this.tvConnectState;
                    if (textView == null) {
                        return;
                    }
                    if (!textView.isEnabled() && CameraActivity.this.tvConnectState.getText().toString().contains("正在尝试重连")) {
                        var r1 = CameraActivity.this;
                        r1.l();
                        TipPop tipPop = new TipPop(r1);
                        tipPop.q0("重连失败，按下方操作可成功");
                        tipPop.l0("1-直播手机 选场景后进入直播场景\n2-直播手机  点击“多机位”-》点“开始连接”\n3-再点击 本机上方“已断开,点击重连\"->成功\n4-可操作完  第1、2步后再点下方\"我知道了”");
                        tipPop.g0();
                        tipPop.r0();
                        tipPop.h0("我知道了");
                        tipPop.a0();
                    }
                    CameraActivity.this.viewConnectState.setBackgroundResource(R.drawable.shape_cir_yellow);
                    CameraActivity.this.tvConnectState.setText("多机位已断开,点击重连");
                    CameraActivity.this.tvConnectState.setEnabled(true);
                    CameraActivity.this.tvConnectState.setTextColor(Color.parseColor("#FFFFFF"));
                    CameraActivity.this.llConnectState.setBackgroundResource(R.drawable.shape_6c0000_r13);
                }
            }

            public a() {
            }

            @Override // glide.r_.a.i.e.a
            public void a(String str, String str2) {
                CameraActivity.this.l1(str, str2);
            }

            @Override // glide.r_.a.i.e.a
            public void b() {
                glide.w_.a.m.a.a("disConnect");
                if (CameraActivity.this.k != null) {
                    CameraActivity.this.k.cancel();
                    CameraActivity.this.k = null;
                }
                CameraActivity.this.o1();
                CameraActivity.this.runOnUiThread(new b());
            }

            @Override // glide.r_.a.i.e.a
            public void c() {
                CameraActivity.this.runOnUiThread(new RunnableC0032a());
            }

            @Override // glide.r_.a.i.e.a
            public void d(String str) {
                CameraActivity.this.p = str;
                glide.w_.a.m.a.a("mUserId:" + CameraActivity.this.p);
            }

            @Override // glide.r_.a.i.e.a
            public void e() {
            }
        }

        public u() {
        }

        public /* synthetic */ u(CameraActivity cameraActivity, h hVar) {
            this();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            CameraActivity.this.O = ((NettyClientService.a) iBinder).a();
            CameraActivity.this.O.d(new a());
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public CameraActivity() {
        int i2 = glide.r_.a.i.a.b;
        int i3 = glide.r_.a.i.a.e;
        this.G = 2;
        this.L = 3;
    }

    public static void y1(Context context) {
        Intent intent = new Intent(context, (Class<?>) CameraActivity.class);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public static void z1(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) CameraActivity.class);
        intent.putExtra("serverIp", str);
        context.startActivity(intent);
    }

    public final void A1() {
        if (this.shootVideoCamera.isRunning()) {
            return;
        }
        this.shootVideoCamera.setOnCameraSizeChangedListener(new o());
        this.shootVideoCamera.setOnLanSongSDKErrorListener(new p(this));
        if (this.shootVideoCamera.start()) {
            this.shootVideoCamera.setOnCameraLayerTextureOutListener(new q());
        } else {
            glide.t_.a.f.b("绿幕相机开启失败");
        }
    }

    public final void B1(boolean z) {
        CaptureScreenService captureScreenService = this.u;
        if (captureScreenService != null) {
            captureScreenService.r(false);
        }
        if (z) {
            return;
        }
        this.M = true;
        m().removeCallbacks(this.j);
        m().postDelayed(this.j, 100L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C1() {
        u uVar = this.N;
        if (uVar != null) {
            unbindService(uVar);
            this.N = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void D1() {
        if (this.q == 3) {
            l();
            MainActivity.C1(this);
            return;
        }
        l();
        TipPop tipPop = new TipPop(this);
        tipPop.l0("收起需要将多机位模式切换为屏幕投屏，是否切换并收起多机位？");
        tipPop.i0("切换并收起");
        tipPop.p0(new b());
        tipPop.a0();
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        Y0();
    }

    public void E1() {
        if (this.i) {
            return;
        }
        m().postDelayed(new a(), 600L);
    }

    public final void F1(View view) {
        switch (view.getId()) {
            case R.id.iv_zoom_in /* 2131362916 */:
                b1(true);
                return;
            case R.id.iv_zoom_out /* 2131362917 */:
                b1(false);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y0() {
        l();
        TipPop tipPop = new TipPop(this);
        tipPop.q0("温馨提示");
        tipPop.l0("您确定断开 多机位投屏吗？");
        tipPop.m0(R.color.bg_F94F4F);
        tipPop.i0("确定");
        tipPop.j0("取消");
        tipPop.p0(new i());
        tipPop.a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z0() {
        moveTaskToBack(true);
        Object h2 = glide.w_.a.b.c.i().h(MainActivity.class);
        if (h2 == null || !(h2 instanceof MainActivity)) {
            return;
        }
        ((MainActivity) h2).J1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a1() {
        Intent intent = new Intent((Context) this, (Class<?>) NettyClientService.class);
        intent.putExtra("serverIp", this.h);
        u uVar = new u(this, null);
        this.N = uVar;
        bindService(intent, uVar, 1);
        glide.w_.a.m.a.b("aaav", "bindNettyService");
    }

    public float b1(boolean z) {
        Camera camera = this.shootVideoCamera.getCamera();
        if (camera == null) {
            return -1.0f;
        }
        Camera.Parameters parameters = camera.getParameters();
        if (z) {
            if (parameters.getZoom() >= parameters.getMaxZoom()) {
                glide.w_.a.m.b.f("已经放大到最大倍速，不能再继续放大~");
            } else {
                parameters.setZoom(Math.min(parameters.getZoom() + 1, parameters.getMaxZoom()));
            }
        } else if (parameters.getZoom() <= 0) {
            glide.w_.a.m.b.f("已经缩小到最小倍速，不能再继续缩小~");
        } else {
            parameters.setZoom(Math.max(parameters.getZoom() - 1, 0));
        }
        camera.setParameters(parameters);
        return parameters.getZoom() / parameters.getMaxZoom();
    }

    public final void c1() {
        this.U = false;
        LSOSegmentLiveTest lSOSegmentLiveTest = this.shootVideoCamera;
        if (lSOSegmentLiveTest != null) {
            lSOSegmentLiveTest.setOnCameraChangedListener(new e());
            this.shootVideoCamera.changeCamera();
        }
    }

    public void d1() {
        int y = glide.w_.a.m.c.y();
        int x = glide.w_.a.m.c.x();
        int i2 = this.q;
        if (i2 != 2 && i2 != 1 && i2 == 3) {
            int i3 = this.w ? -90 : 0;
            int i4 = (int) ((x / (y * 1.0f)) * 720.0f);
            if (i4 % 2 != 0) {
                i4++;
            }
            DjwConfigBean djwConfigBean = new DjwConfigBean();
            djwConfigBean.setEncoderWidth(720);
            djwConfigBean.setEncoderHeight(i4);
            djwConfigBean.setRotation(i3);
            djwConfigBean.setShowWidth(y);
            djwConfigBean.setShowHeight(x);
            djwConfigBean.setMirror(this.g);
            djwConfigBean.setScreenRecord(true);
            djwConfigBean.setLandscapeRecorded(this.w);
            q1("001", glide.w_.a.m.f.a(djwConfigBean));
        }
        int i5 = this.G;
        if (i5 == 1) {
            p1("511");
        } else if (i5 == 2) {
            p1("510");
        } else if (i5 == 3) {
            p1("509");
        }
        this.l.clear();
        glide.w_.a.m.a.b("aaav", "changeConfig_sendDataVector.clear();：");
    }

    public final void e1() {
        i1();
        this.ivDjwBuckleGreen.setVisibility(8);
        this.ivDjwHide.setImageResource(R.drawable.icon_djw_hide);
        ZbCutoutPop zbCutoutPop = this.H;
        if (zbCutoutPop != null) {
            zbCutoutPop.o0(0);
        }
        if (this.q != 1) {
            this.q = 1;
        }
        if (this.M) {
            return;
        }
        B1(false);
    }

    public final void f1() {
        this.ivDjwBuckleGreen.setVisibility(0);
        this.tvDjwScreen.setBackgroundResource(0);
        this.tvDjwCamera.setBackgroundResource(R.drawable.shape_dff_r14);
        this.ivDjwHide.setImageResource(R.drawable.icon_djw_show);
        ZbCutoutPop zbCutoutPop = this.H;
        if (zbCutoutPop != null) {
            zbCutoutPop.o0(1);
        }
        int i2 = this.q;
        if (i2 == 1) {
            this.q = 2;
            return;
        }
        if (i2 != 2) {
            this.q = 2;
            this.r = 2;
            B1(false);
        }
        if (this.M) {
            return;
        }
        B1(false);
    }

    public final void g1() {
        i1();
        this.ivDjwDirection.setVisibility(0);
        this.ivDjwBuckleGreen.setVisibility(0);
        this.tvDjwCamera.setBackgroundResource(0);
        this.tvDjwScreen.setBackgroundResource(R.drawable.shape_dff_r14);
        this.ivDjwHide.setImageResource(R.drawable.icon_djw_show);
        ZbCutoutPop zbCutoutPop = this.H;
        if (zbCutoutPop != null) {
            zbCutoutPop.o0(0);
        }
        if (this.q == 1) {
            this.q = 3;
        }
        if (this.q != 3) {
            this.q = 3;
            this.r = 3;
        }
        if (this.M) {
            return;
        }
        B1(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean h1() {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        l();
        return Settings.canDrawOverlays(this);
    }

    public final void i1() {
        this.flDjwOutIn.setVisibility(8);
    }

    public final void j1() {
        this.shootVideoCamera.setCameraSize(LSOCameraSizeType.TYPE_720P);
        this.shootVideoCamera.setFrontCamera(true);
        this.shootVideoCamera.onCreateFullScreen(new n());
    }

    public final void k1() {
        a1();
        Timer timer = this.k;
        if (timer != null) {
            timer.cancel();
            this.k = null;
        }
        Timer timer2 = new Timer();
        this.k = timer2;
        timer2.schedule(new r(), 0L, 10L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void l1(String str, String str2) {
        runOnUiThread(new s(str, str2));
    }

    public boolean m1() {
        return this.i;
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_camera;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean n1() {
        boolean z;
        if (glide.r_.a.p.h0.g.i() || glide.r_.a.p.h0.g.j() || glide.r_.a.p.h0.g.k()) {
            PowerManager powerManager = (PowerManager) getSystemService("power");
            if (powerManager == null || Build.VERSION.SDK_INT < 23) {
                z = false;
            } else {
                z = powerManager.isIgnoringBatteryOptimizations(getPackageName());
                glide.w_.a.m.a.b("aaat", "SDK_INT_isIgnoringBatteryOptimizations:" + z);
            }
            glide.w_.a.m.a.b("aaat", "isIgnoringBatteryOptimizations:" + z);
        } else {
            z = false;
        }
        FrameLayout frameLayout = this.flHtTip;
        if (frameLayout != null) {
            if (z) {
                frameLayout.setVisibility(8);
                this.P = true;
            } else if (!this.P) {
                frameLayout.setVisibility(0);
            }
        }
        return z;
    }

    public final void o1() {
        CaptureScreenService captureScreenService;
        B1(true);
        boolean z = this.o;
        if (this.s != null && (captureScreenService = this.u) != null) {
            try {
                captureScreenService.o();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        Timer timer = this.k;
        if (timer != null) {
            timer.cancel();
            this.k = null;
        }
        p1("004");
        C1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 101) {
            if (i3 != -1 || this.q != 3) {
                glide.w_.a.m.b.e("录屏权限未开启，已切换到摄像投屏");
                f1();
                p1("101");
                glide.w_.a.m.a.b("ddd", "拒绝了录屏权限");
                return;
            }
            if (this.t == null) {
                Intent intent2 = new Intent((Context) this, (Class<?>) CaptureScreenService.class);
                this.t = intent2;
                intent2.putExtra("code", i3);
                this.t.putExtra("data", intent);
                t tVar = new t(this, null);
                this.s = tVar;
                bindService(this.t, tVar, 1);
                glide.w_.a.m.a.b("ddd", "bindService");
            }
        }
    }

    public void onBackPressed() {
        Y0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.iv_djw_close, R.id.iv_tool_overturn, R.id.iv_tool_mirror, R.id.iv_tool_zoom, R.id.tv_connect_state, R.id.iv_ht_tip_close, R.id.iv_ht_tip_look_help, R.id.iv_ht_tip_open, R.id.iv_tool_controller, R.id.iv_djw_hide, R.id.tv_djw_camera, R.id.tv_djw_screen, R.id.iv_djw_back_zm, R.id.iv_djw_direction, R.id.iv_djw_qp, R.id.iv_djw_clean_pm, R.id.iv_djw_buckle_green, R.id.iv_zb_portrait, R.id.iv_tool_setting, R.id.iv_djw_sq})
    public void onClick(View view) {
        CaptureScreenService captureScreenService;
        switch (view.getId()) {
            case R.id.iv_djw_back_zm /* 2131362432 */:
                Z0();
                return;
            case R.id.iv_djw_buckle_green /* 2131362434 */:
                int i2 = this.L;
                if (i2 == 0) {
                    this.L = 1;
                    p1("108");
                } else if (i2 == 1) {
                    this.L = 2;
                    p1("109");
                } else if (i2 == 2) {
                    this.L = 3;
                    p1("110");
                } else if (i2 == 3) {
                    this.L = 0;
                    p1("107");
                }
                p1("512");
                return;
            case R.id.iv_djw_clean_pm /* 2131362435 */:
                w1(false);
                return;
            case R.id.iv_djw_close /* 2131362436 */:
                Y0();
                return;
            case R.id.iv_djw_direction /* 2131362439 */:
                if (this.R) {
                    return;
                }
                this.R = true;
                boolean z = !this.w;
                this.w = z;
                if (z) {
                    p1("523");
                    this.ivDjwDirection.setImageResource(R.drawable.icon_djw_landscape);
                } else {
                    p1("522");
                    this.ivDjwDirection.setImageResource(R.drawable.icon_djw_vertical);
                }
                if (this.s != null && (captureScreenService = this.u) != null) {
                    captureScreenService.o();
                }
                B1(false);
                return;
            case R.id.iv_djw_hide /* 2131362440 */:
                if (this.q != 1) {
                    e1();
                    p1("100");
                    return;
                }
                if (this.r == 2) {
                    f1();
                    p1("101");
                }
                if (this.r == 3) {
                    g1();
                    p1("102");
                    return;
                }
                return;
            case R.id.iv_djw_qp /* 2131362443 */:
                p1("515");
                return;
            case R.id.iv_djw_sq /* 2131362445 */:
                D1();
                return;
            case R.id.iv_ht_tip_close /* 2131362534 */:
                this.flHtTip.setVisibility(8);
                this.P = true;
                return;
            case R.id.iv_ht_tip_look_help /* 2131362535 */:
                if (TextUtils.isEmpty(this.Q)) {
                    return;
                }
                l();
                WebViewActivity2.e0(this, "开启后台运行权限教程", this.Q, false, true);
                return;
            case R.id.iv_ht_tip_open /* 2131362536 */:
                startActivity(new Intent("android.settings.SETTINGS"));
                return;
            case R.id.iv_tool_controller /* 2131362810 */:
                if (h1()) {
                    r1();
                    return;
                }
                l();
                TipPop tipPop = new TipPop(this);
                tipPop.q0("温馨提示");
                tipPop.l0("遥控器功能需要开启悬浮窗权限\n步骤如下：");
                tipPop.i0("去开启");
                tipPop.j0("取消");
                tipPop.p0(new d());
                tipPop.k0(Build.MANUFACTURER);
                tipPop.a0();
                return;
            case R.id.iv_tool_mirror /* 2131362821 */:
                int i3 = this.g == 0 ? 1 : 0;
                this.g = i3;
                q1("516", String.valueOf(i3));
                return;
            case R.id.iv_tool_overturn /* 2131362822 */:
                c1();
                return;
            case R.id.iv_tool_setting /* 2131362828 */:
                if (this.H == null) {
                    l();
                    ZbCutoutPop zbCutoutPop = new ZbCutoutPop(this);
                    this.H = zbCutoutPop;
                    zbCutoutPop.h0();
                    this.H.l0(this.J);
                }
                this.H.r0(this.y, this.z);
                this.H.m0(this.A);
                this.H.n0(this.B);
                this.H.i0(this.C);
                this.H.j0(this.D);
                this.H.p0(this.G);
                this.H.k0(this.L);
                this.H.q0(new c());
                this.H.a0();
                return;
            case R.id.iv_tool_zoom /* 2131362838 */:
                if (this.flDjwOutIn.getVisibility() == 8) {
                    this.flDjwOutIn.setVisibility(0);
                    return;
                } else {
                    if (this.flDjwOutIn.getVisibility() == 0) {
                        this.flDjwOutIn.setVisibility(8);
                        return;
                    }
                    return;
                }
            case R.id.iv_zb_portrait /* 2131362907 */:
                if (!this.I) {
                    p1("103");
                }
                if (this.I) {
                    p1("104");
                    return;
                }
                return;
            case R.id.tv_connect_state /* 2131364629 */:
                glide.w_.a.m.a.a("点击重连");
                s1();
                return;
            case R.id.tv_djw_camera /* 2131364701 */:
                f1();
                p1("101");
                return;
            case R.id.tv_djw_screen /* 2131364727 */:
                g1();
                p1("102");
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        B1(true);
        t1();
        m().removeCallbacks(this.j);
        super.onDestroy();
        glide.w_.a.m.a.b("aaat", "onDestroy:");
        glide.r_.a.p.n.W().c0();
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onPause() {
        super.onPause();
        glide.w_.a.m.a.b("aaat", "onPause:");
        this.shootVideoCamera.onPause();
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        long j2;
        super.onResume();
        this.o = true;
        glide.w_.a.m.a.b("aaat", "onResume:");
        n1();
        if (glide.w_.a.b.c.i().b(LmZbActivity.class)) {
            glide.w_.a.b.c.i().e(LmZbActivity.class);
            j2 = 300;
        } else {
            j2 = 0;
        }
        m().postDelayed(new k(), j2);
        BeautyPop beautyPop = this.S;
        if (beautyPop != null) {
            beautyPop.l0();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onStop() {
        super.onStop();
        this.o = false;
        LSOSegmentLiveTest lSOSegmentLiveTest = this.shootVideoCamera;
        if (lSOSegmentLiveTest != null) {
            lSOSegmentLiveTest.onDestroy();
            this.V = false;
        }
        B1(true);
        glide.w_.a.m.a.b("aaat", "onStop:");
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            glide.w_.a.m.a.a("MotionEvent.ACTION_DOWN");
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
                this.n = null;
            }
            Timer timer2 = new Timer();
            this.n = timer2;
            timer2.schedule(new j(view), 0L, 60L);
        } else if (action == 1 || action == 3) {
            glide.w_.a.m.a.a("MotionEvent.ACTION_UP");
            glide.w_.a.m.a.a("MotionEvent.ACTION_CANCEL");
            Timer timer3 = this.n;
            if (timer3 != null) {
                timer3.cancel();
                this.n = null;
            }
        }
        return true;
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        this.ivHtTipLookHelp.setVisibility(8);
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("houtai_run");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new m());
    }

    public final void p1(String str) {
        q1(str, "message");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void q() {
        glide.w_.a.m.a.b("aaat", "initView");
        getWindow().addFlags(128);
        glide.w_.a.m.c.C(getWindow());
        this.W = glide.w_.b.a.c();
        this.ivZoomIn.setOnTouchListener(this);
        this.ivZoomOut.setOnTouchListener(this);
        k1();
        l();
        this.S = new BeautyPop(this);
        this.shootVideoCamera.setOnDoubleTapListener(new h());
        this.j = new l();
    }

    public final void q1(String str, Object obj) {
        NettyClientService nettyClientService = this.O;
        if (nettyClientService == null || nettyClientService.a() == null) {
            return;
        }
        this.O.a().f(str, obj);
    }

    public final void r1() {
        NettyClientService nettyClientService = this.O;
        if (nettyClientService == null || nettyClientService.a() == null || !this.i) {
            glide.w_.a.m.b.f("请先连接多机位");
            return;
        }
        p1("006");
        if (glide.r_.a.p.r.s().C()) {
            glide.r_.a.p.r.s().I();
        }
        ControllerService g2 = glide.r_.a.m.d.e().g();
        if (g2 == null || g2.v() != 2 || g2.x() != 3) {
            m().postDelayed(new f(), 600L);
            return;
        }
        if (!glide.r_.a.p.n.W().o0()) {
            glide.r_.a.p.n.W().O0();
        } else if (glide.r_.a.p.n.W().U() == null || glide.r_.a.p.n.W().U().getVisibility() != 0) {
            glide.r_.a.p.n.W().O0();
        } else {
            glide.r_.a.p.n.W().Q0();
        }
    }

    public void s1() {
        if (this.i) {
            return;
        }
        this.tvConnectState.setEnabled(false);
        this.viewConnectState.setBackgroundResource(R.drawable.shape_cir_yellow);
        this.tvConnectState.setText("多机位正在尝试重连");
        this.tvConnectState.setTextColor(Color.parseColor("#FFFFFF"));
        this.llConnectState.setBackgroundResource(R.drawable.shape_6c0000_r13);
        k1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t1() {
        Timer timer = this.k;
        if (timer != null) {
            timer.cancel();
            this.k = null;
        }
        p1("004");
        C1();
        t tVar = this.s;
        if (tVar == null || this.u == null) {
            return;
        }
        unbindService(tVar);
        this.u = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u1() {
        MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) getSystemService("media_projection");
        startActivityForResult(mediaProjectionManager != null ? mediaProjectionManager.createScreenCaptureIntent() : null, 101);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.h = intent.getStringExtra("serverIp");
    }

    public final void v1() {
        if (this.v) {
            return;
        }
        byte[] bArr = null;
        if (this.l.size() > 0) {
            bArr = this.l.get(0);
            this.l.remove(0);
        }
        if (bArr != null) {
            q1("002", bArr);
        }
    }

    public final void w1(boolean z) {
        if (z) {
            this.llToolbarRight.setVisibility(0);
            this.llToolbarLeft.setVisibility(0);
            if (!this.P) {
                this.flHtTip.setVisibility(0);
            }
            this.llConnectState.setVisibility(0);
            return;
        }
        glide.w_.a.m.b.f("点两下屏幕中间可显示操作菜单~");
        this.llToolbarRight.setVisibility(8);
        this.flDjwOutIn.setVisibility(8);
        this.llToolbarLeft.setVisibility(8);
        this.flHtTip.setVisibility(8);
        this.llConnectState.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x1() {
        l();
        glide.o_.a.e g2 = glide.o_.a.e.g(this);
        g2.c("android.permission.SYSTEM_ALERT_WINDOW");
        g2.d(new g());
    }
}

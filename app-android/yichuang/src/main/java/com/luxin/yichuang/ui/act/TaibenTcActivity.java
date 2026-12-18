package com.luxin.yichuang.ui.act;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.luxin.yichuang.bean.LiveTaibenListBean;
import com.luxin.yichuang.bean.TcSetBean;
import com.luxin.yichuang.net.requestBean.LiveTaibenRequest;
import com.luxin.yichuang.pop.SelTcTypePop;
import com.luxin.yichuang.pop.TcSelPop;
import com.luxin.yichuang.pop.TcSetPop;
import com.luxin.yichuang.pop.VoiceTextModeDownPop;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.view.tcq.VerticalScrollTextView;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.r_.a.p.f0;
import glide.r_.a.p.p;
import glide.r_.a.p.r;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TaibenTcActivity extends BaseActivity {

    @BindView(R.id.fl_tc_poi_jt)
    public FrameLayout flTcPoiJt;
    public int g;
    public boolean h;
    public LiveTaibenBean i;

    @BindView(R.id.iv_jx)
    public TextView ivJx;

    @BindView(R.id.iv_set)
    public ImageView ivSet;

    @BindView(R.id.iv_tc_cx)
    public ImageView ivTcCx;

    @BindView(R.id.iv_tc_jx)
    public ImageView ivTcJx;

    @BindView(R.id.iv_tc_start_stop)
    public ImageView ivTcStartStop;
    public TcSetPop j;
    public TcSelPop k;
    public CountDownTimer l;

    @BindView(R.id.ll_bottom_view)
    public LinearLayout llBottomView;

    @BindView(R.id.ll_hp_set_btn)
    public LinearLayout llHpSetBtn;

    @BindView(R.id.ll_sp_set_btn)
    public LinearLayout llSpSetBtn;

    @BindView(R.id.ll_tc_djs)
    public LinearLayout llTcDjs;

    @BindView(R.id.ll_tc_sel)
    public LinearLayout llTcSel;

    @BindView(R.id.ll_tc_sel_tb)
    public LinearLayout llTcSelTb;

    @BindView(R.id.ll_tc_start_stop)
    public LinearLayout llTcStartStop;
    public TcSetBean m;
    public final List<LiveTaibenBean> n = new ArrayList();
    public boolean o;
    public boolean p;
    public int q;
    public int r;

    @BindView(R.id.rl_sel_mode)
    public RelativeLayout rlSelMode;

    @BindView(R.id.rl_set_view)
    public RelativeLayout rlSetView;

    @BindView(R.id.rl_top)
    public RelativeLayout rlTop;

    @BindView(R.id.tc_view)
    public VerticalScrollTextView tcView;

    @BindView(R.id.tv_jx)
    public TextView tvJx;

    @BindView(R.id.tv_sel_ys)
    public TextView tvSelYs;

    @BindView(R.id.tv_sel_zn)
    public TextView tvSelZn;

    @BindView(R.id.tv_start_play)
    public TextView tvStartPlay;

    @BindView(R.id.tv_tc_djs)
    public TextView tvTcDjs;

    @BindView(R.id.tv_tc_start_stop)
    public TextView tvTcStartStop;

    @BindView(R.id.tv_tc_tip)
    public TextView tvTcTip;

    @BindView(R.id.tv_test)
    public TextView tvTest;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements VerticalScrollTextView.h {

        /* renamed from: com.luxin.yichuang.ui.act.TaibenTcActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0079a implements Runnable {
            public final /* synthetic */ boolean a;
            public final /* synthetic */ String b;
            public final /* synthetic */ int c;

            public RunnableC0079a(boolean z, String str, int i) {
                this.a = z;
                this.b = str;
                this.c = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                TaibenTcActivity.this.tvTest.setText("匹配文字：" + this.b + "\n匹配行数：" + this.c + (this.a ? "\n语音已经到句末" : "\n语音还没到句末"));
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TaibenTcActivity.this.tcView.l0();
                TaibenTcActivity.this.tcView.m0();
                TaibenTcActivity.this.tcView.e0();
                TaibenTcActivity.this.tvStartPlay.setText("开始提词");
                TaibenTcActivity.this.tvStartPlay.setBackgroundResource(R.drawable.shape_349efd_r22);
                TaibenTcActivity.this.llTcSelTb.setVisibility(0);
                TaibenTcActivity.this.llTcStartStop.setVisibility(8);
                if (TaibenTcActivity.this.q == 0) {
                    TaibenTcActivity.this.llSpSetBtn.setVisibility(0);
                } else if (TaibenTcActivity.this.q == 1) {
                    TaibenTcActivity.this.rlTop.setVisibility(0);
                    TaibenTcActivity.this.llHpSetBtn.setVisibility(0);
                }
                TaibenTcActivity.this.g = 4;
            }
        }

        public a() {
        }

        @Override // com.luxin.yichuang.view.tcq.VerticalScrollTextView.h
        public void a(String str, int i, boolean z) {
            TaibenTcActivity.this.m().post(new RunnableC0079a(z, str, i));
        }

        @Override // com.luxin.yichuang.view.tcq.VerticalScrollTextView.h
        public void b() {
            TaibenTcActivity.this.e0();
        }

        @Override // com.luxin.yichuang.view.tcq.VerticalScrollTextView.h
        public void c() {
            TaibenTcActivity.this.e0();
        }

        @Override // com.luxin.yichuang.view.tcq.VerticalScrollTextView.h
        public void d() {
            TaibenTcActivity.this.m().post(new b());
        }

        @Override // com.luxin.yichuang.view.tcq.VerticalScrollTextView.h
        public void onClick() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements VoiceTextModeDownPop.f {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends glide.w_.a.g.e {
            public a() {
            }

            @Override // glide.w_.a.g.d
            public void c() {
                TaibenTcActivity.this.p0();
            }
        }

        public b() {
        }

        @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
        public void a() {
        }

        @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
        public void b() {
        }

        @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
        public void c() {
            TaibenTcActivity taibenTcActivity = TaibenTcActivity.this;
            taibenTcActivity.l();
            new glide.w_.a.g.c(taibenTcActivity).b(new a(), "android.permission.RECORD_AUDIO");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends glide.w_.a.g.e {
        public c() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            TaibenTcActivity.this.p0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends CountDownTimer {
        public d(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (TaibenTcActivity.this.q == 0) {
                TaibenTcActivity.this.llSpSetBtn.setVisibility(8);
            } else if (TaibenTcActivity.this.q == 1) {
                TaibenTcActivity.this.rlTop.setVisibility(8);
            }
            TaibenTcActivity.this.tvStartPlay.setText("结束提词");
            TaibenTcActivity.this.tvStartPlay.setBackgroundResource(R.drawable.shape_ffb247_r22);
            TaibenTcActivity.this.ivTcStartStop.setImageResource(R.drawable.icon_tc_start_ing);
            TaibenTcActivity.this.tvTcStartStop.setText("暂停提词");
            TaibenTcActivity.this.llTcSelTb.setVisibility(8);
            TaibenTcActivity.this.llTcStartStop.setVisibility(0);
            TaibenTcActivity.this.llBottomView.setVisibility(0);
            TaibenTcActivity.this.llTcDjs.setVisibility(8);
            if (!TaibenTcActivity.this.h) {
                TaibenTcActivity.this.flTcPoiJt.setVisibility(0);
            }
            if (TaibenTcActivity.this.h) {
                TaibenTcActivity.this.tcView.setStartVoice(true);
            } else {
                TaibenTcActivity.this.tcView.i0();
            }
            TaibenTcActivity.this.g = 2;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            if (j <= 3000) {
                TaibenTcActivity.this.tvTcTip.setVisibility(8);
                TaibenTcActivity.this.llTcDjs.setVisibility(0);
                glide.w_.a.m.a.b("aaxx", "millisUntilFinished:" + j);
                TaibenTcActivity.this.tvTcDjs.setText(String.valueOf((((int) j) / 1000) + 1));
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(TaibenTcActivity.this.tvTcDjs, "translationY", 0.0f, -50.0f, 0.0f);
                ofFloat.setDuration(300L);
                ofFloat.setInterpolator(new OvershootInterpolator());
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(TaibenTcActivity.this.tvTcDjs, "scaleX", 0.6f, 1.3f, 1.0f);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(TaibenTcActivity.this.tvTcDjs, "scaleY", 0.6f, 1.3f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3);
                animatorSet.setDuration(1000L);
                animatorSet.start();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements f0.d {
        public final /* synthetic */ boolean a;

        public e(boolean z) {
            this.a = z;
        }

        @Override // glide.r_.a.p.f0.d
        public void a() {
            r.s().P();
            r.s().L(this.a);
            r.s().M(TaibenTcActivity.this.i, false);
            TaibenTcActivity.this.finish();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements TcSetPop.e {
        public f() {
        }

        @Override // com.luxin.yichuang.pop.TcSetPop.e
        public void a() {
            TaibenTcActivity.this.e0();
        }

        @Override // com.luxin.yichuang.pop.TcSetPop.e
        public void b(int i) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements TcSelPop.c {
        public g() {
        }

        @Override // com.luxin.yichuang.pop.TcSelPop.c
        public void a(LiveTaibenBean liveTaibenBean) {
            TaibenTcActivity.this.k0(liveTaibenBean.getId(), false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT >= 19) {
                TaibenTcActivity taibenTcActivity = TaibenTcActivity.this;
                taibenTcActivity.r = taibenTcActivity.getResources().getDimensionPixelSize(2131165518) + glide.w_.a.m.c.z();
            } else {
                TaibenTcActivity taibenTcActivity2 = TaibenTcActivity.this;
                taibenTcActivity2.r = taibenTcActivity2.getResources().getDimensionPixelSize(2131165518);
            }
            TaibenTcActivity.this.q = glide.w_.a.m.i.d("tc_hp_sp_type", 0);
            int i = glide.w_.a.m.c.i(12.0f);
            TaibenTcActivity taibenTcActivity3 = TaibenTcActivity.this;
            taibenTcActivity3.tcView.setPadding(i, taibenTcActivity3.r + glide.w_.a.m.c.i(32.0f), i, 0);
            if (TaibenTcActivity.this.o && TaibenTcActivity.this.q == 1) {
                TaibenTcActivity.this.j.q0(TaibenTcActivity.this.q);
                TaibenTcActivity.this.k.j0(TaibenTcActivity.this.q);
                TaibenTcActivity.this.setRequestedOrientation(0);
            }
            int d = glide.w_.a.m.i.d("tc_jx_type", 0);
            if (d == 0) {
                TaibenTcActivity taibenTcActivity4 = TaibenTcActivity.this;
                taibenTcActivity4.j0(taibenTcActivity4.ivJx, R.drawable.icon_tcq_jx);
                TaibenTcActivity taibenTcActivity5 = TaibenTcActivity.this;
                taibenTcActivity5.i0(taibenTcActivity5.tvJx, R.drawable.icon_tcq_jx);
                TaibenTcActivity.this.tcView.setScaleX(1.0f);
                return;
            }
            if (d == 1) {
                TaibenTcActivity taibenTcActivity6 = TaibenTcActivity.this;
                taibenTcActivity6.j0(taibenTcActivity6.ivJx, R.drawable.icon_tcq_jx_sel);
                TaibenTcActivity taibenTcActivity7 = TaibenTcActivity.this;
                taibenTcActivity7.i0(taibenTcActivity7.tvJx, R.drawable.icon_tcq_jx_sel);
                TaibenTcActivity.this.tcView.setScaleX(-1.0f);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TcSetPop tcSetPop = TaibenTcActivity.this.j;
            TaibenTcActivity taibenTcActivity = TaibenTcActivity.this;
            tcSetPop.t0(taibenTcActivity.tcView, taibenTcActivity.m, TaibenTcActivity.this.i.getTitle());
            if (TaibenTcActivity.this.o) {
                TaibenTcActivity.this.e.setTitle("", 2131099969);
                TaibenTcActivity.this.rlSelMode.setVisibility(0);
                TaibenTcActivity taibenTcActivity2 = TaibenTcActivity.this;
                taibenTcActivity2.h = taibenTcActivity2.p;
                TaibenTcActivity.this.llTcSel.setVisibility(8);
                TaibenTcActivity.this.llBottomView.setVisibility(0);
                TaibenTcActivity.this.llTcSelTb.setVisibility(0);
                TaibenTcActivity.this.llTcStartStop.setVisibility(8);
                if (TaibenTcActivity.this.q == 0) {
                    TaibenTcActivity.this.llSpSetBtn.setVisibility(0);
                } else if (TaibenTcActivity.this.q == 1) {
                    TaibenTcActivity.this.rlTop.setVisibility(0);
                    TaibenTcActivity.this.llHpSetBtn.setVisibility(0);
                }
            } else {
                TaibenTcActivity.this.h = true;
                if (TaibenTcActivity.this.i != null && TaibenTcActivity.this.i.getStatus() != 3 && !glide.w_.a.b.b.s()) {
                    TaibenTcActivity.this.h = false;
                }
            }
            if (TaibenTcActivity.this.h) {
                TaibenTcActivity.this.tvSelZn.setBackgroundResource(R.drawable.shape_349efd_r6);
                TaibenTcActivity.this.tvSelYs.setBackgroundResource(0);
            } else {
                TaibenTcActivity.this.tvSelZn.setBackgroundResource(0);
                TaibenTcActivity.this.tvSelYs.setBackgroundResource(R.drawable.shape_349efd_r6);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends TypeToken<List<TcSetBean>> {
        public j(TaibenTcActivity taibenTcActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends BaseObserver<BaseObjectResponse<LiveTaibenListBean>> {
        public k() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveTaibenListBean> baseObjectResponse) {
            TaibenTcActivity.this.n.clear();
            TaibenTcActivity.this.n.addAll(baseObjectResponse.getData().getList());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements VoiceTextModeDownPop.f {
        public l() {
        }

        @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
        public void a() {
        }

        @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
        public void b() {
        }

        @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
        public void c() {
            TaibenTcActivity.this.c0(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements SelTcTypePop.e {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements VoiceTextModeDownPop.f {

            /* renamed from: com.luxin.yichuang.ui.act.TaibenTcActivity$m$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0080a extends glide.w_.a.g.e {
                public C0080a() {
                }

                @Override // glide.w_.a.g.d
                public void c() {
                    TaibenTcActivity.this.r0(true);
                }
            }

            public a() {
            }

            @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
            public void a() {
            }

            @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
            public void b() {
            }

            @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
            public void c() {
                TaibenTcActivity taibenTcActivity = TaibenTcActivity.this;
                taibenTcActivity.l();
                new glide.w_.a.g.c(taibenTcActivity).b(new C0080a(), "android.permission.RECORD_AUDIO");
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends glide.w_.a.g.e {
            public b() {
            }

            @Override // glide.w_.a.g.d
            public void c() {
                TaibenTcActivity.this.r0(true);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements f0.d {

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class a extends glide.w_.a.g.e {
                public a() {
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [com.luxin.yichuang.ui.act.TaibenTcActivity, android.content.Context, com.six.common.base.BaseActivity] */
                @Override // glide.w_.a.g.d
                public void c() {
                    var r0 = TaibenTcActivity.this;
                    r0.l();
                    LmZbActivity.p6(r0, TaibenTcActivity.this.i.getId());
                }
            }

            public c() {
            }

            @Override // glide.r_.a.p.f0.d
            public void a() {
                TaibenTcActivity taibenTcActivity = TaibenTcActivity.this;
                taibenTcActivity.l();
                new glide.w_.a.g.c(taibenTcActivity).b(new a(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
            }
        }

        public m() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v12, types: [com.luxin.yichuang.ui.act.TaibenTcActivity, android.content.Context, com.six.common.base.BaseActivity] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.luxin.yichuang.ui.act.TaibenTcActivity, android.content.Context, com.six.common.base.BaseActivity] */
        @Override // com.luxin.yichuang.pop.SelTcTypePop.e
        public void a(int i) {
            if (i == 1) {
                r.s().I();
                p.m().s();
                if (TaibenTcActivity.this.q == 1) {
                    TaibenTcActivity.this.j.q0(TaibenTcActivity.this.q);
                    TaibenTcActivity.this.k.j0(TaibenTcActivity.this.q);
                    TaibenTcActivity.this.setRequestedOrientation(0);
                } else {
                    int i2 = glide.w_.a.m.c.i(12.0f);
                    TaibenTcActivity taibenTcActivity = TaibenTcActivity.this;
                    taibenTcActivity.tcView.setPadding(i2, taibenTcActivity.r + glide.w_.a.m.c.i(32.0f), i2, 0);
                }
                TaibenTcActivity.this.e.setTitle("", 2131099969);
                TaibenTcActivity.this.rlSelMode.setVisibility(0);
                TaibenTcActivity.this.llTcSel.setVisibility(8);
                TaibenTcActivity.this.llBottomView.setVisibility(0);
                TaibenTcActivity.this.llTcSelTb.setVisibility(0);
                TaibenTcActivity.this.llTcStartStop.setVisibility(8);
                TaibenTcActivity.this.ivSet.setVisibility(8);
                if (TaibenTcActivity.this.q == 0) {
                    TaibenTcActivity.this.llSpSetBtn.setVisibility(0);
                    return;
                } else {
                    if (TaibenTcActivity.this.q == 1) {
                        TaibenTcActivity.this.rlTop.setVisibility(0);
                        TaibenTcActivity.this.llHpSetBtn.setVisibility(0);
                        return;
                    }
                    return;
                }
            }
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                f0 c2 = f0.c();
                c2.e(new c());
                var r0 = TaibenTcActivity.this;
                r0.l();
                c2.g(r0);
                return;
            }
            if (TaibenTcActivity.this.i.getStatus() != 3 && !glide.w_.a.b.b.s()) {
                TaibenTcActivity.this.r0(false);
                return;
            }
            if (glide.w_.a.m.e.r(TaibenTcActivity.this.getFilesDir().getAbsolutePath() + File.separator + "sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20")) {
                TaibenTcActivity taibenTcActivity2 = TaibenTcActivity.this;
                taibenTcActivity2.l();
                new glide.w_.a.g.c(taibenTcActivity2).b(new b(), "android.permission.RECORD_AUDIO");
            } else {
                var r02 = TaibenTcActivity.this;
                r02.l();
                VoiceTextModeDownPop voiceTextModeDownPop = new VoiceTextModeDownPop(r02);
                voiceTextModeDownPop.q0(new a());
                voiceTextModeDownPop.a0();
            }
        }
    }

    public static void m0(Context context, LiveTaibenBean liveTaibenBean) {
        Intent intent = new Intent(context, (Class<?>) TaibenTcActivity.class);
        intent.putExtra("taiben", liveTaibenBean);
        context.startActivity(intent);
    }

    public static void n0(Context context, LiveTaibenBean liveTaibenBean, boolean z) {
        Intent intent = new Intent(context, (Class<?>) TaibenTcActivity.class);
        intent.putExtra("taiben", liveTaibenBean);
        intent.putExtra("isStartZn", true);
        intent.putExtra("isCanUseAiTc", z);
        context.startActivity(intent);
    }

    public final void b0() {
        CountDownTimer countDownTimer = this.l;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.l = null;
        }
        TextView textView = this.tvTcTip;
        if (textView != null) {
            textView.setVisibility(8);
            this.llTcDjs.setVisibility(8);
        }
    }

    public final void c0(int i2) {
        b0();
        this.tvTest.setVisibility(8);
        this.tcView.e0();
        if (this.llTcSel.getVisibility() == 8) {
            this.tvStartPlay.setText("开始提词");
            this.tvStartPlay.setBackgroundResource(R.drawable.shape_349efd_r22);
            this.llTcSelTb.setVisibility(0);
            this.llTcStartStop.setVisibility(8);
        }
        if (i2 == 0) {
            glide.w_.a.m.b.f("智能模式-识别你的语速自动跟随");
            this.h = true;
            this.flTcPoiJt.setVisibility(8);
            this.tvSelZn.setBackgroundResource(R.drawable.shape_349efd_r6);
            this.tvSelYs.setBackgroundResource(0);
        } else if (i2 == 1) {
            glide.w_.a.m.b.f("匀速模式-按设置的固定速度滚动");
            this.h = false;
            this.flTcPoiJt.setVisibility(0);
            this.tvSelZn.setBackgroundResource(0);
            this.tvSelYs.setBackgroundResource(R.drawable.shape_349efd_r6);
        }
        int i3 = this.q;
        if (i3 == 0) {
            this.llSpSetBtn.setVisibility(0);
        } else if (i3 == 1) {
            this.rlTop.setVisibility(0);
            this.llHpSetBtn.setVisibility(0);
        }
        this.g = 6;
    }

    public final void d0() {
        LiveTaibenRequest liveTaibenRequest = new LiveTaibenRequest();
        liveTaibenRequest.setUserId(Integer.parseInt(glide.w_.a.b.b.i()));
        liveTaibenRequest.setPageNum(1);
        liveTaibenRequest.setPageSize(1000);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).w(liveTaibenRequest), new k());
    }

    public final void e0() {
        if (this.g != 2) {
            return;
        }
        if (!this.h) {
            this.flTcPoiJt.setVisibility(0);
        }
        this.ivTcStartStop.setImageResource(R.drawable.icon_tc_stop_ing);
        this.tvTcStartStop.setText("继续提词");
        this.ivTcJx.setVisibility(0);
        this.ivTcCx.setVisibility(0);
        this.rlTop.setVisibility(0);
        int i2 = this.q;
        if (i2 == 0) {
            this.llSpSetBtn.setVisibility(0);
        } else if (i2 == 1) {
            this.llHpSetBtn.setVisibility(0);
        }
        this.g = 3;
        this.tcView.l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0() {
        b0();
        this.m = null;
        String z = glide.w_.a.m.e.z(getExternalFilesDir("data_info") + File.separator + "tc_set.txt");
        if (!TextUtils.isEmpty(z)) {
            List list = (List) glide.w_.a.m.f.c().fromJson(z, new j(this).getType());
            glide.w_.a.m.a.b("aaxx", "tcSetBeanList.size():" + list.size());
            if (list.size() > 0) {
                this.m = (TcSetBean) list.get(0);
            }
        }
        if (this.m == null) {
            this.m = new TcSetBean();
        }
        if (this.i != null) {
            this.m.setTcBeanId(0);
            this.m.setUserId(glide.w_.a.b.b.i());
            StringBuilder sb = new StringBuilder();
            Iterator<LiveTaibenBean.WordsBean> it = this.i.getScriptList().iterator();
            while (it.hasNext()) {
                sb.append(it.next().getContent());
            }
            this.tcView.setText(sb.toString());
            g0(this.i.getId());
            if (!this.h || this.i.getStatus() == 3 || glide.w_.a.b.b.s()) {
                return;
            }
            this.h = false;
            this.tvSelZn.setBackgroundResource(0);
            this.tvSelYs.setBackgroundResource(R.drawable.shape_349efd_r6);
        }
    }

    public void g0(int i2) {
        ControllerService s = MyApp.q().s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D("Z16" + i2);
        }
    }

    public void h0(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.G(str);
        }
    }

    public final void i0(TextView textView, int i2) {
        Drawable drawable = getResources().getDrawable(i2);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(null, drawable, null, null);
    }

    public final void j0(TextView textView, int i2) {
        Drawable drawable = getResources().getDrawable(i2);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(drawable, null, null, null);
    }

    public void k0(int i2, boolean z) {
        if (this.i.getId() == i2) {
            h0("台词已经是选择状态");
            return;
        }
        if (this.n.size() == 0) {
            d0();
            return;
        }
        for (LiveTaibenBean liveTaibenBean : this.n) {
            if (liveTaibenBean.getId() == i2) {
                this.i = liveTaibenBean;
                this.tcView.l0();
                this.tcView.m0();
                this.tcView.e0();
                f0();
                if (z) {
                    h0("台词切换成功");
                } else {
                    glide.w_.a.m.b.f("台词切换成功");
                }
            }
        }
    }

    public final void l0() {
        this.tvTest.setVisibility(8);
        this.llTcSel.getLayoutParams().width = glide.w_.a.m.c.y();
        this.llBottomView.getLayoutParams().width = glide.w_.a.m.c.y();
        this.rlSelMode.setVisibility(8);
        this.ivSet.setVisibility(8);
        this.tvTcTip.setVisibility(8);
        this.llTcDjs.setVisibility(8);
        this.flTcPoiJt.setVisibility(8);
        this.llTcSel.setVisibility(0);
        this.llHpSetBtn.setVisibility(8);
        this.llSpSetBtn.setVisibility(8);
        this.llBottomView.setVisibility(8);
        this.ivTcJx.setVisibility(8);
        this.ivTcCx.setVisibility(8);
        this.tcView.setScrollMode(VerticalScrollTextView.ScrollMode.PREVIEW);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_taiben_tc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0() {
        if (this.i.getStatus() != 3 && !glide.w_.a.b.b.s()) {
            glide.r_.a.g.e.f(glide.r_.a.g.e.T);
            return;
        }
        this.h = true;
        this.tvSelZn.setBackgroundResource(R.drawable.shape_349efd_r6);
        this.tvSelYs.setBackgroundResource(0);
        if (glide.w_.a.m.e.r(getFilesDir().getAbsolutePath() + File.separator + "sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20")) {
            l();
            new glide.w_.a.g.c(this).b(new c(), "android.permission.RECORD_AUDIO");
        } else {
            l();
            VoiceTextModeDownPop voiceTextModeDownPop = new VoiceTextModeDownPop(this);
            voiceTextModeDownPop.q0(new b());
            voiceTextModeDownPop.a0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_sel_zn, R.id.tv_sel_ys, R.id.iv_set, R.id.iv_go_sp, R.id.iv_fd, R.id.iv_sx, R.id.iv_set2, R.id.iv_tc_init, R.id.iv_jx, R.id.iv_tc_sel, R.id.tv_init_start, R.id.iv_tc_jx, R.id.iv_tc_cx, R.id.tv_zhp, R.id.tv_tc_fd, R.id.tv_tc_sx, R.id.tv_tc_set, R.id.tv_tc_init, R.id.tv_jx, R.id.tv_tc_sel, R.id.ll_tc_sel_tb, R.id.ll_tc_start_stop, R.id.tv_start_play})
    public void onClick(View view) {
        boolean z = false;
        switch (view.getId()) {
            case R.id.iv_fd /* 2131362472 */:
            case R.id.tv_tc_fd /* 2131365446 */:
                this.j.l0(true);
                return;
            case R.id.iv_go_sp /* 2131362517 */:
                if (this.q == 0) {
                    return;
                }
                this.q = 0;
                this.j.q0(0);
                this.k.j0(this.q);
                glide.w_.a.m.i.k("tc_hp_sp_type", this.q);
                setRequestedOrientation(1);
                return;
            case R.id.iv_jx /* 2131362560 */:
            case R.id.tv_jx /* 2131364932 */:
                if (this.tcView.getScaleX() == 1.0f) {
                    this.tcView.setScaleX(-1.0f);
                    glide.w_.a.m.i.k("tc_jx_type", 1);
                    z = true;
                } else if (this.tcView.getScaleX() == -1.0f) {
                    this.tcView.setScaleX(1.0f);
                    glide.w_.a.m.i.k("tc_jx_type", 0);
                }
                if (!z) {
                    j0(this.ivJx, R.drawable.icon_tcq_jx);
                    i0(this.tvJx, R.drawable.icon_tcq_jx);
                    return;
                } else {
                    if (z) {
                        j0(this.ivJx, R.drawable.icon_tcq_jx_sel);
                        i0(this.tvJx, R.drawable.icon_tcq_jx_sel);
                        return;
                    }
                    return;
                }
            case R.id.iv_set /* 2131362734 */:
            case R.id.iv_set2 /* 2131362735 */:
            case R.id.tv_tc_set /* 2131365449 */:
                if (this.llTcSel.getVisibility() == 8) {
                    this.ivTcStartStop.setImageResource(R.drawable.icon_tc_stop_ing);
                    this.tvTcStartStop.setText("继续提词");
                    this.ivTcJx.setVisibility(0);
                    this.ivTcCx.setVisibility(0);
                }
                e0();
                b0();
                this.j.o0(this.h);
                this.j.r0(this.i);
                this.j.a0();
                return;
            case R.id.iv_sx /* 2131362765 */:
            case R.id.tv_tc_sx /* 2131365451 */:
                this.j.l0(false);
                return;
            case R.id.iv_tc_cx /* 2131362773 */:
                this.tcView.l0();
                this.tcView.m0();
                this.tcView.e0();
                if (!this.h) {
                    q0();
                    return;
                } else if (this.i.getStatus() == 3 || glide.w_.a.b.b.s()) {
                    o0();
                    return;
                } else {
                    q0();
                    return;
                }
            case R.id.iv_tc_init /* 2131362774 */:
            case R.id.tv_tc_init /* 2131365447 */:
                this.tcView.l0();
                this.tcView.m0();
                this.tcView.e0();
                this.llTcSelTb.setVisibility(0);
                this.llTcStartStop.setVisibility(8);
                this.tvStartPlay.setText("开始提词");
                this.tvStartPlay.setBackgroundResource(R.drawable.shape_349efd_r22);
                this.g = 4;
                return;
            case R.id.iv_tc_jx /* 2131362775 */:
            case R.id.ll_tc_start_stop /* 2131363480 */:
                if (this.g != 3) {
                    e0();
                    return;
                }
                if (!this.h) {
                    this.flTcPoiJt.setVisibility(0);
                }
                this.g = 2;
                int i2 = this.q;
                if (i2 == 0) {
                    this.llSpSetBtn.setVisibility(8);
                } else if (i2 == 1) {
                    this.rlTop.setVisibility(8);
                }
                this.tcView.c0();
                this.ivTcStartStop.setImageResource(R.drawable.icon_tc_start_ing);
                this.tvTcStartStop.setText("暂停提词");
                this.ivTcJx.setVisibility(8);
                this.ivTcCx.setVisibility(8);
                return;
            case R.id.iv_tc_sel /* 2131362777 */:
            case R.id.ll_tc_sel_tb /* 2131363478 */:
            case R.id.tv_tc_sel /* 2131365448 */:
                this.k.l0(this.i.getId());
                this.k.a0();
                return;
            case R.id.tv_init_start /* 2131364897 */:
                l();
                SelTcTypePop selTcTypePop = new SelTcTypePop(this);
                selTcTypePop.i0(true);
                selTcTypePop.h0(new m());
                selTcTypePop.a0();
                return;
            case R.id.tv_sel_ys /* 2131365330 */:
                if (this.h) {
                    c0(1);
                    return;
                }
                return;
            case R.id.tv_sel_zn /* 2131365334 */:
                if (this.i.getStatus() != 3 && !glide.w_.a.b.b.s()) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.T);
                    return;
                }
                if (this.h) {
                    return;
                }
                if (glide.w_.a.m.e.r(getFilesDir().getAbsolutePath() + File.separator + "sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20")) {
                    c0(0);
                    return;
                }
                l();
                VoiceTextModeDownPop voiceTextModeDownPop = new VoiceTextModeDownPop(this);
                voiceTextModeDownPop.q0(new l());
                voiceTextModeDownPop.a0();
                return;
            case R.id.tv_start_play /* 2131365413 */:
                if (!TextUtils.equals("结束提词", this.tvStartPlay.getText().toString())) {
                    if (!this.h) {
                        q0();
                        return;
                    } else if (this.i.getStatus() == 3 || glide.w_.a.b.b.s()) {
                        o0();
                        return;
                    } else {
                        q0();
                        return;
                    }
                }
                b0();
                this.tcView.l0();
                this.tcView.m0();
                this.tcView.e0();
                this.llTcSelTb.setVisibility(0);
                this.llTcStartStop.setVisibility(8);
                this.tvStartPlay.setText("开始提词");
                this.tvStartPlay.setBackgroundResource(R.drawable.shape_349efd_r22);
                this.ivTcJx.setVisibility(8);
                this.ivTcCx.setVisibility(8);
                this.rlTop.setVisibility(0);
                int i3 = this.q;
                if (i3 == 0) {
                    this.llSpSetBtn.setVisibility(0);
                } else if (i3 == 1) {
                    this.llHpSetBtn.setVisibility(0);
                }
                this.g = 4;
                return;
            case R.id.tv_zhp /* 2131365708 */:
                if (this.q == 1) {
                    return;
                }
                this.q = 1;
                this.j.q0(1);
                this.k.j0(this.q);
                glide.w_.a.m.i.k("tc_hp_sp_type", this.q);
                setRequestedOrientation(0);
                return;
            default:
                return;
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        glide.w_.a.m.a.b("aatt", "onConfigurationChanged");
        if (this.q == 0) {
            this.rlSetView.getLayoutParams().height = glide.w_.a.m.c.i(49.0f);
            this.e.c();
            int i2 = glide.w_.a.m.c.i(12.0f);
            this.tcView.setPadding(i2, this.r + glide.w_.a.m.c.i(32.0f), i2, 0);
            this.llTcSel.setBackgroundResource(2131099696);
            this.llBottomView.setBackgroundResource(2131099696);
            this.rlTop.setVisibility(0);
            this.llHpSetBtn.setVisibility(8);
            if (this.llTcSel.getVisibility() == 8) {
                this.llSpSetBtn.setVisibility(0);
            }
            this.rlSetView.requestLayout();
        } else {
            this.rlSetView.getLayoutParams().height = glide.w_.a.m.c.i(42.0f);
            this.e.setRootViewHeight(glide.w_.a.m.c.i(42.0f));
            int z = glide.w_.a.m.c.z() + glide.w_.a.m.c.i(6.0f);
            this.tcView.setPadding(z, glide.w_.a.m.c.i(54.0f), z, 0);
            this.llTcSel.setBackgroundResource(2131099961);
            this.llBottomView.setBackgroundResource(2131099961);
            this.ivSet.setVisibility(8);
            this.llSpSetBtn.setVisibility(8);
            this.llHpSetBtn.setVisibility(0);
        }
        this.tcView.l0();
        this.tcView.m0();
        this.tcView.e0();
        if (this.g == 3) {
            this.g = 5;
        }
        if (this.llTcSel.getVisibility() == 8) {
            this.tvStartPlay.setText("开始提词");
            this.tvStartPlay.setBackgroundResource(R.drawable.shape_349efd_r22);
            this.llTcSelTb.setVisibility(0);
            this.llTcStartStop.setVisibility(8);
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        b0();
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        d0();
    }

    public final void p0() {
        b0();
        this.g = 1;
        this.llTcSel.setVisibility(8);
        this.ivSet.setVisibility(8);
        this.ivTcJx.setVisibility(8);
        this.ivTcCx.setVisibility(8);
        this.llBottomView.setVisibility(8);
        this.tvTcTip.setVisibility(0);
        if (this.h) {
            this.tcView.setScrollMode(VerticalScrollTextView.ScrollMode.SPEECH_RECOGNITION);
            this.tcView.k0(false);
        } else {
            this.tcView.setScrollMode(VerticalScrollTextView.ScrollMode.CONSTANT_SPEED);
        }
        d dVar = new d(4000L, 1000L);
        this.l = dVar;
        dVar.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        r.s().I();
        p.m().s();
        this.e.setTitle(this.i.getTitle(), 2131099969);
        getWindow().addFlags(128);
        glide.w_.a.m.c.C(getWindow());
        this.e.setIvBg(2131099696);
        this.e.f(8);
        l0();
        f0();
        this.tcView.setOnClickListener(new a());
        TcSetPop tcSetPop = new TcSetPop(this);
        this.j = tcSetPop;
        tcSetPop.s0(new f());
        TcSelPop tcSelPop = new TcSelPop(this);
        this.k = tcSelPop;
        tcSelPop.k0(new g());
        m().postDelayed(new h(), 40L);
        m().postDelayed(new i(), 120L);
    }

    public final void q0() {
        this.h = false;
        this.tvSelZn.setBackgroundResource(0);
        this.tvSelYs.setBackgroundResource(R.drawable.shape_349efd_r6);
        p0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(boolean z) {
        if (r.s().C()) {
            return;
        }
        f0 c2 = f0.c();
        c2.e(new e(z));
        l();
        c2.g(this);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.i = (LiveTaibenBean) intent.getParcelableExtra("taiben");
        this.o = intent.getBooleanExtra("isStartZn", false);
        this.p = intent.getBooleanExtra("isCanUseAiTc", false);
    }
}

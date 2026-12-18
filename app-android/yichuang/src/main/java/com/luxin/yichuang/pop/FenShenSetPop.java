package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.OnTouch;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.FenShenEntity;
import com.luxin.yichuang.view.langsong.LSOSegmentLiveTest;
import com.six.common.pop.TipPop;
import glide.a_.c_.m1;
import glide.r_.a.d.h0;
import glide.r_.a.p.e0;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FenShenSetPop extends BasePopupWindow {
    public boolean k;
    public LSOSegmentLiveTest l;

    @BindView(R.id.ll_fs_follow_bt)
    public LinearLayout llFsFollowBt;
    public m1 m;
    public FenShenEntity n;
    public String o;
    public int p;
    public g q;
    public Timer r;
    public Timer s;

    @BindView(R.id.seek_bar_alpha)
    public SeekBar seekBarAlpha;

    @BindView(R.id.switch_follow_bt)
    public Switch switchFollowBt;

    @BindView(R.id.tv_alpha)
    public TextView tvAlpha;

    @BindView(R.id.tv_alpha_num)
    public TextView tvAlphaNum;

    @BindView(R.id.tv_bt_set)
    public TextView tvBtSet;

    @BindView(R.id.tv_fen_shen_name)
    public TextView tvFenShenName;

    @BindView(R.id.tv_fen_shen_set)
    public TextView tvFenShenSet;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements SeekBar.OnSeekBarChangeListener {
        public a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                if (FenShenSetPop.this.k) {
                    if (FenShenSetPop.this.l != null) {
                        FenShenSetPop.this.l.getCameraLayer().y0((100 - i) / 100.0f);
                        FenShenSetPop.this.n.setRxAlpha(i);
                        FenShenSetPop.this.tvAlphaNum.setText(FenShenSetPop.this.n.getRxAlpha() + "%");
                        return;
                    }
                    return;
                }
                if (FenShenSetPop.this.m != null) {
                    FenShenSetPop.this.m.y0((100 - i) / 100.0f);
                    FenShenSetPop.this.n.setCopyRxAlpha(i);
                    FenShenSetPop.this.tvAlphaNum.setText(FenShenSetPop.this.n.getCopyRxAlpha() + "%");
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements CompoundButton.OnCheckedChangeListener {
        public b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                if (z) {
                    FenShenSetPop.this.n.setFollowRxType(0);
                } else {
                    FenShenSetPop.this.n.setFollowRxType(1);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements View.OnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;

        public c(InputMarqueeDialog inputMarqueeDialog) {
            this.a = inputMarqueeDialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String a = this.a.a();
            if (TextUtils.isEmpty(a)) {
                glide.w_.a.m.b.f("分身名称不能为空");
                return;
            }
            boolean z = !a.equals(FenShenSetPop.this.n.getFenShenName());
            Iterator<FenShenEntity> it = glide.r_.a.n.g.g.c().g().iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().getFenShenName(), a)) {
                    glide.w_.a.m.b.f("分身名称已经存在");
                    return;
                }
            }
            if (!z) {
                this.a.dismiss();
                return;
            }
            FenShenSetPop.this.n.setFenShenName(a);
            FenShenSetPop.this.tvFenShenName.setText(a);
            this.a.dismiss();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.w_.a.i.b.a {
        public d() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            FenShenSetPop.this.q0();
            if (FenShenSetPop.this.q != null) {
                FenShenSetPop.this.q.a(false);
            }
            FenShenSetPop.this.f();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.w_.a.i.b.a {
        public e() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            FenShenSetPop.this.r0();
            if (FenShenSetPop.this.n.getId() == null) {
                int i = 100;
                for (FenShenEntity fenShenEntity : glide.r_.a.n.g.g.c().g()) {
                    if (fenShenEntity.getFenShenType() == 8) {
                        fenShenEntity.setPx(i);
                        i++;
                    }
                }
                FenShenSetPop.this.n.setPx(i);
                glide.r_.a.n.g.g.c().e(FenShenSetPop.this.n);
            } else {
                glide.r_.a.n.g.g.c().j(FenShenSetPop.this.n);
            }
            if (FenShenSetPop.this.q != null) {
                FenShenSetPop.this.q.a(true);
            }
            q.a.a.c.c().l(new h0());
            FenShenSetPop.this.f();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            FenShenSetPop.this.q0();
            FenShenSetPop.this.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TimerTask {
        public final /* synthetic */ View a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TimerTask {
            public a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                f fVar = glide.this;
                FenShenSetPop.this.s0(fVar.a);
            }
        }

        public f(View view) {
            this.a = view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (FenShenSetPop.this.r != null) {
                FenShenSetPop.this.r.cancel();
                FenShenSetPop.this.r = null;
            }
            FenShenSetPop.this.r = new Timer();
            FenShenSetPop.this.r.schedule(new a(), 0L, 50L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface g {
        void a(boolean z);
    }

    public FenShenSetPop(Context context) {
        super(context);
        this.p = 10;
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        this.seekBarAlpha.setOnSeekBarChangeListener(new a());
        this.switchFollowBt.setOnCheckedChangeListener(new b());
    }

    public View b() {
        View e2 = e(R.layout.pop_fen_shen_set);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public float[] o0(float f2, float f3, float f4) {
        double sqrt = ((float) Math.sqrt((f2 * f2) + (f3 * f3))) + f4;
        return new float[]{(float) (Math.sin((float) Math.asin(f2 / r0)) * sqrt), (float) (Math.sin((float) Math.asin(f3 / r0)) * sqrt)};
    }

    @OnClick({R.id.tv_fen_shen_change_name, R.id.tv_cancel_set, R.id.tv_save_set, R.id.tv_bt_set, R.id.tv_fen_shen_set, R.id.iv_fen_shen_init})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_fen_shen_init /* 2131362474 */:
                v0();
                return;
            case R.id.tv_bt_set /* 2131364401 */:
                this.k = true;
                z0();
                return;
            case R.id.tv_cancel_set /* 2131364583 */:
                u0();
                if (this.n.getId() != null && TextUtils.equals(this.o, glide.w_.a.m.f.a(this.n))) {
                    f();
                    return;
                }
                TipPop tipPop = new TipPop(i());
                tipPop.l0(this.n.getFenShenName() + "还未保存，是否确定退出分身编辑");
                tipPop.p0(new d());
                tipPop.a0();
                return;
            case R.id.tv_fen_shen_change_name /* 2131364776 */:
                InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(i());
                inputMarqueeDialog.h(new c(inputMarqueeDialog));
                inputMarqueeDialog.show();
                inputMarqueeDialog.s("改名字");
                inputMarqueeDialog.m(this.n.getFenShenName());
                inputMarqueeDialog.k("请输入分身名称");
                inputMarqueeDialog.j();
                return;
            case R.id.tv_fen_shen_set /* 2131364778 */:
                this.k = false;
                z0();
                return;
            case R.id.tv_save_set /* 2131365290 */:
                u0();
                if (this.n.getId() != null && TextUtils.equals(this.o, glide.w_.a.m.f.a(this.n))) {
                    f();
                    return;
                }
                TipPop tipPop2 = new TipPop(i());
                tipPop2.l0("是否保存已编辑的内容");
                tipPop2.i0("保存");
                tipPop2.j0("退出");
                tipPop2.p0(new e());
                tipPop2.a0();
                return;
            default:
                return;
        }
    }

    public void onDismiss() {
        super.onDismiss();
        p0();
    }

    @OnTouch({R.id.iv_fen_shen_top, R.id.iv_fen_shen_bottom, R.id.iv_fen_shen_left, R.id.iv_fen_shen_right, R.id.tv_fen_shen_add, R.id.tv_fen_shen_sub})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            e0.a(view.getContext(), 90);
            p0();
            Timer timer = new Timer();
            this.s = timer;
            timer.schedule(new f(view), 200L);
            s0(view);
        } else if (action == 1 || action == 3) {
            p0();
        }
        return true;
    }

    public final void p0() {
        Timer timer = this.r;
        if (timer != null) {
            timer.cancel();
            this.r = null;
        }
        Timer timer2 = this.s;
        if (timer2 != null) {
            timer2.cancel();
            this.s = null;
        }
    }

    public final void q0() {
        FenShenEntity fenShenEntity = (FenShenEntity) glide.w_.a.m.f.c().fromJson(this.o, FenShenEntity.class);
        this.n.setRxWidth(fenShenEntity.getRxWidth());
        this.n.setRxHeight(fenShenEntity.getRxHeight());
        this.n.setRxX(fenShenEntity.getRxX());
        this.n.setRxY(fenShenEntity.getRxY());
        this.n.setRxAlpha(fenShenEntity.getRxAlpha());
        this.n.setCopyRxWidth(fenShenEntity.getCopyRxWidth());
        this.n.setCopyRxHeight(fenShenEntity.getCopyRxHeight());
        this.n.setCopyRxX(fenShenEntity.getCopyRxX());
        this.n.setCopyRxY(fenShenEntity.getCopyRxY());
        this.n.setCopyRxAlpha(fenShenEntity.getCopyRxAlpha());
    }

    public final void r0() {
        LSOSegmentLiveTest lSOSegmentLiveTest = this.l;
        if (lSOSegmentLiveTest != null) {
            m1 cameraLayer = lSOSegmentLiveTest.getCameraLayer();
            float O = cameraLayer.O();
            float P = cameraLayer.P();
            float I = cameraLayer.I();
            float H = cameraLayer.H();
            if (!glide.r_.a.g.a.a) {
                List<Float> b2 = glide.r_.a.g.a.b(glide.w_.a.m.c.y(), glide.r_.a.g.a.b, glide.r_.a.g.a.c, glide.r_.a.g.a.d, O, P);
                O = b2.get(1).floatValue();
                P = b2.get(2).floatValue();
                I *= b2.get(0).floatValue();
                H *= b2.get(0).floatValue();
            }
            this.n.setRxWidth(I);
            this.n.setRxHeight(H);
            this.n.setRxX(O);
            this.n.setRxY(P);
            this.n.setRxAlpha((int) ((1.0f - cameraLayer.K()) * 100.0f));
        }
        m1 m1Var = this.m;
        if (m1Var != null) {
            float O2 = m1Var.O();
            float P2 = this.m.P();
            float I2 = this.m.I();
            float H2 = this.m.H();
            if (!glide.r_.a.g.a.a) {
                List<Float> b3 = glide.r_.a.g.a.b(glide.w_.a.m.c.y(), glide.r_.a.g.a.b, glide.r_.a.g.a.c, glide.r_.a.g.a.d, O2, P2);
                O2 = b3.get(1).floatValue();
                P2 = b3.get(2).floatValue();
                I2 *= b3.get(0).floatValue();
                H2 *= b3.get(0).floatValue();
            }
            this.n.setCopyRxWidth(I2);
            this.n.setCopyRxHeight(H2);
            this.n.setCopyRxX(O2);
            this.n.setCopyRxY(P2);
            this.n.setCopyRxAlpha((int) ((1.0f - this.m.K()) * 100.0f));
        }
    }

    public final void s0(View view) {
        switch (view.getId()) {
            case R.id.iv_fen_shen_bottom /* 2131362473 */:
                if (!this.k) {
                    m1 m1Var = this.m;
                    if (m1Var != null) {
                        m1Var.k0(m1Var.O(), this.m.P() + this.p);
                        this.n.setCopyRxY(this.m.P());
                        return;
                    }
                    return;
                }
                LSOSegmentLiveTest lSOSegmentLiveTest = this.l;
                if (lSOSegmentLiveTest != null) {
                    m1 cameraLayer = lSOSegmentLiveTest.getCameraLayer();
                    cameraLayer.k0(cameraLayer.O(), cameraLayer.P() + this.p);
                    this.n.setRxY(cameraLayer.O());
                    return;
                }
                return;
            case R.id.iv_fen_shen_left /* 2131362475 */:
                if (!this.k) {
                    m1 m1Var2 = this.m;
                    if (m1Var2 != null) {
                        m1Var2.k0(m1Var2.O() - this.p, this.m.P());
                        this.n.setCopyRxX(this.m.O());
                        return;
                    }
                    return;
                }
                LSOSegmentLiveTest lSOSegmentLiveTest2 = this.l;
                if (lSOSegmentLiveTest2 != null) {
                    m1 cameraLayer2 = lSOSegmentLiveTest2.getCameraLayer();
                    cameraLayer2.k0(cameraLayer2.O() - this.p, cameraLayer2.P());
                    this.n.setRxX(cameraLayer2.O());
                    return;
                }
                return;
            case R.id.iv_fen_shen_right /* 2131362476 */:
                if (!this.k) {
                    m1 m1Var3 = this.m;
                    if (m1Var3 != null) {
                        m1Var3.k0(m1Var3.O() + this.p, this.m.P());
                        this.n.setCopyRxX(this.m.O());
                        return;
                    }
                    return;
                }
                LSOSegmentLiveTest lSOSegmentLiveTest3 = this.l;
                if (lSOSegmentLiveTest3 != null) {
                    m1 cameraLayer3 = lSOSegmentLiveTest3.getCameraLayer();
                    cameraLayer3.k0(cameraLayer3.O() + this.p, cameraLayer3.P());
                    this.n.setRxX(cameraLayer3.O());
                    return;
                }
                return;
            case R.id.iv_fen_shen_top /* 2131362477 */:
                if (!this.k) {
                    m1 m1Var4 = this.m;
                    if (m1Var4 != null) {
                        m1Var4.k0(m1Var4.O(), this.m.P() - this.p);
                        this.n.setCopyRxY(this.m.P());
                        return;
                    }
                    return;
                }
                LSOSegmentLiveTest lSOSegmentLiveTest4 = this.l;
                if (lSOSegmentLiveTest4 != null) {
                    m1 cameraLayer4 = lSOSegmentLiveTest4.getCameraLayer();
                    cameraLayer4.k0(cameraLayer4.O(), cameraLayer4.P() - this.p);
                    this.n.setRxY(cameraLayer4.P());
                    return;
                }
                return;
            case R.id.tv_fen_shen_add /* 2131364775 */:
                if (!this.k) {
                    m1 m1Var5 = this.m;
                    if (m1Var5 != null) {
                        float[] o0 = o0(m1Var5.I(), this.m.H(), 50.0f);
                        this.m.D0(o0[0], o0[1]);
                        this.n.setCopyRxWidth(this.m.I());
                        this.n.setCopyRxHeight(this.m.H());
                        return;
                    }
                    return;
                }
                LSOSegmentLiveTest lSOSegmentLiveTest5 = this.l;
                if (lSOSegmentLiveTest5 != null) {
                    m1 cameraLayer5 = lSOSegmentLiveTest5.getCameraLayer();
                    float[] o02 = o0(cameraLayer5.I(), cameraLayer5.H(), 50.0f);
                    cameraLayer5.D0(o02[0], o02[1]);
                    this.n.setRxWidth(cameraLayer5.I());
                    this.n.setRxHeight(cameraLayer5.H());
                    return;
                }
                return;
            case R.id.tv_fen_shen_sub /* 2131364780 */:
                if (!this.k) {
                    m1 m1Var6 = this.m;
                    if (m1Var6 != null) {
                        float[] o03 = o0(m1Var6.I(), this.m.H(), -50.0f);
                        this.m.D0(o03[0], o03[1]);
                        this.n.setCopyRxWidth(this.m.I());
                        this.n.setCopyRxHeight(this.m.H());
                        return;
                    }
                    return;
                }
                LSOSegmentLiveTest lSOSegmentLiveTest6 = this.l;
                if (lSOSegmentLiveTest6 != null) {
                    m1 cameraLayer6 = lSOSegmentLiveTest6.getCameraLayer();
                    float[] o04 = o0(cameraLayer6.I(), cameraLayer6.H(), -50.0f);
                    cameraLayer6.D0(o04[0], o04[1]);
                    this.n.setRxWidth(cameraLayer6.I());
                    this.n.setRxHeight(cameraLayer6.H());
                    return;
                }
                return;
            default:
                return;
        }
    }

    public void t0(FenShenEntity fenShenEntity) {
        this.k = false;
        this.n = fenShenEntity;
        this.o = glide.w_.a.m.f.a(fenShenEntity);
        this.tvFenShenName.setText(fenShenEntity.getFenShenName());
        this.switchFollowBt.setChecked(fenShenEntity.getFollowRxType() == 0);
        this.seekBarAlpha.setProgress(fenShenEntity.getCopyRxAlpha());
        this.tvAlphaNum.setText(fenShenEntity.getCopyRxAlpha() + "%");
        z0();
    }

    public final void u0() {
        LSOSegmentLiveTest lSOSegmentLiveTest = this.l;
        if (lSOSegmentLiveTest != null) {
            m1 cameraLayer = lSOSegmentLiveTest.getCameraLayer();
            this.n.setRxWidth(cameraLayer.I());
            this.n.setRxHeight(cameraLayer.H());
            this.n.setRxX(cameraLayer.O());
            this.n.setRxY(cameraLayer.P());
            this.n.setRxAlpha((int) ((1.0f - cameraLayer.K()) * 100.0f));
        }
        m1 m1Var = this.m;
        if (m1Var != null) {
            this.n.setCopyRxWidth(m1Var.I());
            this.n.setCopyRxHeight(this.m.H());
            this.n.setCopyRxX(this.m.O());
            this.n.setCopyRxY(this.m.P());
            this.n.setCopyRxAlpha((int) ((1.0f - this.m.K()) * 100.0f));
        }
    }

    public final void v0() {
        m1 m1Var = this.m;
        if (m1Var != null) {
            m1Var.G0(true);
            m1 cameraLayer = this.l.getCameraLayer();
            if (cameraLayer != null) {
                FenShenEntity fenShenEntity = (FenShenEntity) glide.w_.a.m.f.c().fromJson(this.o, FenShenEntity.class);
                if (this.k) {
                    cameraLayer.D0(fenShenEntity.getRxWidth(), fenShenEntity.getRxHeight());
                    cameraLayer.k0(fenShenEntity.getRxX(), fenShenEntity.getRxY());
                    this.n.setRxAlpha(fenShenEntity.getRxAlpha());
                } else {
                    this.m.D0(fenShenEntity.getCopyRxWidth(), fenShenEntity.getCopyRxHeight());
                    this.m.k0(fenShenEntity.getCopyRxX(), fenShenEntity.getCopyRxY());
                    this.n.setCopyRxAlpha(fenShenEntity.getRxAlpha());
                }
                z0();
            }
        }
    }

    public void w0(m1 m1Var) {
        if (this.m == null) {
            this.m = m1Var;
        }
    }

    public void x0(g gVar) {
        this.q = gVar;
    }

    public void y0(LSOSegmentLiveTest lSOSegmentLiveTest) {
        if (this.l == null) {
            this.l = lSOSegmentLiveTest;
        }
    }

    public final void z0() {
        if (this.k) {
            this.llFsFollowBt.setVisibility(8);
            this.tvBtSet.setBackgroundResource(R.drawable.shape_dff_r8);
            this.tvFenShenSet.setBackgroundResource(0);
            this.tvAlpha.setText("本体透明度");
            this.tvAlphaNum.setText(this.n.getRxAlpha() + "%");
            LSOSegmentLiveTest lSOSegmentLiveTest = this.l;
            if (lSOSegmentLiveTest != null) {
                lSOSegmentLiveTest.getCameraLayer().y0((100 - this.n.getRxAlpha()) / 100.0f);
            }
            this.seekBarAlpha.setProgress(this.n.getRxAlpha());
            return;
        }
        this.llFsFollowBt.setVisibility(0);
        this.tvBtSet.setBackgroundResource(0);
        this.tvFenShenSet.setBackgroundResource(R.drawable.shape_dff_r8);
        this.tvAlpha.setText("分身透明度");
        this.tvAlphaNum.setText(this.n.getCopyRxAlpha() + "%");
        if (this.m != null) {
            this.m.y0((100 - this.n.getCopyRxAlpha()) / 100.0f);
        }
        this.seekBarAlpha.setProgress(this.n.getCopyRxAlpha());
    }
}

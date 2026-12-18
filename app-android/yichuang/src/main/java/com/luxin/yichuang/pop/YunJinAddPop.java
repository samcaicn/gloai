package com.luxin.yichuang.pop;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.OnTouch;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.YunJinEntity;
import com.luxin.yichuang.view.jgg.CenterSeekBar;
import com.luxin.yichuang.view.jgg.LockPatternView;
import com.luxin.yichuang.view.jgg.PointView;
import com.luxin.yichuang.view.langsong.LSOSegmentLiveTest;
import com.luxin.yichuang.zb.view.DoubleClickViewGroup;
import com.six.common.pop.TipPop;
import glide.a_.c_.m1;
import glide.r_.a.n.g.v;
import glide.r_.a.p.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.Pattern;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YunJinAddPop extends BasePopupWindow {
    public CountDownTimer A;
    public DoubleClickViewGroup k;
    public final BgBean.locusAnimBean l;

    @BindView(R.id.ll_add_view)
    public LinearLayout llAddView;

    @BindView(R.id.ll_edit_view)
    public LinearLayout llEditView;

    @BindView(R.id.ll_yun_jin_save)
    public LinearLayout llYunJinSave;

    @BindView(R.id.lockPatternView)
    public LockPatternView lockPatternView;
    public final List<BgBean.locusAnimBean> m;
    public final List<BgBean.locusAnimBean> n;
    public final List<BgBean.locusAnimBean> o;
    public final List<Integer> p;
    public BgBean.locusAnimBean q;
    public YunJinEntity r;

    @BindView(R.id.rg_yun_jin_loop)
    public RadioGroup rgYunJinLoop;
    public YunJinEntity s;

    @BindView(R.id.seekBar_rotate)
    public CenterSeekBar seekBarRotate;

    @BindView(R.id.seekBar_yun_jin_alpha)
    public SeekBar seekBarYunJinAlpha;

    @BindView(R.id.seek_bar_yun_jin_anim_time)
    public SeekBar seekBarYunJinAnimTime;

    @BindView(R.id.seekBar_yun_jin_zoom)
    public SeekBar seekBarYunJinZoom;
    public boolean t;

    @BindView(R.id.tv_edit_index)
    public TextView tvEditIndex;

    @BindView(R.id.tv_edit_speed)
    public TextView tvEditSpeed;

    @BindView(R.id.tv_left_rotate)
    public TextView tvLeftRotate;

    @BindView(R.id.tv_right_rotate)
    public TextView tvRightRotate;

    @BindView(R.id.tv_yun_jin_alpha)
    public TextView tvYunJinAlpha;

    @BindView(R.id.tv_yun_jin_anim_time)
    public TextView tvYunJinAnimTime;

    @BindView(R.id.tv_yun_jin_edit)
    public TextView tvYunJinEdit;

    @BindView(R.id.tv_yun_jin_name)
    public TextView tvYunJinName;

    @BindView(R.id.tv_yun_jin_zoom)
    public TextView tvYunJinZoom;
    public t u;
    public String v;
    public int w;
    public m1 x;
    public Timer y;
    public Timer z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean.locusAnimBean>> {
        public a(YunJinAddPop yunJinAddPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<Integer>> {
        public b(YunJinAddPop yunJinAddPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public final /* synthetic */ List a;

        public c(List list) {
            this.a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            YunJinAddPop yunJinAddPop = YunJinAddPop.this;
            if (yunJinAddPop.tvYunJinName != null) {
                yunJinAddPop.lockPatternView.setSelList(this.a);
                YunJinAddPop yunJinAddPop2 = YunJinAddPop.this;
                yunJinAddPop2.tvYunJinName.setText(yunJinAddPop2.r.getYunJinName());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str = (String) view.getTag();
            if (TextUtils.isEmpty(str)) {
                glide.w_.a.m.b.f("请输入时长");
                return;
            }
            float parseFloat = Float.parseFloat(str);
            if (parseFloat > 30.0f) {
                glide.w_.a.m.b.f("最多输入30秒");
                return;
            }
            YunJinAddPop.this.tvYunJinAnimTime.setText(parseFloat + "秒");
            if (YunJinAddPop.this.q != null) {
                YunJinAddPop.this.q.setAnimTime(parseFloat);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.w_.a.i.b.a {
        public e() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            YunJinAddPop.this.llYunJinSave.performClick();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            YunJinAddPop.this.A0();
            YunJinAddPop.this.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements View.OnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;

        public f(InputMarqueeDialog inputMarqueeDialog) {
            this.a = inputMarqueeDialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String a = this.a.a();
            if (TextUtils.isEmpty(a)) {
                glide.w_.a.m.b.f("运镜名称不能为空");
                return;
            }
            boolean z = !a.equals(YunJinAddPop.this.r.getYunJinName());
            Iterator<YunJinEntity> it = v.e().i().iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().getYunJinName(), a)) {
                    glide.w_.a.m.b.f("运镜名称已经存在");
                    return;
                }
            }
            if (!z) {
                this.a.dismiss();
                return;
            }
            YunJinAddPop.this.r.setYunJinName(a);
            YunJinAddPop.this.tvYunJinName.setText(a);
            this.a.dismiss();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends TimerTask {
        public final /* synthetic */ View a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TimerTask {
            public a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                g gVar = g.this;
                YunJinAddPop.this.F0(gVar.a);
            }
        }

        public g(View view) {
            this.a = view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (YunJinAddPop.this.y != null) {
                YunJinAddPop.this.y.cancel();
                YunJinAddPop.this.y = null;
            }
            YunJinAddPop.this.y = new Timer();
            YunJinAddPop.this.y.schedule(new a(), 0L, 50L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends TypeToken<List<BgBean.locusAnimBean>> {
        public h(YunJinAddPop yunJinAddPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends TypeToken<List<Integer>> {
        public i(YunJinAddPop yunJinAddPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends CountDownTimer {
        public final /* synthetic */ DoubleClickViewGroup a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f90f;
        public final /* synthetic */ float g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ float l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(long j, long j2, DoubleClickViewGroup doubleClickViewGroup, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
            super(j, j2);
            this.a = doubleClickViewGroup;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f90f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = f10;
            this.k = f11;
            this.l = f12;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            YunJinAddPop.this.x0();
            try {
                if (YunJinAddPop.this.o.size() > 0) {
                    YunJinAddPop.this.o.remove(0);
                }
                if (YunJinAddPop.this.o.size() <= 0) {
                    if (YunJinAddPop.this.t) {
                        YunJinAddPop.this.E0();
                        return;
                    }
                    YunJinAddPop.this.s = null;
                    if (YunJinAddPop.this.u != null) {
                        YunJinAddPop.this.u.a(null);
                    }
                    YunJinAddPop.this.x0();
                    return;
                }
                float scaleX = this.a.getScaleX();
                float scaleY = this.a.getScaleY();
                float translationX = this.a.getTranslationX();
                float translationY = this.a.getTranslationY();
                float rotation = this.a.getRotation();
                float K = YunJinAddPop.this.x.K();
                BgBean.locusAnimBean locusanimbean = (BgBean.locusAnimBean) YunJinAddPop.this.o.get(0);
                long animTimeLong = locusanimbean.getAnimTimeLong();
                if (YunJinAddPop.this.o.size() == 1 && YunJinAddPop.this.n.size() > 0) {
                    animTimeLong = ((BgBean.locusAnimBean) YunJinAddPop.this.n.get(YunJinAddPop.this.n.size() - 1)).getAnimTimeLong();
                }
                float zoomBl = locusanimbean.getZoomBl();
                float zoomBl2 = locusanimbean.getZoomBl();
                float centerX = locusanimbean.getCenterX(false);
                float centerY = locusanimbean.getCenterY(false);
                float rotate = locusanimbean.getRotate();
                float alphaNeed = locusanimbean.getAlphaNeed();
                glide.w_.a.m.a.b("aaax", "desWBl:" + zoomBl);
                glide.w_.a.m.a.b("aaax", "desHBl:" + zoomBl2);
                glide.w_.a.m.a.b("aaax", "desX:" + centerX);
                glide.w_.a.m.a.b("aaax", "desY:" + centerY);
                YunJinAddPop.this.C0(animTimeLong, this.a, scaleX, scaleY, translationX, translationY, rotation, K, zoomBl, zoomBl2, centerX, centerY, rotate, alphaNeed);
            } catch (Exception unused) {
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            DoubleClickViewGroup doubleClickViewGroup = this.a;
            if (doubleClickViewGroup != null) {
                float scaleX = doubleClickViewGroup.getScaleX() + this.b;
                float scaleY = this.a.getScaleY() + this.c;
                float translationX = this.a.getTranslationX() + this.d;
                float translationY = this.a.getTranslationY() + this.e;
                float rotation = this.a.getRotation() + this.f90f;
                float f2 = this.b;
                if (f2 > 0.0f) {
                    float f3 = this.g;
                    if (scaleX > f3) {
                        scaleX = f3;
                    }
                    float f4 = this.h;
                    if (scaleY > f4) {
                        scaleY = f4;
                    }
                }
                if (f2 < 0.0f) {
                    float f5 = this.g;
                    if (scaleX < f5) {
                        scaleX = f5;
                    }
                    float f6 = this.h;
                    if (scaleY < f6) {
                        scaleY = f6;
                    }
                }
                float f7 = this.d;
                if (f7 > 0.0f) {
                    float f8 = this.i;
                    if (translationX > f8) {
                        translationX = f8;
                    }
                }
                float f9 = this.e;
                if (f9 > 0.0f) {
                    float f10 = this.j;
                    if (translationY > f10) {
                        translationY = f10;
                    }
                }
                if (f7 < 0.0f) {
                    float f11 = this.i;
                    if (translationX < f11) {
                        translationX = f11;
                    }
                }
                if (f9 < 0.0f) {
                    float f12 = this.j;
                    if (translationY < f12) {
                        translationY = f12;
                    }
                }
                if (YunJinAddPop.this.x != null) {
                    float K = YunJinAddPop.this.x.K();
                    float f13 = this.k;
                    float f14 = K + f13;
                    if (f13 > 0.0f) {
                        float f15 = this.l;
                        if (f14 > f15) {
                            f14 = f15;
                        }
                    }
                    if (f13 < 0.0f) {
                        float f16 = this.l;
                        if (f14 < f16) {
                            f14 = f16;
                        }
                    }
                    YunJinAddPop.this.x.y0(f14);
                }
                this.a.setScaleX(scaleX);
                this.a.setScaleY(scaleY);
                this.a.setTranslationX(translationX);
                this.a.setTranslationY(translationY);
                this.a.setRotation(rotation);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements LockPatternView.a {
        public k() {
        }

        @Override // com.luxin.yichuang.view.jgg.LockPatternView.a
        public void a(boolean z) {
        }

        @Override // com.luxin.yichuang.view.jgg.LockPatternView.a
        public void b(String str) {
        }

        @Override // com.luxin.yichuang.view.jgg.LockPatternView.a
        public void c(int i) {
            YunJinAddPop.this.K0(i);
        }

        @Override // com.luxin.yichuang.view.jgg.LockPatternView.a
        public void d(List<PointView> list) {
            glide.w_.a.m.a.b("aaat", "onPatternList:" + list.size());
            YunJinAddPop.this.n.clear();
            YunJinAddPop.this.p.clear();
            for (PointView pointView : list) {
                YunJinAddPop.this.n.add((BgBean.locusAnimBean) YunJinAddPop.this.m.get(pointView.a() - 1));
                YunJinAddPop.this.p.add(Integer.valueOf(pointView.a));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements RadioGroup.OnCheckedChangeListener {
        public l() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_yun_jin_loop /* 2131363778 */:
                        YunJinAddPop.this.t = true;
                        return;
                    case R.id.rb_yun_jin_loop_un /* 2131363779 */:
                        YunJinAddPop.this.t = false;
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements SeekBar.OnSeekBarChangeListener {
        public m() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (seekBar.isPressed()) {
                float f2 = i > 0 ? i / 10.0f : 0.1f;
                YunJinAddPop.this.tvYunJinAnimTime.setText(f2 + "秒");
                if (YunJinAddPop.this.q != null) {
                    YunJinAddPop.this.q.setAnimTime(f2);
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
    public class n implements SeekBar.OnSeekBarChangeListener {
        public n() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (seekBar.isPressed()) {
                float f2 = i > 0 ? 1.2f + (i / 100.0f) : 1.2f;
                YunJinAddPop.this.tvYunJinZoom.setText(((int) (100.0f * f2)) + "%");
                if (YunJinAddPop.this.q != null) {
                    YunJinAddPop.this.q.setZoomBl(f2);
                    YunJinAddPop yunJinAddPop = YunJinAddPop.this;
                    yunJinAddPop.M0(yunJinAddPop.q);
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
    public class o implements CenterSeekBar.a {
        public o() {
        }

        @Override // com.luxin.yichuang.view.jgg.CenterSeekBar.a
        public void a(CenterSeekBar centerSeekBar, int i, boolean z) {
            if (centerSeekBar.isPressed()) {
                glide.w_.a.m.a.b("aaax", "角度：" + i);
                if (i < 0) {
                    YunJinAddPop.this.tvLeftRotate.setText("左" + Math.abs(i) + "度");
                    YunJinAddPop.this.tvRightRotate.setText("右0度");
                } else if (i > 0) {
                    YunJinAddPop.this.tvRightRotate.setText("右" + i + "度");
                    YunJinAddPop.this.tvLeftRotate.setText("左0度");
                } else {
                    YunJinAddPop.this.tvLeftRotate.setText("左0度");
                    YunJinAddPop.this.tvRightRotate.setText("右0度");
                }
                if (YunJinAddPop.this.q != null) {
                    YunJinAddPop.this.q.setRotate(i);
                    YunJinAddPop yunJinAddPop = YunJinAddPop.this;
                    yunJinAddPop.M0(yunJinAddPop.q);
                }
            }
        }

        @Override // com.luxin.yichuang.view.jgg.CenterSeekBar.a
        public void b(CenterSeekBar centerSeekBar) {
        }

        @Override // com.luxin.yichuang.view.jgg.CenterSeekBar.a
        public void c(CenterSeekBar centerSeekBar) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements SeekBar.OnSeekBarChangeListener {
        public p() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (seekBar.isPressed()) {
                YunJinAddPop.this.tvYunJinAlpha.setText(i + "%");
                if (YunJinAddPop.this.q != null) {
                    YunJinAddPop.this.q.setAlpha(i);
                    if (YunJinAddPop.this.x != null) {
                        glide.w_.a.m.a.b("aaat", "editLocusAnimBean.getAlphaNeed():" + YunJinAddPop.this.q.getAlphaNeed());
                        YunJinAddPop.this.x.y0(YunJinAddPop.this.q.getAlphaNeed());
                    }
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
    public class q implements Runnable {
        public q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (YunJinAddPop.this.q != null) {
                YunJinAddPop.this.tvYunJinAnimTime.setText(YunJinAddPop.this.q.getAnimTime() + "秒");
                YunJinAddPop yunJinAddPop = YunJinAddPop.this;
                yunJinAddPop.seekBarYunJinAnimTime.setProgress((int) (yunJinAddPop.q.getAnimTime() * 10.0f));
                int zoomBl = (int) (YunJinAddPop.this.q.getZoomBl() * 100.0f);
                YunJinAddPop.this.tvYunJinZoom.setText(zoomBl + "%");
                YunJinAddPop.this.seekBarYunJinZoom.setProgress((int) ((YunJinAddPop.this.q.getZoomBl() - 1.2f) * 100.0f));
                int rotate = (int) YunJinAddPop.this.q.getRotate();
                YunJinAddPop.this.seekBarRotate.setProgress(rotate);
                YunJinAddPop.this.tvLeftRotate.setText("左0度");
                YunJinAddPop.this.tvRightRotate.setText("右0度");
                if (rotate < 0) {
                    YunJinAddPop.this.tvLeftRotate.setText("左" + Math.abs(rotate) + "度");
                } else if (rotate > 0) {
                    YunJinAddPop.this.tvRightRotate.setText("右" + rotate + "度");
                }
                YunJinAddPop yunJinAddPop2 = YunJinAddPop.this;
                yunJinAddPop2.seekBarYunJinAlpha.setProgress((int) yunJinAddPop2.q.getAlpha());
                YunJinAddPop.this.tvYunJinAlpha.setText(YunJinAddPop.this.q.getAlpha() + "%");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r implements Runnable {
        public final /* synthetic */ BgBean.locusAnimBean a;
        public final /* synthetic */ float b;

        public r(BgBean.locusAnimBean locusanimbean, float f2) {
            this.a = locusanimbean;
            this.b = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (YunJinAddPop.this.k != null) {
                YunJinAddPop.this.k.setScaleX(this.a.getZoomBl());
                YunJinAddPop.this.k.setScaleY(this.a.getZoomBl());
                YunJinAddPop.this.k.setTranslationX(this.a.getCenterX(false));
                YunJinAddPop.this.k.setTranslationY(this.a.getCenterY(false));
                YunJinAddPop.this.k.setRotation(this.b);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s implements Runnable {
        public s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            YunJinAddPop yunJinAddPop = YunJinAddPop.this;
            if (yunJinAddPop.tvYunJinName != null) {
                yunJinAddPop.lockPatternView.setSelList(new ArrayList());
                YunJinAddPop yunJinAddPop2 = YunJinAddPop.this;
                yunJinAddPop2.tvYunJinName.setText(yunJinAddPop2.r.getYunJinName());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface t {
        void a(YunJinEntity yunJinEntity);
    }

    public YunJinAddPop(Context context) {
        super(context);
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(false);
        BgBean.locusAnimBean locusanimbean = new BgBean.locusAnimBean();
        this.l = locusanimbean;
        locusanimbean.setAnimTime(0.5f);
        locusanimbean.setCenterX(0.0f);
        locusanimbean.setCenterY(0.0f);
        locusanimbean.setRotate(0.0f);
        locusanimbean.setZoomBl(1.0f);
        this.llAddView.setVisibility(0);
        this.llEditView.setVisibility(8);
        this.tvYunJinEdit.setVisibility(8);
        this.lockPatternView.setOnPatternChangeListener(new k());
        this.rgYunJinLoop.check(R.id.rb_yun_jin_loop_un);
        if (this.t) {
            this.rgYunJinLoop.check(R.id.rb_yun_jin_loop);
        }
        this.rgYunJinLoop.setOnCheckedChangeListener(new l());
        this.seekBarYunJinAnimTime.setOnSeekBarChangeListener(new m());
        this.seekBarYunJinZoom.setOnSeekBarChangeListener(new n());
        this.seekBarRotate.setOnSeekBarChangeListener(new o());
        this.seekBarYunJinAlpha.setOnSeekBarChangeListener(new p());
    }

    public static boolean B0(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public final void A0() {
        float rotate = this.l.getRotate();
        this.k.setScaleX(this.l.getZoomBl());
        this.k.setScaleY(this.l.getZoomBl());
        this.k.setTranslationX(this.l.getCenterX(false));
        this.k.setTranslationY(this.l.getCenterY(false));
        this.k.setRotation(rotate);
    }

    public void C0(long j2, DoubleClickViewGroup doubleClickViewGroup, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        float f14 = ((float) j2) / 15.0f;
        if (f14 == 0.0f) {
            f14 = 1.0f;
        }
        x0();
        j jVar = new j(j2, 15L, doubleClickViewGroup, (f8 - f2) / f14, (f9 - f3) / f14, (f10 - f4) / f14, (f11 - f5) / f14, (f12 - f6) / f14, f8, f9, f10, f11, (f13 - f7) / f14, f13);
        this.A = jVar;
        jVar.start();
    }

    public void D0(YunJinEntity yunJinEntity) {
        if (yunJinEntity == null) {
            this.s = null;
            t tVar = this.u;
            if (tVar != null) {
                tVar.a(null);
            }
            x0();
            A0();
            return;
        }
        YunJinEntity yunJinEntity2 = this.s;
        if (yunJinEntity2 != null && yunJinEntity2.getId() != null && this.s.getId().equals(yunJinEntity.getId()) && this.s.getCreateTime() == yunJinEntity.getCreateTime()) {
            this.s = null;
            t tVar2 = this.u;
            if (tVar2 != null) {
                tVar2.a(null);
            }
            x0();
            A0();
            return;
        }
        this.s = yunJinEntity;
        List<BgBean.locusAnimBean> list = (List) glide.w_.a.m.f.c().fromJson(yunJinEntity.getYunJinListJson(), new h(this).getType());
        if (this.s.getJsonType() == 1) {
            int i2 = 0;
            for (BgBean.locusAnimBean locusanimbean : list) {
                float centerX = locusanimbean.getCenterX(false);
                float centerX2 = locusanimbean.getCenterX(false);
                i2++;
                switch (i2) {
                    case 1:
                        locusanimbean.setCenterX((centerX * 3.0f) - 100.0f);
                        locusanimbean.setCenterY((centerX2 * 3.0f) - 200.0f);
                        break;
                    case 2:
                        locusanimbean.setCenterX((centerX * 3.0f) + 0.0f);
                        locusanimbean.setCenterY((centerX2 * 3.0f) - 200.0f);
                        break;
                    case 3:
                        locusanimbean.setCenterX((centerX * 3.0f) + 100.0f);
                        locusanimbean.setCenterY((centerX2 * 3.0f) - 200.0f);
                        break;
                    case 4:
                        locusanimbean.setCenterX((centerX * 3.0f) - 100.0f);
                        locusanimbean.setCenterY((centerX2 * 3.0f) + 0.0f);
                        break;
                    case 5:
                        locusanimbean.setCenterX((centerX * 3.0f) + 0.0f);
                        locusanimbean.setCenterY((centerX2 * 3.0f) + 0.0f);
                        break;
                    case 6:
                        locusanimbean.setCenterX((centerX * 3.0f) + 100.0f);
                        locusanimbean.setCenterY((centerX2 * 3.0f) + 0.0f);
                        break;
                    case 7:
                        locusanimbean.setCenterX((centerX * 3.0f) - 100.0f);
                        locusanimbean.setCenterY((centerX2 * 3.0f) + 200.0f);
                        break;
                    case 8:
                        locusanimbean.setCenterX((centerX * 3.0f) + 0.0f);
                        locusanimbean.setCenterY((centerX2 * 3.0f) + 200.0f);
                        break;
                    case 9:
                        locusanimbean.setCenterX((centerX * 3.0f) + 100.0f);
                        locusanimbean.setCenterY((centerX2 * 3.0f) + 200.0f);
                        break;
                }
            }
        }
        this.m.clear();
        this.m.addAll(list);
        List list2 = (List) glide.w_.a.m.f.c().fromJson(yunJinEntity.getYunJinSelListJson(), new i(this).getType());
        this.n.clear();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            this.n.add(this.m.get(((Integer) it.next()).intValue() - 1));
        }
        this.t = this.s.getIsOpenLoop();
        E0();
    }

    public final void E0() {
        t tVar = this.u;
        if (tVar != null) {
            tVar.a(this.s);
        }
        x0();
        float zoomBl = this.l.getZoomBl();
        float zoomBl2 = this.l.getZoomBl();
        float centerX = this.l.getCenterX(false);
        float centerY = this.l.getCenterY(false);
        float rotate = this.l.getRotate();
        float alphaNeed = this.l.getAlphaNeed();
        if (this.k != null) {
            A0();
            this.o.clear();
            glide.w_.a.m.a.b("aaat", "playYunJin_selLocusAnimBeanList:" + this.n.size());
            this.o.addAll(this.n);
            this.o.add(this.l);
            BgBean.locusAnimBean locusanimbean = this.o.get(0);
            C0(locusanimbean.getAnimTimeLong(), this.k, zoomBl, zoomBl2, centerX, centerY, rotate, alphaNeed, locusanimbean.getZoomBl(), locusanimbean.getZoomBl(), locusanimbean.getCenterX(false), locusanimbean.getCenterY(false), locusanimbean.getRotate(), locusanimbean.getAlphaNeed());
        }
    }

    public final void F0(View view) {
        switch (view.getId()) {
            case R.id.iv_yun_jin_bottom /* 2131362892 */:
                BgBean.locusAnimBean locusanimbean = this.q;
                if (locusanimbean != null) {
                    locusanimbean.setCenterY(locusanimbean.getCenterY(false) + 10.0f);
                    M0(this.q);
                    return;
                }
                return;
            case R.id.iv_yun_jin_init /* 2131362893 */:
            case R.id.iv_yun_jin_set /* 2131362896 */:
            default:
                return;
            case R.id.iv_yun_jin_left /* 2131362894 */:
                BgBean.locusAnimBean locusanimbean2 = this.q;
                if (locusanimbean2 != null) {
                    locusanimbean2.setCenterX(locusanimbean2.getCenterX(false) - 10.0f);
                    M0(this.q);
                    return;
                }
                return;
            case R.id.iv_yun_jin_right /* 2131362895 */:
                BgBean.locusAnimBean locusanimbean3 = this.q;
                if (locusanimbean3 != null) {
                    locusanimbean3.setCenterX(locusanimbean3.getCenterX(false) + 10.0f);
                    M0(this.q);
                    return;
                }
                return;
            case R.id.iv_yun_jin_top /* 2131362897 */:
                BgBean.locusAnimBean locusanimbean4 = this.q;
                if (locusanimbean4 != null) {
                    locusanimbean4.setCenterY(locusanimbean4.getCenterY(false) - 10.0f);
                    M0(this.q);
                    return;
                }
                return;
        }
    }

    public void G0(BgBean bgBean) {
        if (bgBean.getRxAlpha() < 0) {
            this.l.setAlpha(0.0f);
        } else {
            this.l.setAlpha(bgBean.getRxAlpha());
        }
    }

    public void H0(YunJinEntity yunJinEntity) {
        this.t = false;
        this.r = yunJinEntity;
        if (yunJinEntity == null) {
            YunJinEntity yunJinEntity2 = new YunJinEntity();
            this.r = yunJinEntity2;
            w0(yunJinEntity2);
            this.v = glide.w_.a.m.f.a(this.r);
            this.m.clear();
            for (int i2 = 0; i2 < 9; i2++) {
                BgBean.locusAnimBean locusanimbean = new BgBean.locusAnimBean();
                locusanimbean.setZoomBl(1.2f);
                locusanimbean.setCenterX(this.l.getCenterX(false));
                locusanimbean.setCenterY(this.l.getCenterY(false));
                locusanimbean.setAnimTime(0.5f);
                if (i2 == 0 || i2 == 3 || i2 == 6) {
                    locusanimbean.setCenterX(this.l.getCenterX(false) - 100.0f);
                }
                if (i2 == 0 || i2 == 1 || i2 == 2) {
                    locusanimbean.setCenterY(this.l.getCenterY(false) - 200.0f);
                }
                if (i2 == 2 || i2 == 5 || i2 == 8) {
                    locusanimbean.setCenterX(this.l.getCenterX(false) + 100.0f);
                }
                if (i2 == 6 || i2 == 7 || i2 == 8) {
                    locusanimbean.setCenterY(this.l.getCenterY(false) + 200.0f);
                }
                this.m.add(locusanimbean);
            }
            this.tvYunJinName.post(new s());
        } else {
            this.v = glide.w_.a.m.f.a(yunJinEntity);
            List list = (List) glide.w_.a.m.f.c().fromJson(yunJinEntity.getYunJinListJson(), new a(this).getType());
            this.m.clear();
            this.m.addAll(list);
            List list2 = (List) glide.w_.a.m.f.c().fromJson(yunJinEntity.getYunJinSelListJson(), new b(this).getType());
            this.t = yunJinEntity.getIsOpenLoop();
            this.tvYunJinName.post(new c(list2));
        }
        this.rgYunJinLoop.check(R.id.rb_yun_jin_loop_un);
        if (this.t) {
            this.rgYunJinLoop.check(R.id.rb_yun_jin_loop);
        }
    }

    public void I0(DoubleClickViewGroup doubleClickViewGroup) {
        this.k = doubleClickViewGroup;
    }

    public void J0(t tVar) {
        this.u = tVar;
    }

    public final void K0(int i2) {
        int i3;
        if (i2 == -1) {
            this.tvYunJinEdit.setVisibility(8);
            return;
        }
        this.w = i2;
        this.tvEditIndex.setText("正在编辑" + i2 + "号点位");
        int i4 = 0;
        while (true) {
            if (i4 >= this.p.size()) {
                break;
            }
            if (this.p.get(i4).intValue() != i2) {
                i4++;
            } else if (i4 >= 1) {
                i3 = this.p.get(i4 - 1).intValue();
            }
        }
        i3 = 0;
        this.tvEditSpeed.setText(i3 + "到" + i2 + "的速度");
        if (i3 == 0) {
            this.tvEditSpeed.setText("初始到" + i2 + "的速度");
        }
        BgBean.locusAnimBean locusanimbean = this.m.get(i2 - 1);
        this.q = locusanimbean;
        M0(locusanimbean);
        this.s = null;
        t tVar = this.u;
        if (tVar != null) {
            tVar.a(null);
        }
        this.tvYunJinEdit.setVisibility(0);
        this.tvYunJinEdit.post(new q());
    }

    public void L0(LSOSegmentLiveTest lSOSegmentLiveTest) {
        if (lSOSegmentLiveTest != null) {
            this.x = lSOSegmentLiveTest.getCameraLayer();
        }
    }

    public void M0(BgBean.locusAnimBean locusanimbean) {
        x0();
        this.k.post(new r(locusanimbean, locusanimbean.getRotate()));
    }

    public View b() {
        View e2 = e(R.layout.pop_yun_jin_add);
        ButterKnife.bind(this, e2);
        return e2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0009. Please report as an issue. */
    @OnClick({2131362404, R.id.tv_yun_jin_name, R.id.tv_yun_jin_edit, R.id.ll_yl, R.id.ll_yun_jin_save, R.id.iv_yun_jin_init, R.id.tv_last_point, R.id.tv_next_point, R.id.iv_back_add, R.id.tv_yun_jin_delete_point, R.id.tv_yun_jin_anim_time_set})
    public void onClick(View view) {
        int i2 = 0;
        switch (view.getId()) {
            case R.id.iv_back_add /* 2131362369 */:
                this.llAddView.setVisibility(0);
                this.llEditView.setVisibility(8);
                return;
            case 2131362404:
                this.r.setIsOpenLoop(this.t);
                this.r.setYunJinListJson(glide.w_.a.m.f.a(this.m));
                this.r.setYunJinSelListJson(glide.w_.a.m.f.a(this.p));
                if (this.p.size() <= 0 || TextUtils.equals(this.v, glide.w_.a.m.f.a(this.r))) {
                    A0();
                    f();
                    return;
                }
                TipPop tipPop = new TipPop(i());
                tipPop.l0("是否保存已编辑的内容？");
                tipPop.i0("保存");
                tipPop.j0("退出");
                tipPop.p0(new e());
                tipPop.a0();
                return;
            case R.id.iv_yun_jin_init /* 2131362893 */:
                BgBean.locusAnimBean locusanimbean = this.q;
                if (locusanimbean != null) {
                    locusanimbean.setAnimTime(0.5f);
                    this.q.setZoomBl(1.2f);
                    this.q.setCenterX(0.0f);
                    this.q.setCenterY(0.0f);
                    this.q.setRotate(0.0f);
                    this.q.setAlpha(0.0f);
                    m1 m1Var = this.x;
                    if (m1Var != null) {
                        m1Var.y0(this.q.getAlphaNeed());
                    }
                    M0(this.q);
                    this.tvYunJinAnimTime.setText(this.q.getAnimTime() + "秒");
                    this.seekBarYunJinAnimTime.setProgress((int) (this.q.getAnimTime() * 10.0f));
                    int zoomBl = (int) (this.q.getZoomBl() * 100.0f);
                    this.tvYunJinZoom.setText(zoomBl + "%");
                    this.seekBarYunJinZoom.setProgress((int) ((this.q.getZoomBl() - 1.2f) * 100.0f));
                    int rotate = (int) this.q.getRotate();
                    this.seekBarRotate.setProgress(rotate);
                    this.tvLeftRotate.setText("左0度");
                    this.tvRightRotate.setText("右0度");
                    if (rotate < 0) {
                        this.tvLeftRotate.setText("左" + Math.abs(rotate) + "度");
                    } else if (rotate > 0) {
                        this.tvRightRotate.setText("右" + rotate + "度");
                    }
                    this.seekBarYunJinAlpha.setProgress((int) this.q.getAlpha());
                    this.tvYunJinAlpha.setText(this.q.getAlpha() + "%");
                    return;
                }
                return;
            case R.id.ll_yl /* 2131363538 */:
                this.s = this.r;
                E0();
                return;
            case R.id.ll_yun_jin_save /* 2131363541 */:
                if (this.r.getId() == null) {
                    YunJinEntity yunJinEntity = new YunJinEntity();
                    yunJinEntity.setYunJinName(this.r.getYunJinName());
                    yunJinEntity.setIsOpenLoop(this.t);
                    yunJinEntity.setYunJinListJson(glide.w_.a.m.f.a(this.m));
                    yunJinEntity.setYunJinSelListJson(glide.w_.a.m.f.a(this.p));
                    yunJinEntity.setCreateTime(System.currentTimeMillis());
                    List<YunJinEntity> i3 = v.e().i();
                    yunJinEntity.setPx(i3.size() > 0 ? 1 + i3.get(i3.size() - 1).getPx() : 1);
                    v.e().g(yunJinEntity);
                } else {
                    this.r.setIsOpenLoop(this.t);
                    this.r.setYunJinListJson(glide.w_.a.m.f.a(this.m));
                    this.r.setYunJinSelListJson(glide.w_.a.m.f.a(this.p));
                    v.e().j(this.r);
                }
                A0();
                f();
                return;
            case R.id.tv_last_point /* 2131364961 */:
                while (i2 < this.p.size()) {
                    if (this.p.get(i2).intValue() == this.w) {
                        if (i2 < 1) {
                            glide.w_.a.m.b.f("当前已经是第一个点了");
                            return;
                        }
                        int intValue = this.p.get(i2 - 1).intValue();
                        K0(intValue);
                        this.lockPatternView.setPoint(intValue);
                        return;
                    }
                    i2++;
                }
                return;
            case R.id.tv_next_point /* 2131365065 */:
                while (i2 < this.p.size()) {
                    if (this.p.get(i2).intValue() == this.w) {
                        if (i2 > this.p.size() - 2) {
                            glide.w_.a.m.b.f("当前已经是最后一个点了");
                            return;
                        }
                        int intValue2 = this.p.get(i2 + 1).intValue();
                        K0(intValue2);
                        this.lockPatternView.setPoint(intValue2);
                        return;
                    }
                    i2++;
                }
                return;
            case R.id.tv_yun_jin_anim_time_set /* 2131365678 */:
                LocusSetTimeDialog locusSetTimeDialog = new LocusSetTimeDialog(i());
                locusSetTimeDialog.h(4);
                locusSetTimeDialog.g(new d());
                locusSetTimeDialog.show();
                BgBean.locusAnimBean locusanimbean2 = this.q;
                if (locusanimbean2 != null) {
                    float animTime = locusanimbean2.getAnimTime();
                    if (animTime < 1.0f) {
                        locusSetTimeDialog.m(String.valueOf(animTime));
                    } else {
                        locusSetTimeDialog.m(String.valueOf((int) animTime));
                    }
                }
                locusSetTimeDialog.n("运镜动画时间修改");
                locusSetTimeDialog.i("请输入运镜动画时长");
                return;
            case R.id.tv_yun_jin_delete_point /* 2131365680 */:
                if (this.p.size() <= 2) {
                    this.p.clear();
                } else {
                    this.p.remove(Integer.valueOf(this.w));
                }
                this.lockPatternView.d();
                this.lockPatternView.setSelList(this.p);
                A0();
                this.llAddView.setVisibility(0);
                this.llEditView.setVisibility(8);
                return;
            case R.id.tv_yun_jin_edit /* 2131365681 */:
                this.s = null;
                t tVar = this.u;
                if (tVar != null) {
                    tVar.a(null);
                }
                x0();
                this.llAddView.setVisibility(8);
                this.llEditView.setVisibility(0);
                return;
            case R.id.tv_yun_jin_name /* 2131365683 */:
                InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(i());
                inputMarqueeDialog.h(new f(inputMarqueeDialog));
                inputMarqueeDialog.show();
                inputMarqueeDialog.s("改名字");
                inputMarqueeDialog.m(this.r.getYunJinName());
                inputMarqueeDialog.k("请输入运镜名称");
                inputMarqueeDialog.j();
                return;
            default:
                return;
        }
    }

    public void onDismiss() {
        super.onDismiss();
        y0();
    }

    @OnTouch({R.id.iv_yun_jin_top, R.id.iv_yun_jin_bottom, R.id.iv_yun_jin_left, R.id.iv_yun_jin_right})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            e0.a(view.getContext(), 90);
            y0();
            Timer timer = new Timer();
            this.z = timer;
            timer.schedule(new g(view), 200L);
            F0(view);
        } else if (action == 1 || action == 3) {
            y0();
        }
        return true;
    }

    public final void w0(YunJinEntity yunJinEntity) {
        String yunJinName = yunJinEntity.getYunJinName();
        if (TextUtils.isEmpty(yunJinName)) {
            yunJinName = "自定义运镜";
            yunJinEntity.setYunJinName("自定义运镜");
        }
        Iterator<YunJinEntity> it = v.e().i().iterator();
        while (it.hasNext()) {
            if (yunJinName.equals(it.next().getYunJinName())) {
                char[] charArray = yunJinName.toCharArray();
                StringBuilder sb = new StringBuilder();
                for (int length = charArray.length - 1; length >= 0; length--) {
                    char c2 = charArray[length];
                    if (!B0(String.valueOf(c2))) {
                        break;
                    }
                    sb.append(c2);
                }
                if (TextUtils.isEmpty(sb.toString())) {
                    yunJinEntity.setYunJinName(yunJinName + "1");
                } else {
                    String sb2 = sb.reverse().toString();
                    yunJinEntity.setYunJinName(yunJinName.replace(sb2, "") + (Integer.parseInt(sb2) + 1));
                }
                w0(yunJinEntity);
                return;
            }
        }
    }

    public void x0() {
        CountDownTimer countDownTimer = this.A;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.A = null;
        }
    }

    public final void y0() {
        Timer timer = this.y;
        if (timer != null) {
            timer.cancel();
            this.y = null;
        }
        Timer timer2 = this.z;
        if (timer2 != null) {
            timer2.cancel();
            this.z = null;
        }
    }

    public void z0() {
        this.lockPatternView.d();
        this.p.clear();
        this.lockPatternView.setSelList(this.p);
    }
}

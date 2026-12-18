package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import glide.r_.a.n.g.s;
import glide.w_.a.m.j;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZtBfDaoChuActivity extends BaseActivity {

    @BindView(R.id.fl_bf_ing2)
    public FrameLayout flBfIng2;

    @BindView(R.id.iv_bf_ing1)
    public ImageView ivBfIng1;

    @BindView(R.id.iv_bf_ing2)
    public ImageView ivBfIng2;
    public CountDownTimer j;
    public String k;

    @BindView(R.id.ll_bf_fail)
    public LinearLayout llBfFail;

    @BindView(R.id.ll_bf_success)
    public LinearLayout llBfSuccess;

    @BindView(R.id.ll_zt_bf_ing)
    public LinearLayout llZtBfIng;
    public String m;
    public String n;
    public float o;
    public n.a.a.e.a p;
    public n.a.a.a.c q;
    public boolean r;
    public List<Integer> s;
    public List<TemplateEntity> t;

    @BindView(R.id.tv_bf_file_name)
    public TextView tvBfFileName;

    @BindView(R.id.tv_bf_file_path)
    public TextView tvBfFilePath;

    @BindView(R.id.tv_bf_ing_tip)
    public TextView tvBfIngTip;

    @BindView(R.id.tv_bf_progress)
    public TextView tvBfProgress;

    @BindView(R.id.tv_cancel_bf)
    public TextView tvCancelBf;

    @BindView(R.id.tv_start_bf)
    public TextView tvStartBf;

    @BindView(R.id.tv_zt_num)
    public TextView tvZtNum;

    @BindView(R.id.tv_zt_size)
    public TextView tvZtSize;
    public final List<String> g = new ArrayList();
    public final List<String> h = new ArrayList();
    public final Map<String, String> i = new HashMap();
    public int l = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends Thread {

        /* renamed from: com.luxin.yichuang.ui.act.ZtBfDaoChuActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0094a extends TypeToken<List<BgBean>> {
            public C0094a(a aVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public final /* synthetic */ long a;

            public b(long j) {
                this.a = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                TextView textView = ZtBfDaoChuActivity.this.tvZtSize;
                if (textView != null) {
                    textView.setText(glide.w_.a.m.e.a(this.a));
                }
            }
        }

        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0099  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00d8  */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r12 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Android/data/"
                r0.append(r1)
                com.luxin.yichuang.ui.act.ZtBfDaoChuActivity r1 = com.luxin.yichuang.ui.act.ZtBfDaoChuActivity.this
                java.lang.String r1 = r1.getPackageName()
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                com.luxin.yichuang.ui.act.ZtBfDaoChuActivity r3 = com.luxin.yichuang.ui.act.ZtBfDaoChuActivity.this
                java.util.List r3 = com.luxin.yichuang.ui.act.ZtBfDaoChuActivity.F(r3)
                java.util.Iterator r3 = r3.iterator()
                r4 = 0
            L2d:
                boolean r6 = r3.hasNext()
                if (r6 == 0) goto L10d
                java.lang.Object r6 = r3.next()
                com.luxin.yichuang.template.db.entity.TemplateEntity r6 = (com.luxin.yichuang.template.db.entity.TemplateEntity) r6
                com.google.gson.Gson r7 = glide.w_.a.m.f.c()
                java.lang.String r6 = r6.getBgBeanJson()
                com.luxin.yichuang.ui.act.ZtBfDaoChuActivity$a$a r8 = new com.luxin.yichuang.ui.act.ZtBfDaoChuActivity$a$a
                r8.<init>(r12)
                java.lang.reflect.Type r8 = r8.getType()
                java.lang.Object r6 = r7.fromJson(r6, r8)
                java.util.List r6 = (java.util.List) r6
                java.util.Iterator r6 = r6.iterator()
            L54:
                boolean r7 = r6.hasNext()
                if (r7 == 0) goto L2d
                java.lang.Object r7 = r6.next()
                com.luxin.yichuang.template.db.entity.BgBean r7 = (com.luxin.yichuang.template.db.entity.BgBean) r7
                java.lang.String r8 = r7.getBgPath()
                boolean r9 = r1.contains(r8)
                if (r9 != 0) goto L78
                r1.add(r8)
                java.io.File r9 = new java.io.File
                r9.<init>(r8)
                long r8 = r9.length()
            L76:
                long r4 = r4 + r8
                goto L8b
            L78:
                boolean r9 = r8.contains(r0)
                if (r9 != 0) goto L8b
                r1.add(r8)
                java.io.File r9 = new java.io.File
                r9.<init>(r8)
                long r8 = r9.length()
                goto L76
            L8b:
                java.util.List r8 = r7.getProductBeanList()
                java.util.Iterator r8 = r8.iterator()
            L93:
                boolean r9 = r8.hasNext()
                if (r9 == 0) goto Lca
                java.lang.Object r9 = r8.next()
                com.luxin.yichuang.template.db.entity.BgBean$ProductBean r9 = (com.luxin.yichuang.template.db.entity.BgBean.ProductBean) r9
                java.lang.String r9 = r9.getProductPath()
                boolean r10 = r1.contains(r9)
                if (r10 != 0) goto Lb7
                r1.add(r9)
                java.io.File r10 = new java.io.File
                r10.<init>(r9)
                long r9 = r10.length()
            Lb5:
                long r4 = r4 + r9
                goto L93
            Lb7:
                boolean r10 = r9.contains(r0)
                if (r10 != 0) goto L93
                r1.add(r9)
                java.io.File r10 = new java.io.File
                r10.<init>(r9)
                long r9 = r10.length()
                goto Lb5
            Lca:
                java.util.List r7 = r7.getRelevancePendantBeanList()
                java.util.Iterator r7 = r7.iterator()
            Ld2:
                boolean r8 = r7.hasNext()
                if (r8 == 0) goto L54
                java.lang.Object r8 = r7.next()
                com.luxin.yichuang.template.db.entity.BgBean$RelevancePendantBean r8 = (com.luxin.yichuang.template.db.entity.BgBean.RelevancePendantBean) r8
                glide.r_.a.n.g.n r9 = glide.r_.a.n.g.n.c()
                long r10 = r8.getId()
                com.luxin.yichuang.template.db.entity.PendantCustomEntity r9 = r9.i(r10)
                if (r9 == 0) goto Lf5
                boolean r10 = r2.contains(r9)
                if (r10 != 0) goto Lf5
                r2.add(r9)
            Lf5:
                java.lang.String r8 = r8.getPendantBgPath()
                boolean r9 = r1.contains(r8)
                if (r9 != 0) goto Ld2
                r1.add(r8)
                java.io.File r9 = new java.io.File
                r9.<init>(r8)
                long r8 = r9.length()
                long r4 = r4 + r8
                goto Ld2
            L10d:
                com.luxin.yichuang.ui.act.ZtBfDaoChuActivity r0 = com.luxin.yichuang.ui.act.ZtBfDaoChuActivity.this
                r0.o()
                com.luxin.yichuang.ui.act.ZtBfDaoChuActivity r0 = com.luxin.yichuang.ui.act.ZtBfDaoChuActivity.this
                com.luxin.yichuang.ui.act.ZtBfDaoChuActivity$a$b r1 = new com.luxin.yichuang.ui.act.ZtBfDaoChuActivity$a$b
                r1.<init>(r4)
                r0.runOnUiThread(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.ZtBfDaoChuActivity.a.run():void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends CountDownTimer {
        public b(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (ZtBfDaoChuActivity.this.j != null) {
                ZtBfDaoChuActivity.this.j = null;
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            int i = (int) (ZtBfDaoChuActivity.this.o * 100.0f);
            if (i >= 100) {
                if (ZtBfDaoChuActivity.this.p != null) {
                    ZtBfDaoChuActivity.this.tvBfProgress.setText(String.valueOf(ZtBfDaoChuActivity.this.p.d()));
                    return;
                }
                return;
            }
            ZtBfDaoChuActivity.this.tvBfProgress.setText(String.valueOf(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends Thread {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(c cVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends TypeToken<List<Long>> {
            public b(c cVar) {
            }
        }

        /* renamed from: com.luxin.yichuang.ui.act.ZtBfDaoChuActivity$c$c, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0095c implements Runnable {
            public RunnableC0095c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ZtBfDaoChuActivity.this.tvBfProgress.setText("0");
                ZtBfDaoChuActivity.this.tvBfIngTip.setText("正在压缩导出的数据...");
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LinearLayout linearLayout = ZtBfDaoChuActivity.this.llZtBfIng;
                if (linearLayout == null) {
                    return;
                }
                linearLayout.setVisibility(8);
                ZtBfDaoChuActivity.this.flBfIng2.setVisibility(8);
                ZtBfDaoChuActivity.this.llBfSuccess.setVisibility(0);
                ZtBfDaoChuActivity.this.llBfFail.setVisibility(8);
                ZtBfDaoChuActivity.this.tvBfFileName.setText(ZtBfDaoChuActivity.this.k + ".zip");
                ZtBfDaoChuActivity.this.tvBfFilePath.setText(ZtBfDaoChuActivity.this.e0() + ".zip");
            }
        }

        public c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x01f9  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0355  */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 1995
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.ZtBfDaoChuActivity.c.run():void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LinearLayout linearLayout = ZtBfDaoChuActivity.this.llZtBfIng;
            if (linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(8);
            ZtBfDaoChuActivity.this.llBfSuccess.setVisibility(8);
            ZtBfDaoChuActivity.this.llBfFail.setVisibility(0);
            glide.w_.a.m.b.f("数据导出失败");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements FileFilter {
        public e(ZtBfDaoChuActivity ztBfDaoChuActivity) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.isHidden();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements glide.w_.a.i.b.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends Thread {
            public a() {
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                ZtBfDaoChuActivity.this.c0();
                ZtBfDaoChuActivity.this.o();
                ZtBfDaoChuActivity.this.finish();
            }
        }

        public f() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            ZtBfDaoChuActivity.this.r = true;
            ZtBfDaoChuActivity.this.C("正在停止备份，请稍后...");
            new a().start();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    public static void h0(Activity activity, ArrayList<Integer> arrayList) {
        Intent intent = new Intent(activity, (Class<?>) ZtBfDaoChuActivity.class);
        intent.putIntegerArrayListExtra("selZtList", arrayList);
        activity.startActivity(intent);
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z() {
        if (this.flBfIng2.getVisibility() == 0) {
            l();
            TipPop tipPop = new TipPop(this);
            tipPop.p0(new f());
            tipPop.l0("当前正在备份，是否停止备份并退出？");
            tipPop.i0("停止");
            tipPop.a0();
            return;
        }
        finish();
    }

    public final void a0() {
        CountDownTimer countDownTimer = this.j;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.j = null;
        }
    }

    public final void b0() {
        glide.w_.a.m.a.b("aaae", "开始导出");
        this.r = false;
        this.llZtBfIng.setVisibility(0);
        this.ivBfIng1.setVisibility(8);
        this.flBfIng2.setVisibility(0);
        this.tvStartBf.setVisibility(8);
        this.tvCancelBf.setVisibility(0);
        this.llBfSuccess.setVisibility(8);
        this.llBfFail.setVisibility(8);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(1000L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.ivBfIng2.setAnimation(rotateAnimation);
        this.i.clear();
        this.g.clear();
        this.h.clear();
        this.o = 0.0f;
        this.l = 0;
        this.k = "主题备份_易创_" + j.i(System.currentTimeMillis());
        f0();
        this.tvZtNum.setText("共" + this.t.size() + "个主题");
        this.tvBfIngTip.setText("正在导出主题数据...");
        a0();
        this.j = new b(3600000L, 1000L).start();
        new c().start();
    }

    public void c0() {
        a0();
        if (this.q != null) {
            try {
                this.q = null;
                n.a.a.e.a aVar = this.p;
                if (aVar != null) {
                    aVar.a();
                    this.p = null;
                }
                glide.w_.a.m.e.e(e0());
                glide.w_.a.m.e.e(e0() + ".zip");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d0() {
        runOnUiThread(new d());
    }

    public String e0() {
        return (Environment.getExternalStorageDirectory().getAbsolutePath() + "/Download") + "/直播魔盒/主题备份/" + this.k;
    }

    public final void f0() {
        File[] listFiles = new File((Environment.getExternalStorageDirectory().getAbsolutePath() + "/Download") + "/直播魔盒/主题备份/").listFiles(new e(this));
        if (listFiles != null) {
            int length = listFiles.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                File file = listFiles[i];
                glide.w_.a.m.a.b("aaae", "FileName:" + glide.w_.a.m.e.j(file.getPath()));
                if (TextUtils.equals(glide.w_.a.m.e.j(file.getPath()), this.k)) {
                    this.l++;
                    this.k = ("主题备份_易创_" + j.i(System.currentTimeMillis())) + "_" + this.l;
                    f0();
                    break;
                }
                i++;
            }
        }
        glide.w_.a.m.a.b("aaae", "bfFileName:" + this.k);
    }

    public void g0() {
        C("正在扫描数据，请稍后...");
        List<TemplateEntity> o = s.i().o();
        this.t = new ArrayList();
        for (Integer num : this.s) {
            for (TemplateEntity templateEntity : o) {
                if (templateEntity.getId().longValue() == num.intValue()) {
                    this.t.add(templateEntity);
                }
            }
        }
        this.tvZtNum.setText("共" + this.t.size() + "个主题");
        new a().start();
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.zt_bf_dao_chu_activity;
    }

    public void onBackPressed() {
        Z();
    }

    @OnClick({R.id.tv_start_bf, R.id.tv_cancel_bf, R.id.tv_again_bf, R.id.fl_bf_copy_path})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.fl_bf_copy_path /* 2131362146 */:
                glide.w_.a.m.c.b(e0());
                return;
            case R.id.tv_again_bf /* 2131364304 */:
            case R.id.tv_start_bf /* 2131365410 */:
                b0();
                return;
            case R.id.tv_cancel_bf /* 2131364581 */:
                c0();
                this.r = true;
                this.llZtBfIng.setVisibility(0);
                this.ivBfIng1.setVisibility(0);
                this.flBfIng2.setVisibility(8);
                this.tvStartBf.setVisibility(0);
                this.tvCancelBf.setVisibility(8);
                this.llBfSuccess.setVisibility(8);
                this.llBfFail.setVisibility(8);
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        a0();
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        getWindow().addFlags(128);
        this.e.setTitle("主题场景备份");
        this.e.a();
        this.llZtBfIng.setVisibility(0);
        this.ivBfIng1.setVisibility(0);
        this.flBfIng2.setVisibility(8);
        this.tvStartBf.setVisibility(0);
        this.tvCancelBf.setVisibility(8);
        this.llBfFail.setVisibility(8);
        this.llBfSuccess.setVisibility(8);
        y(200);
        g0();
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        ArrayList<Integer> integerArrayListExtra = intent.getIntegerArrayListExtra("selZtList");
        this.s = integerArrayListExtra;
        if (integerArrayListExtra == null) {
            this.s = new ArrayList();
        }
        glide.w_.a.m.a.b("aaae", "selZtList.size():" + this.s.size());
    }
}

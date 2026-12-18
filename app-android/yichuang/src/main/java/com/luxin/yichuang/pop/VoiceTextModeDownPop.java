package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.six.common.base.BaseActivity;
import glide.r_.a.p.a0;
import glide.w_.a.f.h_.l;
import glide.w_.a.f.h_.m;
import java.io.File;
import java.math.BigDecimal;
import java.util.Timer;
import java.util.TimerTask;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VoiceTextModeDownPop extends BasePopupWindow {
    public final String k;
    public final String l;

    @BindView(R.id.ll_down_info)
    public LinearLayout llDownInfo;

    @BindView(R.id.ll_down_ing)
    public LinearLayout llDownIng;
    public final String m;
    public final String n;
    public int o;
    public int p;
    public long q;
    public boolean r;
    public f s;

    @BindView(R.id.tv_download)
    public TextView tvDownload;

    @BindView(R.id.tv_jd)
    public TextView tvJd;

    @BindView(2131365215)
    public TextView tvProgress;

    @BindView(R.id.view_progress)
    public View viewProgress;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            VoiceTextModeDownPop.this.llDownIng.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            VoiceTextModeDownPop voiceTextModeDownPop = VoiceTextModeDownPop.this;
            voiceTextModeDownPop.o = voiceTextModeDownPop.llDownIng.getWidth();
            glide.t_.a.f.b("viewProgressWidth:" + VoiceTextModeDownPop.this.o);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends l {
        public final /* synthetic */ String a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends Thread {
            public a() {
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                b bVar = b.this;
                glide.w_.a.m.e.A(bVar.a, VoiceTextModeDownPop.this.m);
                VoiceTextModeDownPop voiceTextModeDownPop = VoiceTextModeDownPop.this;
                voiceTextModeDownPop.r0(voiceTextModeDownPop.m, VoiceTextModeDownPop.this.n);
            }
        }

        public b(String str) {
            this.a = str;
        }

        public void onComplete() {
            VoiceTextModeDownPop voiceTextModeDownPop = VoiceTextModeDownPop.this;
            if (voiceTextModeDownPop.tvJd == null) {
                return;
            }
            voiceTextModeDownPop.r = false;
            if (!glide.w_.a.m.e.r(this.a)) {
                glide.w_.a.m.b.f("下载失败");
                return;
            }
            glide.w_.a.m.b.f("下载成功");
            glide.w_.a.m.a.b("aaxx", "AppToastUtils.isMainThread():" + glide.w_.a.m.b.d());
            VoiceTextModeDownPop.this.llDownIng.setVisibility(8);
            new a().start();
        }

        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            if (VoiceTextModeDownPop.this.tvJd == null) {
                return;
            }
            glide.t_.a.f.b("onFail:" + th);
            if (!a0.a(VoiceTextModeDownPop.this.i())) {
                glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
            }
            VoiceTextModeDownPop.this.r = false;
            VoiceTextModeDownPop.this.tvDownload.setText("继续下载");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (VoiceTextModeDownPop.this.tvJd == null || eVar.c() <= 0) {
                return;
            }
            VoiceTextModeDownPop.this.r = true;
            if (System.currentTimeMillis() - VoiceTextModeDownPop.this.q > 100) {
                VoiceTextModeDownPop.this.q = System.currentTimeMillis();
                String a2 = glide.w_.a.m.e.a(eVar.c());
                String a3 = glide.w_.a.m.e.a(eVar.b());
                VoiceTextModeDownPop.this.p = (int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d);
                VoiceTextModeDownPop.this.tvJd.setText(a3 + "/" + a2);
                if (VoiceTextModeDownPop.this.o == 0 || VoiceTextModeDownPop.this.p == 0) {
                    return;
                }
                int i = (VoiceTextModeDownPop.this.o * VoiceTextModeDownPop.this.p) / 100;
                VoiceTextModeDownPop.this.tvProgress.setText(VoiceTextModeDownPop.this.p + "%");
                if (i >= VoiceTextModeDownPop.this.o) {
                    VoiceTextModeDownPop.this.viewProgress.getLayoutParams().width = -1;
                } else {
                    VoiceTextModeDownPop.this.viewProgress.getLayoutParams().width = i;
                }
                VoiceTextModeDownPop.this.viewProgress.requestLayout();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TimerTask {
        public final /* synthetic */ n.a.a.a.c a;
        public final /* synthetic */ BaseActivity b;

        public c(VoiceTextModeDownPop voiceTextModeDownPop, n.a.a.a.c cVar, BaseActivity baseActivity) {
            this.a = cVar;
            this.b = baseActivity;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int d = this.a.h().d();
            glide.w_.a.m.a.b("aaae", "模型解压中_进度：" + d);
            this.b.C("模型解压中，当前进度：" + d + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public final /* synthetic */ BaseActivity a;

        public d(BaseActivity baseActivity) {
            this.a = baseActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            glide.w_.a.m.b.f("模型解压完成");
            this.a.o();
            if (VoiceTextModeDownPop.this.s != null) {
                VoiceTextModeDownPop.this.s.c();
            }
            VoiceTextModeDownPop.this.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements Runnable {
        public final /* synthetic */ BaseActivity a;

        public e(BaseActivity baseActivity) {
            this.a = baseActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            glide.w_.a.m.b.f("模型解压失败！");
            this.a.o();
            VoiceTextModeDownPop.this.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface f {
        void a();

        void b();

        void c();
    }

    public VoiceTextModeDownPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(false);
        Q(context.getResources().getColor(2131099698));
        this.llDownInfo.setVisibility(0);
        this.llDownIng.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        sb.append(i().getFilesDir().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20");
        glide.w_.a.m.e.r(sb.toString());
        this.k = "http://sucai.ycxj.top/orther/adminupload/sherpa-onnx-streaming-zipformer-bilingual.zip";
        String absolutePath = i().getExternalFilesDir("mode").getAbsolutePath();
        String str2 = absolutePath + str + "mode.temp";
        this.l = str2;
        String str3 = absolutePath + str + "mode.zip";
        this.m = str3;
        this.n = i().getFilesDir().getAbsolutePath();
        if (!glide.w_.a.m.e.q(str2) && !glide.w_.a.m.e.q(str3)) {
            this.tvDownload.setText("立即下载");
            return;
        }
        File file = new File(str2);
        if (file.exists()) {
            this.p = (int) (new BigDecimal(file.length()).divide(new BigDecimal(186646528), 2, 4).doubleValue() * 100.0d);
            file.length();
            this.tvDownload.setText("继续下载");
        }
    }

    public View b() {
        View e2 = e(R.layout.pop_voice_text_mode_down);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public void f() {
        if (this.r) {
            m.j().f();
        }
        super.f();
    }

    @OnClick({R.id.tv_download, 2131364579, R.id.tv_cancel_download})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364579 || id == 2131364582) {
            f fVar = this.s;
            if (fVar != null) {
                fVar.b();
            }
            f();
            return;
        }
        if (id != 2131364742) {
            return;
        }
        p0(this.l, this.k);
        f fVar2 = this.s;
        if (fVar2 != null) {
            fVar2.a();
        }
    }

    public final void p0(String str, String str2) {
        glide.w_.a.m.a.b("aaat", "downloadUri:" + str2);
        this.llDownInfo.setVisibility(8);
        this.llDownIng.setVisibility(0);
        this.llDownIng.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        System.currentTimeMillis();
        this.q = 0L;
        this.r = true;
        m.j().s(file);
        m.j().r(str2, new b(str));
    }

    public void q0(f fVar) {
        this.s = fVar;
    }

    public final void r0(String str, String str2) {
        BaseActivity baseActivity = (BaseActivity) i();
        if (!glide.w_.a.m.e.q(str)) {
            return;
        }
        baseActivity.y(200);
        baseActivity.C("模型解压中，当前进度：0%");
        Timer timer = null;
        try {
            n.a.a.a.c cVar = new n.a.a.a.c(str);
            cVar.j("UTF-8");
            Timer timer2 = new Timer();
            try {
                timer2.schedule(new c(this, cVar, baseActivity), 0L, 500L);
                cVar.f(str2);
                timer2.cancel();
                glide.w_.a.m.e.e(str);
                if (this.tvDownload == null) {
                    return;
                }
                baseActivity.m().post(new d(baseActivity));
            } catch (Exception e2) {
                e = e2;
                timer = timer2;
                e.printStackTrace();
                if (timer != null) {
                    timer.cancel();
                }
                glide.w_.a.m.e.e(str2);
                if (this.tvDownload == null) {
                    return;
                }
                baseActivity.m().post(new e(baseActivity));
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}

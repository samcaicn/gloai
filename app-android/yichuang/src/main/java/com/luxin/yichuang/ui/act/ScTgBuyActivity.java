package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import butterknife.BindView;
import butterknife.OnClick;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.TgCjDetailsBean;
import com.luxin.yichuang.bean.TgGjDetailsBean;
import com.luxin.yichuang.net.requestBean.TdzZtRequest;
import com.luxin.yichuang.pop.DownloadThemeScenePop;
import com.luxin.yichuang.pop.PendantIsAddPop;
import com.luxin.yichuang.pop.TgScBuyPop;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.template.db.entity.ThemeEntity;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import com.six.nicevideoplayer.NiceTextureView;
import glide.r_.a.p.a0;
import glide.r_.a.p.z;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import tv.danmaku.ijk.media.player.AndroidMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgBuyActivity extends BaseActivity {
    public String A;
    public int B;

    @BindView(R.id.card_view)
    public CardView cardView;

    @BindView(R.id.fl_up_user_info)
    public FrameLayout flUpUserInfo;
    public IMediaPlayer g;
    public boolean h;
    public Timer i;

    @BindView(R.id.iv_cover)
    public ImageView ivCover;

    @BindView(R.id.iv_play_or_stop)
    public ImageView ivPlayOrStop;

    @BindView(R.id.iv_shui_yin)
    public ImageView ivShuiYin;

    @BindView(R.id.iv_tg_user_head)
    public ImageView ivTgUserHead;
    public boolean j;
    public boolean k;
    public NiceTextureView l;

    @BindView(R.id.ll_tg_sc_price)
    public LinearLayout llTgScPrice;
    public SurfaceTexture m;
    public Surface n;
    public Runnable o;
    public String p;
    public long q;
    public int r;

    @BindView(R.id.rl_surface)
    public RelativeLayout rlSurface;
    public int s;

    @BindView(R.id.seek_bar)
    public SeekBar seekBarTime;
    public LiveThemeBean t;

    @BindView(R.id.tv_buy)
    public TextView tvBuy;

    @BindView(R.id.tv_buy_end_tip)
    public TextView tvBuyEndTip;

    @BindView(R.id.tv_tg_sc_ms)
    public TextView tvTgScMs;

    @BindView(R.id.tv_tg_sc_ms_type)
    public TextView tvTgScMsType;

    @BindView(R.id.tv_tg_sc_name)
    public TextView tvTgScName;

    @BindView(R.id.tv_tg_sc_price)
    public TextView tvTgScPrice;

    @BindView(R.id.tv_tg_sc_size)
    public TextView tvTgScSize;

    @BindView(R.id.tv_tg_sc_time_size)
    public TextView tvTgScTimeSize;

    @BindView(R.id.tv_tg_sc_type)
    public TextView tvTgScType;

    @BindView(R.id.tv_tg_time)
    public TextView tvTgTime;

    @BindView(R.id.tv_tg_user_name)
    public TextView tvTgUserName;

    @BindView(R.id.tv_time_size_text)
    public TextView tvTimeSizeText;

    @BindView(R.id.tv_video_time)
    public TextView tvVideoTime;
    public TgGjDetailsBean u;
    public TgCjDetailsBean v;
    public TgScBuyPop w;
    public String y;
    public String z;
    public List<glide.r_.a.a.c> x = new ArrayList();
    public int C = 0;
    public int D = 0;
    public List<String> E = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends Thread {

        /* renamed from: com.luxin.yichuang.ui.act.ScTgBuyActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0067a extends TypeToken<List<glide.r_.a.a.c>> {
            public C0067a(a aVar) {
            }
        }

        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ScTgBuyActivity.this.y = ScTgBuyActivity.this.getExternalFilesDir("data_info") + File.separator + "shenhe.txt";
            String z = glide.w_.a.m.e.z(ScTgBuyActivity.this.y);
            if (TextUtils.isEmpty(z)) {
                return;
            }
            List list = (List) glide.w_.a.m.f.c().fromJson(z, new C0067a(this).getType());
            ScTgBuyActivity.this.x.clear();
            ScTgBuyActivity.this.x.addAll(list);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements IMediaPlayer.OnVideoSizeChangedListener {
        public b() {
        }

        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
            glide.w_.a.m.a.a("aaat:width:" + i + ",height:" + i2);
            ScTgBuyActivity.this.l.d(i, i2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements IMediaPlayer.OnInfoListener {
        public c(ScTgBuyActivity scTgBuyActivity) {
        }

        public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
            glide.t_.a.f.b("onInfo_what:" + i);
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements IMediaPlayer.OnPreparedListener {
        public final /* synthetic */ boolean a;

        public d(boolean z) {
            this.a = z;
        }

        public void onPrepared(IMediaPlayer iMediaPlayer) {
            ScTgBuyActivity.this.h = true;
            ScTgBuyActivity scTgBuyActivity = ScTgBuyActivity.this;
            scTgBuyActivity.q = scTgBuyActivity.g.getDuration();
            ScTgBuyActivity scTgBuyActivity2 = ScTgBuyActivity.this;
            scTgBuyActivity2.seekBarTime.setMax((int) scTgBuyActivity2.q);
            ScTgBuyActivity scTgBuyActivity3 = ScTgBuyActivity.this;
            scTgBuyActivity3.tvVideoTime.setText(glide.w_.a.m.j.m(scTgBuyActivity3.q));
            if (this.a) {
                ScTgBuyActivity.this.u0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ScTgBuyActivity.this.ivPlayOrStop.setVisibility(8);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TimerTask {
        public f() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ScTgBuyActivity scTgBuyActivity = ScTgBuyActivity.this;
            if (scTgBuyActivity.seekBarTime == null || scTgBuyActivity.j) {
                return;
            }
            if (ScTgBuyActivity.this.k) {
                ScTgBuyActivity.this.seekBarTime.setProgress(0);
                ScTgBuyActivity.this.k = false;
            } else if (ScTgBuyActivity.this.g != null) {
                ScTgBuyActivity scTgBuyActivity2 = ScTgBuyActivity.this;
                scTgBuyActivity2.seekBarTime.setProgress((int) scTgBuyActivity2.g.getCurrentPosition());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements TgScBuyPop.d {
        public g() {
        }

        @Override // com.luxin.yichuang.pop.TgScBuyPop.d
        public void a() {
            ScTgBuyActivity.this.tvBuy.setText("下载");
            ScTgBuyActivity.this.B = 1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends glide.w_.a.f.h_.l {
        public final /* synthetic */ PendantCustomEntity a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ScTgBuyActivity.this.tvBuy.setText("使用");
            }
        }

        public h(PendantCustomEntity pendantCustomEntity) {
            this.a = pendantCustomEntity;
        }

        public void onComplete() {
            ScTgBuyActivity.this.C("正在下载\n100%");
            ScTgBuyActivity.this.o();
            ScTgBuyActivity.this.m().post(new a());
            ScTgBuyActivity.this.l0(this.a, false);
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgBuyActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            ScTgBuyActivity.this.o();
            glide.t_.a.f.b("onFail:" + th);
            var r3 = ScTgBuyActivity.this;
            r3.l();
            if (a0.a(r3)) {
                return;
            }
            glide.w_.a.m.b.f("下载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (eVar.c() <= 0) {
                return;
            }
            ScTgBuyActivity scTgBuyActivity = ScTgBuyActivity.this;
            scTgBuyActivity.C("正在下载\n" + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)) + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements View.OnClickListener {
        public i(ScTgBuyActivity scTgBuyActivity) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements View.OnClickListener {
        public final /* synthetic */ PendantCustomEntity a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends glide.w_.a.g.e {
            public a() {
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgBuyActivity] */
            @Override // glide.w_.a.g.d
            public void c() {
                var r0 = ScTgBuyActivity.this;
                r0.l();
                LmZbActivity.q6(r0);
            }
        }

        public j(PendantCustomEntity pendantCustomEntity) {
            this.a = pendantCustomEntity;
        }

        /* JADX WARN: Type inference failed for: r10v13, types: [com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgBuyActivity, android.app.Activity] */
        /* JADX WARN: Type inference failed for: r2v7, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgBuyActivity] */
        /* JADX WARN: Type inference failed for: r2v8, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgBuyActivity] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ScTgBuyActivity.this.E.clear();
            ScTgBuyActivity.this.E.add(this.a.getPendantBgPath());
            ScTgBuyActivity.this.m0(this.a.getPendantName(), ScTgBuyActivity.this.E);
            MainActivity.T = 0L;
            if (MainActivity.S) {
                MainActivity.T = this.a.getId().longValue();
                for (TemplateEntity templateEntity : glide.r_.a.n.g.s.i().x()) {
                    templateEntity.setTemplateIsSel(false);
                    glide.r_.a.n.g.s.i().H(templateEntity);
                }
                var r10 = ScTgBuyActivity.this;
                r10.l();
                String absolutePath = r10.getExternalFilesDir("sh").getAbsolutePath();
                StringBuilder sb = new StringBuilder();
                sb.append(absolutePath);
                String str = File.separator;
                sb.append(str);
                sb.append("sh_bai_bg.png");
                String sb2 = sb.toString();
                String str2 = absolutePath + str + "sh_hei_bg.png";
                if (!glide.w_.a.m.e.q(sb2)) {
                    var r2 = ScTgBuyActivity.this;
                    r2.l();
                    glide.w_.a.m.e.b(r2, sb2, "bg_sh_bai.png");
                }
                if (!glide.w_.a.m.e.q(str2)) {
                    var r22 = ScTgBuyActivity.this;
                    r22.l();
                    glide.w_.a.m.e.b(r22, str2, "bg_sh_hei.png");
                }
                ArrayList<String> arrayList = new ArrayList();
                arrayList.add(sb2);
                arrayList.add(str2);
                TemplateEntity z = glide.r_.a.n.g.s.i().z(10086L);
                if (z == null) {
                    TemplateEntity templateEntity2 = new TemplateEntity();
                    templateEntity2.setTemplateOrder(1);
                    templateEntity2.setTemplateName("审核挂件场景组");
                    templateEntity2.setUserId(glide.w_.a.b.b.i());
                    templateEntity2.setCreateTime(10086L);
                    templateEntity2.setTemplateIsSel(true);
                    ArrayList arrayList2 = new ArrayList();
                    int i = 1;
                    for (String str3 : arrayList) {
                        BgBean bgBean = new BgBean();
                        bgBean.setUpdGjAutoShow(2);
                        bgBean.setBgOrder(i);
                        bgBean.setBgName("背景" + i);
                        bgBean.setBgPath(str3);
                        bgBean.setBgThumbnailUrl(str3);
                        bgBean.setCreteTime(System.currentTimeMillis());
                        bgBean.setPromptContent(glide.w_.a.b.a.u);
                        i++;
                        arrayList2.add(bgBean);
                    }
                    templateEntity2.setTemplateThumbnailUrl(((BgBean) arrayList2.get(0)).getBgPath());
                    templateEntity2.setTemplateCoverPath(((BgBean) arrayList2.get(0)).getBgPath());
                    String a2 = glide.w_.a.m.f.a(arrayList2);
                    glide.t_.a.f.b("AddDefaultTemplateUtil_json:" + a2);
                    templateEntity2.setBgBeanJson(a2);
                    glide.r_.a.n.g.s.i().k(templateEntity2);
                    z.h(templateEntity2);
                } else {
                    z.setTemplateIsSel(true);
                    glide.r_.a.n.g.s.i().H(z);
                }
            }
            ScTgBuyActivity scTgBuyActivity = ScTgBuyActivity.this;
            scTgBuyActivity.l();
            new glide.w_.a.g.c(scTgBuyActivity).b(new a(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public k(ScTgBuyActivity scTgBuyActivity, String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            FileOutputStream fileOutputStream;
            glide.w_.a.m.c.e(this.a);
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    try {
                        fileOutputStream = new FileOutputStream(new File(this.a), false);
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    fileOutputStream.write(this.b.getBytes());
                    glide.w_.a.m.a.b("aaat", "写入txt成功");
                    fileOutputStream.close();
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream2 = fileOutputStream;
                    e.printStackTrace();
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends glide.w_.a.g.e {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements DownloadThemeScenePop.e {

            /* renamed from: com.luxin.yichuang.ui.act.ScTgBuyActivity$l$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0068a implements Runnable {
                public final /* synthetic */ String a;
                public final /* synthetic */ String b;

                public RunnableC0068a(String str, String str2) {
                    this.a = str;
                    this.b = str2;
                }

                @Override // java.lang.Runnable
                @RequiresApi(api = 24)
                public void run() {
                    l lVar = l.this;
                    ScTgBuyActivity.this.G0(this.a, this.b, lVar.a);
                }
            }

            public a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void b(String str, String str2) {
                new Thread(new RunnableC0068a(str, str2)).start();
            }
        }

        public l(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgBuyActivity] */
        @Override // glide.w_.a.g.d
        public void c() {
            var r1 = ScTgBuyActivity.this;
            r1.l();
            DownloadThemeScenePop downloadThemeScenePop = new DownloadThemeScenePop(r1);
            downloadThemeScenePop.z0(this.a);
            downloadThemeScenePop.y0(new a());
            downloadThemeScenePop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends TimerTask {
        public final /* synthetic */ n.a.a.a.c a;

        public m(n.a.a.a.c cVar) {
            this.a = cVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int d = this.a.h().d();
            glide.w_.a.m.a.b("aaae", "场景组解压中_进度：" + d);
            ScTgBuyActivity.this.C("场景组解压中，当前进度：" + d + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements glide.r_.a.f.b {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements z.f {
            public final /* synthetic */ TemplateEntity a;
            public final /* synthetic */ glide.r_.a.n.a b;

            /* renamed from: com.luxin.yichuang.ui.act.ScTgBuyActivity$n$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0069a implements Runnable {

                /* renamed from: com.luxin.yichuang.ui.act.ScTgBuyActivity$n$a$a$a, reason: collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                public class C0070a implements glide.w_.a.i.b.a {
                    public C0070a() {
                    }

                    /* JADX WARN: Type inference failed for: r0v18, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgBuyActivity] */
                    @Override // glide.w_.a.i.b.a
                    public void affirm() {
                        ScTgBuyActivity.this.E.clear();
                        ScTgBuyActivity.this.E.add(glide.r_.a.n.c.l(n.this.a));
                        n nVar = n.this;
                        ScTgBuyActivity.this.m0(nVar.a.getName(), ScTgBuyActivity.this.E);
                        var r0 = ScTgBuyActivity.this;
                        r0.l();
                        MaterialThemeActivity.U0(r0, n.this.a);
                    }

                    @Override // glide.w_.a.i.b.a
                    public void cancel() {
                    }
                }

                public RunnableC0069a() {
                }

                /* JADX WARN: Type inference failed for: r0v26, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgBuyActivity] */
                /* JADX WARN: Type inference failed for: r2v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgBuyActivity] */
                @Override // java.lang.Runnable
                public void run() {
                    ScTgBuyActivity.this.tvBuy.setText("使用");
                    String m = a.this.b.m();
                    if (TextUtils.isEmpty(m)) {
                        glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
                        ScTgBuyActivity.this.E.clear();
                        ScTgBuyActivity.this.E.add(glide.r_.a.n.c.l(n.this.a));
                        n nVar = n.this;
                        ScTgBuyActivity.this.m0(nVar.a.getName(), ScTgBuyActivity.this.E);
                        var r0 = ScTgBuyActivity.this;
                        r0.l();
                        MaterialThemeActivity.U0(r0, n.this.a);
                        return;
                    }
                    var r2 = ScTgBuyActivity.this;
                    r2.l();
                    TipPop tipPop = new TipPop(r2);
                    String str = "此场景组名称本地已存在，将改名为：" + m;
                    int indexOf = str.indexOf(m);
                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(glide.w_.a.m.c.p(2131099732));
                    SpannableString spannableString = new SpannableString(str);
                    spannableString.setSpan(foregroundColorSpan, indexOf, m.length() + indexOf, 17);
                    tipPop.l0(spannableString);
                    tipPop.g0();
                    tipPop.r0();
                    tipPop.h0("知道了");
                    tipPop.p0(new C0070a());
                    tipPop.a0();
                }
            }

            public a(TemplateEntity templateEntity, glide.r_.a.n.a aVar) {
                this.a = templateEntity;
                this.b = aVar;
            }

            @Override // glide.r_.a.p.z.f
            public void a(HashMap<Object, String> hashMap) {
                glide.r_.a.n.g.s.i().H(this.a);
                ScTgBuyActivity.this.m().post(new RunnableC0069a());
            }
        }

        public n(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        @Override // glide.r_.a.f.b
        public void a(boolean z) {
            glide.t_.a.f.f("testupdate").d("下载完场景组json为" + this.a.getThemejson(), new Object[0]);
            glide.r_.a.n.a aVar = new glide.r_.a.n.a();
            aVar.n(true);
            TemplateEntity f2 = aVar.f(this.a, false);
            z.i(f2, new a(f2, aVar));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ScTgBuyActivity.this.tvBuy.setText("使用");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p extends glide.w_.a.f.h_.l {
        public final /* synthetic */ HashMap a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ScTgBuyActivity.this.tvBuy.setText("使用");
            }
        }

        public p(HashMap hashMap, String str, String str2) {
            this.a = hashMap;
            this.b = str;
            this.c = str2;
        }

        /* JADX WARN: Type inference failed for: r0v11, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgBuyActivity] */
        public void onComplete() {
            ScTgBuyActivity.this.C++;
            String str = "（" + ScTgBuyActivity.this.C + "/" + ScTgBuyActivity.this.D + "）";
            ScTgBuyActivity.this.C("正在加载\n100%" + str);
            this.a.remove(this.b);
            if (this.a.size() > 0) {
                ScTgBuyActivity.this.n0(this.a, (String) ((Map.Entry) this.a.entrySet().iterator().next()).getKey(), (String) ((Map.Entry) this.a.entrySet().iterator().next()).getValue());
                return;
            }
            ScTgBuyActivity.this.o();
            ScTgBuyActivity scTgBuyActivity = ScTgBuyActivity.this;
            scTgBuyActivity.m0(scTgBuyActivity.v.getName(), ScTgBuyActivity.this.E);
            ScTgBuyActivity.this.m().post(new a());
            var r0 = ScTgBuyActivity.this;
            r0.l();
            MaterialDetailsActivity.o0(r0, glide.w_.a.m.f.a(ScTgBuyActivity.this.v));
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgBuyActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            glide.w_.a.m.e.e(this.c);
            ScTgBuyActivity.this.o();
            glide.t_.a.f.b("onFail:" + th);
            var r3 = ScTgBuyActivity.this;
            r3.l();
            if (a0.a(r3)) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (eVar.c() <= 0) {
                return;
            }
            String str = "（" + (ScTgBuyActivity.this.C + 1) + "/" + ScTgBuyActivity.this.D + "）";
            ScTgBuyActivity scTgBuyActivity = ScTgBuyActivity.this;
            scTgBuyActivity.C("正在加载\n" + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)) + "%" + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q extends BaseObserver<BaseObjectResponse<LiveThemeBean>> {
        public q() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveThemeBean> baseObjectResponse) {
            ScTgBuyActivity.this.t = baseObjectResponse.getData();
            ScTgBuyActivity scTgBuyActivity = ScTgBuyActivity.this;
            scTgBuyActivity.A = scTgBuyActivity.t.getUserId();
            ScTgBuyActivity scTgBuyActivity2 = ScTgBuyActivity.this;
            scTgBuyActivity2.p = scTgBuyActivity2.t.getYulanVideo();
            if (glide.w_.a.m.e.v(ScTgBuyActivity.this.p)) {
                ScTgBuyActivity.this.r0();
            } else {
                ScTgBuyActivity.this.ivCover.setVisibility(0);
                ScTgBuyActivity scTgBuyActivity3 = ScTgBuyActivity.this;
                scTgBuyActivity3.l();
                glide.g_.a.b.w(scTgBuyActivity3).t(ScTgBuyActivity.this.p).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).Z(2131232369).i(2131232369).A0(ScTgBuyActivity.this.ivCover);
            }
            if (TextUtils.equals(glide.w_.a.b.b.i(), ScTgBuyActivity.this.t.getUserId())) {
                ScTgBuyActivity.this.flUpUserInfo.setVisibility(8);
                ScTgBuyActivity.this.tvBuyEndTip.setVisibility(8);
                ScTgBuyActivity.this.ivShuiYin.setVisibility(8);
                ScTgBuyActivity.this.tvBuy.setVisibility(8);
                ScTgBuyActivity.this.llTgScPrice.setVisibility(8);
            } else {
                ScTgBuyActivity scTgBuyActivity4 = ScTgBuyActivity.this;
                scTgBuyActivity4.tvTgUserName.setText(scTgBuyActivity4.t.getUserName());
                ScTgBuyActivity scTgBuyActivity5 = ScTgBuyActivity.this;
                scTgBuyActivity5.tvTgTime.setText(glide.w_.a.m.j.c(scTgBuyActivity5.t.getCreateDate()));
                ScTgBuyActivity scTgBuyActivity6 = ScTgBuyActivity.this;
                scTgBuyActivity6.l();
                glide.g_.a.b.w(scTgBuyActivity6).t(ScTgBuyActivity.this.t.getHeadImage()).Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head).A0(ScTgBuyActivity.this.ivTgUserHead);
                ScTgBuyActivity.this.tvTgScPrice.setText(glide.w_.a.m.c.k(ScTgBuyActivity.this.t.getPrice()));
                ScTgBuyActivity.this.llTgScPrice.setVisibility(0);
                ScTgBuyActivity.this.flUpUserInfo.setVisibility(0);
                ScTgBuyActivity.this.tvBuy.setVisibility(0);
            }
            ScTgBuyActivity scTgBuyActivity7 = ScTgBuyActivity.this;
            scTgBuyActivity7.tvTgScName.setText(scTgBuyActivity7.t.getName());
            ScTgBuyActivity.this.tvTgScType.setText("场景组素材   共" + ScTgBuyActivity.this.t.getList().size() + "个场景");
            ScTgBuyActivity.this.tvTgScSize.setText(ScTgBuyActivity.this.t.getFileSize());
            ScTgBuyActivity.this.tvTgScMsType.setText("场景组描述");
            ScTgBuyActivity scTgBuyActivity8 = ScTgBuyActivity.this;
            scTgBuyActivity8.tvTgScMs.setText(scTgBuyActivity8.t.getDescribe());
            ScTgBuyActivity scTgBuyActivity9 = ScTgBuyActivity.this;
            scTgBuyActivity9.B = scTgBuyActivity9.t.getPay();
            if (ScTgBuyActivity.this.B > 0) {
                ScTgBuyActivity.this.tvBuy.setText("下载");
                if (glide.r_.a.n.c.t(ScTgBuyActivity.this.t)) {
                    ScTgBuyActivity.this.tvBuy.setText("使用");
                }
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r extends BaseObserver<BaseObjectResponse<TgCjDetailsBean>> {
        public r() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgBuyActivity, android.app.Activity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgCjDetailsBean> baseObjectResponse) {
            ScTgBuyActivity.this.v = baseObjectResponse.getData();
            ScTgBuyActivity scTgBuyActivity = ScTgBuyActivity.this;
            scTgBuyActivity.A = scTgBuyActivity.v.getUserId();
            if (ScTgBuyActivity.this.v.getTime() > 0) {
                ScTgBuyActivity.this.tvTimeSizeText.setVisibility(0);
                ScTgBuyActivity.this.tvTgScTimeSize.setVisibility(0);
                ScTgBuyActivity scTgBuyActivity2 = ScTgBuyActivity.this;
                scTgBuyActivity2.tvTgScTimeSize.setText(glide.w_.a.m.j.m(scTgBuyActivity2.v.getTime()));
            }
            ScTgBuyActivity scTgBuyActivity3 = ScTgBuyActivity.this;
            scTgBuyActivity3.p = scTgBuyActivity3.v.getYulanVideo();
            if (glide.w_.a.m.e.v(ScTgBuyActivity.this.p)) {
                ScTgBuyActivity.this.r0();
            } else {
                ScTgBuyActivity.this.ivCover.setVisibility(0);
                ScTgBuyActivity scTgBuyActivity4 = ScTgBuyActivity.this;
                scTgBuyActivity4.l();
                glide.g_.a.b.w(scTgBuyActivity4).t(ScTgBuyActivity.this.p).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).Z(2131232369).i(2131232369).A0(ScTgBuyActivity.this.ivCover);
            }
            if (TextUtils.equals(glide.w_.a.b.b.i(), ScTgBuyActivity.this.v.getUserId())) {
                ScTgBuyActivity.this.flUpUserInfo.setVisibility(8);
                ScTgBuyActivity.this.tvBuyEndTip.setVisibility(8);
                ScTgBuyActivity.this.ivShuiYin.setVisibility(8);
                ScTgBuyActivity.this.tvBuy.setVisibility(8);
                ScTgBuyActivity.this.llTgScPrice.setVisibility(8);
            } else {
                ScTgBuyActivity scTgBuyActivity5 = ScTgBuyActivity.this;
                scTgBuyActivity5.tvTgUserName.setText(scTgBuyActivity5.v.getUserName());
                ScTgBuyActivity scTgBuyActivity6 = ScTgBuyActivity.this;
                scTgBuyActivity6.tvTgTime.setText(glide.w_.a.m.j.c(scTgBuyActivity6.v.getCreateDate()));
                ScTgBuyActivity scTgBuyActivity7 = ScTgBuyActivity.this;
                scTgBuyActivity7.l();
                glide.g_.a.b.w(scTgBuyActivity7).t(ScTgBuyActivity.this.v.getHeadImage()).Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head).A0(ScTgBuyActivity.this.ivTgUserHead);
                ScTgBuyActivity.this.tvTgScPrice.setText(glide.w_.a.m.c.k(ScTgBuyActivity.this.v.getPrice()));
                ScTgBuyActivity.this.llTgScPrice.setVisibility(0);
                ScTgBuyActivity.this.flUpUserInfo.setVisibility(0);
                ScTgBuyActivity.this.tvBuy.setVisibility(0);
            }
            ScTgBuyActivity scTgBuyActivity8 = ScTgBuyActivity.this;
            scTgBuyActivity8.tvTgScName.setText(scTgBuyActivity8.v.getName());
            ScTgBuyActivity.this.tvTgScType.setText("场景素材");
            ScTgBuyActivity.this.tvTgScSize.setText(ScTgBuyActivity.this.v.getFileSize());
            ScTgBuyActivity.this.tvTgScMsType.setText("场景描述");
            ScTgBuyActivity scTgBuyActivity9 = ScTgBuyActivity.this;
            scTgBuyActivity9.tvTgScMs.setText(scTgBuyActivity9.v.getDescribe());
            ScTgBuyActivity scTgBuyActivity10 = ScTgBuyActivity.this;
            scTgBuyActivity10.B = scTgBuyActivity10.v.getPay();
            if (ScTgBuyActivity.this.B > 0) {
                ScTgBuyActivity.this.tvBuy.setText("下载");
                StringBuilder sb = new StringBuilder();
                String str2 = glide.w_.a.b.a.f415f;
                sb.append(str2);
                String str3 = File.separator;
                sb.append(str3);
                sb.append("template_material");
                sb.append(str3);
                String sb2 = sb.toString();
                String str4 = str2 + str3 + "foreground" + str3;
                StringBuilder sb3 = new StringBuilder();
                var r3 = ScTgBuyActivity.this;
                r3.l();
                sb3.append(r3.getExternalFilesDir("pendant").getAbsolutePath());
                sb3.append(str3);
                String sb4 = sb3.toString();
                BgBean bgBean = (BgBean) glide.w_.a.m.f.b(ScTgBuyActivity.this.v.getBgJson(), BgBean.class);
                HashMap hashMap = new HashMap();
                hashMap.put(bgBean.getDownloadUrl(), sb2 + glide.w_.a.m.c.q(bgBean.getDownloadUrl()));
                bgBean.setBgPath(sb2 + glide.w_.a.m.c.q(bgBean.getDownloadUrl()));
                if (bgBean.getProductBeanList() != null && bgBean.getProductBeanList().size() > 0) {
                    for (BgBean.ProductBean productBean : bgBean.getProductBeanList()) {
                        hashMap.put(productBean.getDownloadUrl(), str4 + glide.w_.a.m.c.q(productBean.getDownloadUrl()));
                        productBean.setProductPath(str4 + glide.w_.a.m.c.q(productBean.getDownloadUrl()));
                    }
                }
                if (bgBean.getRelevancePendantBeanList() != null && bgBean.getRelevancePendantBeanList().size() > 0) {
                    for (BgBean.RelevancePendantBean relevancePendantBean : bgBean.getRelevancePendantBeanList()) {
                        hashMap.put(relevancePendantBean.getDownloadUrl(), sb4 + glide.w_.a.m.c.q(relevancePendantBean.getDownloadUrl()));
                        relevancePendantBean.setPendantBgPath(sb4 + glide.w_.a.m.c.q(relevancePendantBean.getDownloadUrl()));
                    }
                }
                boolean z = true;
                Iterator it = hashMap.entrySet().iterator();
                while (it.hasNext()) {
                    if (!glide.w_.a.m.e.r((String) ((Map.Entry) it.next()).getValue())) {
                        z = false;
                    }
                }
                if (z) {
                    ScTgBuyActivity.this.tvBuy.setText("使用");
                }
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s extends BaseObserver<BaseObjectResponse<TgGjDetailsBean>> {
        public s() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgBuyActivity, android.app.Activity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgGjDetailsBean> baseObjectResponse) {
            ScTgBuyActivity.this.u = baseObjectResponse.getData();
            ScTgBuyActivity scTgBuyActivity = ScTgBuyActivity.this;
            scTgBuyActivity.A = scTgBuyActivity.u.getUserId();
            if (ScTgBuyActivity.this.u.getTime() > 0) {
                ScTgBuyActivity.this.tvTimeSizeText.setVisibility(0);
                ScTgBuyActivity.this.tvTgScTimeSize.setVisibility(0);
                ScTgBuyActivity scTgBuyActivity2 = ScTgBuyActivity.this;
                scTgBuyActivity2.tvTgScTimeSize.setText(glide.w_.a.m.j.m(scTgBuyActivity2.u.getTime()));
            }
            ScTgBuyActivity scTgBuyActivity3 = ScTgBuyActivity.this;
            scTgBuyActivity3.p = scTgBuyActivity3.u.getYulanVideo();
            if (glide.w_.a.m.e.v(ScTgBuyActivity.this.u.getUrl())) {
                ScTgBuyActivity.this.tvTgScType.setText("视频挂件");
            } else {
                ScTgBuyActivity.this.tvTgScType.setText("图片挂件");
                if (ScTgBuyActivity.this.u.isSvga()) {
                    ScTgBuyActivity.this.tvTgScType.setText("SVGA挂件");
                }
            }
            if (glide.w_.a.m.e.v(ScTgBuyActivity.this.p)) {
                ScTgBuyActivity.this.r0();
            } else {
                ScTgBuyActivity.this.ivCover.setVisibility(0);
                ScTgBuyActivity scTgBuyActivity4 = ScTgBuyActivity.this;
                scTgBuyActivity4.l();
                glide.g_.a.b.w(scTgBuyActivity4).t(ScTgBuyActivity.this.p).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).Z(2131232369).i(2131232369).A0(ScTgBuyActivity.this.ivCover);
            }
            if (TextUtils.equals(glide.w_.a.b.b.i(), ScTgBuyActivity.this.u.getUserId())) {
                ScTgBuyActivity.this.flUpUserInfo.setVisibility(8);
                ScTgBuyActivity.this.tvBuyEndTip.setVisibility(8);
                ScTgBuyActivity.this.ivShuiYin.setVisibility(8);
                ScTgBuyActivity.this.tvBuy.setVisibility(8);
                ScTgBuyActivity.this.llTgScPrice.setVisibility(8);
            } else {
                ScTgBuyActivity scTgBuyActivity5 = ScTgBuyActivity.this;
                scTgBuyActivity5.tvTgUserName.setText(scTgBuyActivity5.u.getUserName());
                ScTgBuyActivity scTgBuyActivity6 = ScTgBuyActivity.this;
                scTgBuyActivity6.tvTgTime.setText(glide.w_.a.m.j.c(scTgBuyActivity6.u.getCreateDate()));
                ScTgBuyActivity scTgBuyActivity7 = ScTgBuyActivity.this;
                scTgBuyActivity7.l();
                glide.g_.a.b.w(scTgBuyActivity7).t(ScTgBuyActivity.this.u.getHeadImage()).Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head).A0(ScTgBuyActivity.this.ivTgUserHead);
                ScTgBuyActivity.this.tvTgScPrice.setText(glide.w_.a.m.c.k(ScTgBuyActivity.this.u.getPrice()));
                ScTgBuyActivity.this.llTgScPrice.setVisibility(0);
                ScTgBuyActivity.this.flUpUserInfo.setVisibility(0);
                ScTgBuyActivity.this.tvBuy.setVisibility(0);
            }
            ScTgBuyActivity scTgBuyActivity8 = ScTgBuyActivity.this;
            scTgBuyActivity8.tvTgScName.setText(scTgBuyActivity8.u.getPendantName());
            ScTgBuyActivity.this.tvTgScSize.setText(ScTgBuyActivity.this.u.getFileSize());
            ScTgBuyActivity.this.tvTgScMsType.setText("挂件描述");
            ScTgBuyActivity scTgBuyActivity9 = ScTgBuyActivity.this;
            scTgBuyActivity9.tvTgScMs.setText(scTgBuyActivity9.u.getDescribe());
            ScTgBuyActivity scTgBuyActivity10 = ScTgBuyActivity.this;
            scTgBuyActivity10.B = scTgBuyActivity10.u.getPay();
            if (ScTgBuyActivity.this.B > 0) {
                ScTgBuyActivity.this.tvBuy.setText("加入我的挂件素材库");
                PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(ScTgBuyActivity.this.u.getPendantJson(), PendantCustomEntity.class);
                StringBuilder sb = new StringBuilder();
                var r0 = ScTgBuyActivity.this;
                r0.l();
                sb.append(r0.getExternalFilesDir("pendant").getAbsolutePath());
                sb.append(File.separator);
                if (!glide.w_.a.m.e.r(sb.toString() + glide.w_.a.m.c.q(pendantCustomEntity.getDownloadUrl())) || glide.r_.a.n.g.n.c().h(pendantCustomEntity.getCreateTime()) == null) {
                    return;
                }
                ScTgBuyActivity.this.tvBuy.setText("使用");
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t implements TextureView.SurfaceTextureListener {
        public t() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
            if (ScTgBuyActivity.this.m != null) {
                if (ScTgBuyActivity.this.l.getSurfaceTexture() == null) {
                    ScTgBuyActivity.this.l.setSurfaceTexture(ScTgBuyActivity.this.m);
                }
            } else {
                ScTgBuyActivity.this.m = surfaceTexture;
                if (ScTgBuyActivity.this.n == null) {
                    ScTgBuyActivity.this.n = new Surface(ScTgBuyActivity.this.m);
                }
                ScTgBuyActivity.this.g.setSurface(ScTgBuyActivity.this.n);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            return ScTgBuyActivity.this.m == null;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u implements SeekBar.OnSeekBarChangeListener {
        public u() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            ScTgBuyActivity.this.j = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            ScTgBuyActivity.this.j = false;
            if (ScTgBuyActivity.this.g != null) {
                ScTgBuyActivity.this.g.seekTo(seekBar.getProgress());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v implements IMediaPlayer.OnCompletionListener {
        public v() {
        }

        public void onCompletion(IMediaPlayer iMediaPlayer) {
            glide.w_.a.m.a.b("aaat", "onCompletion");
            ScTgBuyActivity.this.y0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w implements IMediaPlayer.OnErrorListener {
        public w(ScTgBuyActivity scTgBuyActivity) {
        }

        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
            if (i == -38 || i == Integer.MIN_VALUE || i2 == -38 || i2 == Integer.MIN_VALUE) {
                return true;
            }
            glide.w_.c.d.a("onError ——> STATE_ERROR ———— what：" + i + ", extra: " + i2);
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x implements IMediaPlayer.OnBufferingUpdateListener {
        public x(ScTgBuyActivity scTgBuyActivity) {
        }

        public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {
        }
    }

    public static void B0(Context context, int i2, int i3) {
        Intent intent = new Intent(context, (Class<?>) ScTgBuyActivity.class);
        intent.putExtra("id", i2);
        intent.putExtra("type", i3);
        context.startActivity(intent);
    }

    public static void C0(Context context, int i2, int i3, String str) {
        Intent intent = new Intent(context, (Class<?>) ScTgBuyActivity.class);
        intent.putExtra("id", i2);
        intent.putExtra("type", i3);
        intent.putExtra("cover", str);
        context.startActivity(intent);
    }

    public void A0() {
        IMediaPlayer iMediaPlayer = this.g;
        if (iMediaPlayer == null) {
            return;
        }
        if (!iMediaPlayer.isPlaying()) {
            if (this.o != null) {
                m().removeCallbacks(this.o);
            }
            this.ivPlayOrStop.setVisibility(0);
        } else if (this.ivPlayOrStop.getVisibility() == 8) {
            this.ivPlayOrStop.setVisibility(0);
            q0();
        } else if (this.ivPlayOrStop.getVisibility() == 0) {
            this.ivPlayOrStop.setVisibility(8);
        }
    }

    public final void D0() {
        TdzZtRequest tdzZtRequest = new TdzZtRequest();
        tdzZtRequest.setId(this.r);
        tdzZtRequest.setType(this.s);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).s1(tdzZtRequest).f(k()), new q());
    }

    public final void E0() {
        TdzZtRequest tdzZtRequest = new TdzZtRequest();
        tdzZtRequest.setId(this.r);
        tdzZtRequest.setType(this.s);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).u2(tdzZtRequest).f(k()), new r());
    }

    public final void F0() {
        TdzZtRequest tdzZtRequest = new TdzZtRequest();
        tdzZtRequest.setId(this.r);
        tdzZtRequest.setType(this.s);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).F(tdzZtRequest).f(k()), new s());
    }

    public final void G0(String str, String str2, LiveThemeBean liveThemeBean) {
        n.a.a.a.c cVar;
        Timer timer;
        if (glide.w_.a.m.e.q(str)) {
            y(200);
            C("场景组解压中，当前进度：0%");
            Timer timer2 = null;
            try {
                cVar = new n.a.a.a.c(str);
                cVar.j("UTF-8");
                timer = new Timer();
            } catch (Exception e2) {
                e = e2;
            }
            try {
                timer.schedule(new m(cVar), 0L, 500L);
                cVar.f(str2);
                timer.cancel();
                if (this.ivCover == null) {
                    return;
                }
                glide.w_.a.m.b.f("场景组解压完成");
                o();
                glide.w_.a.m.e.e(str);
                if (glide.r_.a.n.g.t.a().d(liveThemeBean.getId()) == null) {
                    ThemeEntity themeEntity = new ThemeEntity();
                    themeEntity.setThemeId(liveThemeBean.getId());
                    themeEntity.setThemeName(liveThemeBean.getName());
                    themeEntity.setThemeBeanJson(glide.w_.a.m.f.a(liveThemeBean));
                    glide.r_.a.n.g.t.a().b(themeEntity);
                }
                glide.r_.a.h.c.b(new n(liveThemeBean));
            } catch (Exception e3) {
                e = e3;
                timer2 = timer;
                e.printStackTrace();
                if (this.ivCover == null) {
                    return;
                }
                if (timer2 != null) {
                    timer2.cancel();
                }
                glide.w_.a.m.b.f("场景组解压失败！");
                o();
                glide.w_.a.m.e.e(str2);
            }
        }
    }

    public final void H0(String str, String str2) {
        new k(this, str, str2).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0(PendantCustomEntity pendantCustomEntity, boolean z) {
        if (!z) {
            glide.w_.a.m.a.b("aaau", "addPendant:" + pendantCustomEntity.getPendantName());
            glide.r_.a.n.a.d(pendantCustomEntity, false, true);
        }
        l();
        PendantIsAddPop pendantIsAddPop = new PendantIsAddPop(this);
        pendantIsAddPop.e0(new i(this));
        pendantIsAddPop.f0(new j(pendantCustomEntity));
        this.tvBuy.setText("使用");
        pendantIsAddPop.h0("去【我的挂件】查看");
        pendantIsAddPop.g0(pendantCustomEntity);
        pendantIsAddPop.a0();
    }

    public void m0(String str, List<String> list) {
        boolean z;
        Iterator<glide.r_.a.a.c> it = this.x.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (it.next().b() == this.r) {
                z = true;
                break;
            }
        }
        if (z) {
            return;
        }
        glide.r_.a.a.c cVar = new glide.r_.a.a.c();
        cVar.g(this.r);
        cVar.i(list);
        cVar.h(str);
        cVar.j(this.s);
        cVar.f(this.z);
        this.x.add(0, cVar);
        H0(this.y, glide.w_.a.m.f.a(this.x));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_sc_tg_buy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n0(HashMap<String, String> hashMap, String str, String str2) {
        File file = new File(str2);
        if (!file.exists() || file.length() <= 0) {
            glide.w_.a.m.c.e(str2);
            glide.w_.a.f.h_.m.j().s(file);
            glide.w_.a.f.h_.m.j().r(str, new p(hashMap, str, str2));
            return;
        }
        hashMap.remove(str);
        if (hashMap.size() > 0) {
            n0(hashMap, hashMap.entrySet().iterator().next().getKey(), hashMap.entrySet().iterator().next().getValue());
            return;
        }
        this.C++;
        C("正在加载\n100%" + ("（" + this.C + "/" + this.D + "）"));
        o();
        glide.w_.a.m.b.f("场景下载成功!");
        m0(this.v.getName(), this.E);
        m().post(new o());
        l();
        MaterialDetailsActivity.o0(this, glide.w_.a.m.f.a(this.v));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0(TgGjDetailsBean tgGjDetailsBean) {
        if (TextUtils.isEmpty(tgGjDetailsBean.getPendantJson())) {
            return;
        }
        PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(tgGjDetailsBean.getPendantJson(), PendantCustomEntity.class);
        PendantCustomEntity h2 = glide.r_.a.n.g.n.c().h(pendantCustomEntity.getCreateTime());
        if (h2 != null) {
            l0(h2, true);
            return;
        }
        StringBuilder sb = new StringBuilder();
        l();
        sb.append(getExternalFilesDir("pendant").getAbsolutePath());
        sb.append(File.separator);
        String str = sb.toString() + glide.w_.a.m.c.q(pendantCustomEntity.getDownloadUrl());
        pendantCustomEntity.setId(null);
        pendantCustomEntity.setServiceId(tgGjDetailsBean.getId());
        pendantCustomEntity.setPendantId((int) tgGjDetailsBean.getId());
        if (TextUtils.isEmpty(pendantCustomEntity.getThumbnailUrl())) {
            pendantCustomEntity.setThumbnailUrl(pendantCustomEntity.getDownloadUrl());
        }
        if (pendantCustomEntity.getCreateTime() == 0) {
            pendantCustomEntity.setCreateTime(System.currentTimeMillis());
        }
        pendantCustomEntity.setPendantBgPath(str);
        if (glide.w_.a.m.e.r(str)) {
            l0(pendantCustomEntity, false);
            return;
        }
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        glide.w_.a.f.h_.m.j().s(file);
        glide.w_.a.f.h_.m.j().r(pendantCustomEntity.getDownloadUrl(), new h(pendantCustomEntity));
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        TgScBuyPop tgScBuyPop = this.w;
        if (tgScBuyPop != null) {
            tgScBuyPop.l0(i2, i3, intent);
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        x0();
        if (this.o != null) {
            m().removeCallbacks(this.o);
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        TgScBuyPop tgScBuyPop = this.w;
        if (tgScBuyPop != null) {
            tgScBuyPop.k0();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onStop() {
        t0();
        super.onStop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_ts, R.id.rl_surface, R.id.iv_play_or_stop, R.id.tv_buy, R.id.iv_tg_user_head, R.id.tv_tg_user_name})
    public void onViewClicked(View view) {
        TgGjDetailsBean tgGjDetailsBean;
        String name;
        switch (view.getId()) {
            case R.id.iv_play_or_stop /* 2131362650 */:
                v0();
                return;
            case R.id.iv_tg_user_head /* 2131362792 */:
            case R.id.tv_tg_user_name /* 2131365495 */:
                l();
                ScTgUserActivity.H(this, this.A);
                return;
            case R.id.rl_surface /* 2131363891 */:
                if (this.ivCover.getVisibility() == 0) {
                    return;
                }
                A0();
                return;
            case R.id.tv_buy /* 2131364558 */:
                if (this.B > 0 || MainActivity.S) {
                    int i2 = this.s;
                    if (i2 == 1) {
                        LiveThemeBean liveThemeBean = this.t;
                        if (liveThemeBean != null) {
                            p0(liveThemeBean);
                            return;
                        }
                        return;
                    }
                    if (i2 != 2) {
                        if (i2 == 3 && (tgGjDetailsBean = this.u) != null) {
                            o0(tgGjDetailsBean);
                            return;
                        }
                        return;
                    }
                    TgCjDetailsBean tgCjDetailsBean = this.v;
                    if (tgCjDetailsBean != null) {
                        w0(tgCjDetailsBean);
                        return;
                    }
                    return;
                }
                TgScBuyPop tgScBuyPop = this.w;
                if (tgScBuyPop != null) {
                    tgScBuyPop.f();
                    this.w = null;
                }
                int i3 = this.s;
                String str = "";
                if (i3 == 1) {
                    LiveThemeBean liveThemeBean2 = this.t;
                    if (liveThemeBean2 == null) {
                        return;
                    }
                    str = liveThemeBean2.getUserId();
                    name = this.t.getName();
                    l();
                    TgScBuyPop tgScBuyPop2 = new TgScBuyPop(this);
                    this.w = tgScBuyPop2;
                    tgScBuyPop2.n0(this.t);
                } else if (i3 == 2) {
                    TgCjDetailsBean tgCjDetailsBean2 = this.v;
                    if (tgCjDetailsBean2 == null) {
                        return;
                    }
                    str = tgCjDetailsBean2.getUserId();
                    name = this.v.getName();
                    l();
                    TgScBuyPop tgScBuyPop3 = new TgScBuyPop(this);
                    this.w = tgScBuyPop3;
                    tgScBuyPop3.m0(this.v);
                } else if (i3 != 3) {
                    name = "";
                } else {
                    TgGjDetailsBean tgGjDetailsBean2 = this.u;
                    if (tgGjDetailsBean2 == null) {
                        return;
                    }
                    str = tgGjDetailsBean2.getUserId();
                    name = this.u.getPendantName();
                    l();
                    TgScBuyPop tgScBuyPop4 = new TgScBuyPop(this);
                    this.w = tgScBuyPop4;
                    tgScBuyPop4.o0(this.u);
                }
                TgScBuyPop tgScBuyPop5 = this.w;
                if (tgScBuyPop5 != null) {
                    tgScBuyPop5.p0(new g());
                    this.w.q0(this.r, str, name);
                    this.w.a0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        int i2 = this.s;
        if (i2 == 1) {
            D0();
        } else if (i2 == 2) {
            E0();
        } else if (i2 == 3) {
            F0();
        }
        new a().start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p0(LiveThemeBean liveThemeBean) {
        if (!glide.r_.a.n.c.t(liveThemeBean)) {
            l();
            new glide.w_.a.g.c(this).b(new l(liveThemeBean), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
            return;
        }
        this.E.clear();
        this.E.add(glide.r_.a.n.c.l(liveThemeBean));
        m0(liveThemeBean.getName(), this.E);
        l();
        MaterialThemeActivity.U0(this, liveThemeBean);
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setIvBg(2131099969);
        this.e.f(8);
        this.e.setTitle("效果预览");
        this.flUpUserInfo.setVisibility(8);
        this.tvBuy.setVisibility(8);
        this.llTgScPrice.setVisibility(8);
        this.ivCover.setVisibility(8);
        this.rlSurface.setVisibility(8);
        this.ivPlayOrStop.setVisibility(8);
        this.tvBuy.setText("购买");
        if (MainActivity.S) {
            this.tvBuy.setText("下载");
        }
        this.tvTimeSizeText.setVisibility(8);
        this.tvTgScTimeSize.setVisibility(8);
    }

    public void q0() {
        if (this.o == null) {
            this.o = new e();
        }
        m().removeCallbacks(this.o);
        m().postDelayed(this.o, 2000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0() {
        this.rlSurface.setVisibility(0);
        this.ivPlayOrStop.setVisibility(0);
        this.g = new AndroidMediaPlayer();
        l();
        NiceTextureView niceTextureView = new NiceTextureView(this);
        this.l = niceTextureView;
        niceTextureView.setSurfaceTextureListener(new t());
        this.rlSurface.addView(this.l, new RelativeLayout.LayoutParams(-1, -1));
        this.seekBarTime.setOnSeekBarChangeListener(new u());
        s0(this.p, glide.w_.a.f.k_.e.c());
        z0();
    }

    public final void s0(String str, boolean z) {
        if (TextUtils.isEmpty(str) || this.g == null) {
            return;
        }
        this.rlSurface.setKeepScreenOn(true);
        try {
            if (!glide.w_.a.m.e.q(str)) {
                str = MyApp.r().j(str);
            }
            this.g.setDataSource(str);
            if (this.m != null) {
                if (this.n == null) {
                    this.n = new Surface(this.m);
                }
                this.g.setSurface(this.n);
            }
            this.g.prepareAsync();
            glide.w_.c.d.a("STATE_PREPARING");
        } catch (IOException | IllegalStateException e2) {
            e2.printStackTrace();
            glide.w_.c.d.b("打开播放器发生错误", e2);
        }
        this.g.setOnPreparedListener(new d(z));
    }

    public void t0() {
        IMediaPlayer iMediaPlayer = this.g;
        if (iMediaPlayer == null) {
            return;
        }
        if (iMediaPlayer.isPlaying()) {
            this.g.pause();
        }
        Timer timer = this.i;
        if (timer != null) {
            timer.cancel();
            this.i = null;
        }
        this.ivPlayOrStop.setImageResource(R.drawable.icon_scene_shoot_play);
        A0();
    }

    public void u0() {
        IMediaPlayer iMediaPlayer = this.g;
        if (iMediaPlayer == null) {
            return;
        }
        if (!this.h) {
            s0(this.p, true);
            return;
        }
        iMediaPlayer.start();
        this.ivCover.setVisibility(8);
        this.ivPlayOrStop.setImageResource(R.drawable.icon_scene_shoot_stop);
        q0();
        Timer timer = this.i;
        if (timer != null) {
            timer.cancel();
            this.i = null;
        }
        Timer timer2 = new Timer();
        this.i = timer2;
        timer2.schedule(new f(), 0L, 60L);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.r = intent.getIntExtra("id", 0);
        this.s = intent.getIntExtra("type", 0);
        this.z = intent.getStringExtra("cover");
    }

    public void v0() {
        IMediaPlayer iMediaPlayer = this.g;
        if (iMediaPlayer == null) {
            return;
        }
        if (iMediaPlayer.isPlaying()) {
            t0();
        } else {
            u0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void w0(TgCjDetailsBean tgCjDetailsBean) {
        StringBuilder sb = new StringBuilder();
        String str = glide.w_.a.b.a.f415f;
        sb.append(str);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("template_material");
        sb.append(str2);
        String sb2 = sb.toString();
        String str3 = str + str2 + "foreground" + str2;
        StringBuilder sb3 = new StringBuilder();
        l();
        sb3.append(getExternalFilesDir("pendant").getAbsolutePath());
        sb3.append(str2);
        String sb4 = sb3.toString();
        BgBean bgBean = (BgBean) glide.w_.a.m.f.b(tgCjDetailsBean.getBgJson(), BgBean.class);
        HashMap hashMap = new HashMap();
        hashMap.put(bgBean.getDownloadUrl(), sb2 + glide.w_.a.m.c.q(bgBean.getDownloadUrl()));
        bgBean.setBgPath(sb2 + glide.w_.a.m.c.q(bgBean.getDownloadUrl()));
        if (bgBean.getProductBeanList() != null && bgBean.getProductBeanList().size() > 0) {
            for (BgBean.ProductBean productBean : bgBean.getProductBeanList()) {
                hashMap.put(productBean.getDownloadUrl(), str3 + glide.w_.a.m.c.q(productBean.getDownloadUrl()));
                productBean.setProductPath(str3 + glide.w_.a.m.c.q(productBean.getDownloadUrl()));
            }
        }
        if (bgBean.getRelevancePendantBeanList() != null && bgBean.getRelevancePendantBeanList().size() > 0) {
            for (BgBean.RelevancePendantBean relevancePendantBean : bgBean.getRelevancePendantBeanList()) {
                hashMap.put(relevancePendantBean.getDownloadUrl(), sb4 + glide.w_.a.m.c.q(relevancePendantBean.getDownloadUrl()));
                relevancePendantBean.setPendantBgPath(sb4 + glide.w_.a.m.c.q(relevancePendantBean.getDownloadUrl()));
            }
        }
        this.E.clear();
        this.C = 0;
        this.D = hashMap.size();
        Iterator it = hashMap.entrySet().iterator();
        boolean z = true;
        while (it.hasNext()) {
            String str4 = (String) ((Map.Entry) it.next()).getValue();
            if (!glide.w_.a.m.e.r(str4)) {
                z = false;
            }
            this.E.add(str4);
        }
        if (z) {
            m0(tgCjDetailsBean.getName(), this.E);
            l();
            MaterialDetailsActivity.o0(this, glide.w_.a.m.f.a(tgCjDetailsBean));
            return;
        }
        y(200);
        if (hashMap.size() > 0) {
            n0(hashMap, (String) ((Map.Entry) hashMap.entrySet().iterator().next()).getKey(), (String) ((Map.Entry) hashMap.entrySet().iterator().next()).getValue());
            return;
        }
        this.C++;
        C("正在加载\n100%" + ("（" + this.C + "/" + this.D + "）"));
        o();
    }

    public void x0() {
        this.h = false;
        SeekBar seekBar = this.seekBarTime;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(null);
        }
        Timer timer = this.i;
        if (timer != null) {
            timer.cancel();
            this.i = null;
        }
        IMediaPlayer iMediaPlayer = this.g;
        if (iMediaPlayer != null) {
            iMediaPlayer.stop();
            this.g.release();
            this.g = null;
        }
        Surface surface = this.n;
        if (surface != null) {
            surface.release();
            this.n = null;
        }
        SurfaceTexture surfaceTexture = this.m;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.m = null;
        }
    }

    public final void y0() {
        this.rlSurface.setKeepScreenOn(false);
        Timer timer = this.i;
        if (timer != null) {
            timer.cancel();
            this.i = null;
        }
        this.ivPlayOrStop.setImageResource(R.drawable.icon_scene_shoot_play);
        this.seekBarTime.setProgress(0);
        this.g.seekTo(0L);
        this.h = false;
        this.g.reset();
        z0();
    }

    public final void z0() {
        this.g.setAudioStreamType(3);
        this.g.setOnCompletionListener(new v());
        this.g.setLooping(true);
        this.g.setOnErrorListener(new w(this));
        this.g.setOnBufferingUpdateListener(new x(this));
        this.g.setOnVideoSizeChangedListener(new b());
        this.g.setOnInfoListener(new c(this));
    }
}

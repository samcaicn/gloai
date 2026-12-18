package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.base.BaseActivity;
import com.six.common.bean.UserBean;
import com.six.common.pop.TipPop;
import glide.r_.a.d.i0;
import glide.r_.a.n.g.s;
import glide.r_.a.p.c0;
import glide.w_.a.m.e;
import glide.w_.a.m.f;
import java.io.File;
import java.io.InputStream;
import java.util.Timer;
import java.util.TimerTask;
import n.a.a.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShareZtDaoRuActivity extends BaseActivity {
    public int h;
    public Uri i;
    public boolean k;
    public long l;

    @BindView(R.id.ll_dao_ru)
    public LinearLayout llDaoRu;
    public long m;
    public Timer n;

    @BindView(R.id.rl_login)
    public RelativeLayout rlLogin;

    @BindView(R.id.tv_dao_ru)
    public TextView tvDaoRu;

    @BindView(R.id.tv_dao_ru_rule)
    public TextView tvDaoRuRule;

    @BindView(R.id.tv_dao_ru_zip_name)
    public TextView tvDaoRuZipName;

    @BindView(R.id.tv_vip_info)
    public TextView tvVipInfo;
    public int g = 0;
    public InputStream j = null;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int i = (int) ((((float) ShareZtDaoRuActivity.this.m) / (((float) ShareZtDaoRuActivity.this.l) * 1.0f)) * 100.0f);
            ShareZtDaoRuActivity.this.C("正在复制zip包，当前进度：" + i + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends Thread {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TimerTask {
            public final /* synthetic */ c a;

            public a(c cVar) {
                this.a = cVar;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                int d = this.a.h().d();
                ShareZtDaoRuActivity.this.C("正在解压zip压缩包，当前进度：" + d + "%");
            }
        }

        /* renamed from: com.luxin.yichuang.ui.act.ShareZtDaoRuActivity$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0075b implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ TemplateEntity b;

            /* renamed from: com.luxin.yichuang.ui.act.ShareZtDaoRuActivity$b$b$a */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class a implements glide.w_.a.i.b.a {
                public a() {
                }

                /* JADX WARN: Type inference failed for: r0v8, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ShareZtDaoRuActivity] */
                @Override // glide.w_.a.i.b.a
                public void affirm() {
                    if (RunnableC0075b.this.a.contains("成功")) {
                        var r0 = ShareZtDaoRuActivity.this;
                        r0.l();
                        CjSelActivity.W(r0, RunnableC0075b.this.b.getId().longValue());
                    }
                    ShareZtDaoRuActivity.this.finish();
                }

                @Override // glide.w_.a.i.b.a
                public void cancel() {
                }
            }

            public RunnableC0075b(String str, TemplateEntity templateEntity) {
                this.a = str;
                this.b = templateEntity;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ShareZtDaoRuActivity] */
            @Override // java.lang.Runnable
            public void run() {
                var r1 = ShareZtDaoRuActivity.this;
                r1.l();
                TipPop tipPop = new TipPop(r1);
                tipPop.l0(this.a);
                tipPop.g0();
                tipPop.r0();
                tipPop.h0("退出");
                if (this.a.contains("成功")) {
                    tipPop.h0("去使用");
                }
                tipPop.p0(new a());
                tipPop.a0();
            }
        }

        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v0, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r8v1 */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            TemplateEntity templateEntity;
            Handler m;
            RunnableC0075b runnableC0075b;
            String str;
            boolean z;
            String str2;
            String z2;
            String str3 = "场景组导入失败";
            ShareZtDaoRuActivity.this.y(200);
            ShareZtDaoRuActivity.this.C("正在导入，请稍后...");
            StringBuilder sb = new StringBuilder();
            sb.append(ShareZtDaoRuActivity.this.getExternalFilesDir("live_theme"));
            String str4 = File.separator;
            sb.append(str4);
            sb.append("daoru");
            String sb2 = sb.toString();
            e.e(sb2);
            String str5 = sb2 + str4 + c0.a(ShareZtDaoRuActivity.this.i);
            glide.w_.a.m.c.e(str5);
            glide.w_.a.m.a.b("aaat", "zipSavaPath:" + str5);
            ShareZtDaoRuActivity shareZtDaoRuActivity = ShareZtDaoRuActivity.this;
            TemplateEntity templateEntity2 = shareZtDaoRuActivity.j;
            shareZtDaoRuActivity.O(templateEntity2, str5);
            ShareZtDaoRuActivity.this.N();
            try {
                try {
                    c cVar = new c(str5);
                    cVar.j("UTF-8");
                    cVar.k(c0.c());
                    ShareZtDaoRuActivity.this.n = new Timer();
                    ShareZtDaoRuActivity.this.n.schedule(new a(cVar), 0L, 1000L);
                    cVar.f(sb2);
                    ShareZtDaoRuActivity.this.N();
                    str = "";
                    File[] listFiles = new File(sb2).listFiles();
                    if (listFiles != null) {
                        z = false;
                        for (File file : listFiles) {
                            if (file.isDirectory()) {
                                str = file.getAbsolutePath();
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (!z) {
                        str = sb2;
                    }
                    glide.w_.a.m.a.b("aaat", "fileSavePath:" + str);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str);
                    str2 = File.separator;
                    sb3.append(str2);
                    sb3.append("ztJson.txt");
                    String sb4 = sb3.toString();
                    glide.w_.a.m.a.b("aaat", "txtPath:" + sb4);
                    z2 = e.z(sb4);
                    glide.w_.a.m.a.b("aaat", "ztJson:" + z2);
                } catch (Throwable th) {
                    th = th;
                    ShareZtDaoRuActivity.this.o();
                    ShareZtDaoRuActivity.this.N();
                    e.e(sb2);
                    glide.w_.a.m.a.b("aaat", "finally_fileSavePath:" + sb2);
                    glide.w_.a.m.a.b("aaat", "finally_zipSavaPath:" + str5);
                    ShareZtDaoRuActivity.this.m().post(new RunnableC0075b("场景组导入失败", templateEntity2));
                    throw th;
                }
            } catch (Exception e) {
                e = e;
                templateEntity = null;
            } catch (Throwable th2) {
                th = th2;
                templateEntity2 = 0;
                ShareZtDaoRuActivity.this.o();
                ShareZtDaoRuActivity.this.N();
                e.e(sb2);
                glide.w_.a.m.a.b("aaat", "finally_fileSavePath:" + sb2);
                glide.w_.a.m.a.b("aaat", "finally_zipSavaPath:" + str5);
                ShareZtDaoRuActivity.this.m().post(new RunnableC0075b("场景组导入失败", templateEntity2));
                throw th;
            }
            if (!TextUtils.isEmpty(z2)) {
                LiveThemeBean liveThemeBean = (LiveThemeBean) glide.c().fromJson(z2, LiveThemeBean.class);
                String str6 = glide.w_.a.b.a.h + str2 + liveThemeBean.getName();
                glide.w_.a.m.c.f(str6);
                File[] listFiles2 = new File(str).listFiles();
                if (listFiles2 != null) {
                    for (File file2 : listFiles2) {
                        if (file2.isFile()) {
                            String name = file2.getName();
                            if (!name.endsWith(".txt") && !name.endsWith(".zip")) {
                                glide.w_.a.m.a.b("aaat", "解压后的各文件路径:" + file2.getAbsolutePath());
                                glide.w_.a.m.a.b("aaat", "解压后的各文件_name:" + name);
                                String str7 = str6 + File.separator + name;
                                glide.w_.a.m.a.b("aaat", "导入的主题各文件需要保存的路径:" + str7);
                                if (!e.r(str7)) {
                                    e.x(file2, new File(str7));
                                }
                            }
                        }
                    }
                }
                if (e.t(str6)) {
                    templateEntity = new glide.r_.a.n.a().f(liveThemeBean, false);
                    try {
                        i0 i0Var = new i0();
                        i0Var.j(1);
                        q.a.a.c.c().l(i0Var);
                        str3 = "场景组导入成功";
                        ShareZtDaoRuActivity.this.o();
                        ShareZtDaoRuActivity.this.N();
                        e.e(sb2);
                        glide.w_.a.m.a.b("aaat", "finally_fileSavePath:" + sb2);
                        glide.w_.a.m.a.b("aaat", "finally_zipSavaPath:" + str5);
                        m = ShareZtDaoRuActivity.this.m();
                        runnableC0075b = new RunnableC0075b(str3, templateEntity);
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        glide.w_.a.m.a.b("aaat", "catch:" + e.getMessage());
                        ShareZtDaoRuActivity.this.o();
                        ShareZtDaoRuActivity.this.N();
                        e.e(sb2);
                        glide.w_.a.m.a.b("aaat", "finally_fileSavePath:" + sb2);
                        glide.w_.a.m.a.b("aaat", "finally_zipSavaPath:" + str5);
                        m = ShareZtDaoRuActivity.this.m();
                        runnableC0075b = new RunnableC0075b("场景组导入失败", templateEntity);
                        m.post(runnableC0075b);
                    }
                    m.post(runnableC0075b);
                }
                ShareZtDaoRuActivity.this.o();
            } else {
                ShareZtDaoRuActivity.this.o();
            }
            templateEntity = null;
            ShareZtDaoRuActivity.this.o();
            ShareZtDaoRuActivity.this.N();
            e.e(sb2);
            glide.w_.a.m.a.b("aaat", "finally_fileSavePath:" + sb2);
            glide.w_.a.m.a.b("aaat", "finally_zipSavaPath:" + str5);
            m = ShareZtDaoRuActivity.this.m();
            runnableC0075b = new RunnableC0075b(str3, templateEntity);
            m.post(runnableC0075b);
        }
    }

    public static void P(Context context, Uri uri) {
        glide.w_.a.b.c.i().e(ShareZtDaoRuActivity.class);
        Intent intent = new Intent(context, (Class<?>) ShareZtDaoRuActivity.class);
        intent.setData(uri);
        context.startActivity(intent);
    }

    public final void N() {
        Timer timer = this.n;
        if (timer != null) {
            timer.cancel();
            this.n = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007f A[Catch: Exception -> 0x007b, TRY_LEAVE, TryCatch #4 {Exception -> 0x007b, blocks: (B:38:0x0077, B:31:0x007f), top: B:37:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String O(java.io.InputStream r10, java.lang.String r11) {
        /*
            r9 = this;
            r9.N()
            java.util.Timer r0 = new java.util.Timer
            r0.<init>()
            r9.n = r0
            com.luxin.yichuang.ui.act.ShareZtDaoRuActivity$a r1 = new com.luxin.yichuang.ui.act.ShareZtDaoRuActivity$a
            r1.<init>()
            r2 = 0
            r4 = 1000(0x3e8, double:4.94E-321)
            r0.schedule(r1, r2, r4)
            r0 = 0
            if (r10 == 0) goto L87
            r1 = 0
            int r2 = r10.available()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r9.l = r2     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r2 = 8192(0x2000, float:1.14794E-41)
            byte[] r3 = new byte[r2]     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r4.<init>(r11)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
        L2a:
            int r5 = r10.read(r3)     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L73
            r6 = -1
            if (r5 == r6) goto L3e
            r4.write(r3, r1, r5)     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L73
            r4.flush()     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L73
            long r5 = r9.m     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L73
            long r7 = (long) r2     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L73
            long r5 = r5 + r7
            r9.m = r5     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L73
            goto L2a
        L3e:
            r0 = r4
            goto L87
        L40:
            r11 = move-exception
            goto L46
        L42:
            r11 = move-exception
            goto L75
        L44:
            r11 = move-exception
            r4 = r0
        L46:
            r11.printStackTrace()     // Catch: java.lang.Throwable -> L73
            java.lang.String r2 = "FileUtils"
            java.util.Locale r3 = java.util.Locale.getDefault()     // Catch: java.lang.Throwable -> L73
            java.lang.String r5 = "copyFile: [%s]"
            r6 = 1
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L73
            java.lang.String r7 = r11.getMessage()     // Catch: java.lang.Throwable -> L73
            r6[r1] = r7     // Catch: java.lang.Throwable -> L73
            java.lang.String r1 = java.lang.String.format(r3, r5, r6)     // Catch: java.lang.Throwable -> L73
            android.util.Log.e(r2, r1, r11)     // Catch: java.lang.Throwable -> L73
            if (r10 == 0) goto L69
            r10.close()     // Catch: java.lang.Exception -> L67
            goto L69
        L67:
            r10 = move-exception
            goto L6f
        L69:
            if (r4 == 0) goto L72
            r4.close()     // Catch: java.lang.Exception -> L67
            goto L72
        L6f:
            r10.printStackTrace()
        L72:
            return r0
        L73:
            r11 = move-exception
            r0 = r4
        L75:
            if (r10 == 0) goto L7d
            r10.close()     // Catch: java.lang.Exception -> L7b
            goto L7d
        L7b:
            r10 = move-exception
            goto L83
        L7d:
            if (r0 == 0) goto L86
            r0.close()     // Catch: java.lang.Exception -> L7b
            goto L86
        L83:
            r10.printStackTrace()
        L86:
            throw r11
        L87:
            if (r10 == 0) goto L8f
            r10.close()     // Catch: java.lang.Exception -> L8d
            goto L8f
        L8d:
            r10 = move-exception
            goto L95
        L8f:
            if (r0 == 0) goto L98
            r0.close()     // Catch: java.lang.Exception -> L8d
            goto L98
        L95:
            r10.printStackTrace()
        L98:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.ShareZtDaoRuActivity.O(java.io.InputStream, java.lang.String):java.lang.String");
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_share_zt_dao_ru;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_login, R.id.tv_dao_ru, 2131364579})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364579) {
            finish();
            return;
        }
        if (id != 2131364671) {
            if (id != 2131365003) {
                return;
            }
            l();
            LoginActivity.i0(this, 3);
            return;
        }
        if (this.h == 0) {
            l();
            VipActivity.W0(this);
        } else if (this.i != null) {
            this.k = true;
            this.llDaoRu.setVisibility(8);
            new b().start();
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        try {
            N();
            InputStream inputStream = this.j;
            if (inputStream != null) {
                inputStream.close();
                this.j = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        String str;
        String str2;
        super.onResume();
        this.rlLogin.setVisibility(8);
        this.llDaoRu.setVisibility(8);
        if (!glide.w_.a.b.b.n()) {
            this.rlLogin.setVisibility(0);
            return;
        }
        if (this.k) {
            return;
        }
        this.llDaoRu.setVisibility(0);
        int q = s.i().q();
        UserBean j = glide.w_.a.b.b.j();
        String str3 = "非会员";
        if (j.getVipStatus() == 1) {
            if (j.getVipType2() == 4) {
                this.g = 10;
                str2 = "金牌会员";
            } else if (j.getVipId() != 138 && j.getVipId() != 141) {
                if (j.getVipId() != 139 && j.getVipId() != 142) {
                    if (!TextUtils.isEmpty(j.getVipTimeout())) {
                        this.g = 10;
                        str3 = "SVIP月卡会员";
                    }
                    str2 = str3;
                } else {
                    this.g = 10;
                    str2 = "SVIP年卡会员";
                }
            } else {
                this.g = 10;
                str2 = "SVIP终身会员";
            }
        } else {
            if (j.getVipType2() == 1) {
                this.g = 2;
                str = "特惠会员";
            } else {
                str = "非会员";
            }
            if (j.getVipType2() == 3) {
                this.g = 1;
                str = "特邀会员";
            }
            if (j.getVipType2() == 5) {
                this.g = 2;
                str = "特供会员";
            }
            if (j.getVipType2() == 6) {
                this.g = 2;
                str2 = "普通VIP";
            } else {
                str2 = str;
            }
            TextUtils.equals(str2, "非会员");
        }
        this.tvDaoRu.setText("确认导入");
        int i = this.g;
        if (i == 10) {
            this.tvVipInfo.setText("您当前是" + str2 + "\n已导入" + q + "组，可以无限制导入");
            this.h = 10;
            return;
        }
        int i2 = i - q;
        this.h = i2;
        if (i2 < 0) {
            this.h = 0;
        }
        String str4 = "您当前是" + str2 + "\n已导入" + q + "组，还可以导入" + this.h + "组";
        if (this.h == 0) {
            str4 = str4 + "\n需要升级会员";
            this.tvDaoRu.setText("升级会员");
        }
        this.tvVipInfo.setText(str4);
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("导入分享的场景组模板");
        this.e.f(8);
        Uri uri = this.i;
        if (uri != null) {
            this.tvDaoRuZipName.setText("选择了“" + c0.a(uri) + "”准备导入");
        } else {
            this.tvDaoRuZipName.setVisibility(8);
        }
        SpannableString spannableString = new SpannableString("导入规则：\n特邀会员可导入1组场景\n普通会员可导入2组场景\nSVIP超级会员可无限制导入\n金牌会员可无限制导入/导出");
        spannableString.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099828)), 53, 58, 17);
        this.tvDaoRuRule.setText(spannableString);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.i = intent.getData();
        try {
            this.j = getContentResolver().openInputStream(this.i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

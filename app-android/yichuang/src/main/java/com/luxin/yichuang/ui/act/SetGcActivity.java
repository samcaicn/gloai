package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.SearchGcAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.SearchGcBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import glide.r_.a.d.p;
import glide.r_.a.d.r;
import glide.r_.a.n.g.q;
import glide.r_.a.p.a0;
import glide.r_.a.p.u;
import glide.t_.a.f;
import glide.w_.a.f.h_.l;
import glide.w_.a.f.h_.m;
import glide.w_.a.m.e;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jsoup.nodes.Element;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SetGcActivity extends BaseActivity {

    @BindView(R.id.edit_gc)
    public EditText editGc;

    @BindView(R.id.et_search)
    public EditText etSearch;

    @BindView(R.id.fl_ss_tip)
    public FrameLayout flSsTip;
    public int g;
    public SearchGcAdapter h;
    public long i;

    @BindView(R.id.iv_gc_copy)
    public ImageView ivGcCopy;
    public SoundEffectEntity j;
    public boolean k;
    public String l;

    @BindView(R.id.ll_no_data)
    public LinearLayout llNoData;

    @BindView(R.id.ll_ss_gc)
    public LinearLayout llSsGc;

    @BindView(R.id.ll_zt_gc)
    public LinearLayout llZtGc;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.tv_complete)
    public TextView tvComplete;

    @BindView(R.id.tv_no_data_tip)
    public TextView tvNoDataTip;

    @BindView(R.id.tv_zt_gc)
    public TextView tvZtGc;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SetGcActivity, android.app.Activity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            SearchGcBean searchGcBean = (SearchGcBean) SetGcActivity.this.h.getItem(i);
            int id = view.getId();
            if (id == 2131362243 || id == 2131362449) {
                var r4 = SetGcActivity.this;
                r4.l();
                SetGcActivity.this.I(r4.getExternalFilesDir("gc").getAbsolutePath() + "/" + (System.currentTimeMillis() + ".lrc"), searchGcBean.getGcDownloadUrl());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends l {
        public final /* synthetic */ String a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                SetGcActivity.this.C("歌词下载进度" + this.a + "%");
            }
        }

        /* renamed from: com.luxin.yichuang.ui.act.SetGcActivity$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0073b implements Runnable {
            public RunnableC0073b() {
            }

            /* JADX WARN: Type inference failed for: r0v4, types: [com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SetGcActivity, android.app.Activity] */
            @Override // java.lang.Runnable
            public void run() {
                SetGcActivity.this.o();
                glide.w_.a.m.b.f("歌词下载成功");
                var r0 = SetGcActivity.this;
                r0.l();
                if (!TextUtils.equals(r0.getExternalFilesDir("gc").getAbsolutePath() + File.separator + "slgc.lrc", SetGcActivity.this.j.getSoundEffectLyricPath())) {
                    e.e(SetGcActivity.this.j.getSoundEffectLyricPath());
                }
                List<SoundEffectEntity> e = q.b().e();
                SetGcActivity.this.L('s' + new Gson().toJson(e));
                if (glide.r_.a.n.e.a().equals(SetGcActivity.this.j.getId())) {
                    glide.r_.a.n.e.d = b.this.a;
                    q.a.a.c.c().l(new r());
                }
                SetGcActivity.this.j.setSoundEffectLyricPath(b.this.a);
                q.b().h(SetGcActivity.this.j);
                q.a.a.c.c().l(new p("sound_effect_refresh"));
                glide.w_.a.b.c.i().e(SetGcActivity.class);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SetGcActivity.this.o();
                glide.w_.a.m.b.f("歌词下载失败");
            }
        }

        public b(String str) {
            this.a = str;
        }

        public void onComplete() {
            SetGcActivity setGcActivity = SetGcActivity.this;
            if (setGcActivity.recyclerView == null) {
                return;
            }
            setGcActivity.m().post(new RunnableC0073b());
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SetGcActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            SetGcActivity setGcActivity = SetGcActivity.this;
            if (setGcActivity.recyclerView == null) {
                return;
            }
            setGcActivity.m().post(new c());
            glide.b("onFail:" + th);
            var r3 = SetGcActivity.this;
            r3.l();
            if (a0.a(r3)) {
                return;
            }
            glide.w_.a.m.b.f("下载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (SetGcActivity.this.recyclerView == null || eVar.c() <= 0) {
                return;
            }
            SetGcActivity.this.m().post(new a((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends Thread {
        public final /* synthetic */ String a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ List a;

            public a(List list) {
                this.a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                FrameLayout frameLayout = SetGcActivity.this.flSsTip;
                if (frameLayout == null) {
                    return;
                }
                frameLayout.setVisibility(8);
                SetGcActivity.this.h.b(c.this.a);
                SetGcActivity.this.h.setList(this.a);
                if (this.a.size() != 0) {
                    SetGcActivity.this.llNoData.setVisibility(8);
                    return;
                }
                SetGcActivity.this.llNoData.setVisibility(0);
                String str = "暂无“" + c.this.a + "”的歌词\n你可以选择粘贴歌词到该音乐";
                if (TextUtils.isEmpty(c.this.a)) {
                    return;
                }
                SpannableString spannableString = new SpannableString(str);
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#349EFD"));
                int indexOf = str.indexOf(c.this.a);
                int length = c.this.a.length() + indexOf;
                if (indexOf < 0 || length > str.length()) {
                    return;
                }
                spannableString.setSpan(foregroundColorSpan, indexOf, length, 17);
                SetGcActivity.this.tvNoDataTip.setText(spannableString);
            }
        }

        public c(String str) {
            this.a = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AppCompatActivity appCompatActivity;
            Runnable aVar;
            ArrayList arrayList = new ArrayList();
            try {
                try {
                    Iterator it = q.b.a.a("https://www.8lrc.com/search/?key=" + this.a).get().N0("cicont").iterator();
                    while (it.hasNext()) {
                        Element first = ((Element) it.next()).N0("tGequ").first();
                        String mVar = first.toString();
                        glide.w_.a.m.a.b("aaat", "tGequ.toString()" + first.toString());
                        int indexOf = mVar.indexOf("geci/") + 5;
                        int indexOf2 = mVar.indexOf(".htm");
                        glide.w_.a.m.a.b("aaat", "idStartIndex:" + indexOf);
                        glide.w_.a.m.a.b("aaat", "idEndIndex:" + indexOf2);
                        String substring = mVar.substring(indexOf, indexOf2);
                        glide.w_.a.m.a.b("aaat", "id:" + substring);
                        if (mVar.contains("<font")) {
                            String substring2 = mVar.substring(mVar.indexOf("<font"));
                            glide.w_.a.m.a.b("aaat", "font:" + substring2);
                            String substring3 = substring2.substring(0, substring2.indexOf(">") + 1);
                            glide.w_.a.m.a.b("aaat", "fonta:" + substring3);
                            String replace = substring2.replace(substring3, "").replace("</font>", "").replace("amp;", "").replace("</a>", "");
                            glide.w_.a.m.a.b("aaat", "gcTitle:" + replace);
                            SearchGcBean searchGcBean = new SearchGcBean();
                            searchGcBean.setGcTitle(replace);
                            searchGcBean.setGcDownloadUrl("https://www.8lrc.com/downlrc.php?id=" + substring);
                            arrayList.add(searchGcBean);
                        } else {
                            String replace2 = mVar.replace("<a href=\"/geci/" + substring + ".htm\" class=\"tGequ\">", "").replace("</a>", "");
                            SearchGcBean searchGcBean2 = new SearchGcBean();
                            searchGcBean2.setGcTitle(replace2);
                            searchGcBean2.setGcDownloadUrl("https://www.8lrc.com/downlrc.php?id=" + substring);
                            arrayList.add(searchGcBean2);
                        }
                    }
                    SetGcActivity.this.o();
                    appCompatActivity = SetGcActivity.this;
                    aVar = new a(arrayList);
                } catch (Exception e) {
                    e.printStackTrace();
                    SetGcActivity.this.o();
                    appCompatActivity = SetGcActivity.this;
                    aVar = new a(arrayList);
                }
                appCompatActivity.runOnUiThread(aVar);
            } catch (Throwable th) {
                SetGcActivity.this.o();
                SetGcActivity.this.runOnUiThread(new a(arrayList));
                throw th;
            }
        }
    }

    public static void J(Context context, int i, SoundEffectEntity soundEffectEntity) {
        Intent intent = new Intent(context, (Class<?>) SetGcActivity.class);
        intent.putExtra("type", i);
        intent.putExtra("soundEffectEntity", soundEffectEntity);
        intent.putExtra("isTipPopEditSkip", true);
        context.startActivity(intent);
    }

    public static void N(Context context, int i, SoundEffectEntity soundEffectEntity) {
        Intent intent = new Intent(context, (Class<?>) SetGcActivity.class);
        intent.putExtra("type", i);
        intent.putExtra("soundEffectEntity", soundEffectEntity);
        context.startActivity(intent);
    }

    public final void I(String str, String str2) {
        C("正在下载歌词，请稍后...");
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        m.j().s(file);
        m.j().r(str2, new b(str));
    }

    public final void K() {
        y(200);
        String obj = this.etSearch.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            glide.w_.a.m.b.f("请输入歌曲名称");
        } else {
            C("正在搜索，请稍后..");
            new c(obj).start();
        }
    }

    public synchronized void L(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    public final void M() {
        this.llSsGc.setVisibility(8);
        this.llNoData.setVisibility(8);
        this.llZtGc.setVisibility(8);
        int i = this.g;
        if (i == 1) {
            this.e.setTitle("搜索歌词");
            this.llSsGc.setVisibility(0);
            return;
        }
        if (i == 2) {
            if (this.k) {
                this.ivGcCopy.setVisibility(8);
                this.e.setTitle("编辑歌词");
                if (e.q(this.j.getSoundEffectLyricPath())) {
                    String b2 = u.b(this.j.getSoundEffectLyricPath());
                    this.l = b2;
                    if (!TextUtils.isEmpty(b2)) {
                        this.editGc.setText(this.l);
                    }
                }
            } else {
                this.ivGcCopy.setVisibility(0);
                this.e.setTitle("粘贴歌词");
            }
            this.llZtGc.setVisibility(0);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_set_gc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c1 A[Catch: IOException -> 0x01bd, TRY_LEAVE, TryCatch #6 {IOException -> 0x01bd, blocks: (B:71:0x01b9, B:64:0x01c1), top: B:70:0x01b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @butterknife.OnClick({com.luxin.yichuang.R.id.tv_search, com.luxin.yichuang.R.id.tv_zt_gc, com.luxin.yichuang.R.id.iv_gc_copy, com.luxin.yichuang.R.id.tv_complete})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onClick(android.view.View r7) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.SetGcActivity.onClick(android.view.View):void");
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setIvBg(2131099961);
        this.e.f(8);
        M();
        this.etSearch.setText(this.j.getSoundEffectName().replace(".mp3", ""));
        RecyclerView recyclerView = this.recyclerView;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        SearchGcAdapter searchGcAdapter = new SearchGcAdapter(new ArrayList());
        this.h = searchGcAdapter;
        searchGcAdapter.addChildClickViewIds(new int[]{R.id.iv_download, 2131362243});
        this.h.setOnItemChildClickListener(new a());
        this.recyclerView.setAdapter(this.h);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getIntExtra("type", 0);
        this.j = (SoundEffectEntity) intent.getParcelableExtra("soundEffectEntity");
        this.k = intent.getBooleanExtra("isTipPopEditSkip", false);
    }
}

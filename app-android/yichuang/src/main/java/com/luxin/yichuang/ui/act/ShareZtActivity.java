package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.os.Environment;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ShareZtBgAdapter;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.view.VideoView4;
import com.luxin.yichuang.view.XLinearLayoutManager;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import glide.r_.a.n.g.s;
import glide.r_.a.p.c0;
import glide.w_.a.m.j;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import n.a.a.d.m;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShareZtActivity extends BaseActivity {
    public TemplateEntity g;
    public ShareZtBgAdapter h;
    public FrameLayout i;
    public String j;
    public int k = 0;
    public String l;
    public boolean m;
    public long n;
    public n.a.a.e.a o;
    public n.a.a.a.c p;

    @BindView(R.id.rv_bg)
    public RecyclerView rvBg;

    @BindView(R.id.tv_info)
    public TextView tvInfo;

    @BindView(R.id.tv_share_file_info)
    public TextView tvShareFileInfo;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(ShareZtActivity shareZtActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<BgBean>> {
        public b(ShareZtActivity shareZtActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends RecyclerView.OnScrollListener {
        public final /* synthetic */ XLinearLayoutManager a;

        public c(XLinearLayoutManager xLinearLayoutManager) {
            this.a = xLinearLayoutManager;
        }

        /* JADX WARN: Type inference failed for: r1v11, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ShareZtActivity] */
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (this.a.findFirstVisibleItemPosition() < 0) {
                return;
            }
            if (i != 0) {
                if (i == 1) {
                    glide.w_.a.m.a.b("aaat", "SCROLL_STATE_DRAGGING_正在被外部拖拽");
                    return;
                } else {
                    if (i != 2) {
                        return;
                    }
                    glide.w_.a.m.a.b("aaat", "SCROLL_STATE_SETTLING_自动滚动开始");
                    return;
                }
            }
            glide.w_.a.m.a.b("aaat", "SCROLL_STATE_IDLE_停止滚动");
            if (ShareZtActivity.this.i != null) {
                ShareZtActivity.this.i.removeAllViews();
                ShareZtActivity.this.i = null;
            }
            int findFirstVisibleItemPosition = this.a.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = this.a.findLastVisibleItemPosition();
            glide.w_.a.m.a.b("aaac", "firstItemPosition:" + findFirstVisibleItemPosition);
            glide.w_.a.m.a.b("aaac", "lastItemPosition:" + findLastVisibleItemPosition);
            int i2 = (findLastVisibleItemPosition - findFirstVisibleItemPosition) + 1;
            glide.w_.a.m.a.b("aaac", "childCount:" + i2);
            int i3 = (i2 / 2) + findFirstVisibleItemPosition;
            if (findFirstVisibleItemPosition != findLastVisibleItemPosition) {
                findFirstVisibleItemPosition = i3;
            }
            glide.w_.a.m.a.b("aaac", "centerPosition:" + i2);
            if (ShareZtActivity.this.h.getData().size() < findFirstVisibleItemPosition) {
                return;
            }
            BgBean bgBean = (BgBean) ShareZtActivity.this.h.getItem(findFirstVisibleItemPosition);
            if (glide.w_.a.m.e.v(bgBean.getBgPath())) {
                FrameLayout frameLayout = (FrameLayout) ShareZtActivity.this.h.getViewByPosition(findFirstVisibleItemPosition, R.id.fl_videoPlayView);
                ShareZtActivity.this.i = frameLayout;
                if (frameLayout != null) {
                    var r1 = ShareZtActivity.this;
                    r1.l();
                    VideoView4 videoView4 = new VideoView4(r1);
                    videoView4.setVoiceNum(1.0f);
                    videoView4.setQp(true);
                    videoView4.setVideoPath(bgBean.getBgPath());
                    ShareZtActivity.this.i.addView(videoView4);
                    glide.w_.a.m.a.b("aaac", "mflVideoPlayView.addView:" + bgBean.getBgPath());
                }
            }
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            ShareZtActivity.this.S(recyclerView);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShareZtActivity.this.rvBg.smoothScrollToPosition(0);
            ShareZtActivity shareZtActivity = ShareZtActivity.this;
            shareZtActivity.S(shareZtActivity.rvBg);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements FileFilter {
        public e(ShareZtActivity shareZtActivity) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.isHidden();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ BaseActivity b;
        public final /* synthetic */ TemplateEntity c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(f fVar) {
            }
        }

        public f(String str, BaseActivity baseActivity, TemplateEntity templateEntity, String str2, String str3) {
            this.a = str;
            this.b = baseActivity;
            this.c = templateEntity;
            this.d = str2;
            this.e = str3;
        }

        /* JADX WARN: Type inference failed for: r0v32, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ShareZtActivity] */
        /* JADX WARN: Type inference failed for: r0v36, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ShareZtActivity] */
        /* JADX WARN: Type inference failed for: r6v4, types: [com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ShareZtActivity, android.app.Activity] */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (!TextUtils.isEmpty(ShareZtActivity.this.l)) {
                if (!TextUtils.isEmpty(this.a)) {
                    var r0 = ShareZtActivity.this;
                    r0.l();
                    c0.e(r0, ShareZtActivity.this.l, this.a);
                } else {
                    glide.w_.a.m.b.f("场景组分享zip文件保存成功");
                }
                ShareZtActivity.this.V();
                return;
            }
            ShareZtActivity.this.y(200);
            ShareZtActivity.this.t();
            this.b.C("正在打包，请稍后...");
            HashMap hashMap = new HashMap();
            ShareZtActivity.this.U();
            String T = ShareZtActivity.this.T();
            glide.w_.a.m.c.f(T);
            List<BgBean> list = (List) new Gson().fromJson(this.c.getBgBeanJson(), new a(this).getType());
            float x = glide.w_.a.m.c.x();
            if (list.size() > 0) {
                var r6 = ShareZtActivity.this;
                r6.l();
                String absolutePath = r6.getExternalFilesDir("bg_file").getAbsolutePath();
                String absolutePath2 = CommonApp.e().getExternalFilesDir(null).getAbsolutePath();
                for (BgBean bgBean : list) {
                    String bgPath = bgBean.getBgPath();
                    bgBean.setYunJinDownloadJson(bgBean.getYunJinEntityJson());
                    bgBean.setFenShenDownloadJson(bgBean.getFenShenJson());
                    bgBean.setScreenWidth(glide.w_.a.m.c.y());
                    bgBean.setScreenHeight(x);
                    String str = (String) hashMap.get(bgPath);
                    if (!TextUtils.isEmpty(str)) {
                        bgBean.setDownloadUrl(str);
                    } else {
                        String name = new File(bgPath).getName();
                        if (bgPath.contains(absolutePath) || !bgPath.contains(absolutePath2) || bgPath.contains("material/jie_ping")) {
                            name = glide.w_.a.b.b.i() + "_" + name;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(this.d);
                        String str2 = File.separator;
                        sb.append(str2);
                        sb.append(name);
                        bgBean.setDownloadUrl(sb.toString());
                        String str3 = T + str2 + name;
                        glide.w_.a.m.e.x(new File(bgPath), new File(str3));
                        hashMap.put(bgPath, str3);
                    }
                    List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean.getRelevancePendantBeanList();
                    if (relevancePendantBeanList != null && relevancePendantBeanList.size() > 0) {
                        for (BgBean.RelevancePendantBean relevancePendantBean : relevancePendantBeanList) {
                            relevancePendantBean.setScreenWidth(glide.w_.a.m.c.y());
                            relevancePendantBean.setScreenHeight(x);
                            String pendantBgPath = relevancePendantBean.getPendantBgPath();
                            String str4 = (String) hashMap.get(pendantBgPath);
                            if (!TextUtils.isEmpty(str4)) {
                                relevancePendantBean.setDownloadUrl(str4);
                            } else {
                                String name2 = new File(pendantBgPath).getName();
                                glide.w_.a.m.a.b("aaxx", "pendantPath:" + pendantBgPath);
                                if (!pendantBgPath.contains(absolutePath2) || pendantBgPath.contains("xc_cp_")) {
                                    name2 = glide.w_.a.b.b.i() + "_" + name2;
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(this.d);
                                String str5 = File.separator;
                                sb2.append(str5);
                                sb2.append(name2);
                                relevancePendantBean.setDownloadUrl(sb2.toString());
                                glide.w_.a.m.e.x(new File(pendantBgPath), new File(T + str5 + name2));
                            }
                        }
                    }
                }
            }
            this.c.setBgBeanJson(glide.w_.a.m.f.a(list));
            this.c.setUserId(glide.w_.a.b.b.i());
            LiveThemeBean liveThemeBean = new LiveThemeBean(Parcel.obtain());
            liveThemeBean.setName(this.e);
            liveThemeBean.setThemejson(glide.w_.a.m.f.a(this.c));
            liveThemeBean.setId(99999);
            ShareZtActivity.this.Y(T + File.separator + "ztJson.txt", glide.w_.a.m.f.a(liveThemeBean));
            try {
                ShareZtActivity.this.l = T + ".zip";
                if (ShareZtActivity.this.p != null) {
                    try {
                        ShareZtActivity.this.p = null;
                        if (ShareZtActivity.this.o != null) {
                            ShareZtActivity.this.o.a();
                            ShareZtActivity.this.o = null;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                ShareZtActivity shareZtActivity = ShareZtActivity.this;
                shareZtActivity.p = new n.a.a.a.c(shareZtActivity.l);
                ShareZtActivity.this.p.j("UTF-8");
                ShareZtActivity shareZtActivity2 = ShareZtActivity.this;
                shareZtActivity2.o = shareZtActivity2.p.h();
                m mVar = new m();
                mVar.t(true);
                mVar.u(0);
                mVar.v(c0.c());
                mVar.r(0);
                mVar.q(1);
                ShareZtActivity.this.p.c(T, mVar);
                this.b.o();
                glide.w_.a.m.e.e(T);
                if (!TextUtils.isEmpty(this.a)) {
                    var r02 = ShareZtActivity.this;
                    r02.l();
                    c0.e(r02, ShareZtActivity.this.l, this.a);
                } else {
                    glide.w_.a.m.b.f("场景组分享zip文件保存成功");
                }
                ShareZtActivity.this.V();
                ShareZtActivity.this.o();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void X(Context context, long j) {
        Intent intent = new Intent(context, (Class<?>) ShareZtActivity.class);
        intent.putExtra("cjzId", j);
        context.startActivity(intent);
    }

    public final void S(@NonNull RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            float min = 1.0f - (Math.min(1.0f, (Math.abs(childAt.getLeft() - recyclerView.getPaddingStart()) * 1.0f) / childAt.getWidth()) * 0.13999999f);
            childAt.setScaleY(min);
            childAt.setScaleX(min);
        }
    }

    public String T() {
        return (Environment.getExternalStorageDirectory().getAbsolutePath() + "/Download") + "/易创相机/场景组分享/" + this.j;
    }

    public final void U() {
        File[] listFiles = new File((Environment.getExternalStorageDirectory().getAbsolutePath() + "/Download") + "/易创相机/场景组分享/").listFiles(new e(this));
        if (listFiles != null) {
            int length = listFiles.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                File file = listFiles[i];
                glide.w_.a.m.a.b("aaae", "FileName:" + glide.w_.a.m.e.j(file.getPath()));
                if (TextUtils.equals(glide.w_.a.m.e.j(file.getPath()), this.j)) {
                    this.k++;
                    this.j = (this.g.getTemplateName() + "_" + j.i(System.currentTimeMillis())) + "_" + this.k;
                    U();
                    break;
                }
                i++;
            }
        }
        glide.w_.a.m.a.b("aaae", "bfFileName:" + this.j);
    }

    public final void V() {
    }

    public void W(TemplateEntity templateEntity, String str) {
        l();
        String str2 = templateEntity.getTemplateName() + "_" + System.currentTimeMillis();
        new f(str, this, templateEntity, glide.w_.a.b.a.h + File.separator + str2, str2).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0034 -> B:8:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            glide.w_.a.m.c.e(r4)
            java.io.File r0 = new java.io.File
            r0.<init>(r4)
            r4 = 0
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L27
            r2 = 0
            r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L27
            byte[] r4 = r5.getBytes()     // Catch: java.lang.Exception -> L21 java.lang.Throwable -> L38
            r1.write(r4)     // Catch: java.lang.Exception -> L21 java.lang.Throwable -> L38
            java.lang.String r4 = "aaat"
            java.lang.String r5 = "写入txt成功"
            glide.w_.a.m.a.b(r4, r5)     // Catch: java.lang.Exception -> L21 java.lang.Throwable -> L38
            r1.close()     // Catch: java.lang.Exception -> L33
            goto L37
        L21:
            r4 = move-exception
            goto L2a
        L23:
            r5 = move-exception
            r1 = r4
            r4 = r5
            goto L39
        L27:
            r5 = move-exception
            r1 = r4
            r4 = r5
        L2a:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L38
            if (r1 == 0) goto L37
            r1.close()     // Catch: java.lang.Exception -> L33
            goto L37
        L33:
            r4 = move-exception
            r4.printStackTrace()
        L37:
            return
        L38:
            r4 = move-exception
        L39:
            if (r1 == 0) goto L43
            r1.close()     // Catch: java.lang.Exception -> L3f
            goto L43
        L3f:
            r5 = move-exception
            r5.printStackTrace()
        L43:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.ShareZtActivity.Y(java.lang.String, java.lang.String):void");
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_share_zt;
    }

    @OnClick({R.id.tv_share_wx, R.id.tv_share_dd, R.id.tv_share_bd})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131365360) {
            W(this.g, "");
            this.m = true;
        } else if (id == 2131365362) {
            W(this.g, "com.alibaba.android.rimet");
        } else {
            if (id != 2131365365) {
                return;
            }
            W(this.g, "com.tencent.mm");
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        if (this.m) {
            return;
        }
        glide.w_.a.m.e.e(this.l);
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        this.j = this.g.getTemplateName() + "_" + j.i(System.currentTimeMillis());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        TemplateEntity B = s.i().B(Long.valueOf(this.n));
        this.g = B;
        if (B != null) {
            List<BgBean> list = (List) glide.w_.a.m.f.c().fromJson(this.g.getBgBeanJson(), new a(this).getType());
            ArrayList arrayList = new ArrayList();
            l();
            String absolutePath = getExternalFilesDir("bg_file").getAbsolutePath();
            String absolutePath2 = CommonApp.e().getExternalFilesDir(null).getAbsolutePath();
            for (BgBean bgBean : list) {
                String bgPath = bgBean.getBgPath();
                boolean z = true;
                boolean z2 = (bgPath.contains(absolutePath) || !bgPath.contains(absolutePath2) || bgPath.contains("material/jie_ping") || bgPath.contains(glide.w_.a.b.b.i())) ? false : true;
                Iterator<BgBean.RelevancePendantBean> it = bgBean.getRelevancePendantBeanList().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = z2;
                        break;
                    }
                    String pendantBgPath = it.next().getPendantBgPath();
                    if (pendantBgPath.contains(absolutePath2) && !pendantBgPath.contains("xc_cp_") && !pendantBgPath.contains(glide.w_.a.b.b.i())) {
                        break;
                    }
                }
                if (!z) {
                    arrayList.add(bgBean);
                }
            }
            this.g.setBgBeanJson(glide.w_.a.m.f.a(arrayList));
        }
        this.e.setTitle("分享自定义场景组模板");
        this.e.f(8);
        XLinearLayoutManager xLinearLayoutManager = new XLinearLayoutManager(CommonApp.e(), 0, false);
        this.rvBg.setLayoutManager(xLinearLayoutManager);
        List<BgBean> list2 = (List) new Gson().fromJson(this.g.getBgBeanJson(), new b(this).getType());
        String str = "场景组名称：" + this.g.getTemplateName();
        long j = 0;
        for (BgBean bgBean2 : list2) {
            j += new File(bgBean2.getBgPath()).length();
            List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean2.getRelevancePendantBeanList();
            if (relevancePendantBeanList != null && relevancePendantBeanList.size() > 0) {
                Iterator<BgBean.RelevancePendantBean> it2 = relevancePendantBeanList.iterator();
                while (it2.hasNext()) {
                    j += new File(it2.next().getPendantBgPath()).length();
                }
            }
        }
        this.tvInfo.setText(str + "\n文件大小：" + glide.w_.a.m.e.a(j) + "\n场景数量：" + list2.size());
        this.h = new ShareZtBgAdapter(list2);
        new PagerSnapHelper().attachToRecyclerView(this.rvBg);
        this.rvBg.addOnScrollListener(new c(xLinearLayoutManager));
        this.rvBg.setAdapter(this.h);
        this.rvBg.postDelayed(new d(), 10L);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.n = intent.getLongExtra("cjzId", 0L);
    }
}

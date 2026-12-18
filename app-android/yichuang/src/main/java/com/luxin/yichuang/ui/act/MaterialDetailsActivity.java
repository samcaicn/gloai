package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import butterknife.BindView;
import butterknife.OnClick;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.bean.TgCjDetailsBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.net.requestBean.MaterialDetarialsRequest;
import com.luxin.yichuang.pop.SceneSelThemePop;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.view.VideoPlayView2;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import glide.r_.a.n.g.s;
import glide.r_.a.p.a0;
import glide.r_.a.p.z;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialDetailsActivity extends BaseActivity {

    @BindView(R.id.rl_top)
    public RelativeLayout RlTop;

    @BindView(R.id.cardView)
    public CardView cardView;

    @BindView(R.id.fl_bottom)
    public LinearLayout flBottom;

    @BindView(R.id.fl_material_img)
    public FrameLayout flMaterialImg;
    public MaterialHotListBean.HotListBean i;

    @BindView(R.id.iv_is_need_vip)
    public ImageView ivIsNeedVip;

    @BindView(R.id.iv_material_details)
    public ImageView ivMaterialDetails;

    @BindView(R.id.iv_material_foreground)
    public ImageView ivMaterialForeground;
    public String l;

    @BindView(R.id.ll_download_material)
    public LinearLayout llDownloadMaterial;
    public int m;
    public boolean n;
    public String o;
    public String p;
    public int q;

    @BindView(R.id.rl_download_material)
    public RelativeLayout rlDownloadMaterial;
    public String s;

    @BindView(R.id.tv_download_info)
    public TextView tvDownloadInfo;

    @BindView(R.id.tv_download_title)
    public TextView tvDownloadTitle;

    @BindView(R.id.tv_left)
    public TextView tvLeft;

    @BindView(2131365057)
    public TextView tvName;

    @BindView(R.id.tv_show_or_hide_foreground)
    public TextView tvShowOrHideForeground;

    @BindView(R.id.tv_theme_help)
    public TextView tvThemeHelp;
    public int u;

    @BindView(R.id.videoPlayView)
    public VideoPlayView2 videoPlayView;

    @BindView(R.id.view_progress)
    public View viewProgress;
    public String x;
    public int g = -1;
    public String h = "";
    public String j = "";
    public String k = "";
    public boolean r = true;
    public int t = 2000;
    public final Runnable v = new g();
    public String w = "";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends glide.w_.a.f.h_.l {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        public void onComplete() {
            MaterialDetailsActivity materialDetailsActivity = MaterialDetailsActivity.this;
            if (materialDetailsActivity.tvDownloadTitle == null) {
                return;
            }
            materialDetailsActivity.n = false;
            glide.w_.a.m.a.c("onComplete:");
            glide.w_.a.m.e.A(MaterialDetailsActivity.this.l, MaterialDetailsActivity.this.k);
            glide.w_.a.m.e.e(MaterialDetailsActivity.this.l);
            MaterialDetailsActivity.this.tvDownloadInfo.setVisibility(8);
            MaterialDetailsActivity.this.tvDownloadTitle.setVisibility(0);
            MaterialDetailsActivity.this.tvDownloadTitle.setText("去直播间");
            if (glide.w_.a.b.b.m()) {
                glide.w_.a.b.b.C();
            }
            MaterialDetailsActivity.this.c0();
            if (MaterialDetailsActivity.this.i.getType() == 2) {
                MaterialDetailsActivity materialDetailsActivity2 = MaterialDetailsActivity.this;
                materialDetailsActivity2.videoPlayView.D(materialDetailsActivity2.k);
            } else {
                MaterialDetailsActivity materialDetailsActivity3 = MaterialDetailsActivity.this;
                materialDetailsActivity3.l();
                glide.g_.a.b.w(materialDetailsActivity3).t(MaterialDetailsActivity.this.k).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).A0(MaterialDetailsActivity.this.ivMaterialDetails);
            }
            MaterialDetailsActivity.this.tvThemeHelp.setVisibility(0);
            MaterialDetailsActivity.this.tvLeft.setVisibility(0);
            MaterialDetailsActivity.this.tvLeft.setText("去拍视频");
            ((LinearLayout.LayoutParams) MaterialDetailsActivity.this.tvLeft.getLayoutParams()).weight = 2.0f;
            MaterialDetailsActivity.this.viewProgress.setVisibility(8);
            MaterialDetailsActivity.this.rlDownloadMaterial.setBackgroundResource(2131232576);
            if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
                MaterialDetailsActivity.this.tvDownloadTitle.setText("已下载，添加到场景素材");
                MaterialDetailsActivity.this.tvLeft.setVisibility(8);
            }
            if (MaterialDetailsActivity.this.i.getLiveType() == 1) {
                MaterialDetailsActivity.this.tvLeft.setVisibility(8);
            }
            if (MaterialDetailsActivity.this.i.getLiveType() == 2) {
                MaterialDetailsActivity.this.rlDownloadMaterial.setVisibility(8);
            }
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.luxin.yichuang.ui.act.MaterialDetailsActivity, com.six.common.base.BaseActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            var r0 = MaterialDetailsActivity.this;
            if (r0.tvDownloadTitle == null) {
                return;
            }
            r0.l();
            if (!a0.a(r0)) {
                glide.w_.a.m.b.f("下载失败！请在网络通畅的情况下重试。");
            }
            MaterialDetailsActivity.this.n = false;
            MaterialDetailsActivity.this.tvDownloadTitle.setText("继续下载高清场景（" + MaterialDetailsActivity.this.q + "%）");
            StringBuilder sb = new StringBuilder();
            sb.append("onFail:");
            sb.append(th);
            glide.t_.a.f.b(sb.toString());
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (MaterialDetailsActivity.this.tvDownloadTitle == null || eVar.c() <= 0) {
                return;
            }
            MaterialDetailsActivity.this.n = true;
            MaterialDetailsActivity.this.q = (int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d);
            MaterialDetailsActivity.this.tvDownloadTitle.setText(this.a + "（" + MaterialDetailsActivity.this.q + "%）");
            if (MaterialDetailsActivity.this.m == 0 || MaterialDetailsActivity.this.q == 0) {
                return;
            }
            int i = (MaterialDetailsActivity.this.m * MaterialDetailsActivity.this.q) / 100;
            if (i >= MaterialDetailsActivity.this.m) {
                MaterialDetailsActivity.this.viewProgress.getLayoutParams().width = -1;
            } else {
                MaterialDetailsActivity.this.viewProgress.getLayoutParams().width = i;
            }
            MaterialDetailsActivity.this.viewProgress.requestLayout();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<Object>> {
        public b(MaterialDetailsActivity materialDetailsActivity) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends glide.w_.a.g.e {
        public final /* synthetic */ int a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.r_.a.f.b {
            public a() {
            }

            @Override // glide.r_.a.f.b
            public void a(boolean z) {
                if (!z && !glide.w_.a.b.b.o()) {
                    glide.r_.a.g.e.m();
                } else {
                    c cVar = c.this;
                    MaterialDetailsActivity.this.l0(cVar.a);
                }
            }
        }

        public c(int i) {
            this.a = i;
        }

        @Override // glide.w_.a.g.d
        public void c() {
            if (s.i().e() < glide.w_.a.b.b.j) {
                MaterialDetailsActivity.this.l0(this.a);
            } else {
                glide.r_.a.h.c.b(new a());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements SceneSelThemePop.b {
        public d() {
        }

        /* JADX WARN: Type inference failed for: r2v4, types: [android.content.Context, com.luxin.yichuang.ui.act.MaterialDetailsActivity, com.six.common.base.BaseActivity] */
        /* JADX WARN: Type inference failed for: r2v7, types: [android.content.Context, com.luxin.yichuang.ui.act.MaterialDetailsActivity, com.six.common.base.BaseActivity] */
        @Override // com.luxin.yichuang.pop.SceneSelThemePop.b
        public void a(TemplateEntity templateEntity) {
            MaterialDetailsActivity.this.Z(templateEntity);
            if (glide.w_.a.b.c.i().h(LmZbActivity.class) == null) {
                if (!glide.w_.a.b.b.n()) {
                    var r2 = MaterialDetailsActivity.this;
                    r2.l();
                    LoginActivity.i0(r2, 3);
                } else {
                    var r22 = MaterialDetailsActivity.this;
                    r22.l();
                    LmZbActivity.m6(r22);
                    glide.w_.a.b.c.i().e(MaterialSearchActivity.class);
                    MaterialDetailsActivity.this.finish();
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TypeToken<List<BgBean>> {
        public e(MaterialDetailsActivity materialDetailsActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TypeToken<List<BgBean>> {
        public f(MaterialDetailsActivity materialDetailsActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialDetailsActivity.this.f0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialDetailsActivity.this.e0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<MaterialHotListBean.HotListBean>> {
        public i() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<MaterialHotListBean.HotListBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                glide.w_.a.m.b.f("数据获取失败！");
                return;
            }
            MaterialDetailsActivity.this.i = baseObjectResponse.getData();
            String str2 = MaterialDetailsActivity.this.i.getName() + "." + MaterialDetailsActivity.this.i.getVideoUrl().split("\\.")[r5.length - 1];
            MaterialDetailsActivity materialDetailsActivity = MaterialDetailsActivity.this;
            StringBuilder sb = new StringBuilder();
            String str3 = glide.w_.a.b.a.f415f;
            sb.append(str3);
            String str4 = File.separator;
            sb.append(str4);
            sb.append("template_material");
            sb.append(str4);
            sb.append(str2);
            materialDetailsActivity.k = sb.toString();
            MaterialDetailsActivity.this.l = str3 + str4 + "template_material" + str4 + MaterialDetailsActivity.this.h + ".temp";
            if (!TextUtils.isEmpty(MaterialDetailsActivity.this.i.getBgBeanJson())) {
                BgBean bgBean = (BgBean) glide.w_.a.m.f.b(MaterialDetailsActivity.this.i.getBgBeanJson(), BgBean.class);
                MaterialDetailsActivity materialDetailsActivity2 = MaterialDetailsActivity.this;
                materialDetailsActivity2.k = (str3 + str4 + "template_material" + str4) + glide.w_.a.m.c.q(bgBean.getDownloadUrl());
            }
            MaterialDetailsActivity.this.e0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements VideoPlayView2.l {
        public final /* synthetic */ String a;

        public j(String str) {
            this.a = str;
        }

        @Override // com.luxin.yichuang.view.VideoPlayView2.l
        public void a() {
            MaterialDetailsActivity.this.videoPlayView.setVisibility(0);
            if (!TextUtils.isEmpty(MaterialDetailsActivity.this.s)) {
                MaterialDetailsActivity materialDetailsActivity = MaterialDetailsActivity.this;
                materialDetailsActivity.videoPlayView.setVideoForegroundPath(materialDetailsActivity.s);
            }
            if (glide.w_.a.m.e.v(this.a)) {
                MaterialDetailsActivity.this.g0(2000);
            } else {
                MaterialDetailsActivity.this.g0(1000);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends glide.g_.a.n.h.h<Drawable> {
        public k() {
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull Drawable drawable, @Nullable glide.g_.a.n.i.b<? super Drawable> bVar) {
            MaterialDetailsActivity.this.ivMaterialDetails.setImageDrawable(drawable);
            MaterialDetailsActivity.this.g0(1000);
            MaterialDetailsActivity.this.flMaterialImg.setVisibility(0);
            if (TextUtils.isEmpty(MaterialDetailsActivity.this.s)) {
                return;
            }
            MaterialDetailsActivity materialDetailsActivity = MaterialDetailsActivity.this;
            materialDetailsActivity.l();
            glide.g_.a.b.w(materialDetailsActivity).t(MaterialDetailsActivity.this.i.getForePic()).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).A0(MaterialDetailsActivity.this.ivMaterialForeground);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements glide.w_.a.i.b.a {
        public l() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            MaterialDetailsActivity.this.rlDownloadMaterial.performClick();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            MaterialDetailsActivity.this.q = 0;
            MaterialDetailsActivity.this.viewProgress.getLayoutParams().width = 0;
            MaterialDetailsActivity.this.viewProgress.requestLayout();
            glide.w_.a.m.e.e(MaterialDetailsActivity.this.l);
            MaterialDetailsActivity.this.rlDownloadMaterial.setBackgroundResource(2131232576);
            MaterialDetailsActivity.this.viewProgress.setVisibility(8);
            MaterialDetailsActivity.this.tvDownloadTitle.setText("下载此高清直播场景");
            MaterialDetailsActivity.this.tvLeft.setVisibility(8);
            MaterialDetailsActivity materialDetailsActivity = MaterialDetailsActivity.this;
            materialDetailsActivity.tvDownloadInfo.setText(materialDetailsActivity.o);
            if (glide.w_.a.b.b.m()) {
                return;
            }
            MaterialDetailsActivity.this.ivIsNeedVip.setVisibility(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements ViewTreeObserver.OnGlobalLayoutListener {
        public m() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            MaterialDetailsActivity.this.rlDownloadMaterial.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            MaterialDetailsActivity materialDetailsActivity = MaterialDetailsActivity.this;
            materialDetailsActivity.m = materialDetailsActivity.rlDownloadMaterial.getWidth();
            glide.t_.a.f.b("viewProgressWidth:" + MaterialDetailsActivity.this.m);
            if (MaterialDetailsActivity.this.m == 0 || MaterialDetailsActivity.this.q == 0) {
                return;
            }
            int i = (MaterialDetailsActivity.this.m * MaterialDetailsActivity.this.q) / 100;
            if (i >= MaterialDetailsActivity.this.m) {
                MaterialDetailsActivity.this.viewProgress.getLayoutParams().width = -1;
            } else {
                MaterialDetailsActivity.this.viewProgress.getLayoutParams().width = i;
            }
            MaterialDetailsActivity.this.viewProgress.requestLayout();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n extends glide.w_.a.g.e {
        public n() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            MaterialDetailsActivity.this.i0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements ViewTreeObserver.OnGlobalLayoutListener {
        public o() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            MaterialDetailsActivity.this.rlDownloadMaterial.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            MaterialDetailsActivity materialDetailsActivity = MaterialDetailsActivity.this;
            materialDetailsActivity.m = materialDetailsActivity.rlDownloadMaterial.getWidth();
            glide.t_.a.f.b("viewProgressWidth:" + MaterialDetailsActivity.this.m);
        }
    }

    public static void n0(Context context, int i2, String str, int i3) {
        Intent intent = new Intent(context, (Class<?>) MaterialDetailsActivity.class);
        intent.putExtra("materialId", i2);
        intent.putExtra("materialName", str);
        intent.putExtra("type", i3);
        context.startActivity(intent);
    }

    public static void o0(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) MaterialDetailsActivity.class);
        intent.putExtra("tgCjJson", str);
        context.startActivity(intent);
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        super.E();
        glide.r_.a.g.f.a = false;
        glide.w_.a.m.a.b("aaae", "素材详情界面_顶部返回");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TemplateEntity Z(TemplateEntity templateEntity) {
        BgBean bgBean;
        BgBean bgBean2;
        TemplateEntity templateEntity2 = templateEntity;
        List<TemplateEntity> m2 = s.i().m();
        BgBean bgBean3 = null;
        boolean z = false;
        if (glide.r_.a.g.f.a) {
            TemplateEntity y = s.i().y();
            s.i().E();
            for (TemplateEntity templateEntity3 : m2) {
                if (templateEntity3.getTemplateIsSel()) {
                    templateEntity3.setTemplateIsSel(false);
                    s.i().H(templateEntity3);
                }
            }
            if (!TextUtils.isEmpty(this.i.getBgBeanJson())) {
                bgBean2 = (BgBean) glide.w_.a.m.f.b(this.i.getBgBeanJson(), BgBean.class);
                glide.r_.a.n.a.h(bgBean2, this.i.getBgBeanJson());
                bgBean2.setThemeId(y.getId().longValue());
                bgBean2.setThemeName(y.getTemplateName());
                bgBean2.setBgThumbnailUrl(this.i.getPicUrl());
                if (bgBean2.getProductBeanList() != null && bgBean2.getProductBeanList().size() > 0) {
                    for (BgBean.ProductBean productBean : bgBean2.getProductBeanList()) {
                        productBean.setThemeName(y.getTemplateName());
                        productBean.setThemeId(y.getId().longValue());
                    }
                }
                if (this.i.getId() < 100000 && bgBean2.getRelevancePendantBeanList() != null && bgBean2.getRelevancePendantBeanList().size() > 0) {
                    for (BgBean.RelevancePendantBean relevancePendantBean : bgBean2.getRelevancePendantBeanList()) {
                        StringBuilder sb = new StringBuilder();
                        l();
                        sb.append(getExternalFilesDir("pendant").getAbsolutePath());
                        sb.append(File.separator);
                        relevancePendantBean.setPendantBgPath(sb.toString() + glide.w_.a.m.c.q(relevancePendantBean.getDownloadUrl()));
                        relevancePendantBean.setPendantId((int) relevancePendantBean.getServiceId());
                        relevancePendantBean.setThumbnailUrl(relevancePendantBean.getDownloadUrl());
                        glide.w_.a.m.a.b("aaae", "上传的编排挂件服务器id：" + relevancePendantBean.getServiceId());
                        PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(relevancePendantBean), PendantCustomEntity.class);
                        pendantCustomEntity.setRelevance(true);
                        pendantCustomEntity.setId(null);
                        relevancePendantBean.setId(glide.r_.a.n.a.c(pendantCustomEntity, false).getId().longValue());
                    }
                }
            } else {
                bgBean2 = new BgBean();
                bgBean2.setUpdGjAutoShow(2);
                bgBean2.setBgPath(this.k);
                bgBean2.setBgThumbnailUrl(this.i.getPicUrl());
                bgBean2.setBgName("背景1");
                bgBean2.setThemeName(y.getTemplateName());
                bgBean2.setThemeId(y.getId().longValue());
                if (!TextUtils.isEmpty(this.s)) {
                    ArrayList arrayList = new ArrayList();
                    BgBean.ProductBean productBean2 = new BgBean.ProductBean();
                    productBean2.setName("前景1");
                    productBean2.setBgName(bgBean2.getBgName());
                    productBean2.setSel(true);
                    productBean2.setThemeName(y.getTemplateName());
                    productBean2.setThemeId(y.getId().longValue());
                    productBean2.setProductPath(this.s);
                    arrayList.add(productBean2);
                    bgBean2.setProductBeanList(arrayList);
                }
            }
            bgBean2.setCreteTime(System.currentTimeMillis());
            bgBean2.setBgOrder(1);
            if (!TextUtils.isEmpty(this.x)) {
                bgBean2.setUserName(this.x);
            }
            List list = (List) new Gson().fromJson(y.getBgBeanJson(), new e(this).getType());
            if (list == null) {
                list = new ArrayList();
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BgBean bgBean4 = (BgBean) it.next();
                if (TextUtils.equals(bgBean4.getBgPath(), bgBean2.getBgPath())) {
                    bgBean3 = bgBean4;
                    break;
                }
            }
            if (bgBean3 != null) {
                list.remove(bgBean3);
                list.add(0, bgBean3);
            } else {
                list.add(0, bgBean2);
            }
            String a2 = glide.w_.a.m.f.a(list);
            y.setTemplateCoverPath(bgBean2.getBgPath());
            y.setTemplateThumbnailUrl(bgBean2.getBgThumbnailUrl());
            y.setBgBeanJson(a2);
            y.setTemplateIsSel(true);
            s.i().H(y);
            return y;
        }
        s.i().d();
        for (TemplateEntity templateEntity4 : m2) {
            if (templateEntity4.getTemplateIsSel()) {
                templateEntity4.setTemplateIsSel(z);
                s.i().H(templateEntity4);
            }
            z = false;
        }
        if (!TextUtils.isEmpty(this.i.getBgBeanJson())) {
            bgBean = (BgBean) glide.w_.a.m.f.b(this.i.getBgBeanJson(), BgBean.class);
            glide.r_.a.n.a.h(bgBean, this.i.getBgBeanJson());
            bgBean.setBgThumbnailUrl(this.i.getPicUrl());
            bgBean.setThemeId(-1L);
            if (bgBean.getProductBeanList() != null && bgBean.getProductBeanList().size() > 0) {
                Iterator<BgBean.ProductBean> it2 = bgBean.getProductBeanList().iterator();
                while (it2.hasNext()) {
                    it2.next().setThemeId(-1L);
                }
            }
            if (this.i.getId() < 100000 && bgBean.getRelevancePendantBeanList() != null && bgBean.getRelevancePendantBeanList().size() > 0) {
                for (BgBean.RelevancePendantBean relevancePendantBean2 : bgBean.getRelevancePendantBeanList()) {
                    StringBuilder sb2 = new StringBuilder();
                    l();
                    sb2.append(getExternalFilesDir("pendant").getAbsolutePath());
                    sb2.append(File.separator);
                    relevancePendantBean2.setPendantBgPath(sb2.toString() + glide.w_.a.m.c.q(relevancePendantBean2.getDownloadUrl()));
                    relevancePendantBean2.setPendantId((int) relevancePendantBean2.getServiceId());
                    relevancePendantBean2.setThumbnailUrl(relevancePendantBean2.getDownloadUrl());
                    glide.w_.a.m.a.b("aaae", "上传的编排挂件服务器id：" + relevancePendantBean2.getServiceId());
                    PendantCustomEntity pendantCustomEntity2 = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(relevancePendantBean2), PendantCustomEntity.class);
                    pendantCustomEntity2.setRelevance(true);
                    pendantCustomEntity2.setId(null);
                    relevancePendantBean2.setId(glide.r_.a.n.a.c(pendantCustomEntity2, false).getId().longValue());
                }
            }
        } else {
            bgBean = new BgBean();
            bgBean.setUpdGjAutoShow(2);
            bgBean.setBgPath(this.k);
            bgBean.setBgName("背景1");
            bgBean.setBgThumbnailUrl(this.i.getPicUrl());
            if (!TextUtils.isEmpty(this.s)) {
                ArrayList arrayList2 = new ArrayList();
                BgBean.ProductBean productBean3 = new BgBean.ProductBean();
                productBean3.setName("前景1");
                productBean3.setBgName(bgBean.getBgName());
                productBean3.setSel(true);
                TemplateEntity templateEntity5 = glide.r_.a.n.c.f374f;
                if (templateEntity5 != null && templateEntity5.getId() != null) {
                    productBean3.setThemeName(glide.r_.a.n.c.f374f.getTemplateName());
                    productBean3.setThemeId(glide.r_.a.n.c.f374f.getId().longValue());
                }
                productBean3.setProductPath(this.s);
                arrayList2.add(productBean3);
                bgBean.setProductBeanList(arrayList2);
            }
        }
        bgBean.setCreteTime(System.currentTimeMillis());
        bgBean.setBgOrder(1);
        TemplateEntity templateEntity6 = glide.r_.a.n.c.f374f;
        if (templateEntity6 != null && templateEntity6.getId() != null) {
            bgBean.setThemeId(glide.r_.a.n.c.f374f.getId().longValue());
            bgBean.setThemeName(glide.r_.a.n.c.f374f.getTemplateName());
        }
        if (!TextUtils.isEmpty(this.x)) {
            bgBean.setUserName(this.x);
        }
        if (templateEntity2 == null) {
            templateEntity2 = new TemplateEntity();
            templateEntity2.setTemplateIsSel(true);
            templateEntity2.setServiceId(this.i.getId());
            if (!TextUtils.isEmpty(this.w)) {
                templateEntity2.setZtType(1);
            }
            templateEntity2.setTemplateCoverPath(this.k);
            templateEntity2.setCreateTime(System.currentTimeMillis());
            templateEntity2.setUserId(glide.w_.a.b.b.i());
            templateEntity2.setTemplateThumbnailUrl(this.i.getPicUrl());
            templateEntity2.setTemplateName(s.i().c(m2.size()));
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(bgBean);
            templateEntity2.setBgBeanJson(glide.w_.a.m.f.a(arrayList3));
            s.i().k(templateEntity2);
            z.h(templateEntity2);
            m2.add(0, templateEntity2);
            int i2 = 0;
            while (i2 < m2.size()) {
                int i3 = i2 + 1;
                m2.get(i2).setTemplateOrder(i3);
                m2.get(i2).setTemplateIsSel(false);
                i2 = i3;
            }
            templateEntity2.setTemplateIsSel(true);
            s.i().l(m2);
        } else {
            List list2 = (List) new Gson().fromJson(templateEntity.getBgBeanJson(), new f(this).getType());
            if (list2 == null) {
                list2 = new ArrayList();
            }
            list2.add(bgBean);
            templateEntity2.setBgBeanJson(glide.w_.a.m.f.a(list2));
            templateEntity2.setTemplateIsSel(true);
            s.i().H(templateEntity2);
            glide.w_.a.m.i.k("template_quit_sel_bg_index", list2.size() - 1);
            glide.w_.a.m.i.l("template_quit_sel_id", templateEntity.getId().longValue());
        }
        return templateEntity2;
    }

    public void a0() {
        this.RlTop.setVisibility(8);
        this.flBottom.setVisibility(8);
        this.videoPlayView.setLlBtnHideOrShow(8);
    }

    public final void b0(String str, String str2) {
        glide.w_.a.m.a.c("savePath:" + str);
        glide.w_.a.m.a.c("downloadUri:" + str2);
        this.ivIsNeedVip.setVisibility(8);
        this.rlDownloadMaterial.setBackgroundResource(R.drawable.shape_download_progress);
        this.viewProgress.setVisibility(0);
        this.tvDownloadInfo.setText(this.p);
        this.tvLeft.setText("取消下载");
        this.tvLeft.setVisibility(0);
        this.rlDownloadMaterial.getViewTreeObserver().addOnGlobalLayoutListener(new o());
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        String str3 = this.tvDownloadTitle.getText().toString().split("（")[0];
        glide.w_.a.f.h_.m.j().s(file);
        glide.w_.a.f.h_.m.j().r(str2, new a(str3));
    }

    public final void c0() {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setId(this.i.getId());
        commonRequest.setType(1);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).o0(commonRequest), new b(this));
    }

    public final void d0() {
        if (this.i != null) {
            m().postDelayed(new h(), 100L);
            return;
        }
        MaterialDetarialsRequest materialDetarialsRequest = new MaterialDetarialsRequest();
        materialDetarialsRequest.setId(this.g);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).E2(materialDetarialsRequest), new i());
    }

    public final void e0() {
        MaterialHotListBean.HotListBean hotListBean;
        String picUrlTwo;
        boolean z;
        if (this.tvDownloadInfo == null || (hotListBean = this.i) == null) {
            return;
        }
        this.j = hotListBean.getVideoUrl();
        this.s = this.i.getForePic();
        if (h0()) {
            picUrlTwo = this.k;
            z = true;
        } else {
            picUrlTwo = this.i.getPicUrlTwo();
            z = false;
        }
        glide.t_.a.f.b("path:" + picUrlTwo);
        this.videoPlayView.setVisibility(8);
        this.flMaterialImg.setVisibility(8);
        this.tvName.setText(this.i.getName());
        if (this.i.getType() == 2) {
            this.o = "视频";
            this.p = "视频";
            if (!z) {
                picUrlTwo = MyApp.r().j(picUrlTwo);
            }
            this.videoPlayView.setILoadCompleteCallback(new j(picUrlTwo));
            if (glide.w_.a.m.e.v(picUrlTwo)) {
                this.videoPlayView.D(picUrlTwo);
                this.videoPlayView.setNoAutoHide(true);
                this.videoPlayView.r();
            } else {
                this.videoPlayView.setCoverPath(picUrlTwo);
            }
        } else {
            this.o = "图片";
            this.p = "图片";
            l();
            glide.g_.a.b.w(this).t(picUrlTwo).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).x0(new k());
        }
        if (!TextUtils.isEmpty(this.s)) {
            this.tvShowOrHideForeground.setVisibility(0);
        }
        float f2 = 0.0f;
        if (this.i.getFileSize() != null) {
            try {
                f2 = Float.parseFloat(this.i.getFileSize().substring(0, this.i.getFileSize().length() - 2));
            } catch (NumberFormatException e2) {
                e2.printStackTrace();
            }
        }
        glide.w_.a.m.a.c("size:" + f2);
        int ceil = (int) Math.ceil(((double) ((float) (((double) f2) + 0.3d))) / 1.0d);
        this.p = "高清" + this.p + "大小：" + this.i.getFileSize();
        this.o = "高清" + this.o + "大小：" + this.i.getFileSize() + "，下载大概需要" + glide.w_.a.m.j.l(ceil * 300);
        if (this.rlDownloadMaterial == null) {
            return;
        }
        if (!(!TextUtils.isEmpty(this.w) ? true : glide.r_.a.n.g.f.b().d(this.i))) {
            this.tvDownloadTitle.setText("下载此高清直播场景");
            if (glide.w_.a.b.b.m()) {
                glide.w_.a.b.b.C();
            }
            this.tvDownloadInfo.setText(this.o);
            this.tvDownloadInfo.setVisibility(0);
            if (glide.w_.a.b.b.m()) {
                return;
            }
            this.ivIsNeedVip.setVisibility(0);
            return;
        }
        if (glide.w_.a.m.e.q(this.k)) {
            this.tvThemeHelp.setVisibility(0);
            ((LinearLayout.LayoutParams) this.tvLeft.getLayoutParams()).weight = 2.0f;
            this.tvLeft.setText("去拍视频");
            this.tvLeft.setVisibility(0);
            this.tvDownloadInfo.setVisibility(8);
            this.tvDownloadTitle.setText("去直播间");
            if (glide.w_.a.b.b.m()) {
                glide.w_.a.b.b.C();
            }
            if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
                this.tvDownloadTitle.setText("已下载，添加到场景素材");
                this.tvLeft.setVisibility(8);
            }
            if (this.i.getLiveType() == 1) {
                this.tvLeft.setVisibility(8);
            }
            if (this.i.getLiveType() == 2) {
                this.rlDownloadMaterial.setVisibility(8);
                return;
            }
            return;
        }
        File file = new File(this.l);
        if (file.exists()) {
            this.q = (int) (new BigDecimal(file.length()).divide(new BigDecimal(r0 * 1024.0f * 1024.0f), 2, 4).doubleValue() * 100.0d);
            this.tvDownloadTitle.setText("继续下载高清场景（" + this.q + "%）");
            this.tvLeft.setText("取消下载");
            this.tvLeft.setVisibility(0);
            this.rlDownloadMaterial.setBackgroundResource(R.drawable.shape_download_progress);
            this.viewProgress.setVisibility(0);
            this.tvDownloadInfo.setText(this.p);
            this.tvDownloadInfo.setVisibility(0);
        }
    }

    public final void f0() {
        if (this.RlTop.getVisibility() == 0) {
            this.RlTop.setVisibility(8);
            this.flBottom.setVisibility(8);
            this.videoPlayView.setLlBtnHideOrShow(8);
            m().postDelayed(this.v, this.t);
            return;
        }
        if (this.RlTop.getVisibility() == 8) {
            m().removeCallbacks(this.v);
            this.RlTop.setVisibility(0);
            this.flBottom.setVisibility(0);
            if (h0()) {
                this.videoPlayView.setLlBtnHideOrShow(0);
            }
            if (this.m == 0) {
                this.rlDownloadMaterial.getViewTreeObserver().addOnGlobalLayoutListener(new m());
            }
        }
    }

    public void g0(int i2) {
        this.t = i2;
        m().removeCallbacks(this.v);
        m().postDelayed(this.v, this.t);
    }

    public final boolean h0() {
        return new File(this.k).exists();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0() {
        if (this.i != null) {
            if (!this.n) {
                this.tvDownloadTitle.setText("正在下载高清场景（" + this.q + "%）");
                b0(this.l, this.j);
                return;
            }
            this.tvDownloadTitle.setText("继续下载高清场景（" + this.q + "%）");
            glide.w_.a.f.h_.m.j().f();
            return;
        }
        l();
        if (!a0.a(this)) {
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        } else {
            glide.w_.a.m.b.f("数据错误！");
        }
    }

    public final void j0() {
        l();
        new glide.w_.a.g.c(this).b(new n(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
    }

    public final void k0(int i2, TextView textView) {
        Drawable drawable = getResources().getDrawable(i2);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(drawable, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l0(int r8) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.MaterialDetailsActivity.l0(int):void");
    }

    public final void m0(int i2) {
        l();
        new glide.w_.a.g.c(this).b(new c(i2), "android.permission.RECORD_AUDIO", "android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_material_details;
    }

    public void onBackPressed() {
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
        glide.r_.a.g.f.a = false;
        glide.w_.a.m.a.b("aaae", "素材详情界面_手势返回");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_left, R.id.rl_download_material, R.id.rl_root_view, R.id.tv_show_or_hide_foreground, R.id.tv_theme_help})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.rl_download_material /* 2131363861 */:
                if (!glide.w_.a.b.b.n()) {
                    l();
                    LoginActivity.i0(this, 3);
                    return;
                } else if (this.i == null) {
                    glide.w_.a.m.b.f("获取资源失败~");
                    return;
                } else if (h0()) {
                    m0(R.id.rl_download_material);
                    return;
                } else {
                    j0();
                    return;
                }
            case R.id.rl_root_view /* 2131363886 */:
                f0();
                return;
            case R.id.tv_left /* 2131364969 */:
                if (h0()) {
                    m0(R.id.tv_left);
                    return;
                }
                glide.w_.a.f.h_.m.j().f();
                l();
                TipPop tipPop = new TipPop(this);
                tipPop.l0("您确定要放弃下载此场景组吗？");
                tipPop.i0("继续下载");
                tipPop.j0("放弃下载");
                tipPop.p0(new l());
                tipPop.a0();
                return;
            case R.id.tv_show_or_hide_foreground /* 2131365376 */:
                if (this.r) {
                    k0(R.drawable.icon_hide_foreground, this.tvShowOrHideForeground);
                    this.videoPlayView.getIvVideoForeground().setVisibility(8);
                    this.ivMaterialForeground.setVisibility(8);
                    this.r = false;
                    return;
                }
                k0(R.drawable.icon_show_foreground, this.tvShowOrHideForeground);
                this.videoPlayView.getIvVideoForeground().setVisibility(0);
                this.ivMaterialForeground.setVisibility(0);
                this.r = true;
                return;
            case R.id.tv_theme_help /* 2131365500 */:
                if (h0()) {
                    l();
                    UseTipsActivity.F(this);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        m().removeCallbacks(this.v);
        if (this.n) {
            glide.w_.a.f.h_.m.j().f();
        }
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onPause() {
        super.onPause();
        this.videoPlayView.v();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        l();
        new glide.w_.a.g.c(this);
        d0();
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        A();
        if (!TextUtils.isEmpty(this.w)) {
            TgCjDetailsBean tgCjDetailsBean = (TgCjDetailsBean) glide.w_.a.m.f.c().fromJson(this.w, TgCjDetailsBean.class);
            BgBean bgBean = (BgBean) glide.w_.a.m.f.b(tgCjDetailsBean.getBgJson(), BgBean.class);
            StringBuilder sb = new StringBuilder();
            sb.append(glide.w_.a.b.a.f415f);
            String str = File.separator;
            sb.append(str);
            sb.append("template_material");
            sb.append(str);
            this.k = sb.toString() + glide.w_.a.m.c.q(bgBean.getDownloadUrl());
            this.x = tgCjDetailsBean.getUserName();
            MaterialHotListBean.HotListBean hotListBean = new MaterialHotListBean.HotListBean();
            this.i = hotListBean;
            hotListBean.setBgBeanJson(tgCjDetailsBean.getBgJson());
            if (glide.w_.a.m.e.v(this.k)) {
                this.i.setType(2);
            } else {
                this.i.setType(1);
            }
            this.i.setName(tgCjDetailsBean.getName());
            this.i.setPicUrl(tgCjDetailsBean.getPicUrl());
            this.i.setId((int) tgCjDetailsBean.getId());
        }
        this.e.setTitle(this.h, 2131099969);
        this.e.setIvBg(2131099961);
        this.e.f(8);
        a0();
        if (glide.r_.a.g.f.a) {
            this.rlDownloadMaterial.setVisibility(8);
        } else {
            this.rlDownloadMaterial.setVisibility(0);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getIntExtra("materialId", this.g);
        this.h = intent.getStringExtra("materialName");
        this.w = intent.getStringExtra("tgCjJson");
        this.u = intent.getIntExtra("type", -12);
        glide.w_.a.m.a.a("type:" + this.u);
    }
}

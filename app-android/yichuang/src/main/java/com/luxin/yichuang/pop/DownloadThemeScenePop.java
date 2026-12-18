package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.r_.a.p.a0;
import glide.t_.a.f;
import glide.w_.a.f.h_.l;
import glide.w_.a.f.h_.m;
import glide.w_.a.m.j;
import java.io.File;
import java.math.BigDecimal;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DownloadThemeScenePop extends BasePopupWindow {

    @BindView(R.id.fl_cjz_info)
    public FrameLayout flCjzInfo;

    @BindView(R.id.iv_is_need_vip)
    public ImageView ivIsNeedVip;
    public LiveThemeBean k;
    public MaterialHotListBean.HotListBean l;

    @BindView(R.id.ll_download_ing)
    public LinearLayout llDownloadIng;
    public String m;
    public String n;
    public String o;
    public boolean p;
    public String q;
    public String r;

    @BindView(R.id.rl_download_material)
    public RelativeLayout rlDownloadMaterial;
    public int s;
    public int t;

    @BindView(R.id.tv_download_title)
    public TextView tvDownloadTitle;

    @BindView(R.id.tv_jd)
    public TextView tvJd;

    @BindView(R.id.tv_left)
    public TextView tvLeft;

    @BindView(2131365057)
    public TextView tvName;

    @BindView(R.id.tv_remark)
    public TextView tvRemark;

    @BindView(R.id.tv_sd)
    public TextView tvSd;

    @BindView(R.id.tv_size)
    public TextView tvSize;

    @BindView(R.id.tv_theme_size)
    public TextView tvThemeSize;

    @BindView(2131365518)
    public TextView tvTime;
    public e u;
    public long v;

    @BindView(R.id.view_progress)
    public View viewProgress;
    public long w;
    public long x;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            DownloadThemeScenePop.this.llDownloadIng.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            DownloadThemeScenePop downloadThemeScenePop = DownloadThemeScenePop.this;
            downloadThemeScenePop.s = downloadThemeScenePop.llDownloadIng.getWidth();
            glide.b("viewProgressWidth:" + DownloadThemeScenePop.this.s);
            if (DownloadThemeScenePop.this.s == 0 || DownloadThemeScenePop.this.t == 0) {
                return;
            }
            int i = (DownloadThemeScenePop.this.s * DownloadThemeScenePop.this.t) / 100;
            if (i >= DownloadThemeScenePop.this.s) {
                DownloadThemeScenePop.this.viewProgress.getLayoutParams().width = -1;
            } else {
                DownloadThemeScenePop.this.viewProgress.getLayoutParams().width = i;
            }
            DownloadThemeScenePop.this.viewProgress.requestLayout();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            DownloadThemeScenePop.this.llDownloadIng.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            DownloadThemeScenePop downloadThemeScenePop = DownloadThemeScenePop.this;
            downloadThemeScenePop.s = downloadThemeScenePop.llDownloadIng.getWidth();
            glide.b("viewProgressWidth:" + DownloadThemeScenePop.this.s);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends l {
        public c() {
        }

        public void onComplete() {
            DownloadThemeScenePop downloadThemeScenePop = DownloadThemeScenePop.this;
            if (downloadThemeScenePop.tvDownloadTitle == null) {
                return;
            }
            downloadThemeScenePop.p = false;
            glide.w_.a.m.a.c("onComplete:");
            DownloadThemeScenePop.this.x0();
            if (DownloadThemeScenePop.this.k != null) {
                glide.w_.a.m.e.A(DownloadThemeScenePop.this.m, DownloadThemeScenePop.this.n);
                if (DownloadThemeScenePop.this.u != null) {
                    DownloadThemeScenePop.this.u.b(DownloadThemeScenePop.this.n, DownloadThemeScenePop.this.o);
                }
            }
            if (DownloadThemeScenePop.this.l != null) {
                glide.w_.a.m.e.A(DownloadThemeScenePop.this.r, DownloadThemeScenePop.this.q);
                if (DownloadThemeScenePop.this.u != null) {
                    DownloadThemeScenePop.this.u.a();
                }
            }
            DownloadThemeScenePop.this.f();
        }

        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            DownloadThemeScenePop downloadThemeScenePop = DownloadThemeScenePop.this;
            if (downloadThemeScenePop.tvDownloadTitle == null) {
                return;
            }
            downloadThemeScenePop.rlDownloadMaterial.setEnabled(true);
            glide.b("onFail:" + th);
            if (!a0.a(DownloadThemeScenePop.this.i())) {
                glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
            }
            DownloadThemeScenePop.this.p = false;
            DownloadThemeScenePop.this.tvDownloadTitle.setText("继续下载");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (DownloadThemeScenePop.this.tvDownloadTitle == null || eVar.c() <= 0) {
                return;
            }
            DownloadThemeScenePop.this.p = true;
            if (System.currentTimeMillis() - DownloadThemeScenePop.this.x > 100) {
                DownloadThemeScenePop.this.x = System.currentTimeMillis();
                String a = glide.w_.a.m.e.a(eVar.c());
                String a2 = glide.w_.a.m.e.a(eVar.b());
                DownloadThemeScenePop.this.t = (int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d);
                DownloadThemeScenePop.this.tvJd.setText(a2 + "/" + a);
                DownloadThemeScenePop.this.tvSd.setText(glide.w_.a.m.e.a(((eVar.b() - DownloadThemeScenePop.this.v) / (System.currentTimeMillis() - DownloadThemeScenePop.this.w)) * 1000) + "/S");
                if (DownloadThemeScenePop.this.s == 0 || DownloadThemeScenePop.this.t == 0) {
                    return;
                }
                int i = (DownloadThemeScenePop.this.s * DownloadThemeScenePop.this.t) / 100;
                if (i >= DownloadThemeScenePop.this.s) {
                    DownloadThemeScenePop.this.viewProgress.getLayoutParams().width = -1;
                } else {
                    DownloadThemeScenePop.this.viewProgress.getLayoutParams().width = i;
                }
                DownloadThemeScenePop.this.viewProgress.requestLayout();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<Object>> {
        public d(DownloadThemeScenePop downloadThemeScenePop) {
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
    public interface e {
        void a();

        void b(String str, String str2);
    }

    public DownloadThemeScenePop(Context context) {
        super(context);
        this.m = "";
        this.n = "";
        this.o = "";
        this.q = "";
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099698));
        N(false);
        l().setFocusable(false);
        this.flCjzInfo.setVisibility(0);
        this.llDownloadIng.setVisibility(8);
    }

    public final void A0() {
        if (this.s == 0) {
            this.llDownloadIng.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
    }

    public View b() {
        View e2 = e(R.layout.pop_download_theme_scene);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public void f() {
        super.f();
        if (this.p) {
            m.j().f();
        }
    }

    @OnClick({R.id.tv_left, R.id.rl_download_material})
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131363861) {
            if (id != 2131364969) {
                return;
            }
            f();
            return;
        }
        LiveThemeBean liveThemeBean = this.k;
        if (liveThemeBean != null) {
            w0(this.m, liveThemeBean.getZipUrl());
        }
        MaterialHotListBean.HotListBean hotListBean = this.l;
        if (hotListBean != null) {
            w0(this.r, hotListBean.getVideoUrl());
        }
    }

    public final void w0(String str, String str2) {
        glide.w_.a.m.a.b("aaat", "downloadUri:" + str2);
        this.rlDownloadMaterial.setEnabled(false);
        this.flCjzInfo.setVisibility(8);
        this.llDownloadIng.setVisibility(0);
        this.ivIsNeedVip.setVisibility(8);
        this.viewProgress.setVisibility(0);
        this.llDownloadIng.getViewTreeObserver().addOnGlobalLayoutListener(new b());
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        this.tvDownloadTitle.setText("下载中...");
        this.w = System.currentTimeMillis();
        this.x = 0L;
        m.j().s(file);
        m.j().r(str2, new c());
    }

    public final void x0() {
        CommonRequest commonRequest = new CommonRequest();
        LiveThemeBean liveThemeBean = this.k;
        if (liveThemeBean != null) {
            commonRequest.setId(liveThemeBean.getId());
            commonRequest.setType(0);
        }
        MaterialHotListBean.HotListBean hotListBean = this.l;
        if (hotListBean != null) {
            commonRequest.setId(hotListBean.getId());
            commonRequest.setType(1);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).o0(commonRequest), new d(this));
    }

    public void y0(e eVar) {
        this.u = eVar;
    }

    public void z0(LiveThemeBean liveThemeBean) {
        this.k = liveThemeBean;
        this.tvThemeSize.setText("" + liveThemeBean.getList().size());
        this.tvThemeSize.setVisibility(0);
        if (!TextUtils.isEmpty(liveThemeBean.getRemark())) {
            this.tvThemeSize.setText(liveThemeBean.getRemark());
            this.tvRemark.setVisibility(0);
        }
        String substring = liveThemeBean.getZipUrl().substring(liveThemeBean.getZipUrl().lastIndexOf("."));
        this.m = glide.r_.a.n.c.l(liveThemeBean) + ".temp";
        this.n = glide.r_.a.n.c.l(liveThemeBean) + substring;
        this.o = glide.r_.a.n.c.l(liveThemeBean);
        this.tvName.setText(liveThemeBean.getName());
        int ceil = (int) Math.ceil(((float) (((double) Float.parseFloat(liveThemeBean.getFileSize().substring(0, liveThemeBean.getFileSize().length() - 2))) + 0.3d)) / 1.0d);
        String fileSize = liveThemeBean.getFileSize();
        if (!TextUtils.isEmpty(fileSize)) {
            this.tvSize.setText(fileSize.replace("MB", ""));
        }
        this.tvTime.setText("下载大概需要：" + j.l(ceil * 300));
        glide.w_.a.b.b.s();
        if (!glide.w_.a.m.e.q(this.m) && !glide.w_.a.m.e.q(this.n) && !glide.w_.a.m.e.q(this.o)) {
            this.tvDownloadTitle.setText("立即下载");
            return;
        }
        File file = new File(this.m);
        if (file.exists()) {
            this.t = (int) (new BigDecimal(file.length()).divide(new BigDecimal(r0 * 1024.0f * 1024.0f), 2, 4).doubleValue() * 100.0d);
            this.tvDownloadTitle.setText("继续下载");
            this.viewProgress.setVisibility(0);
            this.v = file.length();
            A0();
        }
    }
}

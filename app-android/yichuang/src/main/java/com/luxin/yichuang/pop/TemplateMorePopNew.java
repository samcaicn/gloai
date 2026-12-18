package com.luxin.yichuang.pop;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.animation.Animation;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.TdScLimitBean;
import com.luxin.yichuang.net.requestBean.TdScRequest;
import com.luxin.yichuang.pop.YpUpProgressPop;
import com.luxin.yichuang.pop.YpUpSelEquityPop;
import com.luxin.yichuang.pop.YpUpTipPop;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.act.CloudDiskActivity;
import com.luxin.yichuang.ui.act.ScTgSelActivity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.bean.UserBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import com.six.common.view.NiceImageView;
import glide.r_.a.d.i0;
import glide.r_.a.d.q0;
import glide.r_.a.d.r0;
import glide.r_.a.d.z;
import glide.w_.a.f.d_;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import o.c0;
import o.d0;
import o.h0;
import org.greenrobot.eventbus.ThreadMode;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TemplateMorePopNew extends BasePopupWindow {

    @BindView(R.id.fl_btn_close)
    public FrameLayout flBtnClose;

    @BindView(R.id.iv_img1)
    public NiceImageView ivImg1;

    @BindView(R.id.iv_img2)
    public NiceImageView ivImg2;

    @BindView(R.id.iv_img3)
    public NiceImageView ivImg3;

    @BindView(R.id.iv_img4)
    public NiceImageView ivImg4;

    @BindView(R.id.iv_loop_vip_tag)
    public ImageView ivLoopVipTag;
    public x k;
    public TemplateEntity l;
    public BaseActivity m;
    public int n;
    public int o;
    public long p;
    public double q;
    public double r;
    public int s;

    @BindView(R.id.switch_theme_auto_play)
    public Switch switchThemeAutoPlay;
    public boolean t;

    @BindView(R.id.tv_bg_counts_desc)
    public TextView tvBgCountsDesc;

    @BindView(R.id.tv_btn_change_sort)
    public TextView tvBtnChangeSort;

    @BindView(R.id.tv_btn_delete_theme)
    public TextView tvBtnDeleteTheme;

    @BindView(R.id.tv_btn_rename)
    public TextView tvBtnRename;

    @BindView(R.id.tv_btn_share)
    public TextView tvBtnShare;

    @BindView(R.id.tv_btn_update_theme)
    public TextView tvBtnUpdateTheme;

    @BindView(R.id.tv_loop_type_time)
    public TextView tvLoopTypeTime;

    @BindView(R.id.tv_theme_auto_play_state)
    public TextView tvThemeAutoPlayState;

    @BindView(R.id.tv_theme_name)
    public TextView tvThemeName;

    @BindView(R.id.tv_yp)
    public TextView tvYp;
    public YpUpProgressPop u;
    public final List<LiveThemeBean> v;

    @BindView(R.id.view_zw)
    public View viewZw;
    public y w;
    public boolean x;
    public List<Boolean> y;
    public long z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<Integer>> {

        /* renamed from: com.luxin.yichuang.pop.TemplateMorePopNew$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0016a extends BaseObserver<BaseObjectResponse<Integer>> {
            public C0016a() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<Integer> baseObjectResponse) {
                if (baseObjectResponse.getData().intValue() < 1) {
                    TemplateMorePopNew.this.tvBtnUpdateTheme.setVisibility(4);
                    TemplateMorePopNew.this.tvYp.setVisibility(8);
                } else {
                    TemplateMorePopNew.this.n = 2;
                    TemplateMorePopNew.this.tvBtnUpdateTheme.setText("上传至团队");
                    TemplateMorePopNew.this.tvBtnUpdateTheme.setVisibility(0);
                    TemplateMorePopNew.this.tvYp.setVisibility(0);
                }
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
            }
        }

        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Integer> baseObjectResponse) {
            if (baseObjectResponse.getData().intValue() >= 1) {
                TemplateMorePopNew.this.n = 1;
                TemplateMorePopNew.this.tvBtnUpdateTheme.setVisibility(0);
            } else {
                TemplateMorePopNew.this.tvBtnUpdateTheme.setVisibility(4);
                TemplateMorePopNew.this.tvYp.setVisibility(8);
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).J(), new C0016a());
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<BgBean>> {
        public b(TemplateMorePopNew templateMorePopNew) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<List<String>>> {
        public final /* synthetic */ List d;
        public final /* synthetic */ List e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ TemplateEntity f73f;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements YpUpTipPop.b {
            public a(c cVar) {
            }

            @Override // com.luxin.yichuang.pop.YpUpTipPop.b
            public void a(boolean z) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements YpUpTipPop.b {
            public b(c cVar) {
            }

            @Override // com.luxin.yichuang.pop.YpUpTipPop.b
            public void a(boolean z) {
            }
        }

        /* renamed from: com.luxin.yichuang.pop.TemplateMorePopNew$c$c, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0017c implements YpUpSelEquityPop.b {

            /* renamed from: com.luxin.yichuang.pop.TemplateMorePopNew$c$c$a */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class a implements YpUpProgressPop.b {
                public a() {
                }

                @Override // com.luxin.yichuang.pop.YpUpProgressPop.b
                public void a() {
                    TemplateMorePopNew.this.t = true;
                    BaseActivity baseActivity = (BaseActivity) TemplateMorePopNew.this.i();
                    if (baseActivity != null) {
                        baseActivity.y(200);
                        baseActivity.C("正在取消，请稍后...");
                    }
                }
            }

            public C0017c() {
            }

            @Override // com.luxin.yichuang.pop.YpUpSelEquityPop.b
            public void a(int i, boolean z) {
                TemplateMorePopNew.this.x = z;
                TemplateMorePopNew.this.o = i;
                c cVar = c.this;
                TemplateMorePopNew.this.s = cVar.e.size();
                TemplateMorePopNew.this.t = false;
                if (TemplateMorePopNew.this.u == null) {
                    TemplateMorePopNew.this.u = new YpUpProgressPop(TemplateMorePopNew.this.i());
                }
                if (c.this.e.size() == 0) {
                    c cVar2 = c.this;
                    TemplateMorePopNew.this.J0(cVar2.e, cVar2.f73f, cVar2.d);
                    return;
                }
                TemplateMorePopNew.this.u.g0(TemplateMorePopNew.this.p);
                TemplateMorePopNew.this.u.h0(c.this.f73f);
                TemplateMorePopNew.this.u.e0(new a());
                TemplateMorePopNew.this.u.a0();
                c cVar3 = c.this;
                TemplateMorePopNew.this.K0(cVar3.e, cVar3.f73f, cVar3.d);
            }
        }

        public c(List list, List list2, TemplateEntity templateEntity) {
            this.d = list;
            this.e = list2;
            this.f73f = templateEntity;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f("校验失败");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<String>> baseObjectResponse) {
            glide.w_.a.m.a.b("aapp", "判断downloadUrl是否存在完成：" + System.currentTimeMillis());
            List<String> data = baseObjectResponse.getData();
            if (data.size() > 0) {
                for (String str2 : data) {
                    for (BgBean bgBean : this.d) {
                        if (TextUtils.equals(str2, bgBean.getDownloadUrl())) {
                            bgBean.setDownloadUrl("");
                            this.e.add(bgBean);
                        }
                        List<BgBean.ProductBean> productBeanList = bgBean.getProductBeanList();
                        if (productBeanList != null && productBeanList.size() > 0) {
                            for (BgBean.ProductBean productBean : productBeanList) {
                                if (TextUtils.equals(str2, productBean.getDownloadUrl())) {
                                    productBean.setDownloadUrl("");
                                    this.e.add(productBean);
                                }
                            }
                        }
                        List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean.getRelevancePendantBeanList();
                        if (relevancePendantBeanList != null && relevancePendantBeanList.size() > 0) {
                            for (BgBean.RelevancePendantBean relevancePendantBean : relevancePendantBeanList) {
                                if (TextUtils.equals(str2, relevancePendantBean.getDownloadUrl())) {
                                    relevancePendantBean.setDownloadUrl("");
                                    this.e.add(relevancePendantBean);
                                }
                            }
                        }
                    }
                }
            }
            this.f73f.setBgBeanJson(glide.w_.a.m.f.a(this.d));
            if (TemplateMorePopNew.this.n == 2) {
                glide.w_.a.m.a.b("aaat", "surplusMb:" + TemplateMorePopNew.this.q);
                glide.w_.a.m.a.b("aaat", "updateOldMb:" + TemplateMorePopNew.this.r);
                double d = (double) ((((float) TemplateMorePopNew.this.p) / 1024.0f) / 1024.0f);
                glide.w_.a.m.a.b("aaat", "upZtSize:" + d);
                if (d > TemplateMorePopNew.this.q + TemplateMorePopNew.this.r) {
                    YpUpTipPop ypUpTipPop = new YpUpTipPop(TemplateMorePopNew.this.i());
                    ypUpTipPop.k0(TemplateMorePopNew.this.l);
                    ypUpTipPop.j0(TemplateMorePopNew.this.p);
                    String str3 = "当前上传场景组大小为" + glide.w_.a.m.e.a(TemplateMorePopNew.this.p) + "，剩余可用空间大小为" + TemplateMorePopNew.this.q + "MB";
                    if (TemplateMorePopNew.this.r > 0.0d) {
                        DecimalFormat decimalFormat = new DecimalFormat("#.00");
                        double d2 = d - TemplateMorePopNew.this.r;
                        glide.w_.a.m.a.b("aaat", "updateAddSize:" + decimalFormat.format(d2));
                        str3 = "当前更新场景组新增大小为" + decimalFormat.format(d2) + "，剩余可用空间大小为" + TemplateMorePopNew.this.q + "MB";
                    }
                    ypUpTipPop.l0("剩余空间不足");
                    ypUpTipPop.g0(str3);
                    ypUpTipPop.e0();
                    ypUpTipPop.f0("知道了");
                    ypUpTipPop.i0(new a(this));
                    ypUpTipPop.a0();
                    return;
                }
                if (TemplateMorePopNew.this.p > 1.2884901888E9d) {
                    YpUpTipPop ypUpTipPop2 = new YpUpTipPop(TemplateMorePopNew.this.i());
                    ypUpTipPop2.k0(TemplateMorePopNew.this.l);
                    ypUpTipPop2.j0(TemplateMorePopNew.this.p);
                    ypUpTipPop2.g0("当前场景组大小为" + glide.w_.a.m.e.a(TemplateMorePopNew.this.p) + "，超过单个场景组大小1.2G上传限制，建议分为多个场景组上传");
                    ypUpTipPop2.e0();
                    ypUpTipPop2.f0("知道了");
                    ypUpTipPop2.i0(new b(this));
                    ypUpTipPop2.a0();
                    return;
                }
            }
            if (this.e.size() == 0 && TemplateMorePopNew.this.n == 1) {
                TemplateMorePopNew.this.t = false;
                TemplateMorePopNew.this.J0(this.e, this.f73f, this.d);
                return;
            }
            YpUpSelEquityPop ypUpSelEquityPop = new YpUpSelEquityPop(TemplateMorePopNew.this.i());
            ypUpSelEquityPop.g0(TemplateMorePopNew.this.o);
            ypUpSelEquityPop.j0(TemplateMorePopNew.this.l);
            ypUpSelEquityPop.i0(TemplateMorePopNew.this.p);
            if (TemplateMorePopNew.this.n == 1) {
                ypUpSelEquityPop.e0();
                ypUpSelEquityPop.f0();
            }
            ypUpSelEquityPop.h0(new C0017c());
            ypUpSelEquityPop.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements d.b {
        public final /* synthetic */ List a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                TemplateMorePopNew.this.u.f0(TemplateMorePopNew.this.s - d.this.a.size(), TemplateMorePopNew.this.s, this.a);
            }
        }

        public d(List list) {
            this.a = list;
        }

        @Override // glide.w_.a.f.d_.b
        public void onProgress(int i) {
            TemplateMorePopNew.this.tvBgCountsDesc.post(new a(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<String>> {
        public final /* synthetic */ Object d;
        public final /* synthetic */ List e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ TemplateEntity f74f;
        public final /* synthetic */ List g;
        public final /* synthetic */ List h;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(e eVar) {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z, Object obj, List list, TemplateEntity templateEntity, List list2, List list3) {
            super(z);
            this.d = obj;
            this.e = list;
            this.f74f = templateEntity;
            this.g = list2;
            this.h = list3;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            this.h.add(this.d);
            this.e.remove(this.d);
            glide.w_.a.m.a.f("testaaa", "剩余" + this.e.size());
            if (this.e.size() == 0) {
                TemplateMorePopNew.this.J0(this.h, this.f74f, this.g);
            } else {
                TemplateMorePopNew.this.K0(this.e, this.f74f, this.g);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            glide.w_.a.m.a.f("testaaa", "走进了onSuccessHaveData");
            String data = baseObjectResponse.getData();
            Object obj = this.d;
            if (obj instanceof BgBean) {
                ((BgBean) obj).setDownloadUrl(data);
            } else if (obj instanceof BgBean.ProductBean) {
                ((BgBean.ProductBean) obj).setDownloadUrl(data);
            } else if (obj instanceof BgBean.RelevancePendantBean) {
                ((BgBean.RelevancePendantBean) obj).setDownloadUrl(data);
            }
            this.e.remove(this.d);
            if (TemplateMorePopNew.this.t) {
                TemplateEntity B = glide.r_.a.n.g.s.i().B(this.f74f.getId());
                List list = (List) new Gson().fromJson(B.getBgBeanJson(), new a(this).getType());
                ArrayList arrayList = new ArrayList(list);
                for (int i = 0; i < arrayList.size(); i++) {
                    BgBean bgBean = (BgBean) arrayList.get(i);
                    Iterator it = this.g.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            BgBean bgBean2 = (BgBean) it.next();
                            if (TextUtils.equals(bgBean.getBgPath(), bgBean2.getBgPath()) && bgBean.getCreteTime() == bgBean2.getCreteTime()) {
                                list.remove(i);
                                list.add(i, bgBean2);
                                break;
                            }
                        }
                    }
                }
                B.setBgBeanJson(glide.w_.a.m.f.a(list));
                TemplateMorePopNew.this.l = B;
                glide.r_.a.n.g.s.i().H(B);
            }
            glide.w_.a.m.a.f("testaaa", "剩余" + this.e.size());
            if (this.e.size() != 0) {
                TemplateMorePopNew.this.K0(this.e, this.f74f, this.g);
            } else {
                this.f74f.setBgBeanJson(glide.w_.a.m.f.a(this.g));
                TemplateMorePopNew.this.J0(this.h, this.f74f, this.g);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            this.h.add(this.d);
            this.e.remove(this.d);
            glide.w_.a.m.a.f("testaaa", "剩余" + this.e.size());
            if (this.e.size() == 0) {
                TemplateMorePopNew.this.J0(this.h, this.f74f, this.g);
            } else {
                TemplateMorePopNew.this.K0(this.e, this.f74f, this.g);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<String>> {
        public final /* synthetic */ Object d;
        public final /* synthetic */ List e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ TemplateEntity f75f;
        public final /* synthetic */ List g;
        public final /* synthetic */ List h;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(f fVar) {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z, Object obj, List list, TemplateEntity templateEntity, List list2, List list3) {
            super(z);
            this.d = obj;
            this.e = list;
            this.f75f = templateEntity;
            this.g = list2;
            this.h = list3;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            this.h.add(this.d);
            this.e.remove(this.d);
            glide.w_.a.m.a.f("testaaa", "剩余" + this.e.size());
            if (this.e.size() == 0) {
                TemplateMorePopNew.this.J0(this.h, this.f75f, this.g);
            } else {
                TemplateMorePopNew.this.K0(this.e, this.f75f, this.g);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            glide.w_.a.m.a.f("testaaa", "走进了onSuccessHaveData");
            String data = baseObjectResponse.getData();
            Object obj = this.d;
            if (obj instanceof BgBean) {
                ((BgBean) obj).setDownloadUrl(data);
            } else if (obj instanceof BgBean.ProductBean) {
                ((BgBean.ProductBean) obj).setDownloadUrl(data);
            } else if (obj instanceof BgBean.RelevancePendantBean) {
                ((BgBean.RelevancePendantBean) obj).setDownloadUrl(data);
            }
            this.e.remove(this.d);
            if (TemplateMorePopNew.this.t) {
                TemplateEntity B = glide.r_.a.n.g.s.i().B(this.f75f.getId());
                List list = (List) new Gson().fromJson(B.getBgBeanJson(), new a(this).getType());
                ArrayList arrayList = new ArrayList(list);
                for (int i = 0; i < arrayList.size(); i++) {
                    BgBean bgBean = (BgBean) arrayList.get(i);
                    Iterator it = this.g.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            BgBean bgBean2 = (BgBean) it.next();
                            if (TextUtils.equals(bgBean.getBgPath(), bgBean2.getBgPath()) && bgBean.getCreteTime() == bgBean2.getCreteTime()) {
                                list.remove(i);
                                list.add(i, bgBean2);
                                break;
                            }
                        }
                    }
                }
                B.setBgBeanJson(glide.w_.a.m.f.a(list));
                TemplateMorePopNew.this.l = B;
                glide.r_.a.n.g.s.i().H(B);
            }
            glide.w_.a.m.a.f("testaaa", "剩余" + this.e.size());
            glide.w_.a.m.a.b("aapp", "上传文件完成：" + System.currentTimeMillis());
            if (this.e.size() != 0) {
                TemplateMorePopNew.this.K0(this.e, this.f75f, this.g);
            } else {
                this.f75f.setBgBeanJson(glide.w_.a.m.f.a(this.g));
                TemplateMorePopNew.this.J0(this.h, this.f75f, this.g);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            this.h.add(this.d);
            this.e.remove(this.d);
            glide.w_.a.m.a.f("testaaa", "剩余" + this.e.size());
            if (this.e.size() == 0) {
                TemplateMorePopNew.this.J0(this.h, this.f75f, this.g);
            } else {
                TemplateMorePopNew.this.K0(this.e, this.f75f, this.g);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.w_.a.i.b.a {
        public final /* synthetic */ List a;
        public final /* synthetic */ TemplateEntity b;
        public final /* synthetic */ List c;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<String>> {
            public a() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                glide.w_.a.m.a.f("testaaa", "onError=" + str);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
                TemplateEntity templateEntity = (TemplateEntity) glide.w_.a.m.f.b(baseObjectResponse.getData(), TemplateEntity.class);
                glide.w_.a.m.a.f("testaaa", "data.getServiceId()=" + templateEntity.getServiceId());
                g gVar = g.this;
                TemplateMorePopNew.this.L0(templateEntity, gVar.b);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                glide.w_.a.m.a.f("testaaa", "onSuccessNoData=" + str);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends TypeToken<List<BgBean>> {
            public b(g gVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c extends BaseObserver<BaseObjectResponse<String>> {

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class a implements glide.w_.a.i.b.a {
                public a() {
                }

                @Override // glide.w_.a.i.b.a
                public void affirm() {
                    CloudDiskActivity.e0(TemplateMorePopNew.this.i());
                }

                @Override // glide.w_.a.i.b.a
                public void cancel() {
                }
            }

            public c() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                glide.w_.a.m.a.f("testaaa", "onError=" + str);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
                if (TextUtils.equals(baseObjectResponse.getData(), "1")) {
                    TipPop tipPop = new TipPop(TemplateMorePopNew.this.i());
                    tipPop.l0("云盘服务器已经存在同名场景组，请修改场景组名称后重新上传");
                    tipPop.g0();
                    tipPop.r0();
                    tipPop.h0("知道了");
                    tipPop.a0();
                    return;
                }
                q.a.a.c.c().l(new z(1));
                SpannableString spannableString = new SpannableString("请前往【我的】页面-点击【团队素材管理】查看/管理 您已上传的团队素材");
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(glide.w_.a.m.c.p(2131099732));
                ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(glide.w_.a.m.c.p(2131099732));
                spannableString.setSpan(foregroundColorSpan, 3, 7, 17);
                spannableString.setSpan(foregroundColorSpan2, 12, 20, 17);
                TipPop tipPop2 = new TipPop(TemplateMorePopNew.this.i());
                tipPop2.q0("上传成功");
                tipPop2.l0(spannableString);
                tipPop2.j0("知道了");
                tipPop2.i0("管理团队素材");
                tipPop2.p0(new a());
                tipPop2.a0();
                TemplateEntity templateEntity = (TemplateEntity) glide.w_.a.m.f.b(baseObjectResponse.getData(), TemplateEntity.class);
                glide.w_.a.m.a.f("testaaa", "data.getServiceId()=" + templateEntity.getServiceId());
                g gVar = g.this;
                TemplateMorePopNew.this.L0(templateEntity, gVar.b);
                if (TemplateMorePopNew.this.w != null) {
                    TemplateMorePopNew.this.w.a();
                }
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                glide.w_.a.m.a.f("testaaa", "onSuccessNoData=" + str);
            }
        }

        public g(List list, TemplateEntity templateEntity, List list2) {
            this.a = list;
            this.b = templateEntity;
            this.c = list2;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            TemplateMorePopNew.this.K0(this.a, this.b, this.c);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            glide.w_.a.m.a.f("testhehe", "走了上传场景组");
            glide.t_.a.f.f("testupdate").d("上传的场景组json为" + glide.w_.a.m.f.a(this.b), new Object[0]);
            if (TemplateMorePopNew.this.n == 1) {
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).o(this.b), new a());
                return;
            }
            List list = (List) new Gson().fromJson(this.b.getBgBeanJson(), new b(this).getType());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((BgBean) it.next()).setProtect(TemplateMorePopNew.this.x);
            }
            glide.w_.a.m.a.b("aaau", "mIsProtect:" + TemplateMorePopNew.this.x);
            this.b.setBgBeanJson(glide.w_.a.m.f.a(list));
            this.b.setAuth(TemplateMorePopNew.this.o);
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).J1(this.b), new c());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<String>> {
        public final /* synthetic */ TemplateEntity d;

        public h(TemplateEntity templateEntity) {
            this.d = templateEntity;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f("服务器异常" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            TemplateMorePopNew.this.L0((TemplateEntity) glide.w_.a.m.f.b(baseObjectResponse.getData(), TemplateEntity.class), this.d);
            glide.w_.a.m.b.f("场景组上传成功!");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.b.f("场景组上传成功!");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends TypeToken<List<BgBean>> {
        public i(TemplateMorePopNew templateMorePopNew) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<String>> {
        public final /* synthetic */ TemplateEntity d;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public a() {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                CloudDiskActivity.e0(TemplateMorePopNew.this.i());
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public j(TemplateEntity templateEntity) {
            this.d = templateEntity;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.f("testaaa", "onError=" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            glide.w_.a.m.a.b("aapp", "上传文件完成后_提交数据成功：" + System.currentTimeMillis());
            if (TextUtils.equals(baseObjectResponse.getData(), "1")) {
                TipPop tipPop = new TipPop(TemplateMorePopNew.this.i());
                tipPop.l0("云盘服务器已经存在同名场景组，请修改场景组名称后重新上传");
                tipPop.g0();
                tipPop.r0();
                tipPop.h0("知道了");
                tipPop.a0();
                return;
            }
            q.a.a.c.c().l(new z(1));
            SpannableString spannableString = new SpannableString("请前往【我的】页面-点击【团队素材管理】查看/管理 您已上传的团队素材");
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(glide.w_.a.m.c.p(2131099732));
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(glide.w_.a.m.c.p(2131099732));
            spannableString.setSpan(foregroundColorSpan, 3, 7, 17);
            spannableString.setSpan(foregroundColorSpan2, 12, 20, 17);
            TipPop tipPop2 = new TipPop(TemplateMorePopNew.this.i());
            tipPop2.q0("上传成功");
            tipPop2.l0(spannableString);
            tipPop2.j0("知道了");
            tipPop2.i0("管理团队素材");
            tipPop2.p0(new a());
            tipPop2.a0();
            TemplateEntity templateEntity = (TemplateEntity) glide.w_.a.m.f.b(baseObjectResponse.getData(), TemplateEntity.class);
            glide.w_.a.m.a.f("testaaa", "data.getServiceId()=" + templateEntity.getServiceId());
            TemplateMorePopNew.this.L0(templateEntity, this.d);
            if (TemplateMorePopNew.this.w != null) {
                TemplateMorePopNew.this.w.a();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.a.f("testaaa", "onSuccessNoData=" + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends TypeToken<List<BgBean>> {
        public k(TemplateMorePopNew templateMorePopNew) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends TypeToken<List<BgBean>> {
        public l(TemplateMorePopNew templateMorePopNew) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends TypeToken<List<BgBean>> {
        public m(TemplateMorePopNew templateMorePopNew) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n extends TypeToken<List<BgBean>> {
        public n(TemplateMorePopNew templateMorePopNew) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o extends BaseObserver<BaseObjectResponse<TdScLimitBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(o oVar) {
            }
        }

        public o() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            TipPop tipPop = new TipPop(TemplateMorePopNew.this.i());
            tipPop.l0(str);
            tipPop.g0();
            tipPop.r0();
            tipPop.h0("知道了");
            tipPop.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TdScLimitBean> baseObjectResponse) {
            TemplateMorePopNew.this.q = baseObjectResponse.getData().getSize();
            TemplateMorePopNew.this.r = baseObjectResponse.getData().getTopicSize();
            List<BgBean> list = (List) glide.w_.a.m.f.c().fromJson(TemplateMorePopNew.this.l.getBgBeanJson(), new a(this).getType());
            ArrayList arrayList = new ArrayList();
            String absolutePath = TemplateMorePopNew.this.i().getExternalFilesDir("bg_file").getAbsolutePath();
            String absolutePath2 = CommonApp.e().getExternalFilesDir(null).getAbsolutePath();
            for (BgBean bgBean : list) {
                boolean z = false;
                String bgPath = bgBean.getBgPath();
                boolean z2 = true;
                if (!bgPath.contains(absolutePath) && bgPath.contains(absolutePath2) && !bgPath.contains("material/jie_ping") && !bgPath.contains(glide.w_.a.b.b.i())) {
                    z = true;
                }
                Iterator<BgBean.RelevancePendantBean> it = bgBean.getRelevancePendantBeanList().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = z;
                        break;
                    }
                    String pendantBgPath = it.next().getPendantBgPath();
                    if (pendantBgPath.contains(absolutePath2) && !pendantBgPath.contains("xc_cp_") && !pendantBgPath.contains(glide.w_.a.b.b.i())) {
                        break;
                    }
                }
                if (!z2) {
                    arrayList.add(bgBean);
                }
            }
            TemplateMorePopNew.this.l.setBgBeanJson(glide.w_.a.m.f.a(arrayList));
            TemplateMorePopNew templateMorePopNew = TemplateMorePopNew.this;
            templateMorePopNew.M0(templateMorePopNew.l);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements CompoundButton.OnCheckedChangeListener {
        public p() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                if (!glide.w_.a.b.b.x() && !glide.w_.a.b.b.f416f) {
                    glide.r_.a.g.e.b();
                    TemplateMorePopNew.this.switchThemeAutoPlay.setChecked(false);
                    return;
                }
                TemplateEntity B = glide.r_.a.n.g.s.i().B(TemplateMorePopNew.this.l.getId());
                B.setTemplateCarouselSwitch(z);
                glide.r_.a.n.g.s.i().H(B);
                TemplateMorePopNew.this.l = B;
                TemplateMorePopNew.this.tvThemeAutoPlayState.setText(z ? "已打开" : "已关闭");
                q0 q0Var = new q0();
                q0Var.h(TemplateMorePopNew.this.l);
                q0Var.e(5);
                q.a.a.c.c().l(q0Var);
                q.a.a.c.c().l(new glide.r_.a.d.k(370));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements glide.w_.a.i.b.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends Thread {

            /* renamed from: com.luxin.yichuang.pop.TemplateMorePopNew$q$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0018a extends TypeToken<List<BgBean>> {
                public C0018a(a aVar) {
                }
            }

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class b implements Runnable {
                public b() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (TemplateMorePopNew.this.k != null) {
                        TemplateMorePopNew.this.k.a("复制");
                    }
                }
            }

            public a() {
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                TemplateEntity templateEntity = (TemplateEntity) glide.w_.a.m.f.b(glide.w_.a.m.f.a(TemplateMorePopNew.this.l), TemplateEntity.class);
                List<TemplateEntity> m = glide.r_.a.n.g.s.i().m();
                templateEntity.setCreateTime(System.currentTimeMillis());
                templateEntity.setTemplateName(TemplateMorePopNew.this.l.getTemplateName() + "_复制");
                TemplateMorePopNew.this.A0(templateEntity, m);
                templateEntity.setId(null);
                List<BgBean> list = (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new C0018a(this).getType());
                int i = 0;
                int i2 = 0;
                for (BgBean bgBean : list) {
                    File externalFilesDir = CommonApp.e().getExternalFilesDir("bg_file");
                    long currentTimeMillis = System.currentTimeMillis() + i2;
                    i2 += 10;
                    if (glide.r_.a.n.c.m(bgBean.getBgPath())) {
                        String str = externalFilesDir + File.separator + currentTimeMillis + "." + bgBean.getBgPath().split("\\.")[r10.length - 1];
                        glide.w_.a.m.e.x(new File(bgBean.getBgPath()), new File(str));
                        bgBean.setBgPath(str);
                        bgBean.setCreteTime(currentTimeMillis);
                    }
                }
                templateEntity.setBgBeanJson(glide.w_.a.m.f.a(list));
                templateEntity.setTemplateIsSel(false);
                int i3 = 0;
                while (true) {
                    if (i3 >= m.size()) {
                        i3 = 0;
                        break;
                    }
                    TemplateEntity templateEntity2 = m.get(i3);
                    if (templateEntity2.getId() != null && TemplateMorePopNew.this.l.getCreateTime() == templateEntity2.getCreateTime() && Objects.equals(TemplateMorePopNew.this.l.getId(), templateEntity2.getId())) {
                        break;
                    } else {
                        i3++;
                    }
                }
                m.add(i3 + 1, templateEntity);
                Iterator<TemplateEntity> it = m.iterator();
                while (it.hasNext()) {
                    i++;
                    it.next().setTemplateOrder(i);
                }
                glide.r_.a.n.g.s.i().l(m);
                glide.r_.a.p.z.h(templateEntity);
                TemplateMorePopNew.this.m.m().post(new b());
                TemplateMorePopNew.this.m.o();
                glide.w_.a.m.b.f("复制成功");
            }
        }

        public q() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            TemplateMorePopNew.this.m.C("正在复制场景组，请稍后...");
            TemplateMorePopNew.this.m.y(200);
            TemplateMorePopNew.this.m.t();
            new a().start();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r extends TypeToken<List<BgBean>> {
        public r(TemplateMorePopNew templateMorePopNew) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s implements glide.w_.a.i.b.a {
        public s() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            ScTgSelActivity.R(TemplateMorePopNew.this.i(), "不可分享", TemplateMorePopNew.this.l.getId().longValue());
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t implements View.OnClickListener {
        public final /* synthetic */ long a;
        public final /* synthetic */ int b;

        public t(long j, int i) {
            this.a = j;
            this.b = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str;
            String str2;
            String str3 = (String) view.getTag();
            if (TextUtils.isEmpty(str3)) {
                glide.w_.a.m.b.f("请输入时长");
                return;
            }
            long parseFloat = TextUtils.equals("按素材时长", str3) ? -1L : Float.parseFloat(str3) * 1000.0f;
            if (parseFloat == this.a && this.b == TemplateMorePopNew.this.l.getLoopType()) {
                return;
            }
            TemplateEntity B = glide.r_.a.n.g.s.i().B(TemplateMorePopNew.this.l.getId());
            B.setLoopTime(parseFloat);
            B.setLoopType(TemplateMorePopNew.this.l.getLoopType());
            glide.r_.a.n.g.s.i().H(B);
            TemplateMorePopNew.this.l = B;
            int loopTime = (int) (TemplateMorePopNew.this.l.getLoopTime() / 1000);
            if (loopTime > 0) {
                str = "/" + loopTime + "秒";
            } else {
                str = "";
            }
            if (TemplateMorePopNew.this.l.getLoopType() == 0) {
                str2 = "顺序换场景" + str;
            } else {
                str2 = "随机换场景" + str;
            }
            TemplateMorePopNew.this.tvLoopTypeTime.setText(str2);
            q0 q0Var = new q0();
            q0Var.h(TemplateMorePopNew.this.l);
            q0Var.e(6);
            q.a.a.c.c().l(q0Var);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u extends TypeToken<List<BgBean>> {
        public u(TemplateMorePopNew templateMorePopNew) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v implements glide.w_.a.i.b.a {
        public v() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            ScTgSelActivity.R(TemplateMorePopNew.this.i(), "不可上传", TemplateMorePopNew.this.l.getId().longValue());
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w extends BaseObserver<BaseObjectResponse<TdScLimitBean>> {
        public w() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            TipPop tipPop = new TipPop(TemplateMorePopNew.this.i());
            tipPop.l0(str);
            tipPop.g0();
            tipPop.r0();
            tipPop.h0("知道了");
            tipPop.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TdScLimitBean> baseObjectResponse) {
            TemplateMorePopNew.this.q = baseObjectResponse.getData().getSize();
            TemplateMorePopNew.this.r = baseObjectResponse.getData().getTopicSize();
            glide.w_.a.m.a.b("aapp", "isLimit执行完成：" + System.currentTimeMillis());
            TemplateMorePopNew templateMorePopNew = TemplateMorePopNew.this;
            templateMorePopNew.M0(templateMorePopNew.l);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface x {
        void a(String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface y {
        void a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TemplateMorePopNew(BaseActivity baseActivity) {
        super(baseActivity);
        this.o = 5;
        this.v = new ArrayList();
        this.y = new ArrayList();
        W(80);
        P(false);
        T(true);
        Q(baseActivity.getResources().getColor(2131099698));
        N(false);
        l().setFocusable(false);
        U(false);
        this.m = baseActivity;
    }

    public static boolean E0(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public final void A0(TemplateEntity templateEntity, List<TemplateEntity> list) {
        String templateName = templateEntity.getTemplateName();
        if (TextUtils.isEmpty(templateName)) {
            templateName = "复制场景组";
            templateEntity.setTemplateName("复制场景组");
        }
        Iterator<TemplateEntity> it = list.iterator();
        while (it.hasNext()) {
            if (templateName.equals(it.next().getTemplateName())) {
                char[] charArray = templateName.toCharArray();
                StringBuilder sb = new StringBuilder();
                for (int length = charArray.length - 1; length >= 0; length--) {
                    char c2 = charArray[length];
                    if (!E0(String.valueOf(c2))) {
                        break;
                    }
                    sb.append(c2);
                }
                String sb2 = sb.toString();
                glide.w_.a.m.a.b("aaae", "number:" + sb2);
                if (TextUtils.isEmpty(sb2)) {
                    templateEntity.setTemplateName(templateName + "1");
                } else {
                    String sb3 = sb.reverse().toString();
                    String replace = templateName.replace(sb3, "");
                    glide.w_.a.m.a.b("aaae", "number:" + sb3);
                    glide.w_.a.m.a.b("aaae", "startName:" + replace);
                    templateEntity.setTemplateName(replace + (Integer.parseInt(sb3) + 1));
                }
                A0(templateEntity, list);
                return;
            }
        }
    }

    public void B0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).q1(), new a());
    }

    public String C0(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 11) ? "" : str.substring(7, 11);
    }

    public final boolean D0() {
        if (System.currentTimeMillis() - this.z < 1200) {
            return true;
        }
        this.z = System.currentTimeMillis();
        return false;
    }

    public void F0(x xVar) {
        this.k = xVar;
    }

    public void G0(List<LiveThemeBean> list) {
        this.v.clear();
        this.v.addAll(list);
    }

    public void H0(y yVar) {
        this.w = yVar;
    }

    public void I() {
        super.I();
        B0();
    }

    public void I0(TemplateEntity templateEntity) {
        if (templateEntity == null) {
            return;
        }
        if (templateEntity.getServiceId() == 0) {
            this.tvBtnShare.setVisibility(0);
        } else {
            this.tvBtnShare.setVisibility(8);
            if (TextUtils.equals(templateEntity.getUserId(), glide.w_.a.b.b.i())) {
                this.tvBtnShare.setVisibility(0);
            }
        }
        if (this.tvBtnShare.getVisibility() == 0) {
            ((LinearLayout.LayoutParams) this.viewZw.getLayoutParams()).weight = 3.0f;
            this.viewZw.requestLayout();
        }
        this.l = templateEntity;
        int loopTime = (int) (templateEntity.getLoopTime() / 1000);
        String str = loopTime > 0 ? "/" + loopTime + "秒" : "";
        this.tvLoopTypeTime.setText(this.l.getLoopType() == 0 ? "顺序换场景" + str : "随机换场景" + str);
        this.tvThemeName.setText(this.l.getTemplateName());
        List list = (List) glide.w_.a.m.f.c().fromJson(this.l.getBgBeanJson(), new k(this).getType());
        if (list == null) {
            return;
        }
        this.tvBgCountsDesc.setText("共 " + list.size() + " 个场景");
        this.ivImg1.setImageResource(2131099688);
        this.ivImg2.setImageResource(2131099688);
        this.ivImg3.setImageResource(2131099688);
        this.ivImg4.setImageResource(2131099688);
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i2 == 0) {
                glide.g_.a.b.w(this.m).t(((BgBean) list.get(i2)).getBgPath()).A0(this.ivImg1);
            }
            if (i2 == 1) {
                glide.g_.a.b.w(this.m).t(((BgBean) list.get(i2)).getBgPath()).A0(this.ivImg2);
            }
            if (i2 == 2) {
                glide.g_.a.b.w(this.m).t(((BgBean) list.get(i2)).getBgPath()).A0(this.ivImg3);
            }
            if (i2 == 3) {
                glide.g_.a.b.w(this.m).t(((BgBean) list.get(i2)).getBgPath()).A0(this.ivImg4);
            }
        }
        this.switchThemeAutoPlay.setChecked(this.l.getTemplateCarouselSwitch());
        this.tvThemeAutoPlayState.setText(this.switchThemeAutoPlay.isChecked() ? "打开" : "关闭");
        this.switchThemeAutoPlay.setOnCheckedChangeListener(new p());
    }

    public void J0(List<Object> list, TemplateEntity templateEntity, List<BgBean> list2) {
        if (this.t) {
            BaseActivity baseActivity = (BaseActivity) i();
            if (baseActivity != null) {
                baseActivity.o();
                return;
            }
            return;
        }
        glide.w_.a.m.a.b("aapp", "上传文件完成后_开始提交数据：" + System.currentTimeMillis());
        this.m.o();
        YpUpProgressPop ypUpProgressPop = this.u;
        if (ypUpProgressPop != null) {
            ypUpProgressPop.f();
        }
        this.m.y(200);
        this.m.t();
        this.m.C("正在处理，请稍后...");
        if (list.size() > 0) {
            TipPop tipPop = new TipPop(this.m);
            tipPop.l0("有" + list.size() + "张图片上传失败,是否继续重新上传?");
            tipPop.j0("取消");
            tipPop.i0("重试");
            tipPop.p0(new g(list, templateEntity, list2));
            tipPop.a0();
            return;
        }
        glide.w_.a.m.a.f("testhehe", "走了上传场景组");
        glide.t_.a.f.f("testupdate").d("上传的场景组json为" + glide.w_.a.m.f.a(templateEntity), new Object[0]);
        if (this.n == 1) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).o(templateEntity), new h(templateEntity));
            return;
        }
        List list3 = (List) new Gson().fromJson(templateEntity.getBgBeanJson(), new i(this).getType());
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            ((BgBean) it.next()).setProtect(this.x);
        }
        glide.w_.a.m.a.b("aaau", "mIsProtect:" + this.x);
        templateEntity.setBgBeanJson(glide.w_.a.m.f.a(list3));
        templateEntity.setAuth(this.o);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).J1(templateEntity), new j(templateEntity));
    }

    public void K0(List<Object> list, TemplateEntity templateEntity, List<BgBean> list2) {
        String str;
        glide.w_.a.m.a.b("aapp", "开始上传文件：" + System.currentTimeMillis());
        if (this.t) {
            BaseActivity baseActivity = (BaseActivity) i();
            if (baseActivity != null) {
                baseActivity.o();
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        this.u.f0(this.s - list.size(), this.s, 0);
        if (list.size() <= 0) {
            J0(arrayList, templateEntity, list2);
            return;
        }
        Object obj = list.get(0);
        int i3 = 2;
        if (obj instanceof BgBean) {
            str = ((BgBean) obj).getBgPath();
            i3 = 1;
        } else if (obj instanceof BgBean.ProductBean) {
            str = ((BgBean.ProductBean) obj).getProductPath();
            i3 = 0;
            i2 = 1;
        } else if (obj instanceof BgBean.RelevancePendantBean) {
            str = ((BgBean.RelevancePendantBean) obj).getPendantBgPath();
            i2 = 2;
        } else {
            str = "";
            i3 = 0;
        }
        File file = new File(str);
        if (file.exists()) {
            glide.w_.a.f.d dVar = new glide.w_.a.f.d(h0.c(c0.d("multipart/form-data"), file));
            dVar.l(new d(list));
            d0.b c2 = d0.b.c("file", file.getName(), dVar);
            if (this.n == 1) {
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.b.a().b(glide.r_.a.h.d.a_.class)).F1(c2, i3, glide.w_.a.b.b.i()), new e(false, obj, list, templateEntity, list2, arrayList));
                return;
            } else {
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.b.a().b(glide.r_.a.h.d.a_.class)).H2(c2, i2, glide.w_.a.b.b.i()), new f(false, obj, list, templateEntity, list2, arrayList));
                return;
            }
        }
        if ((obj instanceof BgBean.ProductBean) && str.startsWith("http")) {
            ((BgBean.ProductBean) obj).setDownloadUrl(str);
            list.remove(obj);
            glide.w_.a.m.a.f("testaaa", "剩余" + list.size());
            if (list.size() != 0) {
                K0(list, templateEntity, list2);
            } else {
                templateEntity.setBgBeanJson(glide.w_.a.m.f.a(list2));
                J0(arrayList, templateEntity, list2);
            }
        }
    }

    public TemplateEntity L0(TemplateEntity templateEntity, TemplateEntity templateEntity2) {
        List list = (List) new Gson().fromJson(templateEntity2.getBgBeanJson(), new l(this).getType());
        int i2 = 0;
        for (BgBean bgBean : (List) new Gson().fromJson(templateEntity.getBgBeanJson(), new m(this).getType())) {
            BgBean bgBean2 = (BgBean) list.get(i2);
            bgBean2.setServiceId(bgBean.getServiceId());
            if (this.y.size() > i2) {
                bgBean2.setProtect(this.y.get(i2).booleanValue());
            }
            if (bgBean.getRelevancePendantBeanList().size() != 0) {
                for (int i3 = 0; i3 < bgBean.getRelevancePendantBeanList().size(); i3++) {
                    bgBean2.getRelevancePendantBeanList().get(i3).setServiceId(bgBean.getRelevancePendantBeanList().get(i3).getServiceId());
                }
            }
            i2++;
        }
        TemplateEntity B = glide.r_.a.n.g.s.i().B(templateEntity2.getId());
        List list2 = (List) new Gson().fromJson(B.getBgBeanJson(), new n(this).getType());
        ArrayList arrayList = new ArrayList(list2);
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            BgBean bgBean3 = (BgBean) arrayList.get(i4);
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    BgBean bgBean4 = (BgBean) it.next();
                    if (TextUtils.equals(bgBean3.getBgPath(), bgBean4.getBgPath()) && bgBean3.getCreteTime() == bgBean4.getCreteTime() && TextUtils.equals(bgBean3.getBgName(), bgBean4.getBgName())) {
                        list2.remove(i4);
                        list2.add(i4, bgBean4);
                        break;
                    }
                }
            }
        }
        B.setServiceId(templateEntity.getServiceId());
        B.setBgBeanJson(glide.w_.a.m.f.a(list2));
        B.setZtType(0);
        B.setUserId(glide.w_.a.b.b.i());
        glide.r_.a.n.g.s.i().H(B);
        this.l = B;
        return B;
    }

    public void M0(TemplateEntity templateEntity) {
        ArrayList arrayList;
        ArrayList arrayList2;
        List<BgBean> list = (List) new Gson().fromJson(templateEntity.getBgBeanJson(), new b(this).getType());
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        long j2 = 0;
        this.p = 0L;
        float x2 = glide.w_.a.m.c.x();
        if (list.size() > 0) {
            for (BgBean bgBean : list) {
                UserBean j3 = glide.w_.a.b.b.j();
                String name = j3.getName();
                if (TextUtils.isEmpty(name)) {
                    name = "尾号：" + C0(j3.getPhone());
                }
                bgBean.setUserName(name);
                bgBean.setYunJinDownloadJson(bgBean.getYunJinEntityJson());
                bgBean.setFenShenDownloadJson(bgBean.getFenShenJson());
                this.y.add(Boolean.valueOf(bgBean.isProtect()));
                if (bgBean.getBgType() == 1) {
                    bgBean.setBgType(0);
                }
                bgBean.setScreenWidth(glide.w_.a.m.c.y());
                bgBean.setScreenHeight(x2);
                bgBean.setUpdGjAutoShow(2);
                if (arrayList6.contains(Long.valueOf(bgBean.getServiceId()))) {
                    bgBean.setServiceId(j2);
                } else {
                    arrayList6.add(Long.valueOf(bgBean.getServiceId()));
                }
                if (TextUtils.isEmpty(bgBean.getDownloadUrl())) {
                    arrayList3.add(bgBean);
                } else {
                    if (bgBean.getDownloadUrl().contains("http://mohevideo.szweiyuchen.com")) {
                        bgBean.setDownloadUrl(bgBean.getDownloadUrl().replace("http://mohevideo.szweiyuchen.com", "http://sucai.ycxj.top/upload"));
                    }
                    arrayList7.add(bgBean.getDownloadUrl());
                }
                this.p += new File(bgBean.getBgPath()).length();
                List<BgBean.ProductBean> productBeanList = bgBean.getProductBeanList();
                if (productBeanList != null && productBeanList.size() > 0) {
                    Iterator<BgBean.ProductBean> it = productBeanList.iterator();
                    while (it.hasNext()) {
                        BgBean.ProductBean next = it.next();
                        if (arrayList4.contains(Long.valueOf(next.getServiceId()))) {
                            arrayList = arrayList5;
                            arrayList2 = arrayList6;
                            next.setServiceId(0L);
                        } else {
                            arrayList = arrayList5;
                            arrayList2 = arrayList6;
                            arrayList4.add(Long.valueOf(next.getServiceId()));
                        }
                        next.setScreenWidth(glide.w_.a.m.c.y());
                        next.setScreenHeight(x2);
                        if (TextUtils.isEmpty(next.getDownloadUrl())) {
                            arrayList3.add(next);
                        } else {
                            if (next.getDownloadUrl().contains("http://mohevideo.szweiyuchen.com")) {
                                next.setDownloadUrl(next.getDownloadUrl().replace("http://mohevideo.szweiyuchen.com", "http://sucai.ycxj.top/upload"));
                            }
                            arrayList7.add(next.getDownloadUrl());
                        }
                        this.p += new File(next.getProductPath()).length();
                        it = it;
                        arrayList5 = arrayList;
                        arrayList6 = arrayList2;
                    }
                }
                ArrayList arrayList8 = arrayList5;
                ArrayList arrayList9 = arrayList6;
                List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean.getRelevancePendantBeanList();
                if (relevancePendantBeanList != null && relevancePendantBeanList.size() > 0) {
                    for (BgBean.RelevancePendantBean relevancePendantBean : relevancePendantBeanList) {
                        if (arrayList8.contains(Long.valueOf(relevancePendantBean.getServiceId()))) {
                            relevancePendantBean.setServiceId(0L);
                        } else {
                            arrayList8.add(Long.valueOf(relevancePendantBean.getServiceId()));
                        }
                        relevancePendantBean.setScreenWidth(glide.w_.a.m.c.y());
                        relevancePendantBean.setScreenHeight(x2);
                        if (TextUtils.isEmpty(relevancePendantBean.getDownloadUrl())) {
                            arrayList3.add(relevancePendantBean);
                        } else {
                            if (relevancePendantBean.getDownloadUrl().contains("http://mohevideo.szweiyuchen.com")) {
                                relevancePendantBean.setDownloadUrl(relevancePendantBean.getDownloadUrl().replace("http://mohevideo.szweiyuchen.com", "http://sucai.ycxj.top/upload"));
                            }
                            arrayList7.add(relevancePendantBean.getDownloadUrl());
                        }
                        this.p += new File(relevancePendantBean.getPendantBgPath()).length();
                    }
                }
                arrayList5 = arrayList8;
                arrayList6 = arrayList9;
                j2 = 0;
            }
        }
        glide.w_.a.m.a.b("aapp", "开始判断downloadUrl是否存在：" + System.currentTimeMillis());
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setFiles(arrayList7);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).b0(tdScRequest), new c(list, arrayList3, templateEntity));
    }

    public final void N0() {
        boolean z;
        int i2;
        if (this.n != 2) {
            M0(this.l);
            return;
        }
        glide.w_.a.m.a.b("aapp", "开始执行上传逻辑：" + System.currentTimeMillis());
        this.o = 5;
        Iterator<LiveThemeBean> it = this.v.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                i2 = 0;
                break;
            }
            LiveThemeBean next = it.next();
            if (next.getId() == this.l.getServiceId()) {
                this.o = next.getAuth();
                i2 = next.getId();
                break;
            }
        }
        if (this.l.getServiceId() != 0) {
            if (this.l.getServiceId() != 99999) {
                if (this.l.getServiceId() <= 100000) {
                    TipPop tipPop = new TipPop(i());
                    tipPop.l0("此场景组是官方素材，不是本人原创，只有使用权限，不可以上传分享。");
                    tipPop.g0();
                    tipPop.r0();
                    tipPop.h0("我知道了");
                    tipPop.a0();
                    return;
                }
                if (!TextUtils.equals(this.l.getUserId(), glide.w_.a.b.b.i())) {
                    TipPop tipPop2 = new TipPop(i());
                    if (this.l.getZtType() == 1) {
                        tipPop2.l0("此场景组是购买的投稿素材，只有使用权限，不可以上传分享。");
                        tipPop2.g0();
                        tipPop2.r0();
                        tipPop2.h0("我知道了");
                    } else {
                        tipPop2.l0("此场景组是下载的团队素材，不是本人原创，只有使用权限，不可以上传分享。");
                        tipPop2.g0();
                        tipPop2.r0();
                        tipPop2.h0("我知道了");
                    }
                    tipPop2.a0();
                    return;
                }
            } else if (!TextUtils.equals(this.l.getUserId(), glide.w_.a.b.b.i())) {
                TipPop tipPop3 = new TipPop(i());
                tipPop3.l0("此场景组是导入的别人分享的场景组，不是本人原创，只有使用权限，不可以上传分享。");
                tipPop3.g0();
                tipPop3.r0();
                tipPop3.h0("我知道了");
                tipPop3.a0();
                return;
            }
        }
        List<BgBean> list = (List) glide.w_.a.m.f.c().fromJson(this.l.getBgBeanJson(), new u(this).getType());
        String absolutePath = i().getExternalFilesDir("bg_file").getAbsolutePath();
        String absolutePath2 = CommonApp.e().getExternalFilesDir(null).getAbsolutePath();
        for (BgBean bgBean : list) {
            String bgPath = bgBean.getBgPath();
            if (!bgPath.contains(absolutePath) && bgPath.contains(absolutePath2) && !bgPath.contains("material/jie_ping") && !bgPath.contains(glide.w_.a.b.b.i())) {
                z = true;
            }
            Iterator<BgBean.RelevancePendantBean> it2 = bgBean.getRelevancePendantBeanList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String pendantBgPath = it2.next().getPendantBgPath();
                if (pendantBgPath.contains(absolutePath2) && !pendantBgPath.contains("xc_cp_") && !pendantBgPath.contains(glide.w_.a.b.b.i())) {
                    z = true;
                    break;
                }
            }
            if (z) {
                break;
            }
        }
        if (z) {
            TipPop tipPop4 = new TipPop(i());
            tipPop4.q0("无法上传团队素材");
            tipPop4.l0("您上传的素材中包含不可上传素材，您可以选择仅上传本人素材");
            tipPop4.i0("查看详情");
            tipPop4.p0(new v());
            tipPop4.a0();
            return;
        }
        this.q = 0.0d;
        this.r = 0.0d;
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setId(i2);
        glide.w_.a.m.a.b("aapp", "执行上传后请求是否还能上传_isLimit：" + System.currentTimeMillis());
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).G2(tdScRequest), new w());
    }

    public void a0() {
        super.a0();
        this.ivLoopVipTag.setVisibility(0);
        if (!glide.w_.a.b.b.w()) {
            this.ivLoopVipTag.setVisibility(0);
        }
        this.ivLoopVipTag.setImageResource(2131232048);
        if (glide.w_.a.b.b.x() || !glide.w_.a.b.b.f416f) {
            return;
        }
        this.ivLoopVipTag.setImageResource(R.drawable.icon_new_ty_tag);
    }

    public View b() {
        View e2 = e(R.layout.pop_template_more_new);
        ButterKnife.bind(this, e2);
        return e2;
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void controllerCmdEvent(glide.r_.a.d.k kVar) {
        TemplateEntity B;
        if (kVar.a() != 351 || (B = glide.r_.a.n.g.s.i().B(this.l.getId())) == null) {
            return;
        }
        I0(B);
    }

    public void f() {
        super.f();
        q.a.a.c.c().r(this);
    }

    public boolean o() {
        if (!q.a.a.c.c().j(this)) {
            q.a.a.c.c().p(this);
        }
        return super.o();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0141  */
    @butterknife.OnClick({com.luxin.yichuang.R.id.fl_btn_close, com.luxin.yichuang.R.id.tv_btn_rename, com.luxin.yichuang.R.id.tv_btn_change_sort, com.luxin.yichuang.R.id.tv_btn_delete_theme, com.luxin.yichuang.R.id.tv_btn_update_theme, com.luxin.yichuang.R.id.tv_btn_share, com.luxin.yichuang.R.id.rl_cover, com.luxin.yichuang.R.id.tv_btn_add_bg, com.luxin.yichuang.R.id.tv_loop_type_time_set, com.luxin.yichuang.R.id.tv_btn_copy_cjz})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onClick(android.view.View r8) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.pop.TemplateMorePopNew.onClick(android.view.View):void");
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void templateRefrash(i0 i0Var) {
        if (i0Var.d() == 1) {
            if (!TextUtils.isEmpty(i0Var.b())) {
                this.l.setTemplateName(i0Var.b());
                I0(this.l);
            }
            if (i0Var.c() != null) {
                I0(i0Var.c());
            }
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void tgMeScEvent(r0 r0Var) {
        int i2;
        Iterator<LiveThemeBean> it = this.v.iterator();
        while (true) {
            if (!it.hasNext()) {
                i2 = 0;
                break;
            }
            LiveThemeBean next = it.next();
            if (next.getId() == this.l.getServiceId()) {
                this.o = next.getAuth();
                i2 = next.getId();
                break;
            }
        }
        this.q = 0.0d;
        this.r = 0.0d;
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setId(i2);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).G2(tdScRequest), new o());
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}

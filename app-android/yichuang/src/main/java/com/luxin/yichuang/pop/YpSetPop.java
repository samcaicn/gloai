package com.luxin.yichuang.pop;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.pop.YpSetEquityPop;
import com.luxin.yichuang.pop.YpUpTipPop;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NiceImageView;
import java.util.Iterator;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YpSetPop extends BasePopupWindow {

    @BindView(R.id.iv_gj)
    public ImageView ivGj;

    @BindView(R.id.iv_img1)
    public NiceImageView ivImg1;

    @BindView(R.id.iv_img2)
    public NiceImageView ivImg2;

    @BindView(R.id.iv_img3)
    public NiceImageView ivImg3;

    @BindView(R.id.iv_img4)
    public NiceImageView ivImg4;

    @BindView(R.id.iv_jp)
    public ImageView ivJp;
    public LiveThemeBean k;
    public int l;
    public int m;
    public BaseActivity n;
    public int o;
    public f p;

    @BindView(R.id.tv_bg_counts_desc)
    public TextView tvBgCountsDesc;

    @BindView(R.id.tv_hide_show)
    public TextView tvHideShow;

    @BindView(R.id.tv_hide_state)
    public TextView tvHideState;

    @BindView(R.id.tv_size)
    public TextView tvSize;

    @BindView(R.id.tv_theme_name)
    public TextView tvThemeName;

    @BindView(R.id.tv_xz_type)
    public TextView tvXzType;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.w_.a.i.b.a {
        public final /* synthetic */ TdScBhSetPop a;
        public final /* synthetic */ LiveThemeBean b;

        /* renamed from: com.luxin.yichuang.pop.YpSetPop$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0028a extends BaseObserver<BaseObjectResponse<Object>> {
            public final /* synthetic */ boolean d;

            /* renamed from: com.luxin.yichuang.pop.YpSetPop$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0029a extends TypeToken<List<BgBean>> {
                public C0029a(C0028a c0028a) {
                }
            }

            public C0028a(boolean z) {
                this.d = z;
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                if (YpSetPop.this.ivImg1 == null) {
                    return;
                }
                glide.w_.a.m.b.f(str);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                a aVar = a.this;
                if (YpSetPop.this.ivImg1 == null) {
                    return;
                }
                if (!TextUtils.isEmpty(aVar.b.getThemejson())) {
                    TemplateEntity templateEntity = (TemplateEntity) glide.w_.a.m.f.b(a.this.b.getThemejson(), TemplateEntity.class);
                    List list = (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new C0029a(this).getType());
                    if (list != null && list.size() > 0) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((BgBean) it.next()).setProtect(this.d);
                        }
                        templateEntity.setBgBeanJson(glide.w_.a.m.f.a(list));
                        a.this.b.setThemejson(glide.w_.a.m.f.a(templateEntity));
                    }
                }
                if (YpSetPop.this.p != null) {
                    YpSetPop.this.p.b(a.this.b);
                }
            }
        }

        public a(TdScBhSetPop tdScBhSetPop, LiveThemeBean liveThemeBean) {
            this.a = tdScBhSetPop;
            this.b = liveThemeBean;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            boolean e0 = this.a.e0();
            CommonRequest commonRequest = new CommonRequest();
            commonRequest.setId(this.b.getId());
            commonRequest.setProtect(e0);
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).G0(commonRequest).f(((BaseActivity) YpSetPop.this.i()).k()), new C0028a(e0));
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements YpUpTipPop.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<Object>> {
            public final /* synthetic */ int d;

            public a(int i) {
                this.d = i;
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                if (YpSetPop.this.ivImg1 == null) {
                    return;
                }
                glide.w_.a.m.b.f(str);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                YpSetPop ypSetPop = YpSetPop.this;
                if (ypSetPop.ivImg1 == null) {
                    return;
                }
                ypSetPop.k.setStatus(this.d);
                YpSetPop ypSetPop2 = YpSetPop.this;
                ypSetPop2.l0(ypSetPop2.k);
                glide.w_.a.m.b.f("操作成功");
                if (YpSetPop.this.p != null) {
                    YpSetPop.this.p.d(2);
                }
            }
        }

        public b() {
        }

        @Override // com.luxin.yichuang.pop.YpUpTipPop.b
        public void a(boolean z) {
            if (z) {
                CommonRequest commonRequest = new CommonRequest();
                commonRequest.setId(YpSetPop.this.k.getId());
                int i = YpSetPop.this.k.getStatus() == 1 ? 0 : 1;
                commonRequest.setStatus(i);
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).S(commonRequest).f(((BaseActivity) YpSetPop.this.i()).k()), new a(i));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements YpUpTipPop.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<Object>> {
            public a() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                if (YpSetPop.this.ivImg1 == null) {
                    return;
                }
                glide.w_.a.m.b.f(str);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                if (YpSetPop.this.ivImg1 == null) {
                    return;
                }
                glide.w_.a.m.b.f("移除成功");
                if (YpSetPop.this.p != null) {
                    YpSetPop.this.p.d(1);
                }
            }
        }

        public c() {
        }

        @Override // com.luxin.yichuang.pop.YpUpTipPop.b
        public void a(boolean z) {
            if (z) {
                CommonRequest commonRequest = new CommonRequest();
                commonRequest.setId(YpSetPop.this.k.getId());
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).l(commonRequest).f(((BaseActivity) YpSetPop.this.i()).k()), new a());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements YpSetEquityPop.b {
        public d() {
        }

        @Override // com.luxin.yichuang.pop.YpSetEquityPop.b
        public void a(int i) {
            YpSetPop.this.k.setAuth(i);
            YpSetPop.this.q0();
            if (YpSetPop.this.p != null) {
                YpSetPop.this.p.d(3);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements View.OnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<Object>> {
            public final /* synthetic */ int d;

            public a(int i) {
                this.d = i;
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                if (YpSetPop.this.ivImg1 == null) {
                    return;
                }
                glide.w_.a.m.b.f(str);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                if (YpSetPop.this.ivImg1 == null) {
                    return;
                }
                glide.w_.a.m.b.f("位置调整成功");
                if (YpSetPop.this.p != null) {
                    YpSetPop.this.p.a(this.d - 1);
                }
                e.this.a.dismiss();
            }
        }

        public e(InputMarqueeDialog inputMarqueeDialog) {
            this.a = inputMarqueeDialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int b = this.a.b();
            if (b == YpSetPop.this.l + 1) {
                this.a.dismiss();
                return;
            }
            if (b <= 0 || b > YpSetPop.this.m) {
                glide.w_.a.m.b.f("请输入1~" + YpSetPop.this.m + "的排序");
                return;
            }
            CommonRequest commonRequest = new CommonRequest();
            commonRequest.setId(YpSetPop.this.k.getId());
            commonRequest.setSort(b);
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).U(commonRequest).f(((BaseActivity) YpSetPop.this.i()).k()), new a(b));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface f {
        void a(int i);

        void b(LiveThemeBean liveThemeBean);

        void c(int i);

        void d(int i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public YpSetPop(BaseActivity baseActivity) {
        super(baseActivity);
        W(80);
        P(false);
        T(true);
        Q(baseActivity.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(false);
        this.n = baseActivity;
    }

    public View b() {
        View e2 = e(R.layout.pop_yp_set);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public final void k0(int i, TextView textView) {
        Drawable drawable = i().getResources().getDrawable(i);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(null, drawable, null, null);
    }

    public final void l0(LiveThemeBean liveThemeBean) {
        if (liveThemeBean.getStatus() == 0) {
            k0(R.drawable.icon_yp_set_hide, this.tvHideShow);
            this.tvHideShow.setText("隐藏");
            this.tvHideState.setText("展示中");
        } else if (liveThemeBean.getStatus() == 1) {
            k0(R.drawable.icon_yp_set_show, this.tvHideShow);
            this.tvHideShow.setText("展示");
            this.tvHideState.setText("隐藏中");
        }
    }

    public void m0(LiveThemeBean liveThemeBean, int i, int i2) {
        this.k = liveThemeBean;
        this.l = i;
        this.m = i2;
        this.tvThemeName.setText(liveThemeBean.getName());
        this.tvBgCountsDesc.setText(liveThemeBean.getList().size() + "个场景");
        for (int i3 = 0; i3 < liveThemeBean.getList().size(); i3++) {
            if (i3 == 0) {
                glide.g_.a.b.w(this.n).t(liveThemeBean.getList().get(i3).getPicUrl()).A0(this.ivImg1);
            }
            if (i3 == 1) {
                glide.g_.a.b.w(this.n).t(liveThemeBean.getList().get(i3).getPicUrl()).A0(this.ivImg2);
            }
            if (i3 == 2) {
                glide.g_.a.b.w(this.n).t(liveThemeBean.getList().get(i3).getPicUrl()).A0(this.ivImg3);
            }
            if (i3 == 3) {
                glide.g_.a.b.w(this.n).t(liveThemeBean.getList().get(i3).getPicUrl()).A0(this.ivImg4);
            }
        }
        l0(liveThemeBean);
        this.tvSize.setText(liveThemeBean.getFileSize());
        q0();
    }

    public void n0(LiveThemeBean liveThemeBean) {
        TdScBhSetPop tdScBhSetPop = new TdScBhSetPop(i());
        tdScBhSetPop.g0(new a(tdScBhSetPop, liveThemeBean));
        tdScBhSetPop.f0(liveThemeBean);
        tdScBhSetPop.a0();
    }

    public void o0(f fVar) {
        this.p = fVar;
    }

    @OnClick({R.id.fl_btn_close, R.id.tv_hide_show, R.id.tv_delete, R.id.tv_xz_qx, R.id.tv_change_index, R.id.tv_bh_set})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.fl_btn_close /* 2131362154 */:
                f();
                return;
            case R.id.tv_bh_set /* 2131364393 */:
                f fVar = this.p;
                if (fVar != null) {
                    fVar.c(this.k.getId());
                    return;
                }
                return;
            case R.id.tv_change_index /* 2131364591 */:
                if (this.o != 0) {
                    glide.w_.a.m.b.f("修改位置只能在全部场景组分类里修改");
                    return;
                }
                InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(i());
                inputMarqueeDialog.show();
                inputMarqueeDialog.r(this.l + 1, this.m);
                inputMarqueeDialog.m(this.k.getName());
                inputMarqueeDialog.j();
                inputMarqueeDialog.d();
                inputMarqueeDialog.h(new e(inputMarqueeDialog));
                return;
            case R.id.tv_delete /* 2131364693 */:
                YpUpTipPop ypUpTipPop = new YpUpTipPop(i());
                ypUpTipPop.f0("移除");
                ypUpTipPop.h0(this.k);
                ypUpTipPop.g0("您确定从团队素材里移除此场景组吗？");
                ypUpTipPop.i0(new c());
                ypUpTipPop.a0();
                return;
            case R.id.tv_hide_show /* 2131364877 */:
                YpUpTipPop ypUpTipPop2 = new YpUpTipPop(i());
                ypUpTipPop2.h0(this.k);
                ypUpTipPop2.f0("隐藏");
                ypUpTipPop2.g0("隐藏后您的学员将无法查看到该场景组。");
                if (this.k.getStatus() == 1) {
                    ypUpTipPop2.f0("展示");
                    ypUpTipPop2.g0("展示后您的学员可看到该场景组。");
                }
                ypUpTipPop2.i0(new b());
                ypUpTipPop2.a0();
                return;
            case R.id.tv_xz_qx /* 2131365658 */:
                YpSetEquityPop ypSetEquityPop = new YpSetEquityPop(this.n);
                ypSetEquityPop.g0(this.k);
                ypSetEquityPop.h0(new d());
                ypSetEquityPop.a0();
                return;
            default:
                return;
        }
    }

    public void p0(int i) {
        this.o = i;
    }

    public final void q0() {
        if (this.k.getAuth() == 1) {
            this.ivJp.setVisibility(8);
            this.tvXzType.setText("所有学员可下载");
            return;
        }
        if (this.k.getAuth() == 3) {
            this.ivJp.setVisibility(0);
            this.ivJp.setImageResource(R.drawable.icon_yp_gj);
            this.tvXzType.setText("可下载");
        } else if (this.k.getAuth() == 5) {
            this.ivJp.setVisibility(0);
            this.ivJp.setImageResource(R.drawable.icon_yp_jp);
            this.tvXzType.setText("可下载");
        } else if (this.k.getAuth() == 2) {
            this.ivJp.setVisibility(0);
            this.ivJp.setImageResource(R.drawable.icon_pt_vip_tag);
        }
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}

package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.base.BaseActivity;
import com.six.common.view.NiceImageView;
import glide.w_.a.m.e;
import glide.w_.a.m.f;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YpUpTipPop extends BasePopupWindow {

    @BindView(R.id.iv_img1)
    public NiceImageView ivImg1;

    @BindView(R.id.iv_img2)
    public NiceImageView ivImg2;

    @BindView(R.id.iv_img3)
    public NiceImageView ivImg3;

    @BindView(R.id.iv_img4)
    public NiceImageView ivImg4;
    public b k;

    @BindView(2131364299)
    public TextView tvAffirm;

    @BindView(R.id.tv_bg_counts_desc)
    public TextView tvBgCountsDesc;

    @BindView(2131364579)
    public TextView tvCancel;

    @BindView(R.id.tv_size)
    public TextView tvSize;

    @BindView(R.id.tv_theme_name)
    public TextView tvThemeName;

    @BindView(2131365528)
    public TextView tvTipContent;

    @BindView(2131365529)
    public TextView tvTipTitle;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(YpUpTipPop ypUpTipPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(boolean z);
    }

    public YpUpTipPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(false);
        Q(context.getResources().getColor(2131099698));
    }

    public View b() {
        View e = e(R.layout.pop_yp_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0() {
        this.tvCancel.setVisibility(8);
    }

    public void f0(String str) {
        this.tvAffirm.setText(str);
    }

    public void g0(String str) {
        this.tvTipContent.setText(str);
    }

    public void h0(LiveThemeBean liveThemeBean) {
        BaseActivity baseActivity = (BaseActivity) i();
        this.tvThemeName.setText(liveThemeBean.getName());
        this.tvBgCountsDesc.setText(liveThemeBean.getList().size() + "个场景");
        for (int i = 0; i < liveThemeBean.getList().size(); i++) {
            if (i == 0) {
                glide.g_.a.b.w(baseActivity).t(liveThemeBean.getList().get(i).getPicUrl()).A0(this.ivImg1);
            }
            if (i == 1) {
                glide.g_.a.b.w(baseActivity).t(liveThemeBean.getList().get(i).getPicUrl()).A0(this.ivImg2);
            }
            if (i == 2) {
                glide.g_.a.b.w(baseActivity).t(liveThemeBean.getList().get(i).getPicUrl()).A0(this.ivImg3);
            }
            if (i == 3) {
                glide.g_.a.b.w(baseActivity).t(liveThemeBean.getList().get(i).getPicUrl()).A0(this.ivImg4);
            }
        }
        this.tvSize.setText(liveThemeBean.getFileSize());
    }

    public void i0(b bVar) {
        this.k = bVar;
    }

    public void j0(long j) {
        this.tvSize.setText(e.a(j));
    }

    public void k0(TemplateEntity templateEntity) {
        BaseActivity baseActivity = (BaseActivity) i();
        this.tvThemeName.setText(templateEntity.getTemplateName());
        List list = (List) glide.c().fromJson(templateEntity.getBgBeanJson(), new a(this).getType());
        this.tvBgCountsDesc.setText("共 " + list.size() + " 个场景");
        for (int i = 0; i < list.size(); i++) {
            if (i == 0) {
                glide.g_.a.b.w(baseActivity).t(((BgBean) list.get(i)).getBgPath()).A0(this.ivImg1);
            }
            if (i == 1) {
                glide.g_.a.b.w(baseActivity).t(((BgBean) list.get(i)).getBgPath()).A0(this.ivImg2);
            }
            if (i == 2) {
                glide.g_.a.b.w(baseActivity).t(((BgBean) list.get(i)).getBgPath()).A0(this.ivImg3);
            }
            if (i == 3) {
                glide.g_.a.b.w(baseActivity).t(((BgBean) list.get(i)).getBgPath()).A0(this.ivImg4);
            }
        }
    }

    public void l0(String str) {
        this.tvTipTitle.setText(str);
    }

    @OnClick({2131364299, 2131364579})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364299) {
            b bVar = this.k;
            if (bVar != null) {
                bVar.a(true);
            }
            f();
            return;
        }
        if (id != 2131364579) {
            return;
        }
        b bVar2 = this.k;
        if (bVar2 != null) {
            bVar2.a(false);
        }
        f();
    }
}

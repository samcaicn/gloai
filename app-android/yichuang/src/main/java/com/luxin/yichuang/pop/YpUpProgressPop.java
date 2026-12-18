package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.base.BaseActivity;
import com.six.common.view.NiceImageView;
import glide.w_.a.m.e;
import glide.w_.a.m.f;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YpUpProgressPop extends BasePopupWindow {

    @BindView(R.id.iv_img1)
    public NiceImageView ivImg1;

    @BindView(R.id.iv_img2)
    public NiceImageView ivImg2;

    @BindView(R.id.iv_img3)
    public NiceImageView ivImg3;

    @BindView(R.id.iv_img4)
    public NiceImageView ivImg4;
    public b k;

    @BindView(2131363684)
    public ProgressBar progressBar;

    @BindView(R.id.tv_bg_counts_desc)
    public TextView tvBgCountsDesc;

    @BindView(R.id.tv_size)
    public TextView tvSize;

    @BindView(R.id.tv_theme_name)
    public TextView tvThemeName;

    @BindView(2131365529)
    public TextView tvTipTitle;

    @BindView(R.id.tv_up_progress_num)
    public TextView tvUpProgressNum;

    @BindView(R.id.tv_up_yet_num)
    public TextView tvUpYetNum;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(YpUpProgressPop ypUpProgressPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a();
    }

    public YpUpProgressPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(false);
        Q(context.getResources().getColor(2131099698));
    }

    public View b() {
        View e = e(R.layout.pop_yp_up_progress);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(b bVar) {
        this.k = bVar;
    }

    public void f0(int i, int i2, int i3) {
        this.tvUpProgressNum.setText("正在上传：（" + (i + 1) + "/" + i2 + "），当前进度：" + i3 + "%");
        this.progressBar.setProgress(i3);
    }

    public void g0(long j) {
        this.tvSize.setText(e.a(j));
    }

    public void h0(TemplateEntity templateEntity) {
        BaseActivity baseActivity = (BaseActivity) i();
        this.tvThemeName.setText(templateEntity.getTemplateName());
        List list = (List) glide.c().fromJson(templateEntity.getBgBeanJson(), new a(this).getType());
        this.tvBgCountsDesc.setText("共 " + list.size() + " 个场景");
        this.ivImg1.setImageResource(2131099688);
        this.ivImg2.setImageResource(2131099688);
        this.ivImg3.setImageResource(2131099688);
        this.ivImg4.setImageResource(2131099688);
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

    @OnClick({2131364579})
    public void onClick(View view) {
        if (view.getId() != 2131364579) {
            return;
        }
        b bVar = this.k;
        if (bVar != null) {
            bVar.a();
        }
        f();
    }
}

package com.luxin.yichuang.adapter;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.act.PreviewSceneActivity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import com.six.common.view.NiceImageView;
import glide.r_.a.n.c;
import glide.r_.a.n.g.s;
import glide.w_.a.b.b;
import glide.w_.a.m.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveThemeSceneSonAdapter extends BaseRecyclerAdapter<BgBean> {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ BgBean a;

        public a(BgBean bgBean) {
            this.a = bgBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PreviewSceneActivity.L(LiveThemeSceneSonAdapter.this.getContext(), this.a.getBgPath(), "");
        }
    }

    public LiveThemeSceneSonAdapter(int i, @Nullable List<BgBean> list) {
        super(i, list);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean bgBean) {
        AddBgBean f2;
        AppCompatImageView appCompatImageView = (NiceImageView) baseViewHolder.getView(R.id.iv_theme_scene_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_theme_scene_name);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_add_bg_sel);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_sel_num);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_theme_name);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_theme_scene_time);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_preview);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_ty);
        textView4.setVisibility(8);
        imageView2.setVisibility(8);
        e.v(bgBean.getBgPath());
        TemplateEntity B = s.i().B(Long.valueOf(bgBean.getThemeId()));
        if (B != null) {
            if (B.getServiceId() > 100000 && B.getZtType() != 1 && !b.v() && !b.g) {
                imageView2.setImageResource(R.drawable.icon_td_sc_ty);
                imageView2.setVisibility(0);
            }
            if (B.getServiceId() == 99999 && !b.s()) {
                imageView2.setImageResource(R.drawable.icon_dao_ru_ty);
                long currentTimeMillis = System.currentTimeMillis() - B.getCreateTime();
                if (b.r()) {
                    if (((float) currentTimeMillis) / 8.64E7f > b.h * 1.0f) {
                        imageView2.setVisibility(0);
                    }
                } else if (!b.v()) {
                    imageView2.setVisibility(0);
                } else if (((float) currentTimeMillis) / 8.64E7f > b.i * 1.0f) {
                    imageView2.setVisibility(0);
                }
            }
        }
        textView3.setText("所属场景组:" + bgBean.getThemeName());
        frameLayout.setVisibility(8);
        if (c.a != 0 && (f2 = c.f(bgBean)) != null) {
            frameLayout.setVisibility(0);
            textView2.setText(c.k(f2));
        }
        glide.g_.a.b.u(CommonApp.e()).t(bgBean.getBgPath()).Z(2131232369).i(2131232369).A0(appCompatImageView);
        textView.setText(bgBean.getBgName());
        imageView.setOnClickListener(new a(bgBean));
    }
}

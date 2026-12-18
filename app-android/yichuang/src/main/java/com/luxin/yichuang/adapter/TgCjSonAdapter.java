package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.ui.act.PreviewSceneActivity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import com.six.common.view.NiceImageView;
import glide.g_.a.b;
import glide.w_.a.m.e;
import glide.w_.a.m.f;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgCjSonAdapter extends BaseRecyclerAdapter<BgBean> {
    public TgCjMainAdapter a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ BgBean a;

        public a(BgBean bgBean) {
            this.a = bgBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PreviewSceneActivity.L(TgCjSonAdapter.this.getContext(), this.a.getBgPath(), "");
        }
    }

    public TgCjSonAdapter(@Nullable List<BgBean> list) {
        super(R.layout.item_tg_cj_son, list);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean bgBean) {
        AppCompatImageView appCompatImageView = (NiceImageView) baseViewHolder.getView(R.id.iv_theme_scene_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_theme_scene_name);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_sc_bh);
        FrameLayout frameLayout2 = (FrameLayout) baseViewHolder.getView(R.id.fl_add_bg_sel);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_preview);
        e.v(bgBean.getBgPath());
        frameLayout2.setVisibility(8);
        if (TextUtils.equals(this.a.e(), glide.a(bgBean))) {
            frameLayout2.setVisibility(0);
        }
        b.u(CommonApp.e()).t(bgBean.getBgPath()).Z(2131232369).i(2131232369).A0(appCompatImageView);
        textView.setText(bgBean.getBgName());
        imageView.setOnClickListener(new a(bgBean));
        frameLayout.setVisibility(8);
        String absolutePath = getContext().getExternalFilesDir("bg_file").getAbsolutePath();
        String absolutePath2 = CommonApp.e().getExternalFilesDir(null).getAbsolutePath();
        String bgPath = bgBean.getBgPath();
        if (!bgPath.contains(absolutePath) && bgPath.contains(absolutePath2) && !bgPath.contains("material/jie_ping") && !bgPath.contains(glide.w_.a.b.b.i())) {
            frameLayout.setVisibility(0);
        }
        Iterator<BgBean.RelevancePendantBean> it = bgBean.getRelevancePendantBeanList().iterator();
        while (it.hasNext()) {
            if (it.next().getPendantBgPath().contains(absolutePath2)) {
                frameLayout.setVisibility(0);
                return;
            }
        }
    }

    public void c(TgCjMainAdapter tgCjMainAdapter) {
        this.a = tgCjMainAdapter;
    }
}

package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgCjzSonAdapter extends BaseRecyclerAdapter<BgBean> {
    public String a;

    public TgCjzSonAdapter(@Nullable List<BgBean> list) {
        super(R.layout.item_tg_cjz_son, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean bgBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_theme_scene_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_order_num);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_theme_scene_name);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_sc_bh);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_bh_tip);
        textView2.setText(bgBean.getBgName());
        b.u(CommonApp.e()).t(bgBean.getBgPath()).Z(2131232369).i(2131232369).A0(imageView);
        textView.setText(String.valueOf(baseViewHolder.getAdapterPosition() + 1));
        if (!TextUtils.isEmpty(this.a)) {
            textView3.setText("素材保护中\n" + this.a + "\n点击查看详情");
        }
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

    public void b(String str) {
        this.a = str;
    }
}

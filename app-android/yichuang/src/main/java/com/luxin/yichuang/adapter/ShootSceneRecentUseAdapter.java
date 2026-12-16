package com.luxin.yichuang.adapter;

import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import com.six.common.view.NiceImageView;
import f.g.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShootSceneRecentUseAdapter extends BaseRecyclerAdapter<BgBean> {
    public ShootSceneRecentUseAdapter(@Nullable List<BgBean> list) {
        super(R.layout.item_shoot_scene_recent_use, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean bgBean) {
        AppCompatImageView appCompatImageView = (NiceImageView) baseViewHolder.getView(R.id.iv_theme_scene_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_theme_scene_name);
        b.u(CommonApp.e()).t(bgBean.getBgPath()).Z(2131232369).i(2131232369).A0(appCompatImageView);
        textView.setText(bgBean.getBgName());
    }
}

package com.luxin.yichuang.adapter;

import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.i_.a.a.a.i.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveThemeSubAdapter extends BaseRecyclerAdapter<MaterialHotListBean.HotListBean> implements e {
    public int a;

    public LiveThemeSubAdapter(@Nullable List<MaterialHotListBean.HotListBean> list) {
        super(R.layout.item_sub_material, list);
        this.a = 0;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, MaterialHotListBean.HotListBean hotListBean) {
        b.u(CommonApp.e()).t(hotListBean.getPicUrl()).Z(2131232369).A0((ImageView) baseViewHolder.getView(R.id.iv_theme_scene_cover));
        baseViewHolder.setVisible(R.id.fl_sel_bg, this.a == getItemPosition(hotListBean));
    }

    public int b() {
        return this.a;
    }

    public void c(int i) {
        this.a = i;
    }
}

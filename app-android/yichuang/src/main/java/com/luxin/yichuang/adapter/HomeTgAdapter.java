package com.luxin.yichuang.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.TgHomeBean;
import com.luxin.yichuang.bean.TgScMainBean;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.ScTgBuyActivity;
import com.luxin.yichuang.ui.act.ScTgUserActivity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.i_.a.a.a.g.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeTgAdapter extends BaseRecyclerAdapter<TgHomeBean> {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements b {
        public final /* synthetic */ TgScMainAdapter2 a;

        public a(TgScMainAdapter2 tgScMainAdapter2) {
            this.a = tgScMainAdapter2;
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(HomeTgAdapter.this.getContext(), 3);
                return;
            }
            TgScMainBean tgScMainBean = (TgScMainBean) this.a.getItem(i);
            int id = view.getId();
            if (id == 2131363517) {
                ScTgUserActivity.H(HomeTgAdapter.this.getContext(), tgScMainBean.getUserId());
            } else {
                if (id != 2131363886) {
                    return;
                }
                ScTgBuyActivity.B0(HomeTgAdapter.this.getContext(), (int) tgScMainBean.getId(), tgScMainBean.getType());
            }
        }
    }

    public HomeTgAdapter(@Nullable List<TgHomeBean> list) {
        super(R.layout.item_home_tg, list);
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TgHomeBean tgHomeBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_tg_type_tag);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tg_type_name);
        RecyclerView view = baseViewHolder.getView(R.id.rv_tg_list);
        textView.setText(tgHomeBean.getTgTypeName());
        if (tgHomeBean.getTgType() == 0) {
            imageView.setImageResource(R.drawable.icon_tg_huo);
        } else {
            imageView.setImageResource(R.drawable.shape_line3);
        }
        view.setNestedScrollingEnabled(false);
        view.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        TgScMainAdapter2 tgScMainAdapter2 = new TgScMainAdapter2(tgHomeBean.getTgScMainBeanList());
        tgScMainAdapter2.addChildClickViewIds(new int[]{R.id.rl_root_view, R.id.ll_user_head_name});
        tgScMainAdapter2.setOnItemChildClickListener(new a(tgScMainAdapter2));
        view.setAdapter(tgScMainAdapter2);
    }
}

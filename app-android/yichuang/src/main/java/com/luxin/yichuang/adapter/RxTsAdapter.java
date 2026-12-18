package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.RxTsEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.n.e;
import glide.r_.a.n.d;
import java.io.File;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RxTsAdapter extends BaseRecyclerAdapter<RxTsEntity> {
    public RxTsEntity a;
    public boolean b;

    public RxTsAdapter(@Nullable List<RxTsEntity> list) {
        super(R.layout.item_rx_ts, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, RxTsEntity rxTsEntity) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_ts);
        View view = baseViewHolder.getView(R.id.view_sel_un);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_add);
        View view2 = baseViewHolder.getView(R.id.view_sel);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_use);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_edit_change);
        ImageView imageView5 = (ImageView) baseViewHolder.getView(R.id.iv_edit_delete);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_ts_name);
        imageView.setVisibility(8);
        view.setVisibility(8);
        imageView2.setVisibility(8);
        view2.setVisibility(8);
        imageView3.setVisibility(8);
        imageView4.setVisibility(8);
        imageView5.setVisibility(8);
        if (rxTsEntity.getId() == null) {
            view.setVisibility(0);
            imageView2.setVisibility(0);
            textView.setText("添加");
            return;
        }
        RxTsEntity rxTsEntity2 = this.a;
        if (rxTsEntity2 == null || !rxTsEntity2.getId().equals(rxTsEntity.getId())) {
            view.setVisibility(0);
        } else {
            view2.setVisibility(0);
            imageView3.setVisibility(0);
        }
        imageView.setVisibility(0);
        if (!this.b && rxTsEntity.getIsUserAdd()) {
            imageView4.setVisibility(0);
            imageView5.setVisibility(0);
        }
        e i = new e().Z(2131232369).i(2131232369);
        if (!this.b) {
            b.u(getContext()).t(rxTsEntity.getRxTsPath()).q0(i).A0(imageView);
        } else if (!TextUtils.isEmpty(rxTsEntity.getRxTsUrl())) {
            if (rxTsEntity.getRxTsUrl().startsWith("http")) {
                b.u(getContext()).t(rxTsEntity.getRxTsUrl()).q0(i).A0(imageView);
            } else {
                b.u(getContext()).t(getContext().getExternalFilesDir("rxTs").getAbsolutePath() + File.separator + rxTsEntity.getRxTsUrl() + ".png").q0(i).A0(imageView);
            }
        }
        textView.setText(rxTsEntity.getRxTsName());
    }

    public RxTsEntity b() {
        return this.a;
    }

    public long c() {
        RxTsEntity rxTsEntity = this.a;
        if (rxTsEntity == null) {
            return 0L;
        }
        return rxTsEntity.getCreateTime();
    }

    public void d(RxTsEntity rxTsEntity) {
        this.a = rxTsEntity;
        if (rxTsEntity == null) {
            d.C = false;
        } else {
            d.C = true;
        }
        notifyDataSetChanged();
    }

    public void e(boolean z) {
        this.b = z;
    }
}

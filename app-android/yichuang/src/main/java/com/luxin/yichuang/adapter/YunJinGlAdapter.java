package com.luxin.yichuang.adapter;

import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.YunJinEntity;
import com.luxin.yichuang.view.jgg.LockPatternViewShrink2;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.m.f;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YunJinGlAdapter extends BaseRecyclerAdapter<YunJinEntity> {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<Integer>> {
        public a(YunJinGlAdapter yunJinGlAdapter) {
        }
    }

    public YunJinGlAdapter(@Nullable List<YunJinEntity> list) {
        super(R.layout.item_yun_jin_gl, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, YunJinEntity yunJinEntity) {
        LockPatternViewShrink2 lockPatternViewShrink2 = (LockPatternViewShrink2) baseViewHolder.getView(R.id.lockPatternViewShrink);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_yun_jin_name);
        lockPatternViewShrink2.setSelList((List) glide.c().fromJson(yunJinEntity.getYunJinSelListJson(), new a(this).getType()));
        textView.setText(yunJinEntity.getYunJinName());
    }
}

package com.luxin.yichuang.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatSoundEffectAdapter extends BaseQuickAdapter<SoundEffectEntity, BaseViewHolder> {
    public FloatSoundEffectAdapter(List<SoundEffectEntity> list) {
        super(R.layout.item_float_sound_effect, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, SoundEffectEntity soundEffectEntity) {
        baseViewHolder.setText(2131365057, soundEffectEntity.getSoundEffectName());
    }
}

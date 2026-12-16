package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.animation.ObjectAnimator;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.gift.platform.core.ui.SpecialCombView;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ComboTarget {
    private List<ObjectAnimator> animators;
    private View backgroundView;
    private SpecialCombView giftCombView;

    public ComboTarget(SpecialCombView specialCombView, View view) {
        this.giftCombView = specialCombView;
        this.backgroundView = view;
        specialCombView.setCircleBackgroundColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_special_comb_view_start_color_b, "color", "ttlive_special_comb_view_start_color_b")), an.b(ZeusTransformUtils.mapRes(R.color.ttlive_special_comb_view_end_color_b, "color", "ttlive_special_comb_view_end_color_b")));
        specialCombView.setProgressColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_special_comb_bord_start_color_b, "color", "ttlive_special_comb_bord_start_color_b")), an.b(ZeusTransformUtils.mapRes(R.color.ttlive_special_comb_bord_end_color_b, "color", "ttlive_special_comb_bord_end_color_b")));
    }

    public void asTarget(ObjectAnimator objectAnimator) {
        objectAnimator.setTarget(this);
        if (this.animators == null) {
            this.animators = new ArrayList(3);
        }
        if (this.animators.contains(objectAnimator)) {
            return;
        }
        this.animators.add(objectAnimator);
    }

    public void showAll() {
        this.giftCombView.setVisibility(0);
        this.backgroundView.setVisibility(0);
    }

    public void hideAll() {
        if (CollectionUtils.isEmpty(this.animators)) {
            return;
        }
        Iterator<ObjectAnimator> it = this.animators.iterator();
        while (it.hasNext()) {
            ObjectAnimator objectAnimator = (ObjectAnimator) ZeusTransformUtils.preCheckCast(it.next(), ObjectAnimator.class, "com.byted.broadcast.lite");
            if (objectAnimator.getTarget() == this && objectAnimator.isRunning()) {
                objectAnimator.cancel();
            }
        }
        this.backgroundView.setVisibility(8);
        this.giftCombView.endScaleAnim();
        this.giftCombView.setVisibility(8);
    }

    public void setComboViewScale(float f) {
        this.giftCombView.setScaleX(f);
        this.giftCombView.setScaleY(f);
    }

    public float getComboViewScale() {
        return this.giftCombView.getScaleX();
    }

    public void setComboViewProgress(float f) {
        this.giftCombView.setProgress(f);
    }

    public float getComboViewProgress() {
        return this.giftCombView.getProgress();
    }

    public void setCountDownTime(int i) {
        this.giftCombView.setCountDownTime(i);
    }

    public void startComboAnim(long j) {
        this.giftCombView.startScaleAnim(j, null);
    }
}

package com.google.android.material.a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: AnimatorSetCompat.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    public static void a(AnimatorSet animatorSet, List<Animator> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int size = list2.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            Animator animator = (Animator) ZeusTransformUtils.preCheckCast(list2.get(i), Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            j = Math.max(j, animator.getStartDelay() + animator.getDuration());
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 0);
        ofInt.setDuration(j);
        list2.add(0, ofInt);
        animatorSet.playTogether(list2);
    }
}

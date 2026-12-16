package com.android.internal.policy;

import android.content.Context;
import android.view.animation.Animation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface ITransitionAnimationExt {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public interface IStaticExt {
        default Animation hookLoadAnimationSafely(Context context, String packageName, int resId, Animation animation) {
            return animation;
        }
    }
}

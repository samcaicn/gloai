package com.android.internal.app.chooser;

import com.android.internal.app.IResolverActivityExt;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface ISelectableTargetInfoExt {
    default boolean shouldPrepareIntentForCrossProfileLaunch(IResolverActivityExt resolverActivityExt) {
        return true;
    }
}

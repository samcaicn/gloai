package com.android.internal.app.chooser;

import android.os.UserHandle;
import com.android.internal.app.IResolverActivityExt;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SelectableTargetInfoExtImpl implements ISelectableTargetInfoExt {
    public SelectableTargetInfoExtImpl(Object base) {
    }

    public boolean shouldPrepareIntentForCrossProfileLaunch(IResolverActivityExt resolverActivityExt) {
        if (resolverActivityExt == null || resolverActivityExt.getResolverActivity() == null) {
            return true;
        }
        if (!resolverActivityExt.hasCustomFlag(512) && UserHandle.getUserId(resolverActivityExt.getResolverActivity().getLaunchedFromUid()) != 999) {
            return true;
        }
        return false;
    }
}

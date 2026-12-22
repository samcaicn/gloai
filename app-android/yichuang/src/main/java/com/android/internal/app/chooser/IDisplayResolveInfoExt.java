package com.android.internal.app.chooser;

import android.app.Activity;
import android.content.Intent;
import com.android.internal.app.IResolverActivityExt;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IDisplayResolveInfoExt {
    default void setIsMultiApp(boolean isMultiApp) {
    }

    default int changeUserIdIfNeed(IResolverActivityExt activityext, Intent intent, int userId) {
        return userId;
    }

    default boolean shouldPrepareIntentForCrossProfileLaunch(IResolverActivityExt resolverActivityExt) {
        return true;
    }

    default boolean shouldPrepareIntentForCrossProfileLaunch(Activity activity, Intent intent) {
        return true;
    }
}

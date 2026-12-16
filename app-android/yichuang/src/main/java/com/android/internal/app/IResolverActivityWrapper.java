package com.android.internal.app;

import android.os.UserHandle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IResolverActivityWrapper {
    default IResolverActivityExt getResolverActivityExt() {
        return null;
    }

    default String getPersonalTabLabel() {
        return "";
    }

    default String getWorkTabLabel() {
        return "";
    }

    default int getLaunchedFromUid() {
        return UserHandle.myUserId();
    }
}

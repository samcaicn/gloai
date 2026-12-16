package com.android.internal.protolog;

import com.android.internal.protolog.common.ILogger;
import com.android.internal.protolog.common.IProtoLogGroup;
import java.util.TreeMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IBaseProtoLogImplWrapper {
    default IBaseProtoLogImplExt getExtImpl() {
        return null;
    }

    default int setLogging(boolean setTextLogging, boolean value, ILogger logger, String... groups) {
        return -1;
    }

    default TreeMap<String, IProtoLogGroup> getLogGroups() {
        return null;
    }
}

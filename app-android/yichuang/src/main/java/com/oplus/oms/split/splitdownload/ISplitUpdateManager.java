package com.oplus.oms.split.splitdownload;

import android.content.Context;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface ISplitUpdateManager {
    long getLastUpdateTime();

    SplitUpdateInfo getSplitUpdateInfo(String str);

    boolean queryVersionFromCloud(Context context, List<DownloadRequest> list, boolean z);
}

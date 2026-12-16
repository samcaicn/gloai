package com.ss.android.ugc.effectmanager;

import com.bef.effectsdk.ResourceFinder;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DownloadableModelSupportResourceFinder implements ResourceFinder {
    public long createNativeResourceFinder(long j) {
        return AlgorithmResourceManager.d().a().createNativeResourceFinder(j);
    }

    public void release(long j) {
        AlgorithmResourceManager.d().a().release(j);
    }

    public static String findResourceUri(String str, String str2) {
        return AlgorithmResourceManager.d().a().realFindResourceUri(0, str, str2);
    }
}

package com.android.internal.pm.parsing;

import com.android.internal.pm.parsing.pkg.ParsedPackage;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IPackageCacher {
    void cacheResult(File file, int i, ParsedPackage parsedPackage);

    ParsedPackage getCachedResult(File file, int i);
}

package com.ss.ugc.live.a.a.e;

import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import java.io.File;

/* compiled from: MemoryUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    public static long a() {
        String path = Environment.getDataDirectory().getPath();
        if (Build.VERSION.SDK_INT >= 18) {
            StatFs statFs = new StatFs(path);
            return (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / DownloadConstants.KB;
        }
        return new File(path).getFreeSpace() / DownloadConstants.KB;
    }
}

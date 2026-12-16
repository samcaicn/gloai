package com.oplus.oms.split.splitdownload;

import android.content.Context;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IProvider {
    InputStream getSplitFileStream(Context context, String str) throws FileNotFoundException;

    int getSplitVersionCode(Context context, String str);

    String getSplitVersionName(Context context, String str);
}

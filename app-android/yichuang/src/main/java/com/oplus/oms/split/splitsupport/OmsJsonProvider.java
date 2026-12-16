package com.oplus.oms.split.splitsupport;

import android.content.Context;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface OmsJsonProvider {
    InputStream getOmsJsonFileStream(Context context) throws FileNotFoundException;
}

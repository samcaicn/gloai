package com.bytedance.ugc.glue.http;

import android.util.Pair;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface UGCCallbackWithHeader<T> {
    void onResponse(int i, T t, List<Pair<String, String>> list);
}

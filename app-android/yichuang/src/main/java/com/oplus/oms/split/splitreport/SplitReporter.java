package com.oplus.oms.split.splitreport;

import com.oplus.oms.split.splitreport.model.SplitReporterInfo;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface SplitReporter {
    void onBatchHandleInfo(String str, List<SplitReporterInfo> list);

    void onHandleInfo(String str, SplitReporterInfo splitReporterInfo);

    void onHandleResult(String str, int i);
}

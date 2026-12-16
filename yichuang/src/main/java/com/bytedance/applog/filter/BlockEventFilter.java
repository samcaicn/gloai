package com.bytedance.applog.filter;

import com.bytedance.applog.AppLogInstance;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BlockEventFilter extends AbstractEventFilter {
    public BlockEventFilter(AppLogInstance appLogInstance, HashSet<String> hashSet, HashMap<String, HashSet<String>> hashMap) {
        super(appLogInstance, hashSet, hashMap);
    }

    @Override // com.bytedance.applog.filter.AbstractEventFilter
    public boolean interceptEventName(String str) {
        return this.mEventSet != null && this.mEventSet.contains(str);
    }

    @Override // com.bytedance.applog.filter.AbstractEventFilter
    public boolean interceptEventParam(HashSet<String> hashSet, String str) {
        return hashSet.contains(str);
    }

    @Override // com.bytedance.applog.filter.IEventFilter
    public boolean noFilter() {
        return (this.mEventSet == null || this.mEventSet.isEmpty()) && (this.mParamMap == null || this.mParamMap.isEmpty());
    }
}

package com.bytedance.services.apm.api;

import com.bytedance.news.common.service.manager.IService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IActivityLifeManager extends IService {
    boolean isForeground();

    void register(d dVar);

    void unregister(d dVar);
}

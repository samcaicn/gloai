package com.bytedance.android.live.linkpk;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.livesdk.log.model.h;
import io.reactivex.Observable;

/* compiled from: ILinkPkService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface b extends IService {
    c.f getCurrentPkState();

    h getLinkCrossRoomLog();

    Observable<c.f> observePkState();

    void registerObserve();

    void removeObserve();
}

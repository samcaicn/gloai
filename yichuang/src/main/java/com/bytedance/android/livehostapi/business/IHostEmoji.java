package com.bytedance.android.livehostapi.business;

import android.graphics.drawable.Drawable;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.d_.a;
import com.bytedance.android.livehostapi.platform.base.IBaseHostLog;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostEmoji extends IService, IBaseHostLog {
    Drawable getRealDrawable(String str);

    List<a> loadAllBaseEmoji();
}

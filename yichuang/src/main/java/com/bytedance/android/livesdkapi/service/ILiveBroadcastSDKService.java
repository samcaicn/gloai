package com.bytedance.android.livesdkapi.service;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveBgBroadcastFragment;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveBroadcastSDKService extends IService {
    ILiveBgBroadcastFragment createBgBroadcastFragment(Bundle bundle);

    Fragment createLiveBroadcastFragment(Bundle bundle);
}

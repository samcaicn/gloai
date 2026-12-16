package com.bytedance.android.live.core.gift;

import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.gift.model.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IGiftCoreService extends IService {
    void closeGiftDialog();

    c findGiftById(long j);

    com.bytedance.android.livesdk.message.c getAssetsInterceptor(boolean z);

    String getAssetsPath(String str, long j);

    com.bytedance.android.livesdk.message.c getGiftInterceptor(long j, boolean z);

    void openGiftDialog(int i);

    void openGiftDialog(int i, long j, boolean z, String str, Bundle bundle);

    void openGiftDialog(int i, User user);

    void openGiftDialog(User user);

    void openGiftDialog(User user, Bundle bundle);

    void openGiftDialog(String str);

    void openGiftDialog(String str, User user);

    void openGiftDialogWithTip(String str);
}

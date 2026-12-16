package android.service.games;

import android.annotation.SystemApi;
import android.content.Intent;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface GameSessionActivityCallback {
    void onActivityResult(int i, Intent intent);

    default void onActivityStartFailed(Throwable t) {
    }
}

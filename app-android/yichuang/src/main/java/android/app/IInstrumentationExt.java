package android.app;

import android.content.Intent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IInstrumentationExt {
    default boolean beginHookExecStartActivity(Intent intent, int pid, int uid, String access) {
        return true;
    }
}

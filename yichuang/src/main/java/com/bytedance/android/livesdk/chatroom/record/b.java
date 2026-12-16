package com.bytedance.android.livesdk.chatroom.record;

import com.bytedance.common.utility.Logger;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.io.File;

/* compiled from: DeleteCacheTask.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends PthreadAsyncTask<String[], Void, Void> {
    private static final String a = "b";

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(String[]... strArr) {
        if (strArr != null && strArr.length >= 1 && strArr[0].length >= 1) {
            for (int i = 0; i < strArr[0].length; i++) {
                if (strArr[0][i] != null && !new File(strArr[0][i]).delete()) {
                    Logger.e(a, "Delete file failed, file path is " + strArr[0]);
                }
            }
        }
        return null;
    }
}

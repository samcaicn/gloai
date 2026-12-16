package com.bytedance.android.livesdk.chatroom.record;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.common.utility.Logger;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* compiled from: SaveRecordTask.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class k extends PthreadAsyncTask<String, Void, Object> {
    private static final String a = "k";
    private Handler b;
    private int c;

    public k(Handler handler, int i) {
        this.b = handler;
        this.c = i;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Object doInBackground(String... strArr) {
        if (strArr == null || strArr.length < 1 || TextUtils.isEmpty(strArr[0])) {
            return false;
        }
        String b = h.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "douyin_record_" + System.currentTimeMillis() + ".mp4");
        if (TextUtils.isEmpty(b)) {
            Logger.e(a, "New file path is empty");
            return false;
        }
        try {
            File file = new File(b);
            com.facebook.common.c.c.a(new File(strArr[0]), file);
            if (file.exists()) {
                return file;
            }
            return false;
        } catch (Exception e) {
            Logger.e(a, e.toString());
            return e;
        }
    }

    public void onPostExecute(Object obj) {
        this.b.obtainMessage(this.c, obj).sendToTarget();
    }
}

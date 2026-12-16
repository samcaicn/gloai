package com.bytedance.android.livesdk.chatroom.record;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.common.utility.Logger;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: CreateThumbnailTask.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends PthreadAsyncTask<String, Void, String> {
    private static final String a = "a";
    private Handler b;
    private int c;

    public /* synthetic */ void onPostExecute(Object obj) {
        a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
    }

    public a(Handler handler, int i) {
        this.b = handler;
        this.c = i;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(String... strArr) {
        Bitmap createVideoThumbnail;
        if (strArr == null || strArr.length < 1 || TextUtils.isEmpty(strArr[0]) || (createVideoThumbnail = ThumbnailUtils.createVideoThumbnail(strArr[0], 320)) == null) {
            return null;
        }
        String c = h.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), System.currentTimeMillis() + ".png");
        if (c == null) {
            return null;
        }
        try {
            try {
                h.a(createVideoThumbnail, c);
                if (!createVideoThumbnail.isRecycled()) {
                    createVideoThumbnail.recycle();
                }
                return c;
            } catch (IOException e) {
                Logger.e(a, e.toString());
                if (!createVideoThumbnail.isRecycled()) {
                    createVideoThumbnail.recycle();
                }
                return null;
            }
        } catch (Throwable th) {
            if (!createVideoThumbnail.isRecycled()) {
                createVideoThumbnail.recycle();
            }
            throw th;
        }
    }

    public void a(String str) {
        this.b.obtainMessage(this.c, str).sendToTarget();
    }
}

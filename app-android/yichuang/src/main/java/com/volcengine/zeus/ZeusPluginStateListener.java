package com.volcengine.zeus;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import glide.a0.a.r;
import java.util.Iterator;
import java.util.List;

@Keep
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class ZeusPluginStateListener {
    public static final int EVENT_DOWNLOAD_FAILED = 4;
    public static final int EVENT_DOWNLOAD_PROGRESS = 2;
    public static final int EVENT_DOWNLOAD_START = 1;
    public static final int EVENT_DOWNLOAD_SUCCESS = 3;
    public static final int EVENT_INSTALL_FAILED = 7;
    public static final int EVENT_INSTALL_START = 5;
    public static final int EVENT_INSTALL_SUCCESS = 6;
    public static final int EVENT_LOAD_FAILED = 10;
    public static final int EVENT_LOAD_START = 8;
    public static final int EVENT_LOAD_SUCCESS = 9;
    public static final int EVENT_REQUEST_FINISH = 0;
    private static final Handler mHandler = new Handler(Looper.getMainLooper());

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;
        public final /* synthetic */ Object[] c;

        public a(String str, int i2, Object[] objArr) {
            this.a = str;
            this.b = i2;
            this.c = objArr;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<ZeusPluginStateListener> list = r.a().b;
            if (list == null || list.size() <= 0) {
                return;
            }
            Iterator<ZeusPluginStateListener> it = list.iterator();
            while (it.hasNext()) {
                it.next().onPluginStateChange(TextUtils.isEmpty(this.a) ? "UNKNOWN" : this.a, this.b, this.c);
            }
        }
    }

    public static void postStateChange(@Nullable String str, int i2, Object... objArr) {
        mHandler.post(new a(str, i2, objArr));
        List<ZeusPluginStateListener> list = r.a().b;
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<ZeusPluginStateListener> it = list.iterator();
        while (it.hasNext()) {
            it.next().onStateChangeOnCurThread(TextUtils.isEmpty(str) ? "UNKNOWN" : str, i2, objArr);
        }
    }

    @Deprecated
    public void onPluginStateChange(String str, int i2, Object... objArr) {
    }

    public void onStateChangeOnCurThread(String str, int i2, Object... objArr) {
    }
}

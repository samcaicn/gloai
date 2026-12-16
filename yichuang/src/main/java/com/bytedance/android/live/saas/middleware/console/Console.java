package com.bytedance.android.live.saas.middleware.console;

import android.util.Log;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: Console.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007J \u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007J \u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007J \u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007J \u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/console/Console;", "", "()V", "mIsNeedPrintLog", "", "d", "", "tag", "", "msg", "tr", "", "e", "i", "init", "isNeedPrintLog", v.a, "w", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class Console {
    public static final Console INSTANCE = new Console();
    private static boolean mIsNeedPrintLog;

    private Console() {
    }

    @JvmStatic
    public static final void init(boolean isNeedPrintLog) {
        mIsNeedPrintLog = isNeedPrintLog;
    }

    @JvmStatic
    public static final void v(String tag, String msg) {
        l.d(tag, "tag");
        l.d(msg, "msg");
        if (mIsNeedPrintLog) {
            Log.v(tag, msg);
        }
    }

    @JvmStatic
    public static final void v(String tag, String msg, Throwable tr) {
        l.d(tag, "tag");
        l.d(msg, "msg");
        l.d(tr, "tr");
        if (mIsNeedPrintLog) {
            Log.v(tag, msg, tr);
        }
    }

    @JvmStatic
    public static final void d(String tag, String msg) {
        l.d(tag, "tag");
        l.d(msg, "msg");
        if (mIsNeedPrintLog) {
            Log.d(tag, msg);
        }
    }

    @JvmStatic
    public static final void d(String tag, String msg, Throwable tr) {
        l.d(tag, "tag");
        l.d(msg, "msg");
        l.d(tr, "tr");
        if (mIsNeedPrintLog) {
            Log.d(tag, msg, tr);
        }
    }

    @JvmStatic
    public static final void i(String tag, String msg) {
        l.d(tag, "tag");
        l.d(msg, "msg");
        if (mIsNeedPrintLog) {
            Log.i(tag, msg);
        }
    }

    @JvmStatic
    public static final void i(String tag, String msg, Throwable tr) {
        l.d(tag, "tag");
        l.d(msg, "msg");
        l.d(tr, "tr");
        if (mIsNeedPrintLog) {
            Log.i(tag, msg, tr);
        }
    }

    @JvmStatic
    public static final void w(String tag, String msg) {
        l.d(tag, "tag");
        l.d(msg, "msg");
        if (mIsNeedPrintLog) {
            Log.w(tag, msg);
        }
    }

    @JvmStatic
    public static final void w(String tag, String msg, Throwable tr) {
        l.d(tag, "tag");
        l.d(msg, "msg");
        l.d(tr, "tr");
        if (mIsNeedPrintLog) {
            Log.w(tag, msg, tr);
        }
    }

    @JvmStatic
    public static final void e(String tag, String msg) {
        l.d(tag, "tag");
        l.d(msg, "msg");
        if (mIsNeedPrintLog) {
            Log.e(tag, msg);
        }
    }

    @JvmStatic
    public static final void e(String tag, String msg, Throwable tr) {
        l.d(tag, "tag");
        l.d(msg, "msg");
        l.d(tr, "tr");
        if (mIsNeedPrintLog) {
            Log.e(tag, msg, tr);
        }
    }
}

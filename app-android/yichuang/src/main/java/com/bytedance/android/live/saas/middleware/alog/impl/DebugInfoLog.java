package com.bytedance.android.live.saas.middleware.alog.impl;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.bytedance.android.live.saas.middleware.alog.ILogProtocol;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: DebugInfoLog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\nH\u0016J\u0011\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007H\u0096\u0001J\u001c\u0010\r\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016J\t\u0010\u000f\u001a\u00020\u0005H\u0096\u0001J)\u0010\u0010\u001a\u00020\u00052\u000e\u0010\f\u001a\n \u0011*\u0004\u0018\u00010\t0\t2\u000e\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\t0\tH\u0096\u0001J9\u0010\u0010\u001a\u00020\u00052\u000e\u0010\f\u001a\n \u0011*\u0004\u0018\u00010\t0\t2\u000e\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\t0\t2\u000e\u0010\u0013\u001a\n \u0011*\u0004\u0018\u00010\u00140\u0014H\u0096\u0001J)\u0010\u0010\u001a\u00020\u00052\u000e\u0010\f\u001a\n \u0011*\u0004\u0018\u00010\t0\t2\u000e\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00140\u0014H\u0096\u0001J\t\u0010\u0015\u001a\u00020\u0005H\u0096\u0001J\t\u0010\u0016\u001a\u00020\u0005H\u0096\u0001J!\u0010\u0017\u001a\u0004\u0018\u00010\t2\u0010\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u0019H\u0002¢\u0006\u0002\u0010\u001bJ$\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\u001d\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016J$\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J$\u0010 \u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016J\t\u0010!\u001a\u00020\u0005H\u0096\u0001J1\u0010\"\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u0019H\u0016¢\u0006\u0002\u0010#J$\u0010$\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J.\u0010&\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010&\u001a\u0004\u0018\u00010\u0014H\u0016J$\u0010&\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010&\u001a\u0004\u0018\u00010\u0014H\u0016J\u001c\u0010'\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016J)\u0010(\u001a\u00020\u00052\u000e\u0010\f\u001a\n \u0011*\u0004\u0018\u00010\t0\t2\u000e\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\t0\tH\u0096\u0001J9\u0010(\u001a\u00020\u00052\u000e\u0010\f\u001a\n \u0011*\u0004\u0018\u00010\t0\t2\u000e\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\t0\t2\u000e\u0010\u0013\u001a\n \u0011*\u0004\u0018\u00010\u00140\u0014H\u0096\u0001J)\u0010(\u001a\u00020\u00052\u000e\u0010\f\u001a\n \u0011*\u0004\u0018\u00010\t0\t2\u000e\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00140\u0014H\u0096\u0001R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/alog/impl/DebugInfoLog;", "Lcom/bytedance/android/live/saas/middleware/alog/ILogProtocol;", "aLogService", "(Lcom/bytedance/android/live/saas/middleware/alog/ILogProtocol;)V", "bundle", "", "priority", "", "tag", "", "Landroid/os/Bundle;", "changeLevel", "p0", "d", "msg", "destroy", "e", "kotlin.jvm.PlatformType", "p1", "p2", "", "flush", "forceLogSharding", "getStackTraceString", "traceElements", "", "Ljava/lang/StackTraceElement;", "([Ljava/lang/StackTraceElement;)Ljava/lang/String;", "header", "i", "intent", "Landroid/content/Intent;", "json", "release", "stacktrace", "(ILjava/lang/String;[Ljava/lang/StackTraceElement;)V", "thread", "Ljava/lang/Thread;", "throwable", v.a, "w", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DebugInfoLog implements ILogProtocol {
    private final ILogProtocol aLogService;

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void changeLevel(int p0) {
        this.aLogService.changeLevel(p0);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void destroy() {
        this.aLogService.destroy();
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void e(String p0, String p1) {
        this.aLogService.e(p0, p1);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void e(String p0, String p1, Throwable p2) {
        this.aLogService.e(p0, p1, p2);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void e(String p0, Throwable p1) {
        this.aLogService.e(p0, p1);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void flush() {
        this.aLogService.flush();
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void forceLogSharding() {
        this.aLogService.forceLogSharding();
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void release() {
        this.aLogService.release();
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void w(String p0, String p1) {
        this.aLogService.w(p0, p1);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void w(String p0, String p1, Throwable p2) {
        this.aLogService.w(p0, p1, p2);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void w(String p0, Throwable p1) {
        this.aLogService.w(p0, p1);
    }

    public DebugInfoLog(ILogProtocol iLogProtocol) {
        ILogProtocol iLogProtocol2 = (ILogProtocol) ZeusTransformUtils.wrapperContextForParams(iLogProtocol, ILogProtocol.class, "com.byted.broadcast.lite");
        l.d(iLogProtocol2, "aLogService");
        this.aLogService = iLogProtocol2;
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void throwable(int priority, String tag, Throwable throwable) {
        if (priority == 2) {
            Log.v(tag, "", throwable);
        } else if (priority == 3) {
            Log.d(tag, "", throwable);
        } else if (priority == 4) {
            Log.i(tag, "", throwable);
        }
        this.aLogService.throwable(priority, tag, throwable);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void throwable(int priority, String tag, String msg, Throwable throwable) {
        if (priority == 2) {
            Log.v(tag, String.valueOf(msg), throwable);
        } else if (priority == 3) {
            Log.d(tag, String.valueOf(msg), throwable);
        } else if (priority == 4) {
            Log.i(tag, String.valueOf(msg), throwable);
        }
        this.aLogService.throwable(priority, tag, throwable);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void stacktrace(int priority, String tag, StackTraceElement[] traceElements) {
        if (priority == 2) {
            Log.v(tag, getStackTraceString(traceElements));
        } else if (priority == 3) {
            Log.d(tag, getStackTraceString(traceElements));
        } else if (priority == 4) {
            Log.i(tag, getStackTraceString(traceElements));
        }
        this.aLogService.stacktrace(priority, tag, traceElements);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void intent(int priority, String tag, Intent intent) {
        if (priority == 2) {
            Log.v(tag, String.valueOf(intent));
        } else if (priority == 3) {
            Log.d(tag, String.valueOf(intent));
        } else if (priority == 4) {
            Log.i(tag, String.valueOf(intent));
        }
        this.aLogService.intent(priority, tag, intent);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void json(int priority, String tag, String msg) {
        if (priority == 2) {
            Log.v(tag, msg);
        } else if (priority == 3) {
            Log.d(tag, msg);
        } else if (priority == 4) {
            Log.i(tag, msg);
        }
        this.aLogService.json(priority, tag, msg);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void header(int priority, String tag, String msg) {
        if (priority == 2) {
            Log.v(tag, msg);
        } else if (priority == 3) {
            Log.d(tag, msg);
        } else if (priority == 4) {
            Log.i(tag, msg);
        }
        this.aLogService.header(priority, tag, msg);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void thread(int priority, String tag, Thread thread) {
        if (priority == 2) {
            Log.v(tag, String.valueOf(thread));
        } else if (priority == 3) {
            Log.d(tag, String.valueOf(thread));
        } else if (priority == 4) {
            Log.i(tag, String.valueOf(thread));
        }
        this.aLogService.thread(priority, tag, thread);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void bundle(int priority, String tag, Bundle bundle) {
        if (priority == 2) {
            Log.v(tag, String.valueOf(bundle));
        } else if (priority == 3) {
            Log.d(tag, String.valueOf(bundle));
        } else if (priority == 4) {
            Log.i(tag, String.valueOf(bundle));
        }
        this.aLogService.bundle(priority, tag, bundle);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void v(String tag, String msg) {
        Log.v(tag, msg);
        this.aLogService.v(tag, msg);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void i(String tag, String msg) {
        Log.i(tag, msg);
        this.aLogService.i(tag, msg);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void d(String tag, String msg) {
        Log.d(tag, msg);
        this.aLogService.d(tag, msg);
    }

    private final String getStackTraceString(StackTraceElement[] traceElements) {
        if (traceElements == null) {
            return null;
        }
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(traceElements.length), Collection.class, "com.byted.broadcast.lite");
        int length = traceElements.length;
        for (int i = 0; i < length; i++) {
            StackTraceElement stackTraceElement = traceElements[i];
            collection.add(stackTraceElement != null ? stackTraceElement.toString() : null);
        }
        return s.a((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(";\n", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}

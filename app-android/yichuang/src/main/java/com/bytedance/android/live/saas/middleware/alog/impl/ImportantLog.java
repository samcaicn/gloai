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

/* compiled from: ImportantLog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\nH\u0016J\u0011\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007H\u0096\u0001J)\u0010\r\u001a\u00020\u00052\u000e\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\t0\t2\u000e\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\t0\tH\u0096\u0001J\t\u0010\u0010\u001a\u00020\u0005H\u0096\u0001J\u001c\u0010\u0011\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0016J&\u0010\u0011\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001c\u0010\u0011\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\t\u0010\u0015\u001a\u00020\u0005H\u0096\u0001J\t\u0010\u0016\u001a\u00020\u0005H\u0096\u0001J$\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0016J)\u0010\u0018\u001a\u00020\u00052\u000e\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\t0\t2\u000e\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\t0\tH\u0096\u0001J$\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J$\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0016J\t\u0010\u001c\u001a\u00020\u0005H\u0096\u0001J1\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u001fH\u0016¢\u0006\u0002\u0010!J$\u0010\"\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J.\u0010$\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\u0014H\u0016J$\u0010$\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\u0014H\u0016J)\u0010%\u001a\u00020\u00052\u000e\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\t0\t2\u000e\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\t0\tH\u0096\u0001J\u001c\u0010&\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0016J&\u0010&\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001c\u0010&\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0014\u0010'\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/bytedance/android/live/saas/middleware/alog/impl/ImportantLog;", "Lcom/bytedance/android/live/saas/middleware/alog/ILogProtocol;", "aLogService", "(Lcom/bytedance/android/live/saas/middleware/alog/ILogProtocol;)V", "bundle", "", "priority", "", "tag", "", "Landroid/os/Bundle;", "changeLevel", "p0", "d", "kotlin.jvm.PlatformType", "p1", "destroy", "e", "msg", "tr", "", "flush", "forceLogSharding", "header", "i", "intent", "Landroid/content/Intent;", "json", "release", "stacktrace", "traceElements", "", "Ljava/lang/StackTraceElement;", "(ILjava/lang/String;[Ljava/lang/StackTraceElement;)V", "thread", "Ljava/lang/Thread;", "throwable", v.a, "w", "withPrefix", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ImportantLog implements ILogProtocol {
    private final ILogProtocol aLogService;

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void changeLevel(int p0) {
        this.aLogService.changeLevel(p0);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void d(String p0, String p1) {
        this.aLogService.d(p0, p1);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void destroy() {
        this.aLogService.destroy();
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
    public void i(String p0, String p1) {
        this.aLogService.i(p0, p1);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void release() {
        this.aLogService.release();
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void v(String p0, String p1) {
        this.aLogService.v(p0, p1);
    }

    public ImportantLog(ILogProtocol iLogProtocol) {
        ILogProtocol iLogProtocol2 = (ILogProtocol) ZeusTransformUtils.wrapperContextForParams(iLogProtocol, ILogProtocol.class, "com.byted.broadcast.lite");
        l.d(iLogProtocol2, "aLogService");
        this.aLogService = iLogProtocol2;
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void throwable(int priority, String tag, Throwable throwable) {
        if (priority >= 6) {
            Log.e(withPrefix(tag), "", throwable);
        } else if (priority >= 5) {
            Log.w(withPrefix(tag), "", throwable);
        }
        this.aLogService.throwable(priority, tag, throwable);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void throwable(int priority, String tag, String msg, Throwable throwable) {
        if (priority >= 6) {
            Log.e(withPrefix(tag), String.valueOf(msg), throwable);
        } else if (priority >= 5) {
            Log.w(withPrefix(tag), String.valueOf(msg), throwable);
        }
        this.aLogService.throwable(priority, tag, throwable);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void stacktrace(int priority, String tag, StackTraceElement[] traceElements) {
        int i = 0;
        String str = null;
        if (priority >= 6) {
            String withPrefix = withPrefix(tag);
            if (traceElements != null) {
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(traceElements.length), Collection.class, "com.byted.broadcast.lite");
                int length = traceElements.length;
                while (i < length) {
                    StackTraceElement stackTraceElement = traceElements[i];
                    collection.add(stackTraceElement != null ? stackTraceElement.toString() : null);
                    i++;
                }
                str = s.a((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(";\n", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            }
            Log.e(withPrefix, str);
        } else if (priority >= 5) {
            String withPrefix2 = withPrefix(tag);
            if (traceElements != null) {
                Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(traceElements.length), Collection.class, "com.byted.broadcast.lite");
                int length2 = traceElements.length;
                while (i < length2) {
                    StackTraceElement stackTraceElement2 = traceElements[i];
                    collection2.add(stackTraceElement2 != null ? stackTraceElement2.toString() : null);
                    i++;
                }
                str = s.a((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(";\n", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            }
            Log.w(withPrefix2, str);
        }
        this.aLogService.stacktrace(priority, tag, traceElements);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void intent(int priority, String tag, Intent intent) {
        if (priority >= 6) {
            Log.e(withPrefix(tag), String.valueOf(intent));
        } else if (priority >= 5) {
            Log.w(withPrefix(tag), String.valueOf(intent));
        }
        this.aLogService.intent(priority, tag, intent);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void json(int priority, String tag, String msg) {
        if (priority >= 6) {
            Log.e(withPrefix(tag), msg);
        } else if (priority >= 5) {
            Log.w(withPrefix(tag), msg);
        }
        this.aLogService.json(priority, tag, msg);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void header(int priority, String tag, String msg) {
        if (priority >= 6) {
            Log.e(withPrefix(tag), msg);
        } else if (priority >= 5) {
            Log.w(withPrefix(tag), msg);
        }
        this.aLogService.header(priority, tag, msg);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void thread(int priority, String tag, Thread thread) {
        if (priority >= 6) {
            Log.e(withPrefix(tag), String.valueOf(thread));
        } else if (priority >= 5) {
            Log.w(withPrefix(tag), String.valueOf(thread));
        }
        this.aLogService.thread(priority, tag, thread);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void bundle(int priority, String tag, Bundle bundle) {
        if (priority >= 6) {
            Log.e(withPrefix(tag), String.valueOf(bundle));
        } else if (priority >= 5) {
            Log.w(withPrefix(tag), String.valueOf(bundle));
        }
        this.aLogService.bundle(priority, tag, bundle);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void w(String tag, String msg) {
        Log.w(withPrefix(tag), msg);
        this.aLogService.w(tag, msg);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void w(String tag, String msg, Throwable tr) {
        Log.w(withPrefix(tag), msg, tr);
        this.aLogService.w(tag, msg, tr);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void w(String tag, Throwable tr) {
        Log.w(withPrefix(tag), tr);
        this.aLogService.w(tag, tr);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void e(String tag, String msg) {
        Log.e(withPrefix(tag), msg);
        this.aLogService.e(tag, msg);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void e(String tag, String msg, Throwable tr) {
        Log.e(withPrefix(tag), msg, tr);
        this.aLogService.e(tag, msg);
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void e(String tag, Throwable tr) {
        Log.e(withPrefix(tag), "", tr);
        this.aLogService.e(tag, tr);
    }

    private final String withPrefix(String tag) {
        return "LIVE_SAAS_WARNING_" + tag;
    }
}

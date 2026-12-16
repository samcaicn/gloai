package com.bytedance.android.annie.log;

import android.util.Log;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.alog.IALogService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnnieLog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/annie/log/AnnieLog;", "", "()V", "listeners", "", "Lcom/bytedance/android/annie/log/ILogListener;", "aLog", "", "params", "Lcom/bytedance/android/annie/log/BaseLogModel;", "addListener", "listener", "debugLog", "log", "Lcom/bytedance/android/annie/log/LogModel;", "realReportALog", "realReportDebugLog", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.e.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieLog {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieLog f1429a = new AnnieLog();

    /* renamed from: b, reason: collision with root package name */
    private static final List<ILogListener> f1430b = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");

    private AnnieLog() {
    }

    public final void a(LogModel logModel) {
        l.d(logModel, "params");
        BaseLogModel aLogParam = logModel.getALogParam();
        if (aLogParam != null) {
            f1429a.c(aLogParam);
        }
        BaseLogModel debugLog = logModel.getDebugLog();
        if (debugLog != null) {
            f1429a.d(debugLog);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(f1430b, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((ILogListener) ZeusTransformUtils.preCheckCast(it.next(), ILogListener.class, "com.byted.broadcast.lite")).a(logModel);
        }
    }

    public final void a(BaseLogModel baseLogModel) {
        l.d(baseLogModel, "params");
        a(new LogModel(baseLogModel, null, null, baseLogModel.getTag(), 0L, 22, null));
    }

    public final void b(BaseLogModel baseLogModel) {
        l.d(baseLogModel, "params");
        a(new LogModel(null, baseLogModel, null, baseLogModel.getTag(), 0L, 21, null));
    }

    private final void c(BaseLogModel baseLogModel) {
        int i = b.f1431a[baseLogModel.getLevel().ordinal()];
        if (i == 1) {
            IALogService iALogService = (IALogService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IALogService.class), IALogService.class, "com.byted.broadcast.lite");
            String tag = baseLogModel.getTag();
            String msg = baseLogModel.getMsg();
            if (msg == null) {
                Throwable throwable = baseLogModel.getThrowable();
                msg = throwable != null ? throwable.getMessage() : null;
            }
            if (msg == null) {
                msg = "";
            }
            iALogService.b(tag, msg);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            b(baseLogModel);
        } else {
            if (baseLogModel.getThrowable() != null) {
                ((IALogService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IALogService.class), IALogService.class, "com.byted.broadcast.lite")).a(baseLogModel.getTag(), baseLogModel.getThrowable());
                return;
            }
            if (baseLogModel.getMsg() != null) {
                IALogService iALogService2 = (IALogService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IALogService.class), IALogService.class, "com.byted.broadcast.lite");
                String tag2 = baseLogModel.getTag();
                String msg2 = baseLogModel.getMsg();
                if (msg2 == null) {
                    l.a();
                }
                iALogService2.a(tag2, msg2);
            }
        }
    }

    private final void d(BaseLogModel baseLogModel) {
        if (AnnieEnv.f1249c.j() && AnnieEnv.f1249c.a().getF977b()) {
            int i = b.f1432b[baseLogModel.getLevel().ordinal()];
            if (i == 1) {
                Log.i(baseLogModel.getTag(), baseLogModel.getMsg());
                return;
            }
            if (i == 2) {
                if (baseLogModel.getThrowable() != null) {
                    String tag = baseLogModel.getTag();
                    String msg = baseLogModel.getMsg();
                    Log.e(tag, msg != null ? msg : "", baseLogModel.getThrowable());
                    return;
                } else {
                    String tag2 = baseLogModel.getTag();
                    String msg2 = baseLogModel.getMsg();
                    Log.e(tag2, msg2 != null ? msg2 : "");
                    return;
                }
            }
            if (i != 3) {
                return;
            }
            if (baseLogModel.getThrowable() != null) {
                String tag3 = baseLogModel.getTag();
                String msg3 = baseLogModel.getMsg();
                Log.d(tag3, msg3 != null ? msg3 : "", baseLogModel.getThrowable());
            } else {
                String tag4 = baseLogModel.getTag();
                String msg4 = baseLogModel.getMsg();
                Log.d(tag4, msg4 != null ? msg4 : "");
            }
        }
    }
}

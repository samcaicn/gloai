package com.bytedance.pipeline.exception;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ParallelException extends Exception {
    private List<Throwable> throwable;

    public ParallelException(List<Throwable> list) {
        List<Throwable> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.throwable = list2;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Throwable> it = list2.iterator();
        while (it.hasNext()) {
            fill((Throwable) ZeusTransformUtils.preCheckCast(it.next(), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), arrayList);
        }
        setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[arrayList.size()]));
    }

    private void fill(Throwable th, List<StackTraceElement> list) {
        List<StackTraceElement> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (th == null) {
            return;
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        for (int i = 0; i < length; i++) {
            StackTraceElement stackTraceElement = stackTrace[i];
            if (i == 0) {
                String message = th.getMessage();
                StringBuilder sb = new StringBuilder();
                sb.append("\b\b\b\nCaused by:");
                if (message == null) {
                    message = "";
                }
                sb.append(message);
                sb.append("\n\t");
                sb.append(stackTraceElement.getClassName());
                list2.add(new StackTraceElement(sb.toString(), stackTraceElement.getMethodName(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber()));
            } else {
                list2.add(stackTraceElement);
            }
        }
        fill(th.getCause(), list2);
    }

    public List<Throwable> getThrowable() {
        return this.throwable;
    }
}

package glide.d_.b.k;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cn.sharesdk.framework.InnerShareParams;
import glide.d_.b.n;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c extends a {
    public c(String str) {
    }

    @NonNull
    public static c K(@NonNull StackTraceElement stackTraceElement, @NonNull String str, @Nullable String str2, @NonNull String str3, boolean z, String str4, String str5) {
        c cVar = new c(str5);
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        int lineNumber = stackTraceElement.getLineNumber();
        cVar.l("event_type", "exception");
        cVar.l("log_type", str5);
        cVar.l("timestamp", Long.valueOf(System.currentTimeMillis()));
        cVar.l("crash_time", Long.valueOf(System.currentTimeMillis()));
        cVar.l("class_ref", className);
        cVar.l("method", methodName);
        cVar.l("line_num", Integer.valueOf(lineNumber));
        cVar.l(InnerShareParams.STACK, str);
        cVar.l("exception_type", 1);
        cVar.l("ensure_type", str4);
        cVar.l("is_core", Integer.valueOf(z ? 1 : 0));
        cVar.l("message", str2);
        cVar.l("process_name", glide.d_.b.u.a.j(n.x()));
        cVar.l("crash_thread_name", str3);
        d.c(cVar.I());
        return cVar;
    }
}

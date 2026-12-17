package com.bytedance.android.annie.monitor;

import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.setting.d;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.ies.web.jsbridge2.ak;
import com.bytedance.ies.web.jsbridge2.s;
import com.bytedance.ies.web.jsbridge2.x;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: AnnieHybridJsbMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J$\u0010\f\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J8\u0010\f\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J.\u0010\u0010\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/annie/monitor/AnnieHybridJsbMonitor;", "Lcom/bytedance/ies/web/jsbridge2/IMethodInvocationListener;", "mLogProvider", "Lcom/bytedance/android/annie/monitor/ISendLogProvider;", "(Lcom/bytedance/android/annie/monitor/ISendLogProvider;)V", "onInvoked", "", "url", "", "methodName", "timeLineEventSummary", "Lcom/bytedance/ies/web/jsbridge2/TimeLineEventSummary;", "onRejected", "reason", "", "log", "reportJsbCall", "isReject", "", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.f.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieHybridJsbMonitor implements s {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1442a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final ISendLogProvider f1443b;

    public /* synthetic */ void a(x xVar, int i, Object obj) {
        s.a(xVar, i, obj);
    }

    public void a(String str, String str2) {
    }

    public void a(String str, String str2, int i) {
    }

    public /* synthetic */ void a(String str, String str2, int i, String str3) {
        s.a(str, str2, i, str3);
    }

    public AnnieHybridJsbMonitor(ISendLogProvider iSendLogProvider) {
        ISendLogProvider iSendLogProvider2 = (ISendLogProvider) ZeusTransformUtils.wrapperContextForParams(iSendLogProvider, ISendLogProvider.class, "com.byted.broadcast.lite");
        l.d(iSendLogProvider2, "mLogProvider");
        this.f1443b = iSendLogProvider2;
    }

    public void a(String str, String str2, int i, String str3, ak akVar) {
        a(str, str2, akVar, true);
    }

    public void a(String str, String str2, ak akVar) {
        a(str, str2, akVar, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a(String str, String str2, ak akVar, boolean z) {
        String str3;
        int i;
        String str4;
        TimeLineEvent timeLineEvent;
        HashMap extra;
        Object obj;
        if (str2 == null || !AnnieEnv.f1249c.j()) {
            return;
        }
        d<List<String>> dVar = com.bytedance.android.annie.service.setting.a.o;
        l.b(dVar, "AnnieConfigSettingKeys.ALLOW_REPORT_JSB_LIST");
        if (((List) ZeusTransformUtils.preCheckCast(dVar.a(), List.class, "com.byted.broadcast.lite")).contains(str2)) {
            if (akVar == null) {
                str3 = "";
            } else {
                if (akVar.c == null) {
                    return;
                }
                TimeLineEvent timeLineEvent2 = (TimeLineEvent) ZeusTransformUtils.preCheckCast(akVar.c.get(0), TimeLineEvent.class, "com.byted.broadcast.lite");
                if (timeLineEvent2 == null || (extra = timeLineEvent2.getExtra()) == null || (obj = extra.get("params")) == null || (str3 = obj.toString()) == null) {
                    str3 = "";
                }
                if (z) {
                    List list = akVar.c;
                    if (list == null || (timeLineEvent = (TimeLineEvent) ZeusTransformUtils.preCheckCast(kotlin.collections.s.i(list), TimeLineEvent.class, "com.byted.broadcast.lite")) == null || (str4 = timeLineEvent.getLabel()) == null) {
                        str4 = "";
                    }
                    if (l.a(str4, TimeLineEvent.b.O)) {
                        i = -4;
                    } else if (l.a(str4, TimeLineEvent.b.P)) {
                        i = -2;
                    } else {
                        i = l.a(str4, TimeLineEvent.b.av) ? -1 : -999;
                    }
                    n[] nVarArr = new n[4];
                    nVarArr[0] = t.a("url", kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(str != null ? str : "", CharSequence.class, "com.byted.broadcast.lite"), new String[]{"?"}, false, 0, 6, (Object) null).get(0));
                    nVarArr[1] = t.a("method", str2);
                    nVarArr[2] = t.a("code", String.valueOf(i));
                    nVarArr[3] = t.a("params", str3);
                    this.f1443b.a("livesdk_live_jsbridge_call", kotlin.collections.ak.b(nVarArr));
                }
            }
            i = 1;
            n[] nVarArr2 = new n[4];
            nVarArr2[0] = t.a("url", kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(str != null ? str : "", CharSequence.class, "com.byted.broadcast.lite"), new String[]{"?"}, false, 0, 6, (Object) null).get(0));
            nVarArr2[1] = t.a("method", str2);
            nVarArr2[2] = t.a("code", String.valueOf(i));
            nVarArr2[3] = t.a("params", str3);
            this.f1443b.a("livesdk_live_jsbridge_call", kotlin.collections.ak.b(nVarArr2));
        }
    }

    /* compiled from: AnnieHybridJsbMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/monitor/AnnieHybridJsbMonitor$Companion;", "", "()V", "CODE_FAIL_TO_PARSE", "", "CODE_NOT_FOUND", "CODE_PERMISSION_DENIED", "CODE_SUCCESS", "CODE_UNKNOWN_NAMESPACE", "PARAMS", "", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.f.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}

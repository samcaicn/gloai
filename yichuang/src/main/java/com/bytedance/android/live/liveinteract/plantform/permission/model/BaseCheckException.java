package com.bytedance.android.live.liveinteract.plantform.permission.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CheckException.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0016B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB/\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/permission/model/BaseCheckException;", "Ljava/lang/RuntimeException;", "linkType", "", "operateType", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/OperateType;", "checkType", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/BaseCheckException$CheckType;", "detailMessage", "", "(ILcom/bytedance/android/live/liveinteract/plantform/permission/model/OperateType;Lcom/bytedance/android/live/liveinteract/plantform/permission/model/BaseCheckException$CheckType;Ljava/lang/String;)V", "throwable", "", "(ILcom/bytedance/android/live/liveinteract/plantform/permission/model/OperateType;Lcom/bytedance/android/live/liveinteract/plantform/permission/model/BaseCheckException$CheckType;Ljava/lang/String;Ljava/lang/Throwable;)V", "getCheckType", "()Lcom/bytedance/android/live/liveinteract/plantform/permission/model/BaseCheckException$CheckType;", "getDetailMessage", "()Ljava/lang/String;", "getLinkType", "()I", "getOperateType", "()Lcom/bytedance/android/live/liveinteract/plantform/permission/model/OperateType;", "CheckType", "liveinteract-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class BaseCheckException extends RuntimeException {
    private final int a;
    private final OperateType b;
    private final a c;
    private final String d;

    /* compiled from: CheckException.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/permission/model/BaseCheckException$CheckType;", "", "(Ljava/lang/String;I)V", "Login", "HostOperate", "AndroidPermission", "VideoShortPlugin", "InteractPlugin", "ServerPermission", "liveinteract-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.b_.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        Login,
        HostOperate,
        AndroidPermission,
        VideoShortPlugin,
        InteractPlugin,
        ServerPermission;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    /* renamed from: a, reason: from getter */
    public final a getC() {
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCheckException(int i, OperateType operateType, a aVar, String str) {
        super(str);
        l.d(operateType, "operateType");
        l.d(aVar, "checkType");
        l.d(str, "detailMessage");
        this.a = i;
        this.b = operateType;
        this.c = aVar;
        this.d = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCheckException(int i, OperateType operateType, a aVar, String str, Throwable th) {
        super(str, th);
        l.d(operateType, "operateType");
        l.d(aVar, "checkType");
        l.d(str, "detailMessage");
        l.d(th, "throwable");
        this.a = i;
        this.b = operateType;
        this.c = aVar;
        this.d = str;
    }
}

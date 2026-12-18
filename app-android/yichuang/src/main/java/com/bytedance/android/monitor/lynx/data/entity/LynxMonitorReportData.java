package com.bytedance.android.monitor.lynx.data.entity;

import com.bytedance.android.monitor.b_.b;
import com.bytedance.android.monitor.b_.c;
import com.bytedance.android.monitor.b_.f;
import com.bytedance.android.monitor.entity.ContainerCommon;
import com.bytedance.android.monitor.entity.ContainerInfo;
import com.bytedance.android.monitor.entity.e;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LynxMonitorReportData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\n\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/bytedance/android/monitor/lynx/data/entity/LynxMonitorReportData;", "Lcom/bytedance/android/monitor/base/BaseReportData;", "nativeCommon", "Lcom/bytedance/android/monitor/entity/NativeCommon;", "mNativeInfo", "Lcom/bytedance/android/monitor/base/BaseNativeInfo;", "containerCommon", "Lcom/bytedance/android/monitor/entity/ContainerCommon;", "containerInfo", "Lcom/bytedance/android/monitor/entity/ContainerInfo;", "(Lcom/bytedance/android/monitor/entity/NativeCommon;Lcom/bytedance/android/monitor/base/BaseNativeInfo;Lcom/bytedance/android/monitor/entity/ContainerCommon;Lcom/bytedance/android/monitor/entity/ContainerInfo;)V", "bizTag", "", "getBizTag", "()Ljava/lang/String;", "setBizTag", "(Ljava/lang/String;)V", "getMNativeInfo", "()Lcom/bytedance/android/monitor/base/BaseNativeInfo;", "getNativeCommon", "()Lcom/bytedance/android/monitor/entity/NativeCommon;", "getBiz", "getContainerBase", "Lcom/bytedance/android/monitor/base/IMonitorData;", "getContainerInfo", "getContainerType", "getEventType", "getJsBase", "Lorg/json/JSONObject;", "getJsInfo", "getNativeBase", "getNativeInfo", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.c.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxMonitorReportData extends c {
    private String a;
    private final e b;
    private final b c;
    private final ContainerCommon d;
    private final ContainerInfo e;

    @Override // com.bytedance.android.monitor.b_.g
    public JSONObject c() {
        return null;
    }

    @Override // com.bytedance.android.monitor.b_.g
    public JSONObject d() {
        return null;
    }

    @Override // com.bytedance.android.monitor.b_.c, com.bytedance.android.monitor.b_.g
    public /* synthetic */ f b() {
        return (f) ZeusTransformUtils.preCheckCast(getB(), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public LynxMonitorReportData(e eVar, b bVar, ContainerCommon containerCommon, ContainerInfo containerInfo) {
        l.d(eVar, "nativeCommon");
        this.b = eVar;
        this.c = bVar;
        this.d = containerCommon;
        this.e = containerInfo;
    }

    public final void a(String str) {
        this.a = str;
    }

    @Override // com.bytedance.android.monitor.b_.g
    public String i() {
        return this.b.c;
    }

    @Override // com.bytedance.android.monitor.b_.g
    public String h() {
        b bVar = this.c;
        return bVar != null ? bVar.a : "";
    }

    @Override // com.bytedance.android.monitor.b_.c
    /* renamed from: a, reason: from getter */
    public e getB() {
        return this.b;
    }

    @Override // com.bytedance.android.monitor.b_.g
    /* renamed from: e, reason: from getter */
    public b getC() {
        return this.c;
    }

    @Override // com.bytedance.android.monitor.b_.g
    public f f() {
        return (f) ZeusTransformUtils.preCheckCast(this.e, glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.monitor.b_.g
    public f g() {
        return (f) ZeusTransformUtils.preCheckCast(this.d, glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.monitor.b_.g
    /* renamed from: j, reason: from getter */
    public String getA() {
        return this.a;
    }
}

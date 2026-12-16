package com.bytedance.android.livesdkapi.feed;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: OpenRepisotory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/EnterParams;", "", "enterFromMerge", "", "enterMethod", "(Ljava/lang/String;Ljava/lang/String;)V", "getEnterFromMerge", "()Ljava/lang/String;", "getEnterMethod", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class EnterParams {
    private final String enterFromMerge;
    private final String enterMethod;

    public static /* synthetic */ EnterParams copy$default(EnterParams enterParams, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = enterParams.enterFromMerge;
        }
        if ((i & 2) != 0) {
            str2 = enterParams.enterMethod;
        }
        return enterParams.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final EnterParams copy(String enterFromMerge, String enterMethod) {
        l.d(enterFromMerge, "enterFromMerge");
        l.d(enterMethod, "enterMethod");
        return new EnterParams(enterFromMerge, enterMethod);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, EnterParams.class)) {
            return false;
        }
        EnterParams enterParams = (EnterParams) ZeusTransformUtils.preCheckCast(other, EnterParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.enterFromMerge, enterParams.enterFromMerge) && l.a(this.enterMethod, enterParams.enterMethod);
    }

    public int hashCode() {
        String str = this.enterFromMerge;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.enterMethod;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "EnterParams(enterFromMerge=" + this.enterFromMerge + ", enterMethod=" + this.enterMethod + ")";
    }

    public EnterParams(String str, String str2) {
        l.d(str, "enterFromMerge");
        l.d(str2, "enterMethod");
        this.enterFromMerge = str;
        this.enterMethod = str2;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }
}

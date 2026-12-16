package com.bytedance.forest.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: GeckoModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000f\u001a\u00020\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0006\u0010\u0019\u001a\u00020\u0015J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/bytedance/forest/model/GeckoModel;", "", "accessKey", "", Api.KEY_CHANNEL, "bundle", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessKey", "()Ljava/lang/String;", "setAccessKey", "(Ljava/lang/String;)V", "getBundle", "setBundle", "getChannel", "setChannel", "buildPath", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "isChannelOrBundleBlank", "toString", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.b.j, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class GeckoModel {

    /* renamed from: a, reason: from toString */
    private String accessKey;

    /* renamed from: b, reason: from toString */
    private String channel;

    /* renamed from: c, reason: from toString */
    private String bundle;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, GeckoModel.class)) {
            return false;
        }
        GeckoModel geckoModel = (GeckoModel) ZeusTransformUtils.preCheckCast(other, GeckoModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.accessKey, geckoModel.accessKey) && l.a(this.channel, geckoModel.channel) && l.a(this.bundle, geckoModel.bundle);
    }

    public int hashCode() {
        String str = this.accessKey;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.channel;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.bundle;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "GeckoModel(accessKey=" + this.accessKey + ", channel=" + this.channel + ", bundle=" + this.bundle + ")";
    }

    public GeckoModel(String str, String str2, String str3) {
        l.d(str, "accessKey");
        l.d(str2, Api.KEY_CHANNEL);
        l.d(str3, "bundle");
        this.accessKey = str;
        this.channel = str2;
        this.bundle = str3;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.accessKey = str;
    }

    /* renamed from: c, reason: from getter */
    public final String getAccessKey() {
        return this.accessKey;
    }

    public final void b(String str) {
        l.d(str, "<set-?>");
        this.channel = str;
    }

    /* renamed from: d, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    public final void c(String str) {
        l.d(str, "<set-?>");
        this.bundle = str;
    }

    /* renamed from: e, reason: from getter */
    public final String getBundle() {
        return this.bundle;
    }

    public final boolean a() {
        return n.a((CharSequence) ZeusTransformUtils.preCheckCast(this.channel, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || n.a((CharSequence) ZeusTransformUtils.preCheckCast(this.bundle, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final String b() {
        return this.channel + '/' + n.a(this.bundle, (CharSequence) ZeusTransformUtils.preCheckCast("/", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}

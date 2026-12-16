package com.bytedance.ies.xelement.api;

import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IXResourceLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/bytedance/ies/xelement/api/XResourceLoadInfo;", "", "inputUri", "Landroid/net/Uri;", "resourcePath", "", "resourceType", "Lcom/bytedance/ies/xelement/api/XResourceType;", "resourceFrom", "Lcom/bytedance/ies/xelement/api/XResourceFrom;", "(Landroid/net/Uri;Ljava/lang/String;Lcom/bytedance/ies/xelement/api/XResourceType;Lcom/bytedance/ies/xelement/api/XResourceFrom;)V", "getInputUri", "()Landroid/net/Uri;", "getResourceFrom", "()Lcom/bytedance/ies/xelement/api/XResourceFrom;", "setResourceFrom", "(Lcom/bytedance/ies/xelement/api/XResourceFrom;)V", "getResourcePath", "()Ljava/lang/String;", "setResourcePath", "(Ljava/lang/String;)V", "getResourceType", "()Lcom/bytedance/ies/xelement/api/XResourceType;", "setResourceType", "(Lcom/bytedance/ies/xelement/api/XResourceType;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "x-element-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.a.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class XResourceLoadInfo {

    /* renamed from: a, reason: from toString */
    private final Uri inputUri;

    /* renamed from: b, reason: from toString */
    private String resourcePath;

    /* renamed from: c, reason: from toString */
    private XResourceType resourceType;

    /* renamed from: d, reason: from toString */
    private XResourceFrom resourceFrom;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, XResourceLoadInfo.class)) {
            return false;
        }
        XResourceLoadInfo xResourceLoadInfo = (XResourceLoadInfo) ZeusTransformUtils.preCheckCast(other, XResourceLoadInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.inputUri, xResourceLoadInfo.inputUri) && l.a(this.resourcePath, xResourceLoadInfo.resourcePath) && l.a(this.resourceType, xResourceLoadInfo.resourceType) && l.a(this.resourceFrom, xResourceLoadInfo.resourceFrom);
    }

    public int hashCode() {
        Uri uri = this.inputUri;
        int hashCode = (uri != null ? uri.hashCode() : 0) * 31;
        String str = this.resourcePath;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        XResourceType xResourceType = this.resourceType;
        int hashCode3 = (hashCode2 + (xResourceType != null ? xResourceType.hashCode() : 0)) * 31;
        XResourceFrom xResourceFrom = this.resourceFrom;
        return hashCode3 + (xResourceFrom != null ? xResourceFrom.hashCode() : 0);
    }

    public String toString() {
        return "XResourceLoadInfo(inputUri=" + this.inputUri + ", resourcePath=" + this.resourcePath + ", resourceType=" + this.resourceType + ", resourceFrom=" + this.resourceFrom + ")";
    }

    /* renamed from: a, reason: from getter */
    public final String getResourcePath() {
        return this.resourcePath;
    }

    /* renamed from: b, reason: from getter */
    public final XResourceType getResourceType() {
        return this.resourceType;
    }

    /* renamed from: c, reason: from getter */
    public final XResourceFrom getResourceFrom() {
        return this.resourceFrom;
    }
}

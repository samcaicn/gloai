package com.bytedance.android.live.browser.webview.fragment;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: HybridDebugConsoleDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/browser/webview/fragment/DebugConsoleJsbMsg;", "", "consoleMsgTitle", "", "consoleMsgTime", "consoleMsgSubTitle", "consoleMsgContent1", "consoleMsgContent2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConsoleMsgContent1", "()Ljava/lang/String;", "getConsoleMsgContent2", "getConsoleMsgSubTitle", "getConsoleMsgTime", "getConsoleMsgTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.webview.b.e, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class DebugConsoleJsbMsg {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final String consoleMsgTitle;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final String consoleMsgTime;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final String consoleMsgSubTitle;

    /* renamed from: d, reason: from toString */
    private final String consoleMsgContent1;

    /* renamed from: e, reason: from toString */
    private final String consoleMsgContent2;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, DebugConsoleJsbMsg.class)) {
            return false;
        }
        DebugConsoleJsbMsg debugConsoleJsbMsg = (DebugConsoleJsbMsg) ZeusTransformUtils.preCheckCast(other, DebugConsoleJsbMsg.class, "com.byted.broadcast.lite");
        return l.a(this.consoleMsgTitle, debugConsoleJsbMsg.consoleMsgTitle) && l.a(this.consoleMsgTime, debugConsoleJsbMsg.consoleMsgTime) && l.a(this.consoleMsgSubTitle, debugConsoleJsbMsg.consoleMsgSubTitle) && l.a(this.consoleMsgContent1, debugConsoleJsbMsg.consoleMsgContent1) && l.a(this.consoleMsgContent2, debugConsoleJsbMsg.consoleMsgContent2);
    }

    public int hashCode() {
        String str = this.consoleMsgTitle;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.consoleMsgTime;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.consoleMsgSubTitle;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.consoleMsgContent1;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.consoleMsgContent2;
        return hashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "DebugConsoleJsbMsg(consoleMsgTitle=" + this.consoleMsgTitle + ", consoleMsgTime=" + this.consoleMsgTime + ", consoleMsgSubTitle=" + this.consoleMsgSubTitle + ", consoleMsgContent1=" + this.consoleMsgContent1 + ", consoleMsgContent2=" + this.consoleMsgContent2 + ")";
    }

    public DebugConsoleJsbMsg(String str, String str2, String str3, String str4, String str5) {
        l.d(str2, "consoleMsgTime");
        this.consoleMsgTitle = str;
        this.consoleMsgTime = str2;
        this.consoleMsgSubTitle = str3;
        this.consoleMsgContent1 = str4;
        this.consoleMsgContent2 = str5;
    }

    /* renamed from: a, reason: from getter */
    public final String getConsoleMsgTitle() {
        return this.consoleMsgTitle;
    }

    public /* synthetic */ DebugConsoleJsbMsg(String str, String str2, String str3, String str4, String str5, int i, g gVar) {
        this(str, (i & 2) != 0 ? "" : str2, str3, str4, str5);
    }

    /* renamed from: b, reason: from getter */
    public final String getConsoleMsgTime() {
        return this.consoleMsgTime;
    }

    /* renamed from: c, reason: from getter */
    public final String getConsoleMsgSubTitle() {
        return this.consoleMsgSubTitle;
    }

    /* renamed from: d, reason: from getter */
    public final String getConsoleMsgContent1() {
        return this.consoleMsgContent1;
    }

    /* renamed from: e, reason: from getter */
    public final String getConsoleMsgContent2() {
        return this.consoleMsgContent2;
    }
}

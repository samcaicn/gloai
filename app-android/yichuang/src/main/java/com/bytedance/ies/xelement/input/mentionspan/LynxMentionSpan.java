package com.bytedance.ies.xelement.input.mentionspan;

import android.text.Spannable;
import android.text.SpannableString;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LynxMentionSpan.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0012\u001a\u00020\u0013J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u001a\"\u00020\u0001¢\u0006\u0002\u0010\u001bJ\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/bytedance/ies/xelement/input/mentionspan/LynxMentionSpan;", "", "name", "", "symbol", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getSymbol", "setSymbol", "component1", "component2", "copy", "equals", "", "other", "getSpannedName", "Landroid/text/Spannable;", "hashCode", "", "newMetnion", "s", "", "spans", "", "(Ljava/lang/CharSequence;[Ljava/lang/Object;)Landroid/text/Spannable;", "toString", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.input.b.b, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class LynxMentionSpan {

    /* renamed from: a, reason: from toString */
    private String name;

    /* renamed from: b, reason: from toString */
    private String symbol;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LynxMentionSpan.class)) {
            return false;
        }
        LynxMentionSpan lynxMentionSpan = (LynxMentionSpan) ZeusTransformUtils.preCheckCast(other, LynxMentionSpan.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.name, lynxMentionSpan.name) && l.a(this.symbol, lynxMentionSpan.symbol);
    }

    public int hashCode() {
        String str = this.name;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.symbol;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "LynxMentionSpan(name=" + this.name + ", symbol=" + this.symbol + ")";
    }

    public LynxMentionSpan(String str, String str2) {
        l.d(str, "name");
        l.d(str2, "symbol");
        this.name = str;
        this.symbol = str2;
    }

    public /* synthetic */ LynxMentionSpan(String str, String str2, int i, g gVar) {
        this(str, (i & 2) != 0 ? "@" : str2);
    }

    /* renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: c, reason: from getter */
    public final String getSymbol() {
        return this.symbol;
    }

    public final Spannable a() {
        return (Spannable) ZeusTransformUtils.preCheckCast(new SpannableString((CharSequence) ZeusTransformUtils.preCheckCast(this.symbol + this.name, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Spannable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final Spannable a(CharSequence charSequence, Object... objArr) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(charSequence2, "s");
        l.d(objArr, "spans");
        SpannableString valueOf = SpannableString.valueOf(charSequence2);
        for (Object obj : objArr) {
            valueOf.setSpan(obj, 0, valueOf.length(), 33);
        }
        l.b(valueOf, "SpannableString.valueOf(…)\n            }\n        }");
        return (Spannable) ZeusTransformUtils.preCheckCast(valueOf, Spannable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}

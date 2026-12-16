package com.bytedance.ies.xelement.text.inlinetext;

import android.content.Context;
import android.text.SpannableStringBuilder;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.text.emoji.LynxEmojiViewHelper;
import com.bytedance.ies.xelement.text.text.LynxTextShadowNode;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.shadow.m;
import com.lynx.tasm.behavior.shadow.text.InlineTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.RawTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LynxInlineTextShadowNode.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/bytedance/ies/xelement/text/inlinetext/LynxInlineTextShadowNode;", "Lcom/lynx/tasm/behavior/shadow/text/InlineTextShadowNode;", "()V", "mNoTrim", "", "mRichType", "", "getMRichType", "()Ljava/lang/String;", "setMRichType", "(Ljava/lang/String;)V", "appendText", "", "sb", "Landroid/text/SpannableStringBuilder;", "node", "Lcom/lynx/tasm/behavior/shadow/text/RawTextShadowNode;", "setNoTrim", "noTrim", "Companion", "x-element-text_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxInlineTextShadowNode extends InlineTextShadowNode {
    public static final a a = new a(null);
    private boolean g;
    private String h = "none";

    /* compiled from: LynxInlineTextShadowNode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/ies/xelement/text/inlinetext/LynxInlineTextShadowNode$Companion;", "", "()V", "PROP_NO_TRIM", "", "x-element-text_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.h = str;
    }

    @LynxProp(defaultBoolean = true, name = "no-trim")
    public final void setNoTrim(boolean noTrim) {
        this.g = noTrim;
        g();
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public void a(SpannableStringBuilder spannableStringBuilder, RawTextShadowNode rawTextShadowNode) {
        int f;
        l.d(spannableStringBuilder, "sb");
        l.d(rawTextShadowNode, "node");
        String a2 = rawTextShadowNode.a();
        if (!this.g) {
            a2 = LynxTextShadowNode.a.a(a2);
        }
        if (com.lynx.a.a.b()) {
            if (l.a(this.h, "bracket")) {
                LynxEmojiViewHelper lynxEmojiViewHelper = LynxEmojiViewHelper.a;
                Context context = (Context) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                r v = v();
                l.b(v, "this.textAttributes");
                if (m.a(v.f())) {
                    f = 40;
                } else {
                    r v2 = v();
                    l.b(v2, "this.textAttributes");
                    f = (int) v2.f();
                }
                spannableStringBuilder.append(lynxEmojiViewHelper.a(context, charSequence, f));
                return;
            }
            spannableStringBuilder.append((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return;
        }
        spannableStringBuilder.append((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}

package com.bytedance.ies.xelement.text.inlinetruncation;

import android.text.SpannableStringBuilder;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.TextShadowNode;
import com.lynx.tasm.behavior.shadow.text.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;

/* compiled from: LynxInlineTruncationShadowNode.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0014J\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/bytedance/ies/xelement/text/inlinetruncation/LynxInlineTruncationShadowNode;", "Lcom/lynx/tasm/behavior/shadow/text/TextShadowNode;", "()V", "<set-?>", "", "stick", "getStick", "()Z", "generateStyleSpan", "", "sb", "Landroid/text/SpannableStringBuilder;", "ops", "", "Lcom/lynx/tasm/behavior/shadow/text/BaseTextShadowNode$SetSpanOperation;", "getSpannableString", "", "isVirtual", "setStick", "x-element-text_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxInlineTruncationShadowNode extends TextShadowNode {
    private boolean a;

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public boolean b() {
        return true;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getA() {
        return this.a;
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public void a(SpannableStringBuilder spannableStringBuilder, List<BaseTextShadowNode.b> list) {
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        List<BaseTextShadowNode.b> list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.a(spannableStringBuilder2, list2);
        int size = ((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else {
                ((BaseTextShadowNode.b) ZeusTransformUtils.preCheckCast(list2.get(size), BaseTextShadowNode.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(spannableStringBuilder2);
            }
        }
        if (this.e != null || this.f) {
            spannableStringBuilder2.setSpan(new h(p(), this.e, this.f), 0, spannableStringBuilder2.length(), 18);
        }
        this.h = (CharSequence) ZeusTransformUtils.preCheckCast(spannableStringBuilder2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final CharSequence c() {
        return this.h;
    }

    @LynxProp(name = "stick")
    public final void setStick(boolean stick) {
        this.a = stick;
    }
}

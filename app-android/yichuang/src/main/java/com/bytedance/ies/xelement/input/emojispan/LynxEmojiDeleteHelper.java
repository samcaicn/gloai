package com.bytedance.ies.xelement.input.emojispan;

import android.text.Editable;
import android.text.Selection;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.input.RichTypeDeleteHelper;
import com.bytedance.ies.xelement.text.emoji.LynxEmojiSpan;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxEmojiDeleteHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/ies/xelement/input/emojispan/LynxEmojiDeleteHelper;", "Lcom/bytedance/ies/xelement/input/RichTypeDeleteHelper;", "()V", "onDelDown", "", "editableText", "Landroid/text/Editable;", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.input.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxEmojiDeleteHelper implements RichTypeDeleteHelper {
    public static final LynxEmojiDeleteHelper a = new LynxEmojiDeleteHelper();

    private LynxEmojiDeleteHelper() {
    }

    @Override // com.bytedance.ies.xelement.input.RichTypeDeleteHelper
    public boolean a(Editable editable) {
        Object obj;
        Editable editable2 = (Editable) ZeusTransformUtils.wrapperContextForParams(editable, Editable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(editable2, "editableText");
        int selectionStart = Selection.getSelectionStart((CharSequence) ZeusTransformUtils.preCheckCast(editable2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        int selectionEnd = Selection.getSelectionEnd((CharSequence) ZeusTransformUtils.preCheckCast(editable2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Object[] spans = editable2.getSpans(selectionStart, selectionEnd, LynxEmojiSpan.class);
        l.b(spans, "editableText.getSpans(se…ynxEmojiSpan::class.java)");
        int length = spans.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                obj = null;
                break;
            }
            obj = spans[i];
            if (editable2.getSpanEnd((LynxEmojiSpan) ZeusTransformUtils.preCheckCast(obj, LynxEmojiSpan.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == selectionStart) {
                break;
            }
            i++;
        }
        LynxEmojiSpan lynxEmojiSpan = (LynxEmojiSpan) ZeusTransformUtils.preCheckCast(obj, LynxEmojiSpan.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxEmojiSpan != null) {
            r5 = selectionStart == selectionEnd;
            editable2.delete(editable2.getSpanStart(lynxEmojiSpan), editable2.getSpanEnd(lynxEmojiSpan));
        }
        return r5;
    }
}

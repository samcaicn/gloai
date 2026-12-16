package com.bytedance.ies.xelement.text.text;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.text.emoji.DummyEmojiAdapter;
import com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter;
import com.bytedance.ies.xelement.text.emoji.LynxEmojiResHelper;
import com.bytedance.ies.xelement.text.emoji.LynxEmojiSpan;
import com.bytedance.ies.xelement.text.emoji.LynxEmojiViewHelper;
import com.bytedance.ies.xelement.text.inlinetext.LynxInlineTextShadowNode;
import com.bytedance.ies.xelement.text.inlinetruncation.LynxInlineTruncationShadowNode;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.shadow.LayoutNode;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.i;
import com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.RawTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.TextShadowNode;
import com.lynx.tasm.behavior.shadow.text.r;
import com.lynx.tasm.behavior.shadow.text.z;
import com.lynx.tasm.behavior.utils.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: LynxTextShadowNode.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0001IB\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0016H\u0002J$\u0010\u001b\u001a\u00020\u00142\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001d0\u001d2\u0006\u0010\u001e\u001a\u00020\u0014H\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J&\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u001d2\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020 H\u0002J\"\u0010*\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,H\u0014J\b\u0010.\u001a\u00020\u0014H\u0002J\b\u0010/\u001a\u00020(H\u0014J6\u00100\u001a\u0002012\b\u0010\u0018\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u00020 2\b\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020 2\b\u00107\u001a\u0004\u0018\u000105H\u0016J\u001a\u00108\u001a\u00020\u00162\b\u00109\u001a\u0004\u0018\u00010:2\u0006\u0010;\u001a\u00020\u0014H\u0016J\b\u0010<\u001a\u00020\u0016H\u0014J\u001c\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001d0\u001d2\u0006\u0010%\u001a\u00020&H\u0002J\u0012\u0010>\u001a\u00020\u00162\b\u0010\t\u001a\u0004\u0018\u00010?H\u0016J\u0010\u0010@\u001a\u00020\u00162\u0006\u0010A\u001a\u00020\u0012H\u0007J\u0010\u0010B\u001a\u00020\u00162\u0006\u0010C\u001a\u00020\u0012H\u0007J\u0010\u0010D\u001a\u00020\u00162\u0006\u0010E\u001a\u00020\u0012H\u0017J\u0010\u0010F\u001a\u00020\u00162\u0006\u0010A\u001a\u00020\u0012H\u0002J\b\u0010G\u001a\u00020(H\u0002J\u000e\u0010H\u001a\u0004\u0018\u00010\u0010*\u00020&H\u0002R5\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/bytedance/ies/xelement/text/text/LynxTextShadowNode;", "Lcom/lynx/tasm/behavior/shadow/text/TextShadowNode;", "Lcom/lynx/tasm/behavior/shadow/text/TypefaceCache$TypefaceListener;", "()V", "adapterProvider", "Lkotlin/Function1;", "Landroid/content/Context;", "Lkotlin/ParameterName;", "name", "context", "Lcom/bytedance/ies/xelement/text/emoji/ILynxEmojiAdapter;", "getAdapterProvider", "()Lkotlin/jvm/functions/Function1;", "setAdapterProvider", "(Lkotlin/jvm/functions/Function1;)V", "mCachedSpannableString", "Landroid/text/SpannableStringBuilder;", "mRichType", "", "mTextMaxLine", "", "appendText", "", "sb", "node", "Lcom/lynx/tasm/behavior/shadow/text/RawTextShadowNode;", "appendTruncatedElements", "calculateEmojiSpan", "emojiSpanRange", "", "characterIndex", "calculateTruncatedWidth", "", "textPaint", "Landroid/text/TextPaint;", "computeRemovedEllipsizeEndCharterCount", "widthDiff", FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL, "", "ellipsizeCommonElements", "", "canvasWidth", "generateStyleSpan", "ops", "", "Lcom/lynx/tasm/behavior/shadow/text/BaseTextShadowNode$SetSpanOperation;", "getTruncationCount", "isBoringSpan", "measure", "", "Lcom/lynx/tasm/behavior/shadow/LayoutNode;", "width", "widthMode", "Lcom/lynx/tasm/behavior/shadow/MeasureMode;", "height", "heightMode", "onTypefaceUpdate", "typeface", "Landroid/graphics/Typeface;", "style", "prepareSpan", "queryEmojiSpanRange", "setContext", "Lcom/lynx/tasm/behavior/LynxContext;", "setEllipsizeMode", "ellipsizeMode", "setRichType", "type", "setTextMaxLine", "textMaxLine", "setTextOverFlow", "stickTruncated", "castToBuilder", "Companion", "x-element-text_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxTextShadowNode extends TextShadowNode implements z.b {
    public static final a a = new a(null);
    private static final k m = new k("^[\\s]+|[\\s]+$");
    private int j;
    private SpannableStringBuilder k;
    private String i = "none";
    private Function1<? super Context, ? extends ILynxEmojiAdapter> l = (Function1) ZeusTransformUtils.preCheckCast(b.a, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    @Override // com.lynx.tasm.behavior.shadow.text.TextShadowNode
    public boolean P_() {
        return false;
    }

    /* compiled from: LynxTextShadowNode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/xelement/text/emoji/DummyEmojiAdapter;", "it", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function1<Context, DummyEmojiAdapter> {
        public static final b a = new b();

        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((Context) ZeusTransformUtils.preCheckCast(obj, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final DummyEmojiAdapter a(Context context) {
            l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "it");
            return new DummyEmojiAdapter();
        }
    }

    /* compiled from: LynxTextShadowNode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/ies/xelement/text/text/LynxTextShadowNode$Companion;", "", "()V", "ANDROID_VERSION_Q", "", "ELLIPSIS", "", "LTR_MARK", "MODE_CLIP", "MODE_HEAD", "MODE_MIDDLE", "MODE_TAIL", "PDF", "PROP_ELLIPSIZE_MODE", "PROP_RICH_TEXT", "PROP_TEXT_MAX_LINE", "RICH_TYPE_LINK_EMOJI", "RICH_TYPE_NONE", "RTL_MARK", "TAG", "TRIM_REGEX", "Lkotlin/text/Regex;", "trim", FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL, "x-element-text_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final String a(String str) {
            if (str == null) {
                return null;
            }
            return f.b(LynxTextShadowNode.m.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ""));
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    @LynxProp(name = "text-maxline")
    public void setTextMaxLine(String textMaxLine) {
        l.d(textMaxLine, "textMaxLine");
        super.setTextMaxLine(textMaxLine);
        this.j = Integer.parseInt(textMaxLine);
        g();
    }

    @LynxProp(name = "ellipsize-mode")
    public final void setEllipsizeMode(String ellipsizeMode) {
        l.d(ellipsizeMode, "ellipsizeMode");
        a(ellipsizeMode);
        g();
    }

    @LynxProp(name = "richtype")
    public final void setRichType(String type) {
        float f;
        l.d(type, "type");
        if (com.lynx.a.a.b()) {
            this.i = type;
            if (l.a(type, "bracket")) {
                r v = v();
                l.b(v, "this.textAttributes");
                if (com.lynx.tasm.behavior.shadow.m.a(v.f())) {
                    f = 40.0f;
                } else {
                    r v2 = v();
                    l.b(v2, "this.textAttributes");
                    f = v2.f();
                }
                setLineHeight(f);
            }
            g();
        }
    }

    private final void a(String str) {
        int hashCode = str.hashCode();
        if (hashCode != 3056464) {
            if (hashCode == 3552336 && str.equals("tail")) {
                setTextOverflow(1);
                return;
            }
            return;
        }
        if (str.equals("clip")) {
            setTextOverflow(0);
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.text.TextShadowNode
    public void Q_() {
        super.Q_();
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) ZeusTransformUtils.preCheckCast(this.h, SpannableStringBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.k = new SpannableStringBuilder((CharSequence) (spannableStringBuilder != null ? ZeusTransformUtils.preCheckCast(spannableStringBuilder, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : ZeusTransformUtils.preCheckCast("", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    @Override // com.lynx.tasm.behavior.shadow.text.TextShadowNode
    public long a(LayoutNode layoutNode, float f, i iVar, float f2, i iVar2) {
        this.h = (CharSequence) ZeusTransformUtils.preCheckCast(new SpannableStringBuilder((CharSequence) ZeusTransformUtils.preCheckCast(this.k, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (b(iVar == i.UNDEFINED ? h.a.a() : f)) {
            B();
        }
        return super.a(layoutNode, f, iVar, f2, iVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean b(float r21) {
        /*
            Method dump skipped, instructions count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.text.text.LynxTextShadowNode.b(float):boolean");
    }

    private final int z() {
        int n = n();
        int i = 0;
        for (int i2 = 0; i2 < n; i2++) {
            if (ZeusTransformUtils.instanceOf(b(i2), LynxInlineTruncationShadowNode.class)) {
                i++;
            }
        }
        return i;
    }

    private final float a(TextPaint textPaint) {
        CharSequence c;
        int n = n();
        float f = 0.0f;
        for (int i = 0; i < n; i++) {
            ShadowNode b2 = b(i);
            if (ZeusTransformUtils.instanceOf(b2, LynxInlineTruncationShadowNode.class) && (c = ((LynxInlineTruncationShadowNode) ZeusTransformUtils.preCheckCast(b2, LynxInlineTruncationShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c()) != null) {
                f += Layout.getDesiredWidth(c, textPaint);
            }
        }
        return f;
    }

    private final boolean A() {
        int n = n();
        for (int i = 0; i < n; i++) {
            ShadowNode b2 = b(i);
            if (ZeusTransformUtils.instanceOf(b2, LynxInlineTruncationShadowNode.class) && ((LynxInlineTruncationShadowNode) ZeusTransformUtils.preCheckCast(b2, LynxInlineTruncationShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA()) {
                return true;
            }
        }
        return false;
    }

    private final void B() {
        CharSequence charSequence = this.h;
        l.b(charSequence, "mSpannableString");
        SpannableStringBuilder a2 = a(charSequence);
        int n = n();
        for (int i = 0; i < n; i++) {
            ShadowNode b2 = b(i);
            if (ZeusTransformUtils.instanceOf(b2, LynxInlineTruncationShadowNode.class) && a2 != null) {
                a2.append(((LynxInlineTruncationShadowNode) ZeusTransformUtils.preCheckCast(b2, LynxInlineTruncationShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c());
            }
        }
    }

    private final SpannableStringBuilder a(CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ZeusTransformUtils.instanceOf(charSequence2, SpannableStringBuilder.class)) {
            charSequence2 = null;
        }
        if (charSequence2 == null) {
            return null;
        }
        if (charSequence2 != null) {
            return (SpannableStringBuilder) ZeusTransformUtils.preCheckCast(charSequence2, SpannableStringBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        throw new u("null cannot be cast to non-null type android.text.SpannableStringBuilder");
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public void a(SpannableStringBuilder spannableStringBuilder, RawTextShadowNode rawTextShadowNode) {
        l.d(spannableStringBuilder, "sb");
        l.d(rawTextShadowNode, "node");
        String a2 = a.a(rawTextShadowNode.a());
        if (com.lynx.a.a.b()) {
            if (l.a(this.i, "bracket")) {
                LynxEmojiViewHelper lynxEmojiViewHelper = LynxEmojiViewHelper.a;
                Context context = (Context) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                r v = v();
                l.b(v, "this.textAttributes");
                spannableStringBuilder.append(lynxEmojiViewHelper.a(context, charSequence, (int) v.f()));
                return;
            }
            spannableStringBuilder.append((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return;
        }
        spannableStringBuilder.append((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode, com.lynx.tasm.behavior.shadow.ShadowNode
    public void a(j jVar) {
        j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.a(jVar2);
        if (com.lynx.a.a.b()) {
            LynxEmojiResHelper a2 = LynxEmojiResHelper.b.a();
            Function1<? super Context, ? extends ILynxEmojiAdapter> function1 = this.l;
            if (jVar2 == null) {
                l.a();
            }
            a2.a((ILynxEmojiAdapter) ZeusTransformUtils.preCheckCast(function1.invoke(jVar2), ILynxEmojiAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public void a(SpannableStringBuilder spannableStringBuilder, List<BaseTextShadowNode.b> list) {
        List<BaseTextShadowNode.b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.lynx.a.a.b()) {
            int n = n();
            for (int i = 0; i < n; i++) {
                ShadowNode b2 = b(i);
                if (ZeusTransformUtils.instanceOf(b2, LynxInlineTextShadowNode.class)) {
                    ((LynxInlineTextShadowNode) ZeusTransformUtils.preCheckCast(b2, LynxInlineTextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.i);
                }
            }
        }
        super.a(spannableStringBuilder, list2);
    }

    private final List<Integer> a(int i, CharSequence charSequence, TextPaint textPaint) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList d = s.d(new Integer[]{0, 0});
        if (TextUtils.isEmpty(charSequence2)) {
            return (List) ZeusTransformUtils.preCheckCast(d, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        int length = charSequence2.length();
        float f = 0.0f;
        if (com.lynx.a.a.b()) {
            List<List<Integer>> b2 = b(charSequence2);
            while (length > 0 && i > f) {
                int a2 = a(b2, length);
                if (a2 <= 0) {
                    a2 = 1;
                }
                length -= a2;
                f = Layout.getDesiredWidth(charSequence2.subSequence(length, charSequence2.length()), textPaint);
            }
        }
        while (length > 0 && i > f) {
            length--;
            f = Layout.getDesiredWidth(charSequence2.subSequence(length, charSequence2.length()), textPaint);
        }
        d.set(0, Integer.valueOf(charSequence2.length() - length));
        d.set(1, Integer.valueOf((int) f));
        return (List) ZeusTransformUtils.preCheckCast(d, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final int a(List<? extends List<Integer>> list, int i) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int size = ((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).size();
        while (true) {
            size--;
            if (size < 0) {
                return 0;
            }
            List list3 = (List) ZeusTransformUtils.preCheckCast(list2.get(size), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (((Number) ZeusTransformUtils.preCheckCast(list3.get(0), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() <= i && i <= ((Number) ZeusTransformUtils.preCheckCast(list3.get(1), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()) {
                return ((Number) ZeusTransformUtils.preCheckCast(list3.get(1), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() - ((Number) ZeusTransformUtils.preCheckCast(list3.get(0), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
            }
        }
    }

    private final List<List<Integer>> b(CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList arrayList = new ArrayList();
        if (com.lynx.a.a.b()) {
            if (TextUtils.isEmpty(charSequence2) || !ZeusTransformUtils.instanceOf(charSequence2, Spanned.class)) {
                return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            for (LynxEmojiSpan lynxEmojiSpan : (LynxEmojiSpan[]) ((Spanned) ZeusTransformUtils.preCheckCast(charSequence2, Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSpans(0, charSequence2.length(), LynxEmojiSpan.class)) {
                arrayList.add(s.b(new Integer[]{Integer.valueOf(((Spanned) ZeusTransformUtils.preCheckCast(charSequence2, Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSpanStart(lynxEmojiSpan)), Integer.valueOf(((Spanned) ZeusTransformUtils.preCheckCast(charSequence2, Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSpanEnd(lynxEmojiSpan))}));
            }
        }
        return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.lynx.tasm.behavior.shadow.text.z.b
    public void a(Typeface typeface, int i) {
        g();
    }
}

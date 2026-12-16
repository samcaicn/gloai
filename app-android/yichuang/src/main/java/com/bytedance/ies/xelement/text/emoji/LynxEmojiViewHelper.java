package com.bytedance.ies.xelement.text.emoji;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.TextView;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxEmojiViewHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0012\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\"\u0010\u001a\u001a\u00020\u001b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u0004J\u0010\u0010\u001d\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\bJ \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u001f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\bJ+\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010!2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0002\u0010%R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/ies/xelement/text/emoji/LynxEmojiViewHelper;", "", "()V", "CONTAIN_ONLY_EMOJI", "", "CONTAIN_ONLY_TEXT", "CONTAIN_TEXT_AND_EMOJI", "FORMAT", "", "sEmojiPattern", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "getSEmojiPattern", "()Ljava/util/regex/Pattern;", "setSEmojiPattern", "(Ljava/util/regex/Pattern;)V", "sInCheck", "", "checkContainsEmoji", "context", "Landroid/content/Context;", FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL, "checkEmoji", "", "textView", "Landroid/widget/TextView;", "convertToEmojiSpan", "", "lineHeight", "getEmojiNum", "getValidEmojisStr", "", "javaSplit", "", "src", "regex", "limit", "(Ljava/lang/String;Ljava/lang/String;I)[Ljava/lang/String;", "x-element-emoji_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.text.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxEmojiViewHelper {
    public static final LynxEmojiViewHelper a = new LynxEmojiViewHelper();
    private static Pattern b = Pattern.compile("(\\[)([^\\[\\]]+)(])");
    private static boolean c;

    private LynxEmojiViewHelper() {
    }

    public final CharSequence a(Context context, CharSequence charSequence, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxEmojiResHelper a2 = LynxEmojiResHelper.b.a();
        Matcher matcher = b.matcher(charSequence2);
        SpannableString spannableString = new SpannableString(charSequence2);
        while (matcher.find()) {
            int start = matcher.start();
            int end = matcher.end();
            String group = matcher.group();
            Drawable a3 = a2.a(context2, group);
            if (a3 != null) {
                a3.setBounds(0, 0, (int) ((i * ((a3.getIntrinsicWidth() + 0.0f) / a3.getIntrinsicHeight())) + 0.5f), i);
                spannableString.setSpan(new LynxEmojiSpan(a3, Integer.valueOf(end - start), (CharSequence) ZeusTransformUtils.preCheckCast(group, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), start, end, 33);
            }
        }
        return (CharSequence) ZeusTransformUtils.preCheckCast(spannableString, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(TextView textView) {
        l.d(textView, "textView");
        if (c) {
            return;
        }
        c = true;
        CharSequence text = textView.getText();
        List<String> a2 = a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), text.toString());
        int intValue = (a2 != null ? Integer.valueOf(a2.size()) : null).intValue();
        if (TextUtils.isEmpty(text) || intValue <= 0) {
            c = false;
            return;
        }
        SpannableString spannableString = new SpannableString(text);
        LynxEmojiSpan[] lynxEmojiSpanArr = (LynxEmojiSpan[]) spannableString.getSpans(0, text.length(), LynxEmojiSpan.class);
        if (lynxEmojiSpanArr != null && lynxEmojiSpanArr.length > 0) {
            boolean z = lynxEmojiSpanArr.length != intValue;
            int length = lynxEmojiSpanArr.length;
            for (int i = 0; i < length; i++) {
                LynxEmojiSpan lynxEmojiSpan = lynxEmojiSpanArr[i];
                spannableString.removeSpan(lynxEmojiSpan);
                if (i < intValue && !z && !TextUtils.equals(lynxEmojiSpan.a(), (CharSequence) ZeusTransformUtils.preCheckCast(a2.get(i), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    z = true;
                }
            }
            if (!z) {
                c = false;
                return;
            }
        }
        int selectionStart = ZeusTransformUtils.instanceOf(textView, EditText.class) ? textView.getSelectionStart() : 0;
        LynxEmojiResHelper a3 = LynxEmojiResHelper.b.a();
        Matcher matcher = b.matcher(text);
        while (matcher.find()) {
            int start = matcher.start();
            int end = matcher.end();
            String group = matcher.group();
            Drawable a4 = a3.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), group);
            if (a4 != null) {
                int lineHeight = textView.getLineHeight();
                a4.setBounds(0, 0, (int) ((lineHeight * ((a4.getIntrinsicWidth() + 0.0f) / a4.getIntrinsicHeight())) + 0.5f), lineHeight);
                spannableString.setSpan(new LynxEmojiSpan(a4, Integer.valueOf(end - start), (CharSequence) ZeusTransformUtils.preCheckCast(group, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), start, end, 33);
                if (selectionStart > start && selectionStart < end && ZeusTransformUtils.instanceOf(textView, EditText.class)) {
                    ((EditText) ZeusTransformUtils.preCheckCast(textView, EditText.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setSelection(end);
                }
            }
        }
        if (ZeusTransformUtils.instanceOf(textView, EditText.class)) {
            Editable editableText = textView.getEditableText();
            if (editableText != null) {
                editableText.replace(0, text.length(), (CharSequence) ZeusTransformUtils.preCheckCast(spannableString, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        } else {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(spannableString, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        c = false;
    }

    public final List<String> a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        List<String> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Matcher matcher = b.matcher((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        while (matcher.find()) {
            String group = matcher.group();
            if (LynxEmojiResHelper.b.a().a(context2, group) != null) {
                l.b(group, "emoji");
                list.add(group);
            }
        }
        return list;
    }
}

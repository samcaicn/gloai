package com.android.ttcjpaysdk.base.ktextension;

import android.content.Context;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: TextViewExt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006\u001a&\u0010\n\u001a\u00020\u0001*\u00020\u000b2\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000fH\u0086\b\u001a&\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000fH\u0086\b¨\u0006\u0010"}, d2 = {"setLineSpacingExtra", "", "Landroid/widget/TextView;", "resId", "", "spacingMultiple", "", "setTextSizeByRes", "setTextSizeInDip", "size", "textWatcher", "Landroid/widget/EditText;", "init", "Lkotlin/Function1;", "Lcom/android/ttcjpaysdk/base/ktextension/KTextWatcher;", "Lkotlin/ExtensionFunctionType;", "base-context_release"}, k = 2, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class TextViewExtKt {
    public static final void setTextSizeInDip(TextView textView, float f) {
        l.d(textView, "receiver$0");
        textView.setTextSize(1, f);
    }

    public static final void setTextSizeByRes(TextView textView, int i) {
        l.d(textView, "receiver$0");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "context");
        textView.setTextSize(0, ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDimension(i));
    }

    public static /* synthetic */ void setLineSpacingExtra$default(TextView textView, int i, float f, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 1.0f;
        }
        setLineSpacingExtra(textView, i, f);
    }

    public static final void setLineSpacingExtra(TextView textView, int i, float f) {
        l.d(textView, "receiver$0");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "context");
        textView.setLineSpacing(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDimension(i), f);
    }

    public static final void textWatcher(TextView textView, Function1<? super KTextWatcher, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(textView, "receiver$0");
        l.d(function12, "init");
        KTextWatcher kTextWatcher = new KTextWatcher();
        function12.invoke(kTextWatcher);
        textView.addTextChangedListener((TextWatcher) ZeusTransformUtils.preCheckCast(kTextWatcher, TextWatcher.class, "com.byted.broadcast.lite"));
    }

    public static final void textWatcher(EditText editText, Function1<? super KTextWatcher, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(editText, "receiver$0");
        l.d(function12, "init");
        KTextWatcher kTextWatcher = new KTextWatcher();
        function12.invoke(kTextWatcher);
        editText.addTextChangedListener((TextWatcher) ZeusTransformUtils.preCheckCast(kTextWatcher, TextWatcher.class, "com.byted.broadcast.lite"));
    }
}

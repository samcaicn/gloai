package com.android.ttcjpaysdk.base.ktextension;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.l;

/* compiled from: TextViewExt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J+\u0010\u0013\u001a\u00020\u00062#\u0010\u0014\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00060\u0004J\u0012\u0010\u0013\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0016Jj\u0010\u0019\u001a\u00020\u00062b\u0010\u0014\u001a^\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00060\bJ*\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0016Jj\u0010\u001d\u001a\u00020\u00062b\u0010\u0014\u001a^\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00060\bJ*\u0010\u001d\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0016R\u001e\u0010\u0003\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010\u0007\u001a$\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010\u000b\u001a$\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0015\u0010\f\u001a\u00020\r*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000fR\u0015\u0010\u0010\u001a\u00020\r*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u0015\u0010\u0011\u001a\u00020\r*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\u0012\u001a\u00020\r*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/android/ttcjpaysdk/base/ktextension/KTextWatcher;", "Landroid/text/TextWatcher;", "()V", "_afterTextChanged", "Lkotlin/Function1;", "Landroid/text/Editable;", "", "_beforeTextChanged", "Lkotlin/Function4;", "", "", "_onTextChanged", "isBlank", "", "Landroid/widget/TextView;", "(Landroid/widget/TextView;)Z", "isEmpty", "isNotBlank", "isNotEmpty", "afterTextChanged", "listener", "Lkotlin/ParameterName;", "name", "editable", "s", "beforeTextChanged", "start", "count", "after", "onTextChanged", "before", "base-context_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class KTextWatcher implements TextWatcher {
    private Function1<? super Editable, ab> _afterTextChanged;
    private Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, ab> _beforeTextChanged;
    private Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, ab> _onTextChanged;

    public final boolean isEmpty(TextView textView) {
        l.d(textView, "receiver$0");
        CharSequence text = textView.getText();
        l.b(text, "text");
        return text.length() == 0;
    }

    public final boolean isNotEmpty(TextView textView) {
        l.d(textView, "receiver$0");
        CharSequence text = textView.getText();
        l.b(text, "text");
        return text.length() > 0;
    }

    public final boolean isBlank(TextView textView) {
        l.d(textView, "receiver$0");
        CharSequence text = textView.getText();
        l.b(text, "text");
        return n.a(text);
    }

    public final boolean isNotBlank(TextView textView) {
        l.d(textView, "receiver$0");
        l.b(textView.getText(), "text");
        return !n.a(r2);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.wrapperContextForParams(s, CharSequence.class, "com.byted.broadcast.lite");
        Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, ab> function4 = this._beforeTextChanged;
        if (function4 != null) {
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.wrapperContextForParams(s, CharSequence.class, "com.byted.broadcast.lite");
        Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, ab> function4 = this._onTextChanged;
        if (function4 != null) {
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
        Editable editable = (Editable) ZeusTransformUtils.wrapperContextForParams(s, Editable.class, "com.byted.broadcast.lite");
        Function1<? super Editable, ab> function1 = this._afterTextChanged;
        if (function1 != null) {
        }
    }

    public final void beforeTextChanged(Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, ab> listener) {
        Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, ab> function4 = (Function4) ZeusTransformUtils.wrapperContextForParams(listener, Function4.class, "com.byted.broadcast.lite");
        l.d(function4, "listener");
        this._beforeTextChanged = function4;
    }

    public final void onTextChanged(Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, ab> listener) {
        Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, ab> function4 = (Function4) ZeusTransformUtils.wrapperContextForParams(listener, Function4.class, "com.byted.broadcast.lite");
        l.d(function4, "listener");
        this._onTextChanged = function4;
    }

    public final void afterTextChanged(Function1<? super Editable, ab> listener) {
        Function1<? super Editable, ab> function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(listener, Function1.class, "com.byted.broadcast.lite");
        l.d(function1, "listener");
        this._afterTextChanged = function1;
    }
}

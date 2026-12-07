package com.yunke.helper.ui.materialHome.view;
public final class HashtagEditTextWatcher implements android.text.TextWatcher {
    public static final int d = 8;
    private final android.widget.EditText a;
    private final int b;
    private final java.util.regex.Pattern c;

    static HashtagEditTextWatcher()
    {
        return;
    }

    public HashtagEditTextWatcher(android.widget.EditText p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "editText");
        this.a = p2;
        this.b = p3;
        this.c = java.util.regex.Pattern.compile("#(\\w+|\\W+)");
        return;
    }

    public void afterTextChanged(android.text.Editable p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "editable");
        android.widget.EditText v0_3 = this.a.getSelectionStart();
        this.a.removeTextChangedListener(this);
        int v1_4 = this.c.matcher(p9);
        android.text.SpannableStringBuilder v2_1 = new android.text.SpannableStringBuilder(p9);
        android.text.style.ForegroundColorSpan v3_2 = ((android.text.style.ForegroundColorSpan[]) v2_1.getSpans(0, v2_1.length(), android.text.style.ForegroundColorSpan));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "colorSpans");
        int v4_2 = v3_2.length;
        int v6_0 = 0;
        while (v6_0 < v4_2) {
            v2_1.removeSpan(v3_2[v6_0]);
            v6_0++;
        }
        while (v1_4.find()) {
            v2_1.setSpan(new android.text.style.ForegroundColorSpan(this.b), v1_4.start(), v1_4.end(), 33);
        }
        p9.replace(0, p9.length(), v2_1);
        if (v0_3 <= p9.length()) {
            this.a.setSelection(v0_3);
        } else {
            this.a.setSelection(p9.length());
        }
        this.a.addTextChangedListener(this);
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "s");
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "s");
        return;
    }
}

package com.yunke.helper.compose.components;
public final class FunctionSmallEditKt$FunctionSmallEdit$1$1$1$1$2 implements android.text.TextWatcher {
    final synthetic String a;
    final synthetic kotlin.jvm.functions.Function1 b;

    FunctionSmallEditKt$FunctionSmallEdit$1$1$1$1$2(String p1, kotlin.jvm.functions.Function1 p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        String v2_1;
        if (p2 == null) {
            v2_1 = "";
        } else {
            v2_1 = p2.toString();
            if (v2_1 == null) {
            }
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_1, this.a)) {
            this.b.invoke(v2_1);
        }
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}

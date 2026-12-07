package com.yunke.helper.ui.inputAdd;
final class InputNumberActivity$processInput$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.inputAdd.InputNumberActivity$processInput$1 a;

    static InputNumberActivity$processInput$1()
    {
        com.yunke.helper.ui.inputAdd.InputNumberActivity$processInput$1.a = new com.yunke.helper.ui.inputAdd.InputNumberActivity$processInput$1();
        return;
    }

    InputNumberActivity$processInput$1()
    {
        super(1);
        return;
    }

    public final CharSequence a(kotlin.text.MatchResult p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "match");
        String v10_2 = p10.getValue();
        java.util.ArrayList v0_2 = new java.util.ArrayList(v10_2.length());
        String v1_1 = 0;
        while (v1_1 < v10_2.length()) {
            v0_2.add(Character.valueOf(((char) (v10_2.charAt(v1_1) - 65248))));
            v1_1++;
        }
        return kotlin.collections.CollectionsKt.joinToString$default(v0_2, "", 0, 0, 0, 0, 0, 62, 0);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((kotlin.text.MatchResult) p1));
    }
}

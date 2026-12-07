package com.yunke.helper.ui.newMain.aiHosting.model;
public final class HostingEmployeeEditModelsKt {

    public static final int knowledgeFileIcon(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fileName");
        int v2_17 = kotlin.text.StringsKt.substringAfterLast(p2, 46, "").toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_17, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        switch (v2_17.hashCode()) {
            case 99640:
                if (v2_17.equals("doc")) {
                    return 2131231764;
                } else {
                }
            case 110834:
                if (v2_17.equals("pdf")) {
                    return 2131231765;
                } else {
                }
            case 111220:
                if (v2_17.equals("ppt")) {
                    return 2131231766;
                } else {
                }
            case 115312:
                if (v2_17.equals("txt")) {
                    return 2131231767;
                } else {
                }
            case 118783:
                if (v2_17.equals("xls")) {
                    return 2131231769;
                } else {
                }
            case 3088960:
                if (v2_17.equals("docx")) {
                    return 2131231764;
                } else {
                }
            case 3447940:
                if (v2_17.equals("pptx")) {
                    return 2131231766;
                } else {
                }
            case 3682393:
                if (v2_17.equals("xlsx")) {
                    return 2131231769;
                } else {
                }
            case 96948919:
                if (v2_17.equals("excel")) {
                    return 2131231769;
                } else {
                }
            default:
        }
        return 2131231768;
    }
}

package com.yunke.home.ui.newai.document;
public abstract class e {
    public static final java.util.Set a;
    public static final java.util.Map b;

    static e()
    {
        kotlin.Pair v2 = "xls";
        kotlin.Pair v4 = "csv";
        com.yunke.home.ui.newai.document.e.a = kotlin.collections.k0.h(new String[] {"xlsx", "md"}));
        v2 = kotlin.f.a("text/plain", ".txt");
        kotlin.f.a("application/pdf", ".pdf");
        kotlin.f.a("application/vnd.ms-excel", ".xls");
        kotlin.f.a("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", ".xlsx");
        kotlin.f.a("text/csv", ".csv");
        kotlin.f.a("application/msword", ".doc");
        kotlin.f.a("application/vnd.openxmlformats-officedocument.wordprocessingml.document", ".docx");
        kotlin.f.a("text/markdown", ".md");
        kotlin.f.a("text/html", ".html");
        kotlin.f.a("application/jsonl", ".jsonl");
        com.yunke.home.ui.newai.document.e.b = kotlin.collections.e0.j(new kotlin.Pair[] {v2, kotlin.f.a("application/x-ndjson", ".jsonl")}));
        return;
    }

    public static final synthetic java.util.Set a()
    {
        return com.yunke.home.ui.newai.document.e.a;
    }

    public static final synthetic java.util.Map b()
    {
        return com.yunke.home.ui.newai.document.e.b;
    }
}

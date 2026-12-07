package com.yunke.helper.assistreply.timeline;
public final enum class SuggestionStatus extends java.lang.Enum {
    public static final enum com.yunke.helper.assistreply.timeline.SuggestionStatus a;
    public static final enum com.yunke.helper.assistreply.timeline.SuggestionStatus b;
    public static final enum com.yunke.helper.assistreply.timeline.SuggestionStatus c;
    public static final enum com.yunke.helper.assistreply.timeline.SuggestionStatus d;
    private static final synthetic com.yunke.helper.assistreply.timeline.SuggestionStatus[] e;

    static SuggestionStatus()
    {
        com.yunke.helper.assistreply.timeline.SuggestionStatus.a = new com.yunke.helper.assistreply.timeline.SuggestionStatus("PENDING", 0);
        com.yunke.helper.assistreply.timeline.SuggestionStatus.b = new com.yunke.helper.assistreply.timeline.SuggestionStatus("STREAMING", 1);
        com.yunke.helper.assistreply.timeline.SuggestionStatus.c = new com.yunke.helper.assistreply.timeline.SuggestionStatus("DONE", 2);
        com.yunke.helper.assistreply.timeline.SuggestionStatus.d = new com.yunke.helper.assistreply.timeline.SuggestionStatus("FAILED", 3);
        com.yunke.helper.assistreply.timeline.SuggestionStatus.e = com.yunke.helper.assistreply.timeline.SuggestionStatus.a();
        return;
    }

    private SuggestionStatus(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.assistreply.timeline.SuggestionStatus[] a()
    {
        return new com.yunke.helper.assistreply.timeline.SuggestionStatus[] {com.yunke.helper.assistreply.timeline.SuggestionStatus.a, com.yunke.helper.assistreply.timeline.SuggestionStatus.b, com.yunke.helper.assistreply.timeline.SuggestionStatus.c, com.yunke.helper.assistreply.timeline.SuggestionStatus.d});
    }

    public static com.yunke.helper.assistreply.timeline.SuggestionStatus valueOf(String p1)
    {
        return ((com.yunke.helper.assistreply.timeline.SuggestionStatus) Enum.valueOf(com.yunke.helper.assistreply.timeline.SuggestionStatus, p1));
    }

    public static com.yunke.helper.assistreply.timeline.SuggestionStatus[] values()
    {
        return ((com.yunke.helper.assistreply.timeline.SuggestionStatus[]) com.yunke.helper.assistreply.timeline.SuggestionStatus.e.clone());
    }
}

package com.yunke.helper.newScript.dy;
final class TiktokReplyCommentScript$l extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.newScript.dy.TiktokReplyCommentScript$l a;

    static TiktokReplyCommentScript$l()
    {
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript$l.a = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$l();
        return;
    }

    TiktokReplyCommentScript$l()
    {
        super(3);
        return;
    }

    public final String a(String p2, int p3, Integer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        String v3_1 = (p3 + 1);
        StringBuilder v4_2 = new StringBuilder();
        v4_2.append("正在处理第 ");
        v4_2.append(v3_1);
        v4_2.append(" 个关注的人：");
        v4_2.append(p2);
        return v4_2.toString();
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.a(((String) p1), ((Number) p2).intValue(), ((Integer) p3));
    }
}

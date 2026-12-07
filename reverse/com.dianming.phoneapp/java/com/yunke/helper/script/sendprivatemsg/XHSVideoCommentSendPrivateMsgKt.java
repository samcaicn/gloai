package com.yunke.helper.script.sendprivatemsg;
public final class XHSVideoCommentSendPrivateMsgKt {

    public static final synthetic void access$postLogNetType(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p0, int p1)
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsgKt.postLogNetType(p0, p1);
        return;
    }

    private static final void postLogNetType(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p3, int p4)
    {
        String v0_1 = new com.yunke.common.net.request.TaskCompleteBody();
        v0_1.setUserId(com.yunke.common.i.d().getUserId());
        v0_1.setTaskKey(p3.getTaskKey());
        v0_1.setDoStatus(p4);
        String v3_3 = com.yunke.common.net.d.with().O0(v0_1).execute();
        String v4_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_0 = com.yunke.util.GsonUtils.a;
        String v3_5 = v1_0.d(v3_3.body());
        String v0_2 = v1_0.d(v0_1);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("上传数据---");
        v1_2.append(v3_5);
        v1_2.append("-");
        v1_2.append(v0_2);
        com.yunke.util.j.c(v4_2, v1_2.toString());
        return;
    }

    static synthetic void postLogNetType$default(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p0, int p1, int p2, Object p3)
    {
        if ((p2 & 2) != 0) {
            p1 = 3;
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsgKt.postLogNetType(p0, p1);
        return;
    }
}

package com.yunke.rpa.business.newinteraction;
public final class a {
    public static final com.yunke.rpa.business.newinteraction.a a;

    static a()
    {
        com.yunke.rpa.business.newinteraction.a.a = new com.yunke.rpa.business.newinteraction.a();
        return;
    }

    public a()
    {
        return;
    }

    public static final Object a(com.yunke.rpa.business.newinteraction.a p7, long p8, kotlin.coroutines.jvm.internal.ContinuationImpl p10)
    {
        com.yunke.rpa.business.newinteraction.DanmuRecordUploader$waitCloudUuid$1 v0_1;
        p7.getClass();
        if (!(p10 instanceof com.yunke.rpa.business.newinteraction.DanmuRecordUploader$waitCloudUuid$1)) {
            v0_1 = new com.yunke.rpa.business.newinteraction.DanmuRecordUploader$waitCloudUuid$1(p7, p10);
        } else {
            v0_1 = ((com.yunke.rpa.business.newinteraction.DanmuRecordUploader$waitCloudUuid$1) p10);
            int v1_2 = ((com.yunke.rpa.business.newinteraction.DanmuRecordUploader$waitCloudUuid$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.newinteraction.DanmuRecordUploader$waitCloudUuid$1) p10).label = (v1_2 - -2147483648);
            }
        }
        long v3_0;
        int v8_1;
        Object v7_1 = v0_1.result;
        Object v10_1 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = v0_1.label;
        if (v1_1 == 0) {
            kotlin.e.b(v7_1);
            v3_0 = p8;
            v8_1 = 0;
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v8_1 = v0_1.I$0;
                v3_0 = v0_1.J$0;
                kotlin.e.b(v7_1);
            }
        }
        do {
            String v9 = 0;
            if (v8_1 >= 5) {
                return 0;
            } else {
                Object v7_9 = com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance().liveBarrageDao().queryById(v3_0);
                if (v7_9 != null) {
                    v9 = v7_9.getCloudUuid();
                }
                if ((v9 != null) && (v9.length() != 0)) {
                    return v9;
                } else {
                    v8_1++;
                    v0_1.J$0 = v3_0;
                    v0_1.I$0 = v8_1;
                    v0_1.label = 1;
                }
            }
        } while(kotlinx.coroutines.DelayKt.b(1000, v0_1) != v10_1);
        return v10_1;
    }

    public static void b(com.yunke.api.live.model.LiveInfo p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "liveInfo");
        if ((p9 != null) && (p9.length() != 0)) {
            String v0_2 = p8.getLiveTaskId();
            if ((v0_2 != null) && (v0_2.length() != 0)) {
                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.newinteraction.DanmuRecordUploader$uploadAnchorMsgAsync$1(v0_2, p8, p9, 0), 3, 0);
            }
        }
        return;
    }

    public static void c(Long p7, String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "replyType");
        if ((p7 != null) && ((p7.longValue() > 0) && ((p9 != null) && (p9.length() != 0)))) {
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.newinteraction.DanmuRecordUploader$uploadReplyAsync$1(p7, p8, p9, 0), 3, 0);
        }
        return;
    }
}

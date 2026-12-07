package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic long a;

    AiTaskAutoUtil$b(long p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final Integer a(kotlin.Pair p7, kotlin.Pair p8)
    {
        long v7_3;
        long v0_2 = ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p7.getSecond());
        com.yunke.repository.db.table.OpenMoreHostingSettingModel v1_1 = ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8.getSecond());
        if ((v0_2 != 0) || (v1_1 == null)) {
            if ((v0_2 == 0) || (v1_1 != null)) {
                if ((v0_2 != 0) || (v1_1 != null)) {
                    long v2_0;
                    long v7_1 = 0;
                    if (v0_2 == 0) {
                        v2_0 = 0;
                    } else {
                        long v0_1 = v0_2.getUpdateTime();
                        if (v0_1 == 0) {
                        } else {
                            v2_0 = (this.a - v0_1.longValue());
                        }
                    }
                    if (v1_1 != null) {
                        long v0_3 = v1_1.getUpdateTime();
                        if (v0_3 != 0) {
                            v7_1 = (this.a - v0_3.longValue());
                        }
                    }
                    v7_3 = kotlin.jvm.internal.Intrinsics.compare(v7_1, v2_0);
                } else {
                    v7_3 = kotlin.jvm.internal.Intrinsics.compare(((Number) p7.getFirst()).intValue(), ((Number) p8.getFirst()).intValue());
                }
            } else {
                v7_3 = 1;
            }
        } else {
            v7_3 = -1;
        }
        return Integer.valueOf(v7_3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((kotlin.Pair) p1), ((kotlin.Pair) p2));
    }
}

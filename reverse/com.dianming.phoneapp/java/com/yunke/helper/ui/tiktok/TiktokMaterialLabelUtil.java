package com.yunke.helper.ui.tiktok;
public final class TiktokMaterialLabelUtil {
    public static final com.yunke.helper.ui.tiktok.TiktokMaterialLabelUtil a;
    public static final int b;

    static TiktokMaterialLabelUtil()
    {
        com.yunke.helper.ui.tiktok.TiktokMaterialLabelUtil.a = new com.yunke.helper.ui.tiktok.TiktokMaterialLabelUtil();
        return;
    }

    private TiktokMaterialLabelUtil()
    {
        return;
    }

    public final int a(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "mList");
        int v0_1 = p5.size();
        int v1 = 0;
        while (v1 < v0_1) {
            if (((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) p5.get(v1)).c() != 3) {
                v1++;
            } else {
                return v1;
            }
        }
        return 1;
    }

    public final java.util.List b(java.util.List p4, com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "mList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "addView");
        java.util.ArrayList v5_2 = new java.util.ArrayList();
        int v0_2 = p4.size();
        int v1 = 0;
        while (v1 < v0_2) {
            ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) p4.get(v1)).c();
            v1++;
        }
        return v5_2;
    }

    public final int c(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "mList");
        int v0_1 = p6.size();
        int v2 = 0;
        while (v2 < v0_1) {
            if (((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) p6.get(v2)).c() != 2) {
                v2++;
            } else {
                return v2;
            }
        }
        return 0;
    }

    public final java.util.List d(java.util.List p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "mList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "type");
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            com.yunke.repository.db.table.TokerTiktokLabelModel v1_1 = ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) v5_1.next());
            if ((v1_1.c() == 4) && (v1_1.b() != null)) {
                com.yunke.repository.db.table.TokerTiktokLabelModel v1_2 = v1_1.b();
                if ((v1_2 != null) && ((v1_2.getName().length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getName(), "添加View¥¥##")))) {
                    v1_2.setChoose(0);
                    v1_2.setChooseType(p6);
                    v0_3.add(v1_2);
                }
            }
        }
        return v0_3;
    }

    public final int e(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "mList");
        java.util.Iterator v4_1 = p4.iterator();
        int v0_1 = 0;
        while (v4_1.hasNext()) {
            if (((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) v4_1.next()).c() == 3) {
                v0_1++;
            }
        }
        return v0_1;
    }

    public final java.util.List f(java.util.List p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "mList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "type");
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            com.yunke.repository.db.table.TokerTiktokLabelModel v1_1 = ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) v5_1.next());
            if ((v1_1.c() == 3) && (v1_1.b() != null)) {
                com.yunke.repository.db.table.TokerTiktokLabelModel v1_2 = v1_1.b();
                if ((v1_2 != null) && ((v1_2.getName().length() > 0) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getName(), "添加View¥¥##")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getName(), "全部"))))) {
                    v1_2.setChoose(1);
                    v1_2.setChooseType(p6);
                    v0_3.add(v1_2);
                }
            }
        }
        return v0_3;
    }

    public final int g(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "mList");
        int v0_1 = p6.size();
        int v2 = 0;
        while (v2 < v0_1) {
            if (((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) p6.get(v2)).c() != 3) {
                v2++;
            } else {
                return v2;
            }
        }
        return 0;
    }
}

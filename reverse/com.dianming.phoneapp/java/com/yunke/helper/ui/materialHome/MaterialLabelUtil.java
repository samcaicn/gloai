package com.yunke.helper.ui.materialHome;
public final class MaterialLabelUtil {
    public static final com.yunke.helper.ui.materialHome.MaterialLabelUtil a;
    public static final int b;

    static MaterialLabelUtil()
    {
        com.yunke.helper.ui.materialHome.MaterialLabelUtil.a = new com.yunke.helper.ui.materialHome.MaterialLabelUtil();
        return;
    }

    private MaterialLabelUtil()
    {
        return;
    }

    public final int a(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "mList");
        int v0_1 = p6.size();
        int v2 = 0;
        while (v2 < v0_1) {
            if (((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) p6.get(v2)).c() != 2) {
                v2++;
            } else {
                return v2;
            }
        }
        return 0;
    }

    public final java.util.List b(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mList");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            v3_1.next();
        }
        return v0_2;
    }

    public final int c(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "mList");
        int v0_1 = p6.size();
        int v2 = 0;
        while (v2 < v0_1) {
            if (((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) p6.get(v2)).c() != 2) {
                v2++;
            } else {
                return v2;
            }
        }
        return 0;
    }

    public final java.util.List d(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "mList");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            String v1_1 = ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) v5_1.next());
            if ((v1_1.c() == 4) && (v1_1.b() != null)) {
                String v1_2 = v1_1.b();
                if (v1_2 != null) {
                    com.yunke.common.net.request.MaterialGroupIdBody v2_2 = v1_2.getName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "entity.name");
                    if ((v2_2.length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getName(), "添加View¥¥##"))) {
                        com.yunke.common.net.request.MaterialGroupIdBody v2_7 = new com.yunke.common.net.request.MaterialGroupIdBody();
                        v2_7.setId(v1_2.getId());
                        v2_7.setName(v1_2.getName());
                        v0_2.add(v2_7);
                    }
                }
            }
        }
        return v0_2;
    }

    public final int e(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "mList");
        java.util.Iterator v4_1 = p4.iterator();
        int v0_1 = 0;
        while (v4_1.hasNext()) {
            if (((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) v4_1.next()).c() == 3) {
                v0_1++;
            }
        }
        return v0_1;
    }

    public final java.util.List f(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "mList");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            String v1_1 = ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) v5_1.next());
            if ((v1_1.c() == 3) && (v1_1.b() != null)) {
                String v1_2 = v1_1.b();
                if (v1_2 != null) {
                    com.yunke.common.net.request.MaterialGroupIdBody v2_2 = v1_2.getName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "entity.name");
                    if ((v2_2.length() > 0) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getName(), "添加View¥¥##")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getName(), "全部")))) {
                        com.yunke.common.net.request.MaterialGroupIdBody v2_9 = new com.yunke.common.net.request.MaterialGroupIdBody();
                        v2_9.setId(v1_2.getId());
                        v2_9.setName(v1_2.getName());
                        v0_2.add(v2_9);
                    }
                }
            }
        }
        return v0_2;
    }

    public final int g(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "mList");
        int v0_1 = p6.size();
        int v2_0 = 0;
        while (v2_0 < v0_1) {
            if (((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) p6.get(v2_0)).c() != 2) {
                v2_0++;
            } else {
                return (v2_0 - 1);
            }
        }
        return 0;
    }
}

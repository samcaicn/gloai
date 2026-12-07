package com.yunke.helper.script.xhs;
public final class XhsTokerSuccessPersonCacheUtil {
    public static final com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil a = None;
    private static final String b = "XhsTokerSuccessCache";
    private static final int c = 500;
    private static final com.google.gson.Gson d;
    private static final java.util.List e;
    private static boolean f;
    public static final int g;

    static XhsTokerSuccessPersonCacheUtil()
    {
        com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.a = new com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil();
        com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.d = new com.google.gson.Gson();
        com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.e = new java.util.ArrayList();
        com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.g = 8;
        return;
    }

    private XhsTokerSuccessPersonCacheUtil()
    {
        return;
    }

    private final void c()
    {
        if (!com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.f) {
            com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.f = 1;
            java.util.Iterator v0_9 = com.yunke.common.utils.b0.h("key_xhs_toker_success_persons", "");
            if (v0_9 != null) {
                if (v0_9.length() != 0) {
                    java.util.Iterator v0_1 = com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.d.fromJson(v0_9, new com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil$ensureLoaded$list$1().getType());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "gson.fromJson(json, obje…<List<String>>() {}.type)");
                    java.util.Iterator v0_3 = ((java.util.List) v0_1);
                    java.util.ArrayList v2_4 = new java.util.ArrayList();
                    java.util.Iterator v0_4 = v0_3.iterator();
                    while (v0_4.hasNext()) {
                        Object v3_1 = v0_4.next();
                        if (((String) v3_1).length() > 0) {
                            v2_4.add(v3_1);
                        }
                    }
                    com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.e.addAll(v2_4);
                } else {
                }
            }
            return;
        }
        return;
    }

    private final void d()
    {
        try {
            com.yunke.common.utils.b0.s("key_xhs_toker_success_persons", com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.d.toJson(com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.e));
            return;
        } catch (String v0_2) {
            String v0_3 = v0_2.getMessage();
            String v1_2 = new StringBuilder();
            v1_2.append("回写拓客成功人员缓存出错：");
            v1_2.append(v0_3);
            com.yunke.util.j.c("XhsTokerSuccessCache", v1_2.toString());
            return;
        }
    }

    public final void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        if (p3.length() != 0) {
            this.c();
            String v0_5 = com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.e;
            if (!v0_5.contains(p3)) {
                v0_5.add(p3);
                if (v0_5.size() > 500) {
                    String v3_5 = kotlin.collections.CollectionsKt.toMutableList(v0_5.subList((v0_5.size() / 2), v0_5.size()));
                    v0_5.clear();
                    v0_5.addAll(v3_5);
                    String v3_6 = v3_5.size();
                    String v0_2 = new StringBuilder();
                    v0_2.append("拓客成功人数超过500，删除，保留");
                    v0_2.append(v3_6);
                    v0_2.append("个");
                    com.yunke.util.j.a("XhsTokerSuccessCache", v0_2.toString());
                }
                this.d();
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public final boolean b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        if (p2.length() != 0) {
            this.c();
            return com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.e.contains(p2);
        } else {
            return 0;
        }
    }

    public final void e(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        if (p3.length() != 0) {
            this.c();
            if (com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.e.remove(p3)) {
                this.d();
                String v0_2 = new StringBuilder();
                v0_2.append("移除拓客成功记录：");
                v0_2.append(p3);
                com.yunke.util.j.a("XhsTokerSuccessCache", v0_2.toString());
            }
            return;
        } else {
            return;
        }
    }
}

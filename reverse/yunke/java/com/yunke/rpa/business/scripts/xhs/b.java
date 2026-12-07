package com.yunke.rpa.business.scripts.xhs;
public abstract class b {

    public static kotlin.Pair a(String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "content");
        if (p12.length() != 0) {
            Object v2_6 = new StringBuilder();
            v2_6.append("新评论：");
            v2_6.append(p12);
            String v4_0 = new Object[0];
            timber.log.Timber.a.a(v2_6.toString(), v4_0);
            String v4_1 = kotlin.text.StringsKt__StringsKt.U0(kotlin.text.StringsKt__StringsKt.V0(kotlin.text.StringsKt__StringsKt.m0(kotlin.text.StringsKt__StringsKt.m0(kotlin.text.StringsKt__StringsKt.V0(p12).toString(), "粉丝"), "好友")).toString()).toString();
            if (!kotlin.text.t.t(v4_1, " 来了", 0, 2, 0)) {
                if (!kotlin.text.t.t(v4_1, "关注了主播", 0, 2, 0)) {
                    Object v2_3 = kotlin.text.StringsKt__StringsKt.z0(v4_1, new String[] {": "}), 0, 0, 6, 0);
                    if (v2_3.size() <= 1) {
                        java.util.List v5_3 = kotlin.text.StringsKt__StringsKt.z0(v4_1, new String[] {" "}), 0, 0, 6, 0);
                        if (v5_3.size() <= 1) {
                            return kotlin.f.a(0, v2_3.get(0));
                        } else {
                            return kotlin.f.a(v5_3.get(0), kotlin.text.StringsKt__StringsKt.m0(kotlin.text.StringsKt__StringsKt.V0(kotlin.text.StringsKt__StringsKt.K0(v4_1, " ", 0, 2, 0)).toString(), "说"));
                        }
                    } else {
                        return kotlin.f.a(v2_3.get(0), kotlin.text.StringsKt__StringsKt.m0(kotlin.text.StringsKt__StringsKt.V0(kotlin.text.StringsKt__StringsKt.K0(v4_1, ": ", 0, 2, 0)).toString(), "说"));
                    }
                } else {
                    return kotlin.f.a(kotlin.text.StringsKt__StringsKt.U0(kotlin.text.StringsKt__StringsKt.o0(v4_1, "关注了主播")).toString(), "关注了主播");
                }
            } else {
                return kotlin.f.a(kotlin.text.StringsKt__StringsKt.o0(v4_1, " 来了"), "来了");
            }
        } else {
            return 0;
        }
    }
}

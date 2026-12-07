package com.yunke.helper.accessibility;
public final class WechatMaterialMsgControl extends com.yunke.helper.accessibility.WechatMsgControl {
    public static final int q;

    static WechatMaterialMsgControl()
    {
        return;
    }

    public WechatMaterialMsgControl(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mContext");
        super(p2);
        return;
    }

    protected Object o(String p4, String p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.accessibility.WechatMaterialMsgControl v4_2;
        if (!(p6 instanceof com.yunke.helper.accessibility.WechatMaterialMsgControl$a)) {
            v4_2 = new com.yunke.helper.accessibility.WechatMaterialMsgControl$a(this, p6);
        } else {
            v4_2 = ((com.yunke.helper.accessibility.WechatMaterialMsgControl$a) p6);
            com.yunke.repository.entity.ScriptLibraryResult v0_2 = ((com.yunke.helper.accessibility.WechatMaterialMsgControl$a) p6).e;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.accessibility.WechatMaterialMsgControl$a) p6).e = (v0_2 - -2147483648);
            }
        }
        com.yunke.helper.accessibility.WechatMaterialMsgControl v4_3;
        java.util.List v6_1 = v4_2.c;
        com.yunke.repository.entity.ScriptLibraryResult v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = v4_2.e;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            if ((com.yunke.helper.assistreply.AssistOverlayCoordinator.a.n().getValue() == com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.a) && (!com.yunke.helper.assistreply.AssistReplyManager.a.h0())) {
                v4_2.a = this;
                v4_2.b = p5;
                v4_2.e = 1;
                v6_1 = com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a.m(p5, v4_2);
                if (v6_1 != v0_1) {
                    v4_3 = this;
                } else {
                    return v0_1;
                }
            } else {
                com.yunke.util.j.c(this.k(), "新素材库匹配-浮窗/辅助在岗-跳过（不补匹配）");
                return kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p5 = ((String) v4_2.b);
                v4_3 = ((com.yunke.helper.accessibility.WechatMaterialMsgControl) v4_2.a);
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        java.util.List v6_8 = ((java.util.List) v6_1);
        if (!v6_8.isEmpty()) {
            com.yunke.helper.accessibility.WechatMaterialMsgControl v4_9 = v4_3.k();
            com.yunke.repository.entity.ScriptLibraryResult v0_4 = com.blankj.utilcode.util.k0.v(v6_8);
            String v1_4 = new StringBuilder();
            v1_4.append("新素材库匹配-");
            v1_4.append(p5);
            v1_4.append("-命中-");
            v1_4.append(v0_4);
            com.yunke.util.j.c(v4_9, v1_4.toString());
        }
        com.yunke.helper.accessibility.WechatMaterialMsgControl v4_11 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v6_8, 10));
        java.util.Iterator v5_8 = v6_8.iterator();
        while (v5_8.hasNext()) {
            java.util.List v6_11 = ((com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel) v5_8.next());
            v4_11.add(new com.yunke.repository.entity.ScriptLibraryResult(v6_11.n(), v6_11.m(), kotlin.collections.CollectionsKt.emptyList()));
        }
        return v4_11;
    }

    protected void q(java.util.List p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "toShow");
        com.yunke.helper.ui.windows.Windows v0_6 = new java.util.ArrayList();
        String v1_4 = p10.iterator();
        while (v1_4.hasNext()) {
            kotlin.collections.CollectionsKt.addAll(v0_6, kotlin.text.StringsKt.split$default(((com.yunke.repository.db.table.MsgKeywordModel) v1_4.next()).getScriptLibraryId(), new String[] {","}), 0, 0, 6, 0));
        }
        String v1_0 = new java.util.ArrayList();
        com.yunke.helper.ui.windows.Windows v0_1 = v0_6.iterator();
        while (v0_1.hasNext()) {
            com.yunke.helper.accessibility.WechatMaterialMsgControl$b v2_8 = v0_1.next();
            if (!kotlin.text.StringsKt.isBlank(((String) v2_8))) {
                v1_0.add(v2_8);
            }
        }
        com.yunke.helper.ui.windows.Windows v0_2 = kotlin.collections.CollectionsKt.distinct(v1_0);
        String v1_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_2, 10));
        com.yunke.helper.ui.windows.Windows v0_4 = v0_2.iterator();
        while (v0_4.hasNext()) {
            v1_2.add(new com.yunke.helper.ui.newMain.material.match.MatchResultController$MatchHit(((String) v0_4.next())));
        }
        if (!v1_2.isEmpty()) {
            com.yunke.helper.ui.windows.Windows.a.O(p10, "点击查看命中素材", new com.yunke.helper.accessibility.WechatMaterialMsgControl$b(v1_2));
            return;
        } else {
            return;
        }
    }
}

package com.yunke.helper.ui.newMain.repository;
public final class CusListRepositoryKt {

    public static final Object getCusPage(com.yunke.helper.ui.newMain.repository.CusListRepository p6, com.yunke.helper.ui.newMain.model.CusListType p7, com.yunke.helper.ui.newMain.model.NoReplyType p8, String p9, int p10, int p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.helper.ui.newMain.repository.CusListRepositoryKt$getCusPage$1 v0_2;
        if (!(p12 instanceof com.yunke.helper.ui.newMain.repository.CusListRepositoryKt$getCusPage$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.repository.CusListRepositoryKt$getCusPage$1(p12);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.repository.CusListRepositoryKt$getCusPage$1) p12);
            Object v1_2 = ((com.yunke.helper.ui.newMain.repository.CusListRepositoryKt$getCusPage$1) p12).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.CusListRepositoryKt$getCusPage$1) p12).c = (v1_2 - -2147483648);
            }
        }
        Iterable v12_2 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v12_2);
            if (com.yunke.helper.ui.newMain.repository.CusListRepositoryKt$WhenMappings.a[p7.ordinal()] != 1) {
                com.yunke.helper.ui.newMain.repository.CusListRepositoryKt$getCusPage$1 v11_1 = v0_2;
                v11_1.a = p7;
                v11_1.c = 2;
                v12_2 = p6.c(p7, p9, p10, p11, v11_1);
                if (v12_2 != v1_1) {
                    java.util.ArrayList v6_1 = kotlin.collections.CollectionsKt.filterNotNull(((Iterable) v12_2));
                    int v8_2 = new java.util.ArrayList();
                    java.util.ArrayList v6_2 = v6_1.iterator();
                    while (v6_2.hasNext()) {
                        com.yunke.common.net.entity.NoReplyCusEntity v9_7 = v6_2.next();
                        int v10_3 = ((com.yunke.common.net.entity.TodayFriendEntity) v9_7).getFriendWxId();
                        if ((v10_3 != 0) && (v10_3.length() != 0)) {
                            v8_2.add(v9_7);
                        }
                    }
                    java.util.ArrayList v6_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_2, 10));
                    int v8_3 = v8_2.iterator();
                    while (v8_3.hasNext()) {
                        v6_4.add(com.yunke.helper.ui.newMain.model.CusListModelsKt.fromTodayFriend(((com.yunke.common.net.entity.TodayFriendEntity) v8_3.next()), p7));
                    }
                    return v6_4;
                }
            } else {
                java.util.Iterator v7_1 = p8.b();
                v0_2.c = 1;
                v12_2 = p6.a(v7_1, p9, p10, p11, v0_2);
                if (v12_2 != v1_1) {
                    java.util.ArrayList v6_5 = kotlin.collections.CollectionsKt.filterNotNull(((Iterable) v12_2));
                    java.util.Iterator v7_3 = new java.util.ArrayList();
                    java.util.ArrayList v6_6 = v6_5.iterator();
                    while (v6_6.hasNext()) {
                        int v8_11 = v6_6.next();
                        com.yunke.common.net.entity.NoReplyCusEntity v9_15 = ((com.yunke.common.net.entity.NoReplyCusEntity) v8_11).getCusWxId();
                        if ((v9_15 != null) && (v9_15.length() != 0)) {
                            v7_3.add(v8_11);
                        }
                    }
                    java.util.ArrayList v6_8 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v7_3, 10));
                    java.util.Iterator v7_4 = v7_3.iterator();
                    int v8_8 = 0;
                    while (v7_4.hasNext()) {
                        com.yunke.common.net.entity.NoReplyCusEntity v9_11 = v7_4.next();
                        int v10_7 = (v8_8 + 1);
                        if (v8_8 < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        v6_8.add(com.yunke.helper.ui.newMain.model.CusListModelsKt.fromEntity(((com.yunke.common.net.entity.NoReplyCusEntity) v9_11), com.yunke.helper.ui.newMain.model.CusListModelsKt.placeholderCusTag(v8_8)));
                        v8_8 = v10_7;
                    }
                    return v6_8;
                }
            }
            return v1_1;
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_2);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p7 = ((com.yunke.helper.ui.newMain.model.CusListType) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v12_2);
                }
            }
        }
    }
}

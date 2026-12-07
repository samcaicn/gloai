package com.yunke.helper.ui.newMain.repository;
public final class CusListRepository {
    private static final com.yunke.helper.ui.newMain.repository.CusListRepository$Companion a = None;
    public static final int b = 0;
    public static final long c = 20000;

    static CusListRepository()
    {
        com.yunke.helper.ui.newMain.repository.CusListRepository.a = new com.yunke.helper.ui.newMain.repository.CusListRepository$Companion(0);
        return;
    }

    public CusListRepository()
    {
        return;
    }

    public final Object a(int p11, String p12, int p13, int p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.ui.newMain.repository.CusListRepository$getNoReplyCusList$1 v0_2;
        if (!(p15 instanceof com.yunke.helper.ui.newMain.repository.CusListRepository$getNoReplyCusList$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.repository.CusListRepository$getNoReplyCusList$1(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.repository.CusListRepository$getNoReplyCusList$1) p15);
            Object v1_2 = ((com.yunke.helper.ui.newMain.repository.CusListRepository$getNoReplyCusList$1) p15).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.CusListRepository$getNoReplyCusList$1) p15).c = (v1_2 - -2147483648);
            }
        }
        java.util.List v15_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            com.yunke.helper.ui.newMain.repository.CusListRepository$getNoReplyCusList$2 v4_1 = new com.yunke.helper.ui.newMain.repository.CusListRepository$getNoReplyCusList$2(p11, p13, p14, p12, 0);
            v0_2.c = 1;
            v15_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v4_1, v0_2);
            if (v15_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v15_1);
            }
        }
        java.util.List v15_2 = ((java.util.List) v15_1);
        if (v15_2 == null) {
            throw new java.io.IOException("客户列表请求超时");
        } else {
            return v15_2;
        }
    }

    public final Object b(kotlin.coroutines.Continuation p5)
    {
        String v0_2;
        if (!(p5 instanceof com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayAccounts$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayAccounts$1(this, p5);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayAccounts$1) p5);
            Object v1_2 = ((com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayAccounts$1) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayAccounts$1) p5).c = (v1_2 - -2147483648);
            }
        }
        java.io.IOException v5_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            java.io.IOException v5_3 = new com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayAccounts$2(0);
            v0_2.c = 1;
            v5_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v5_3, v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        java.io.IOException v5_6 = ((java.util.List) v5_1);
        if (v5_6 == null) {
            throw new java.io.IOException("账号列表请求超时");
        } else {
            return v5_6;
        }
    }

    public final Object c(com.yunke.helper.ui.newMain.model.CusListType p11, String p12, int p13, int p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayFriendsList$1 v0_2;
        if (!(p15 instanceof com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayFriendsList$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayFriendsList$1(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayFriendsList$1) p15);
            Object v1_2 = ((com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayFriendsList$1) p15).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayFriendsList$1) p15).c = (v1_2 - -2147483648);
            }
        }
        java.util.List v15_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayFriendsList$2 v4_1 = new com.yunke.helper.ui.newMain.repository.CusListRepository$getTodayFriendsList$2(p12, p11, p13, p14, 0);
            v0_2.c = 1;
            v15_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v4_1, v0_2);
            if (v15_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v15_1);
            }
        }
        java.util.List v15_2 = ((java.util.List) v15_1);
        if (v15_2 == null) {
            throw new java.io.IOException("客户列表请求超时");
        } else {
            return v15_2;
        }
    }
}

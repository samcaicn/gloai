package com.yunke.repository.repository;
public class BaseRepository {

    public BaseRepository()
    {
        return;
    }

    private final com.yunke.repository.net.model.RequestCallBack getHttpSuccessResponse(com.yunke.repository.net.model.RequestCallBack p2)
    {
        com.yunke.repository.net.model.RequestCallBackEmpty v2_1 = p2.getData();
        if ((v2_1 != null) && ((!(v2_1 instanceof java.util.List)) || (!((java.util.List) v2_1).isEmpty()))) {
            return new com.yunke.repository.net.model.RequestCallBackSuccess(v2_1);
        } else {
            return new com.yunke.repository.net.model.RequestCallBackEmpty();
        }
    }

    private final com.yunke.repository.net.model.RequestCallBackError handleHttpError(Throwable p2)
    {
        return new com.yunke.repository.net.model.RequestCallBackError(p2);
    }

    private final com.yunke.repository.net.model.RequestCallBack handleHttpOk(com.yunke.repository.net.model.RequestCallBack p3)
    {
        if (!p3.isSuccess()) {
            return new com.yunke.repository.net.model.RequestCallBackFailed(p3.getCode(), p3.getMessage());
        } else {
            return this.getHttpSuccessResponse(p3);
        }
    }

    public final Object callRequest(kotlin.jvm.functions.Function1 p5, kotlin.coroutines.Continuation p6)
    {
        boolean v0_2;
        if (!(p6 instanceof com.yunke.repository.repository.BaseRepository$callRequest$1)) {
            v0_2 = new com.yunke.repository.repository.BaseRepository$callRequest$1(this, p6);
        } else {
            v0_2 = ((com.yunke.repository.repository.BaseRepository$callRequest$1) p6);
            Object v1_2 = ((com.yunke.repository.repository.BaseRepository$callRequest$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.repository.repository.BaseRepository$callRequest$1) p6).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.repository.net.model.RequestCallBackEmpty v5_1;
        Throwable v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.label;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v6_1);
                try {
                    v0_2.L$0 = this;
                    v0_2.label = 1;
                    v6_1 = p5.invoke(v0_2);
                } catch (Throwable v6_2) {
                    v5_1 = this;
                    Throwable v6_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_2));
                }
                if (v6_1 != v1_1) {
                    v5_1 = this;
                    v6_5 = kotlin.Result.constructor-impl(((com.yunke.repository.net.model.RequestCallBack) v6_1));
                } else {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v5_1 = ((com.yunke.repository.repository.BaseRepository) v0_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v6_1);
                }
            }
        } catch (Throwable v6_2) {
        }
        if (!kotlin.Result.isSuccess-impl(v6_5)) {
            Throwable v6_7 = kotlin.Result.exceptionOrNull-impl(v6_5);
            if (v6_7 == null) {
                return new com.yunke.repository.net.model.RequestCallBackEmpty();
            } else {
                return v5_1.handleHttpError(v6_7);
            }
        } else {
            return v5_1.handleHttpOk(((com.yunke.repository.net.model.RequestCallBack) v6_5));
        }
    }
}

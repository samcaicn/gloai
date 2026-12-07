package com.yunke.repository.db.dao;
public final class AppInstanceDao$DefaultImpls {

    public static long safeInsertAppInstanceModel(com.yunke.repository.db.dao.AppInstanceDao p10, com.yunke.repository.db.table.AppInstanceModel p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "model");
        if (p11.getErrorType() == 0) {
            com.yunke.repository.db.table.AppInstanceModel v0_1 = p10.getAccountIfErrorTypeZero(p11.getAccount(), p11.getCategoryName());
            if (v0_1 != null) {
                p10.updateAppInstanceByAccount(p11.getAccount(), p11.getCategoryName(), p11.getName(), p11.getAvatarUrl(), p11.getUpdateTime(), p11.getErrorType(), p11.getIndex(), p11.getSelect());
                return ((long) v0_1.getId());
            }
        }
        return p10.insertAppInstanceModel(p11);
    }
}

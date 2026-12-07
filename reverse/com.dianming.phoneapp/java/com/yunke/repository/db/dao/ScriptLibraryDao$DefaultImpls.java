package com.yunke.repository.db.dao;
public final class ScriptLibraryDao$DefaultImpls {

    public static void batchUpdateScriptLibrary(com.yunke.repository.db.dao.ScriptLibraryDao p3, java.util.List p4, java.util.List p5, java.util.List p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "groups");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "keys");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "contents");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "userId");
        if (!p4.isEmpty()) {
            java.util.ArrayList v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p4, 10));
            java.util.Iterator v1_2 = p4.iterator();
            while (v1_2.hasNext()) {
                v0_2.add(((com.yunke.repository.db.table.ScriptLibraryGroupModel) v1_2.next()).getId());
            }
            p3.deleteKeysByGroupIds(p7, v0_2);
            p3.deleteContentsByGroupIds(p7, v0_2);
            p3.insertGroups(p4);
            if (!p5.isEmpty()) {
                p3.insertKeys(p5);
            }
            if (!p6.isEmpty()) {
                p3.insertContents(p6);
            }
        }
        return;
    }

    public static kotlin.Triple deleteAllUserData(com.yunke.repository.db.dao.ScriptLibraryDao p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        return new kotlin.Triple(Integer.valueOf(p2.deleteAllContentsByUserId(p3)), Integer.valueOf(p2.deleteAllKeysByUserId(p3)), Integer.valueOf(p2.deleteAllGroupsByUserId(p3)));
    }
}

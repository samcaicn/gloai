package com.yunke.home.model.db.dao;
public final class PasterMaterialGroupDao$DefaultImpls {

    public static long insertVoiceMaterialGroup(com.yunke.home.model.db.dao.PasterMaterialGroupDao p3, com.yunke.home.model.db.table.PasterMaterialGroupEntity p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "voiceMaterials");
        long v0_2 = p3.upsertVoiceMaterialGroup(p4);
        java.util.Iterator v4_1 = p5.iterator();
        while (v4_1.hasNext()) {
            ((com.yunke.home.model.db.table.VoiceMaterialEntity) v4_1.next()).setGroupId(v0_2);
        }
        p3.insertVoiceMaterials(p5);
        return v0_2;
    }
}

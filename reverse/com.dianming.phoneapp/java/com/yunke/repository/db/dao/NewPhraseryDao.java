package com.yunke.repository.db.dao;
public interface NewPhraseryDao {

    public abstract Object applyMaterialIfNewer(com.yunke.repository.db.table.NewPhraseryMaterialModel p0, java.util.List p1, kotlin.coroutines.Continuation p2);

    public abstract Object applyMaterialsIfNewer(java.util.List p0, kotlin.coroutines.Continuation p1);

    public abstract Object clearByUserId(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object deleteAllHitLogsByUserId(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object deleteAllMatchTextsByUserId(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object deleteAllMaterialsByUserId(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object deleteHitLogsBefore(String p0, long p1, kotlin.coroutines.Continuation p2);

    public abstract Object deleteMatchTexts(String p0, String p1, kotlin.coroutines.Continuation p2);

    public abstract Object deleteMaterialRow(String p0, String p1, kotlin.coroutines.Continuation p2);

    public abstract Object getAliveMaterialsByIds(String p0, java.util.List p1, String p2, kotlin.coroutines.Continuation p3);

    public abstract Object getAllMaterialIds(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object getMaterialUpdateTime(String p0, String p1, kotlin.coroutines.Continuation p2);

    public abstract Object insertHitLog(com.yunke.repository.db.table.NewPhraseryHitLogModel p0, kotlin.coroutines.Continuation p1);

    public abstract Object insertHitLogs(java.util.List p0, kotlin.coroutines.Continuation p1);

    public abstract Object insertMatchTexts(java.util.List p0, kotlin.coroutines.Continuation p1);

    public abstract Object queryContentHits(String p0, String p1, int p2, kotlin.coroutines.Continuation p3);

    public abstract Object queryExactHits(String p0, String p1, kotlin.coroutines.Continuation p2);

    public abstract Object queryLayerHits(String p0, String p1, java.util.List p2, int p3, kotlin.coroutines.Continuation p4);

    public abstract Object removeMaterial(String p0, String p1, kotlin.coroutines.Continuation p2);

    public abstract Object upsertMaterial(com.yunke.repository.db.table.NewPhraseryMaterialModel p0, kotlin.coroutines.Continuation p1);
}

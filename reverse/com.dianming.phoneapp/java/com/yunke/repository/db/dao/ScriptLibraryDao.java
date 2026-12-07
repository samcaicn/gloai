package com.yunke.repository.db.dao;
public interface ScriptLibraryDao {

    public abstract void batchUpdateScriptLibrary(java.util.List p0, java.util.List p1, java.util.List p2, String p3);

    public abstract int deleteAllContentsByUserId(String p0);

    public abstract int deleteAllGroupsByUserId(String p0);

    public abstract int deleteAllKeysByUserId(String p0);

    public abstract kotlin.Triple deleteAllUserData(String p0);

    public abstract int deleteContent(String p0, String p1);

    public abstract int deleteContentsByGroupIds(String p0, java.util.List p1);

    public abstract int deleteGroup(String p0, String p1);

    public abstract int deleteKeys(String p0, String p1);

    public abstract int deleteKeysByGroupIds(String p0, java.util.List p1);

    public abstract java.util.List getGroupDetailsByContentOrKey(String p0, String p1, int p2, int p3);

    public abstract int getScriptLibraryCount(String p0);

    public abstract com.yunke.repository.db.table.ScriptLibraryGroupModel getScriptLibraryGroup(String p0, String p1);

    public abstract void insertContents(java.util.List p0);

    public abstract void insertGroup(com.yunke.repository.db.table.ScriptLibraryGroupModel p0);

    public abstract void insertGroups(java.util.List p0);

    public abstract void insertKeys(java.util.List p0);
}

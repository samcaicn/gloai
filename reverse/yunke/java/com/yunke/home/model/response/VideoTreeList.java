package com.yunke.home.model.response;
public final class VideoTreeList {
    private final java.util.List groups;
    private final java.util.List materials;

    public VideoTreeList(java.util.List p1, java.util.List p2)
    {
        this.materials = p1;
        this.groups = p2;
        return;
    }

    public final java.util.List getGroups()
    {
        return this.groups;
    }

    public final java.util.List getMaterials()
    {
        return this.materials;
    }
}

package com.yunke.versioncontrol.model;
public class MediaFileModel implements java.lang.Comparable {
    public String fileName;
    public long fileNumber;
    public String ownerPackageName;
    public String path;
    public long size;

    public MediaFileModel()
    {
        return;
    }

    public int compareTo(com.yunke.versioncontrol.model.MediaFileModel p5)
    {
        int v5_2 = (this.size - p5.size) cmp 0;
        if (v5_2 >= 0) {
            if (v5_2 <= 0) {
                return 0;
            } else {
                return -1;
            }
        } else {
            return 1;
        }
    }

    public bridge synthetic int compareTo(Object p1)
    {
        return this.compareTo(((com.yunke.versioncontrol.model.MediaFileModel) p1));
    }
}

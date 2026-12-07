package com.yunke.common.net.entity;
public class DownloadModel implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String copyFilePath;
    private int downloadStatus;
    private String fileName;
    private String filePath;
    private String fileRemark;
    private boolean insertAlbum;
    private String mediaType;
    private String sourceType;
    private String url;
    private int voiceDuration;

    static DownloadModel()
    {
        com.yunke.common.net.entity.DownloadModel.CREATOR = new com.yunke.common.net.entity.DownloadModel$1();
        return;
    }

    protected DownloadModel(android.os.Parcel p3)
    {
        String v0_0 = 0;
        this.downloadStatus = 0;
        this.sourceType = "material";
        this.fileRemark = "";
        this.url = p3.readString();
        this.mediaType = p3.readString();
        this.fileName = p3.readString();
        this.filePath = p3.readString();
        this.downloadStatus = p3.readInt();
        if (p3.readByte() != 0) {
            v0_0 = 1;
        }
        this.insertAlbum = v0_0;
        this.sourceType = p3.readString();
        this.copyFilePath = p3.readString();
        return;
    }

    public DownloadModel(String p3, String p4)
    {
        int v0 = 0;
        this.downloadStatus = 0;
        this.sourceType = "material";
        this.fileRemark = "";
        this.url = p3;
        this.mediaType = p4;
        if ((!p4.equals("audio")) && ((!p4.equals("thumbnails")) && ((!p4.equals("apk")) && (!p4.equals("file"))))) {
            v0 = 1;
        }
        this.insertAlbum = v0;
        return;
    }

    public DownloadModel(String p3, String p4, String p5)
    {
        int v0 = 0;
        this.downloadStatus = 0;
        this.sourceType = "material";
        this.fileRemark = "";
        this.url = p3;
        this.mediaType = p4;
        this.fileName = p5;
        if ((!p4.equals("audio")) && ((!p4.equals("thumbnails")) && ((!p4.equals("apk")) && ((!p4.equals("file")) && (!p4.equals("voice")))))) {
            v0 = 1;
        }
        this.insertAlbum = v0;
        return;
    }

    public DownloadModel(String p3, String p4, String p5, String p6)
    {
        int v0 = 0;
        this.downloadStatus = 0;
        this.fileRemark = "";
        this.url = p3;
        this.mediaType = p4;
        this.fileName = p5;
        this.sourceType = p6;
        if ((!p4.equals("audio")) && ((!p4.equals("thumbnails")) && ((!p4.equals("apk")) && ((!p4.equals("file")) && (!p4.equals("voice")))))) {
            v0 = 1;
        }
        this.insertAlbum = v0;
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public String getCopyFilePath()
    {
        return this.copyFilePath;
    }

    public int getDownloadStatus()
    {
        return this.downloadStatus;
    }

    public String getFileName()
    {
        return this.fileName;
    }

    public String getFilePath()
    {
        return this.filePath;
    }

    public String getFileRemark()
    {
        return this.fileRemark;
    }

    public String getMediaType()
    {
        return this.mediaType;
    }

    public String getSourceType()
    {
        return this.sourceType;
    }

    public String getUrl()
    {
        return this.url;
    }

    public int getVoiceDuration()
    {
        return this.voiceDuration;
    }

    public boolean isInsertAlbum()
    {
        return this.insertAlbum;
    }

    public void setCopyFilePath(String p1)
    {
        this.copyFilePath = p1;
        return;
    }

    public void setDownloadStatus(int p1)
    {
        this.downloadStatus = p1;
        return;
    }

    public void setFileName(String p1)
    {
        this.fileName = p1;
        return;
    }

    public void setFilePath(String p1)
    {
        this.filePath = p1;
        return;
    }

    public void setFileRemark(String p1)
    {
        this.fileRemark = p1;
        return;
    }

    public void setInsertAlbum(boolean p1)
    {
        this.insertAlbum = p1;
        return;
    }

    public void setMediaType(String p1)
    {
        this.mediaType = p1;
        return;
    }

    public void setSourceType(String p1)
    {
        this.sourceType = p1;
        return;
    }

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }

    public void setVoiceDuration(int p1)
    {
        this.voiceDuration = p1;
        return;
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        p1.writeString(this.url);
        p1.writeString(this.mediaType);
        p1.writeString(this.fileName);
        p1.writeString(this.filePath);
        p1.writeInt(this.downloadStatus);
        p1.writeByte(((byte) this.insertAlbum));
        p1.writeString(this.sourceType);
        p1.writeString(this.copyFilePath);
        return;
    }
}
